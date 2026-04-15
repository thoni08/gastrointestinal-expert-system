import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PatientData data = new PatientData();

        System.out.println("=== Sistem Pakar Infeksi Gastrointestinal ===");
        System.out.println("Jawab setiap pertanyaan dengan Y (Ya) atau N (Tidak).\n");

        collectPhase1Digestive(scanner, data);
        collectPhase2General(scanner, data);
        collectPhase3Dietary(scanner, data);

        RuleBasedEngine ruleBasedEngine = new RuleBasedEngine();
        WeightedEngine weightedEngine = new WeightedEngine();

        String strictResult = ruleBasedEngine.diagnose(data);
        String weightedResult = weightedEngine.diagnose(data);

        System.out.println("\n=== HASIL DIAGNOSIS ===");
        System.out.println("Hasil menurut aturan ketat: " + strictResult);
        System.out.println();
        System.out.println("Hasil menurut probabilitas: " + weightedResult);

        scanner.close();
    }

    private static void collectPhase1Digestive(Scanner scanner, PatientData data) {
        System.out.println("\n--- Fase 1: Gejala Pencernaan ---");
        data.frequentDefecation = askYesNo(scanner,
                "1. Apakah anda sering mengalami buang air besar (lebih dari 2 kali)?");
        data.wateryStool = askYesNo(scanner,
                "2. Apakah anda mengalami berak encer?");
        data.bloodyStool = askYesNo(scanner,
                "3. Apakah anda mengalami berak berdarah?");
        data.nauseaAndVomiting = askYesNo(scanner,
                "6. Apakah anda merasa mual dan sering muntah (lebih dari 1 kali)?");
        data.stomachPain = askYesNo(scanner,
                "7. Apakah anda merasa sakit di bagian perut?");
    }

    private static void collectPhase2General(Scanner scanner, PatientData data) {
        System.out.println("\n--- Fase 2: Kondisi Fisik Umum ---");
        data.lethargic = askYesNo(scanner,      
                "4. Apakah anda merasa lesu dan tidak bergairah?");
        data.noAppetite = askYesNo(scanner,
                "5. Apakah anda tidak selera makan?");
        data.lowBloodPressure = askYesNo(scanner,
                "8. Apakah tekanan darah anda rendah?");
        data.dizzy = askYesNo(scanner,
                "9. Apakah anda merasa pusing?");
        data.fainted = askYesNo(scanner,
                "10. Apakah anda mengalami pingsan?");
        data.highTemperature = askYesNo(scanner,
                "11. Apakah suhu badan anda tinggi?");
        data.wounds = askYesNo(scanner,
                "12. Apakah anda mengalami luka di bagian tertentu?");
        data.cannotMoveLimb = askYesNo(scanner,
                "13. Apakah anda tidak dapat menggerakkan anggota badan tertentu?");
    }

    private static void collectPhase3Dietary(Scanner scanner, PatientData data) {
        System.out.println("\n--- Fase 3: Riwayat Konsumsi Makanan ---");
        data.ateSomething = askYesNo(scanner,
                "14. Apakah anda pernah memakan sesuatu?");
        data.ateMeat = askYesNo(scanner,
                "15. Apakah anda memakan daging?");
        data.ateMushroom = askYesNo(scanner,
                "16. Apakah anda memakan jamur?");
        data.ateCannedFood = askYesNo(scanner,
                "17. Apakah anda memakan makanan kaleng?");
        data.boughtMilk = askYesNo(scanner,
                "18. Apakah anda membeli susu?");
        data.drankMilk = askYesNo(scanner,
                "19. Apakah anda meminum susu?");
    }

    private static boolean askYesNo(Scanner scanner, String question) {
        while (true) {
            System.out.print(question + " [Y/N]: ");
            String input = scanner.nextLine().trim().toUpperCase();

            if ("Y".equals(input) || "YA".equals(input)) {
                return true;
            }
            if ("N".equals(input) || "TIDAK".equals(input)) {
                return false;
            }

            System.out.println("Input tidak valid. Masukkan Y atau N.");
        }
    }
}
