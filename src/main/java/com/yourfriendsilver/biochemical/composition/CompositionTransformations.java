package com.yourfriendsilver.biochemical.composition;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class CompositionTransformations {
    private static final Set<String> MINERAL_RESIDUE_COMPONENTS = Set.of(
        "aluminum_oxide",
        "ash",
        "calcium_carbonate",
        "calcium_oxide",
        "chromium_oxide",
        "copper",
        "diamond",
        "gold",
        "hematite",
        "iodine",
        "iron",
        "iron_oxide",
        "kaolinite",
        "magnesium_carbonate",
        "magnesium_oxide",
        "potassium_chloride",
        "potassium_oxide",
        "silicon_dioxide",
        "sodium_chloride",
        "sodium_oxide"
    );

    private CompositionTransformations() {
    }

    public static CompositionData splitEvenly(CompositionData source, int outputCount) {
        if (source == null || outputCount <= 0) {
            return null;
        }

        return new CompositionData(source.weightKg() / outputCount, source.components());
    }

    public static CompositionData merge(CompositionData existing, CompositionData addition) {
        if (existing == null) {
            return addition;
        }

        if (addition == null) {
            return existing;
        }

        float existingWeight = effectiveWeight(existing);
        float additionWeight = effectiveWeight(addition);
        float totalWeight = existingWeight + additionWeight;
        Map<String, Float> combined = new HashMap<>();

        for (Map.Entry<String, Float> entry : existing.components().entrySet()) {
            combined.put(entry.getKey(), entry.getValue() * existingWeight);
        }

        for (Map.Entry<String, Float> entry : addition.components().entrySet()) {
            combined.merge(entry.getKey(), entry.getValue() * additionWeight, Float::sum);
        }

        Map<String, Float> normalized = new LinkedHashMap<>();
        for (Map.Entry<String, Float> entry : combined.entrySet()) {
            normalized.put(entry.getKey(), entry.getValue() / totalWeight);
        }

        return new CompositionData(existing.weightKg() + addition.weightKg(), normalized);
    }

    public static CompositionData mergeStacks(CompositionData existing, int existingCount, CompositionData addition, int additionCount) {
        if (existingCount <= 0) {
            return addition;
        }

        if (additionCount <= 0) {
            return existing;
        }

        if (existing == null) {
            return addition == null ? null : new CompositionData(addition.weightKg(), addition.components());
        }

        if (addition == null) {
            return new CompositionData(existing.weightKg(), existing.components());
        }

        float existingUnitWeight = effectiveWeight(existing);
        float additionUnitWeight = effectiveWeight(addition);
        float existingMass = existingUnitWeight * existingCount;
        float additionMass = additionUnitWeight * additionCount;
        float totalMass = existingMass + additionMass;
        int totalCount = existingCount + additionCount;
        Map<String, Float> combined = new HashMap<>();

        for (Map.Entry<String, Float> entry : existing.components().entrySet()) {
            combined.put(entry.getKey(), entry.getValue() * existingMass);
        }

        for (Map.Entry<String, Float> entry : addition.components().entrySet()) {
            combined.merge(entry.getKey(), entry.getValue() * additionMass, Float::sum);
        }

        Map<String, Float> normalized = new LinkedHashMap<>();
        for (Map.Entry<String, Float> entry : combined.entrySet()) {
            normalized.put(entry.getKey(), entry.getValue() / totalMass);
        }

        return new CompositionData(totalMass / totalCount, normalized);
    }

    public static CompositionData pyrolyze(CompositionData feedstock, int outputCount) {
        if (feedstock == null || outputCount <= 0) {
            return null;
        }

        float water = Math.min(0.06F, feedstock.components().getOrDefault("water", 0.0F) * 0.15F);
        float ash = 0.0F;

        for (Map.Entry<String, Float> entry : feedstock.components().entrySet()) {
            if (isMineralResidue(entry.getKey())) {
                ash += entry.getValue();
            }
        }

        ash = Math.min(0.2F, ash);
        float traceBudget = Math.min(0.08F, Math.max(0.0F, 1.0F - water - ash) * 0.08F);

        Map<String, Float> result = new LinkedHashMap<>();
        result.put("carbon", Math.max(0.0F, 1.0F - water - ash - traceBudget));
        if (ash > 0.0F) {
            result.put("ash", ash);
        }
        if (water > 0.0F) {
            result.put("water", water);
        }

        distributeTraceResidue(feedstock, traceBudget, result);
        float biocharWeightKg = Math.max(feedstock.weightKg() * 0.35F, outputCount);
        return new CompositionData(biocharWeightKg / outputCount, normalize(result));
    }

    public static CompositionData dry(CompositionData feedstock) {
        if (feedstock == null) {
            return null;
        }

        Map<String, Float> masses = toMasses(feedstock);
        float totalMass = totalMass(masses);
        float waterMass = masses.getOrDefault("water", 0.0F);
        float retainedWaterMass = Math.min(waterMass, Math.min(waterMass * 0.1F, totalMass * 0.02F));

        if (retainedWaterMass > 0.0F) {
            masses.put("water", retainedWaterMass);
        } else {
            masses.remove("water");
        }

        return fromMasses(masses);
    }

    public static CompositionData mill(CompositionData feedstock) {
        if (feedstock == null) {
            return null;
        }

        return new CompositionData(feedstock.weightKg(), feedstock.components());
    }

    public static FractionationProducts fractionate(CompositionData feedstock) {
        if (feedstock == null) {
            return new FractionationProducts(null, null, null, null);
        }

        Map<String, Float> masses = toMasses(feedstock);
        float celluloseMass = masses.getOrDefault("cellulose", 0.0F);
        float hemicelluloseMass = masses.getOrDefault("hemicellulose", 0.0F);
        float ligninMass = masses.getOrDefault("lignin", 0.0F);

        masses.remove("cellulose");
        masses.remove("hemicellulose");
        masses.remove("lignin");

        return new FractionationProducts(
            createPureStream("cellulose", celluloseMass),
            createPureStream("hemicellulose", hemicelluloseMass),
            createPureStream("lignin", ligninMass),
            fromMasses(masses)
        );
    }

    private static void distributeTraceResidue(CompositionData feedstock, float traceBudget, Map<String, Float> result) {
        if (traceBudget <= 0.0F) {
            return;
        }

        Map<String, Float> traceCandidates = feedstock.components().entrySet().stream()
            .filter(entry -> entry.getValue() > 0.0F)
            .filter(entry -> !"water".equals(entry.getKey()))
            .filter(entry -> !isMineralResidue(entry.getKey()))
            .sorted(Map.Entry.<String, Float>comparingByValue(Comparator.reverseOrder()))
            .limit(2)
            .collect(LinkedHashMap::new, (map, entry) -> map.put(entry.getKey(), entry.getValue()), Map::putAll);

        float total = 0.0F;
        for (float value : traceCandidates.values()) {
            total += value;
        }

        if (total <= 0.0F) {
            return;
        }

        for (Map.Entry<String, Float> entry : traceCandidates.entrySet()) {
            result.put(entry.getKey(), traceBudget * (entry.getValue() / total));
        }
    }

    private static Map<String, Float> normalize(Map<String, Float> components) {
        float total = 0.0F;
        for (float value : components.values()) {
            total += value;
        }

        if (total <= 0.0F) {
            return Map.of("carbon", 1.0F);
        }

        Map<String, Float> normalized = new LinkedHashMap<>();
        for (Map.Entry<String, Float> entry : components.entrySet()) {
            normalized.put(entry.getKey(), entry.getValue() / total);
        }

        return normalized;
    }

    private static Map<String, Float> toMasses(CompositionData data) {
        float weight = effectiveWeight(data);
        Map<String, Float> masses = new LinkedHashMap<>();
        for (Map.Entry<String, Float> entry : data.components().entrySet()) {
            float mass = entry.getValue() * weight;
            if (mass > 0.0F) {
                masses.put(entry.getKey(), mass);
            }
        }

        return masses;
    }

    private static CompositionData fromMasses(Map<String, Float> masses) {
        float totalMass = totalMass(masses);
        if (totalMass <= 0.0F) {
            return null;
        }

        Map<String, Float> normalized = new LinkedHashMap<>();
        for (Map.Entry<String, Float> entry : masses.entrySet()) {
            if (entry.getValue() > 0.0F) {
                normalized.put(entry.getKey(), entry.getValue() / totalMass);
            }
        }

        return new CompositionData(totalMass, normalized);
    }

    private static CompositionData createPureStream(String component, float mass) {
        if (mass <= 0.0F) {
            return null;
        }

        return new CompositionData(mass, Map.of(component, 1.0F));
    }

    private static float totalMass(Map<String, Float> masses) {
        float total = 0.0F;
        for (float value : masses.values()) {
            total += value;
        }

        return total;
    }

    private static float effectiveWeight(CompositionData data) {
        return data.weightKg() > 0.0F ? data.weightKg() : 1.0F;
    }

    private static boolean isMineralResidue(String component) {
        return MINERAL_RESIDUE_COMPONENTS.contains(component)
            || component.endsWith("_oxide")
            || component.endsWith("_carbonate")
            || component.endsWith("_chloride")
            || component.endsWith("_sulfide");
    }

    public record FractionationProducts(
        CompositionData celluloseFiber,
        CompositionData hemicellulosePulp,
        CompositionData ligninResin,
        CompositionData biomassExtractives
    ) {
    }
}
