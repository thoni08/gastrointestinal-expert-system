# **Project Plan: Gastrointestinal Expert System (Java Console App)**

## **1. Application Overview**
The application is a console-based Java program designed to diagnose gastrointestinal infections. It will ask the user a series of categorized questions about their symptoms and recent dietary history. Based on the user's input, the system will process the data using two distinct inference engines:
1.  **Rule-Based System:** A strict boolean logic system (Forward Chaining).
2.  **Weighted System:** A probabilistic approach that calculates percentages and uses a threshold to determine the most likely diagnosis.

---

## **2. Knowledge Base (Data Dictionary)**

### **A. Final Diagnoses (Goals)**
The system will evaluate for the following gastrointestinal infections:
* Keracunan *Staphylococcus aureus*
* Keracunan Jamur beracun (Poisonous mushroom)
* Keracunan *Salmonellae*
* Keracunan *Clostridium botulinum*
* Keracunan *Campylobacter*

### **B. Intermediate Conditions**
Base symptoms logically group into these intermediate conditions[cite: 93]:
* **20.** Mencret (Diarrhea)
* **21.** Muntah (Vomiting)
* **22.** Sakit perut (Stomachache)
* **23.** Darah rendah (Low blood pressure)
* **24.** Koma (Coma)
* **25.** Demam (Fever)
* **26.** Septicaemia
* **27.** Lumpuh (Paralyzed)
* **28.** Mencret berdarah (Bloody diarrhea)
* **29.** Makan daging (Ate meat)
* **30.** Makan jamur (Ate mushrooms)
* **31.** Makan makanan kaleng (Ate canned food)
* **32.** Minum susu (Drank milk)

---

## **3. Categorized User Questionnaire**
To prevent the user from feeling overwhelmed by 19 consecutive questions, the Java app will group the prompts into three conversational phases. 

**Phase 1: Digestive Symptoms**
* Apakah anda sering mengalami buang air besar (lebih dari 2 kali)?
* Apakah anda mengalami berak encer? 
* Apakah anda mengalami berak berdarah? 
* Apakah anda merasa mual dan sering muntah (lebih dari 1 kali)?
* Apakah anda merasa sakit di bagian perut?

**Phase 2: General Physical Condition**
* Apakah anda merasa lesu dan tidak bergairah?
* Apakah anda tidak selera makan?
* Apakah tekanan darah anda rendah?
* Apakah anda merasa pusing?
* Apakah anda mengalami pingsan?
* Apakah suhu badan anda tinggi?
* Apakah anda mengalami luka di bagian tertentu?
* Apakah anda tidak dapat menggerakkan anggota badan tertentu?

**Phase 3: Dietary & Consumption History**
* Apakah anda pernah memakan sesuatu?
* Apakah anda memakan daging?
* Apakah anda memakan jamur?
* Apakah anda memakan makanan kaleng?
* Apakah anda membeli susu?
* Apakah anda meminum susu?

---

## **4. Inference Engines (Logic Implementation)**

### **A. Rule-Based Evaluation (Strict Boolean)**
This approach uses `IF-AND-THEN` structures. If any required symptom is false, the rule fails. 
* **Example Intermediate Rule:** `IF` (buang air besar `AND` berak encer `AND` lesu dan tidak bergairah `AND` tidak selera makan) `THEN` mencret.
* **Implementation in Java:** You will create boolean variables for every base question. Intermediate variables (like `isMencret`) will be resolved first. Then, final diagnosis rules will evaluate the intermediate variables.

### **B. Weighted Evaluation (Percentage-Based)**
This approach assigns a proportional weight to each symptom, allowing for partial matches.
* **Example Logic:** To trigger "Mencret", the system evaluates 4 conditions. Each contributes 25% to the intermediate condition (buang air besar: 25%, berak encer: 25%, lesu: 25%, tidak selera makan: 25%). 
* **Target Calculation:** The total percentage for each final diagnosis is aggregated. For example, if a user has 3 out of 4 symptoms for "Mencret", the score is 75%. This 75% then contributes a weighted fraction (e.g., 20%) to the parent node (e.g., *Staphylococcus aureus*).
* **Threshold:** The app will compare the highest total percentage against a predefined threshold (e.g., 70%) to determine if a diagnosis is valid.

---

## **5. Java Class Architecture (Layout)**

```java
// 1. Application Entry Point
public class Main {
    public static void main(String[] args) {
        // Initialize Scanner, KnowledgeBase, and InferenceEngines
        // Run categorized questionnaire
        // Print results from both Rule-Based and Weighted logic
    }
}

// 2. Data Model
public class PatientData {
    // Phase 1
    boolean frequentDefecation;
    boolean wateryStool;
    // ... other variables

    // Store weighted answers (1.0 for Yes, 0.0 for No, or partial values if needed)
    double frequentDefecationWeight; 
}

// 3. Inference Engines
public class RuleBasedEngine {
    public String diagnose(PatientData data) {
        // Evaluate Intermediate Nodes
        boolean hasMencret = data.frequentDefecation && data.wateryStool && 
                             data.lethargic && data.noAppetite;
        
        // Evaluate Final Nodes
        // Return matching String or "Tidak keracunan makanan"
    }
}

public class WeightedEngine {
    private static final double THRESHOLD = 70.0;

    public String diagnose(PatientData data) {
        // Calculate intermediate weights (e.g., Mencret = sum of 4 params * 25)
        // Calculate final disease weights
        // Sort and compare against THRESHOLD
        // Return most probable diagnosis with percentage
    }
}
```

## **6. Execution Flow**
1.  **Welcome Message:** Briefly explain the system's purpose.
2.  **Input Loop:** Iterate through the 3 phases. Present questions clearly and accept `Y/N` inputs.
3.  **Processing:** Pass the populated `PatientData` object to both `RuleBasedEngine` and `WeightedEngine`.
4.  **Output:** Display a split result:
    * *Result according to Strict Rules:* (e.g., "Tidak ada kesimpulan pasti" or "Keracunan Salmonellae").
    * *Result according to Probabilities:* (e.g., "Berdasarkan bobot gejala, kemungkinan tertinggi adalah Keracunan Staphylococcus aureus (85%)").