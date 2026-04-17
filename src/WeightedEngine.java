import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class WeightedEngine {
    private static final double THRESHOLD = 70.0;

    public String diagnose(PatientData data) {
        // Intermediate condition percentages (20-32)
        double mencret = percent(data.frequentDefecation, data.wateryStool, data.lethargic, data.noAppetite);
        double muntah = percent(data.lethargic, data.noAppetite, data.nauseaAndVomiting);
        double sakitPerut = percent(data.lethargic, data.stomachPain);
        double darahRendah = percent(data.lethargic, data.lowBloodPressure, data.dizzy);
        double koma = percent(data.lowBloodPressure, data.fainted);
        double demam = percent(data.lethargic, data.noAppetite, data.dizzy, data.highTemperature);
        double septicaemia = percent(data.lethargic, data.lowBloodPressure, data.highTemperature, data.wounds);
        double lumpuh = percent(data.lethargic, data.cannotMoveLimb);
        double mencretBerdarah = percent(data.frequentDefecation, data.wateryStool, data.bloodyStool, data.lethargic, data.noAppetite);
        double makanDaging = percent(data.ateSomething, data.ateMeat);
        double makanJamur = percent(data.ateSomething, data.ateMushroom);
        double makanMakananKaleng = percent(data.ateSomething, data.ateCannedFood);
        double minumSusu = percent(data.boughtMilk, data.drankMilk);

        Map<String, Double> intermediateScores = new LinkedHashMap<>();
        intermediateScores.put("20. Mencret", mencret);
        intermediateScores.put("21. Muntah", muntah);
        intermediateScores.put("22. Sakit perut", sakitPerut);
        intermediateScores.put("23. Darah rendah", darahRendah);
        intermediateScores.put("24. Koma", koma);
        intermediateScores.put("25. Demam", demam);
        intermediateScores.put("26. Septicaemia", septicaemia);
        intermediateScores.put("27. Lumpuh", lumpuh);
        intermediateScores.put("28. Mencret berdarah", mencretBerdarah);
        intermediateScores.put("29. Makan daging", makanDaging);
        intermediateScores.put("30. Makan jamur", makanJamur);
        intermediateScores.put("31. Makan makanan kaleng", makanMakananKaleng);
        intermediateScores.put("32. Minum susu", minumSusu);

        // Final diagnosis percentages (average of required intermediate conditions)
        Map<String, Double> scores = new LinkedHashMap<>();
        scores.put("Keracunan Staphylococcus aureus", average(mencret, muntah, sakitPerut, darahRendah, makanDaging));
        scores.put("Keracunan Jamur beracun", average(mencret, muntah, sakitPerut, koma, makanJamur));
        scores.put("Keracunan Salmonellae", average(mencret, muntah, sakitPerut, demam, septicaemia, makanDaging));
        scores.put("Keracunan Clostridium botulinum", average(muntah, lumpuh, makanMakananKaleng));
        scores.put("Keracunan Campylobacter", average(mencretBerdarah, sakitPerut, demam, minumSusu));

        String bestDiagnosis = "Tidak ada";
        double bestScore = -1.0;

        for (Map.Entry<String, Double> entry : scores.entrySet()) {
            if (entry.getValue() > bestScore) {
                bestScore = entry.getValue();
                bestDiagnosis = entry.getKey();
            }
            // System.out.println(String.format("%s %.2f%%", entry.getKey(), entry.getValue()));
        }

        if (bestScore < THRESHOLD) {
            return String.format(
                    "Tidak ada diagnosis yang melewati ambang batas %.0f%%. Skor tertinggi: %s (%.2f%%)\nPerbandingan diagnosis akhir (berbobot): %s\nKondisi intermediate terdampak (berbobot): %s",
                    THRESHOLD,
                    bestDiagnosis,
                    bestScore,
                    buildFinalDiagnosisList(scores),
                    buildAffectedIntermediateList(intermediateScores)
            );
        }

        return String.format(
                "Berdasarkan bobot gejala, kemungkinan tertinggi adalah %s (%.2f%%)\nPerbandingan diagnosis akhir (berbobot): %s\nKondisi intermediate terdampak (berbobot): %s",
                bestDiagnosis,
                bestScore,
                buildFinalDiagnosisList(scores),
                buildAffectedIntermediateList(intermediateScores)
        );
    }

    private String buildFinalDiagnosisList(Map<String, Double> scores) {
        StringBuilder builder = new StringBuilder();
        for (Map.Entry<String, Double> entry : scores.entrySet()) {
            builder.append("\n- ")
                    .append(entry.getKey())
                    .append(String.format(" (%.2f%%)", entry.getValue()));
        }
        return builder.toString();
    }

    private String buildAffectedIntermediateList(Map<String, Double> intermediateScores) {
        List<String> affected = new ArrayList<>();

        for (Map.Entry<String, Double> entry : intermediateScores.entrySet()) {
            if (entry.getValue() >= 0.0) {
                affected.add(String.format("%s (%.2f%%)", entry.getKey(), entry.getValue()));
            }
        }

        if (affected.isEmpty()) {
            return "Tidak ada";
        }

        StringBuilder builder = new StringBuilder();
        for (String item : affected) {
            builder.append("\n- ").append(item);
        }
        return builder.toString();
    }

    private double percent(boolean... conditions) {
        if (conditions.length == 0) {
            return 0.0;
        }

        int trueCount = 0;
        // int count = 0;
        for (boolean condition : conditions) {
            // count++;
            // System.out.print(count);
            // System.out.println(condition);
            if (condition) {
                trueCount++;
            }
        }

        return (trueCount * 100.0) / conditions.length;
    }

    private double average(double... values) {
        if (values.length == 0) {
            return 0.0;
        }

        double sum = 0.0;
        for (double value : values) {
            sum += value;
        }

        return sum / values.length;
    }
}
