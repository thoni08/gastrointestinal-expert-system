import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RuleBasedEngine {

    public String diagnose(PatientData data) {
        // Intermediate conditions (20-32)
        boolean mencret = data.frequentDefecation
                && data.wateryStool
                && data.lethargic
                && data.noAppetite;

        boolean muntah = data.lethargic
                && data.noAppetite
                && data.nauseaAndVomiting;

        boolean sakitPerut = data.lethargic
                && data.stomachPain;

        boolean darahRendah = data.lethargic
                && data.lowBloodPressure
                && data.dizzy;

        boolean koma = data.lowBloodPressure
                && data.fainted;

        boolean demam = data.lethargic
                && data.noAppetite
                && data.dizzy
                && data.highTemperature;

        boolean septicaemia = data.lethargic
                && data.lowBloodPressure
                && data.highTemperature
                && data.wounds;

        boolean lumpuh = data.lethargic
                && data.cannotMoveLimb;

        boolean mencretBerdarah = data.frequentDefecation
                && data.wateryStool
                && data.bloodyStool
                && data.lethargic
                && data.noAppetite;

        boolean makanDaging = data.ateSomething
                && data.ateMeat;

        boolean makanJamur = data.ateSomething
                && data.ateMushroom;

        boolean makanMakananKaleng = data.ateSomething
                && data.ateCannedFood;

        boolean minumSusu = data.boughtMilk
                && data.drankMilk;

        Map<String, Boolean> intermediateStates = new LinkedHashMap<>();
        intermediateStates.put("20. Mencret", mencret);
        intermediateStates.put("21. Muntah", muntah);
        intermediateStates.put("22. Sakit perut", sakitPerut);
        intermediateStates.put("23. Darah rendah", darahRendah);
        intermediateStates.put("24. Koma", koma);
        intermediateStates.put("25. Demam", demam);
        intermediateStates.put("26. Septicaemia", septicaemia);
        intermediateStates.put("27. Lumpuh", lumpuh);
        intermediateStates.put("28. Mencret berdarah", mencretBerdarah);
        intermediateStates.put("29. Makan daging", makanDaging);
        intermediateStates.put("30. Makan jamur", makanJamur);
        intermediateStates.put("31. Makan makanan kaleng", makanMakananKaleng);
        intermediateStates.put("32. Minum susu", minumSusu);

        // Final diagnoses (33-37)
        Map<String, Boolean> finalDiagnosisStates = new LinkedHashMap<>();
        finalDiagnosisStates.put("Keracunan Staphylococcus aureus",
                mencret && muntah && sakitPerut && darahRendah && makanDaging);
        finalDiagnosisStates.put("Keracunan Jamur beracun", mencret && muntah && sakitPerut && koma && makanJamur);
        finalDiagnosisStates.put("Keracunan Salmonellae",
                mencret && muntah && sakitPerut && demam && septicaemia && makanDaging);
        finalDiagnosisStates.put("Keracunan Clostridium botulinum", muntah && lumpuh && makanMakananKaleng);
        finalDiagnosisStates.put("Keracunan Campylobacter", mencretBerdarah && sakitPerut && demam && minumSusu);

        Map<String, Integer> finalDiagnosisCorrectCounts = new LinkedHashMap<>();
        finalDiagnosisCorrectCounts.put("Keracunan Staphylococcus aureus",
                countTrue(mencret, muntah, sakitPerut, darahRendah, makanDaging));
        finalDiagnosisCorrectCounts.put("Keracunan Jamur beracun",
                countTrue(mencret, muntah, sakitPerut, koma, makanJamur));
        finalDiagnosisCorrectCounts.put("Keracunan Salmonellae",
                countTrue(mencret, muntah, sakitPerut, demam, septicaemia, makanDaging));
        finalDiagnosisCorrectCounts.put("Keracunan Clostridium botulinum",
                countTrue(muntah, lumpuh, makanMakananKaleng));
        finalDiagnosisCorrectCounts.put("Keracunan Campylobacter",
                countTrue(mencretBerdarah, sakitPerut, demam, minumSusu));

        Map<String, Integer> finalDiagnosisRequiredCounts = new LinkedHashMap<>();
        finalDiagnosisRequiredCounts.put("Keracunan Staphylococcus aureus", 5);
        finalDiagnosisRequiredCounts.put("Keracunan Jamur beracun", 5);
        finalDiagnosisRequiredCounts.put("Keracunan Salmonellae", 6);
        finalDiagnosisRequiredCounts.put("Keracunan Clostridium botulinum", 3);
        finalDiagnosisRequiredCounts.put("Keracunan Campylobacter", 4);

        List<String> matches = new ArrayList<>();

        if (finalDiagnosisStates.get("Keracunan Staphylococcus aureus")) {
            matches.add("Keracunan Staphylococcus aureus");
        }

        if (finalDiagnosisStates.get("Keracunan Jamur beracun")) {
            matches.add("Keracunan Jamur beracun");
        }

        if (finalDiagnosisStates.get("Keracunan Salmonellae")) {
            matches.add("Keracunan Salmonellae");
        }

        if (finalDiagnosisStates.get("Keracunan Clostridium botulinum")) {
            matches.add("Keracunan Clostridium botulinum");
        }

        if (finalDiagnosisStates.get("Keracunan Campylobacter")) {
            matches.add("Keracunan Campylobacter");
        }

        if (matches.isEmpty()) {
            return "Tidak ada kesimpulan pasti\n"
                    + "Perbandingan diagnosis akhir (rule-based): "
                    + buildFinalDiagnosisList(finalDiagnosisCorrectCounts, finalDiagnosisRequiredCounts)
                    + "\n"
                    + "Kondisi intermediate yang terpenuhi: "
                    + buildActiveIntermediateList(intermediateStates);
        }

        if (matches.size() == 1) {
            return matches.get(0)
                    + "\nPerbandingan diagnosis akhir (rule-based): "
                    + buildFinalDiagnosisList(finalDiagnosisCorrectCounts, finalDiagnosisRequiredCounts)
                    + "\nKondisi intermediate yang terpenuhi: "
                    + buildActiveIntermediateList(intermediateStates);
        }

        return "Lebih dari satu kemungkinan: " + String.join(", ", matches)
                + "\nPerbandingan diagnosis akhir (rule-based): "
                + buildFinalDiagnosisList(finalDiagnosisCorrectCounts, finalDiagnosisRequiredCounts)
                + "\nKondisi intermediate yang terpenuhi: "
                + buildActiveIntermediateList(intermediateStates);
    }

    private String buildFinalDiagnosisList(Map<String, Integer> finalDiagnosisCorrectCounts,
            Map<String, Integer> finalDiagnosisRequiredCounts) {
        StringBuilder builder = new StringBuilder();
        for (Map.Entry<String, Integer> entry : finalDiagnosisCorrectCounts.entrySet()) {
            int required = finalDiagnosisRequiredCounts.get(entry.getKey());
            builder.append("\n- ")
                    .append(entry.getKey())
                    .append(" (")
                    .append(entry.getValue())
                    .append("/")
                    .append(required)
                    .append(" benar)");
        }
        return builder.toString();
    }

    private int countTrue(boolean... conditions) {
        int count = 0;
        for (boolean condition : conditions) {
            if (condition) {
                count++;
            }
        }
        return count;
    }

    private String buildActiveIntermediateList(Map<String, Boolean> intermediateStates) {
        List<String> active = new ArrayList<>();
        for (Map.Entry<String, Boolean> entry : intermediateStates.entrySet()) {
            if (entry.getValue()) {
                active.add(entry.getKey());
            }
        }

        if (active.isEmpty()) {
            return "Tidak ada";
        }

        StringBuilder builder = new StringBuilder();
        for (String item : active) {
            builder.append("\n- ").append(item);
        }
        return builder.toString();
    }
}
