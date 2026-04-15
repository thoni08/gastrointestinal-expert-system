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

        boolean koma = data.fainted
                && data.highTemperature;

        boolean demam = data.lethargic
                && data.noAppetite
                && data.highTemperature;

        boolean septicaemia = data.highTemperature
                && data.wounds;

        boolean lumpuh = data.lethargic
                && data.cannotMoveLimb;

        boolean mencretBerdarah = data.bloodyStool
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
        List<String> matches = new ArrayList<>();

        if (mencret && muntah && sakitPerut && darahRendah && makanDaging) {
            matches.add("Keracunan Staphylococcus aureus");
        }

        if (mencret && muntah && sakitPerut && koma && makanJamur) {
            matches.add("Keracunan Jamur beracun");
        }

        if (mencret && muntah && sakitPerut && demam && septicaemia && makanDaging) {
            matches.add("Keracunan Salmonellae");
        }

        if (muntah && lumpuh && makanMakananKaleng) {
            matches.add("Keracunan Clostridium botulinum");
        }

        if (mencretBerdarah && sakitPerut && demam && minumSusu) {
            matches.add("Keracunan Campylobacter");
        }

        if (matches.isEmpty()) {
            return "Tidak ada kesimpulan pasti\n"
                    + "Kondisi intermediate yang terpenuhi: "
                    + buildActiveIntermediateList(intermediateStates);
        }

        if (matches.size() == 1) {
            return matches.get(0)
                    + "\nKondisi intermediate yang terpenuhi: "
                    + buildActiveIntermediateList(intermediateStates);
        }

        return "Lebih dari satu kemungkinan: " + String.join(", ", matches)
                + "\nKondisi intermediate yang terpenuhi: "
                + buildActiveIntermediateList(intermediateStates);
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
