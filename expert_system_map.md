### **I. Final Diagnoses (Goals) & Required Conditions**
This level represents the final output of the expert system. Each diagnosis is triggered when its specific set of intermediate conditions are met.


* **Keracunan Staphylococcus aureus (33)**
    * Requires: Mencret (20), Muntah (21), Sakit perut (22), Darah rendah (23), Makan daging (29)
* **Keracunan Jamur Beracun (34)**
    * Requires: Mencret (20), Muntah (21), Sakit perut (22), Koma (24), Makan jamur (30)
* **Keracunan Salmonellae (35)**
    * Requires: Mencret (20), Muntah (21), Sakit perut (22), Demam (25), Septicaemia (26), Makan daging (29)
* **Keracunan Clostridium botulinum (36)**
    * Requires: Muntah (21), Lumpuh (27), Makan makanan kaleng (31)
* **Keracunan Campylobacter (37)**
    * Requires: Mencret berdarah (28), Sakit perut (22), Demam (25), Minum susu (32)

---


### **II. Intermediate Conditions & Required Base Symptoms**
These are the logical bridges in the system. They evaluate to "True" based on the user's answers to the base symptom questions. *(Note: The exact mappings below are reconstructed from the document's rule examples and matrix mapping).*


* **20. Mencret (Diarrhea)**
    * Rule: IF Buang air besar (1) AND Berak encer (2) AND Lesu dan tidak bergairah (4) AND Tidak selera makan (5)
* **21. Muntah (Vomiting)**
    * Rule: IF Lesu dan tidak bergairah (4) AND Tidak selera makan (5) AND Merasa mual dan sering muntah (6)
* **22. Sakit perut (Stomachache)**
    * Rule: IF Lesu dan tidak bergairah (4) AND Merasa sakit di bagian perut (7)
* **23. Darah rendah (Low Blood Pressure)**
    * Rule: IF Lesu dan tidak bergairah (4) AND Tekanan darah rendah (8) AND Pusing (9)
* **24. Koma (Coma)**
    * Rule: IF Tekanan darah rendah (8) AND Pingsan (10)
* **25. Demam (Fever)**
    * Rule: IF Lesu dan tidak bergairah (4) AND Tidak selera makan (5) AND Pusing (9) AND Suhu badan tinggi (11)
* **26. Septicaemia**
    * Rule: IF Lesu dan tidak bergairah (4) AND Tekanan darah rendah (8) AND Suhu badan tinggi (11) AND Luka di bagian tertentu (12)
* **27. Lumpuh (Paralyzed)**
    * Rule: IF Lesu dan tidak bergairah (4) AND Tidak dapat menggerakkan anggota badan (13)
* **28. Mencret berdarah (Bloody Diarrhea)**
    * Rule: IF Buang air besar (1) AND Berak encer (2) AND Berak berdarah (3) AND Lesu dan tidak bergairah (4) AND Tidak selera makan (5)
* **29. Makan daging (Ate Meat)**
    * Rule: IF Memakan sesuatu (14) AND Memakan daging (15)
* **30. Makan jamur (Ate Mushroom)**
    * Rule: IF Memakan sesuatu (14) AND Memakan jamur (16)
* **31. Makan makanan kaleng (Ate Canned Food)**
    * Rule: IF Memakan sesuatu (14) AND Memakan makanan kaleng (17)
* **32. Minum susu (Drank Milk)**
    * Rule: IF Membeli susu (18) AND Meminum susu (19)

---


### **III. Base Symptoms (User Inputs)**
These are the exact definitions that are translated into the Yes/No questions asked to the user.


**Digestive & Abdominal:**
* **1:** Buang air besar (lebih dari 2 kali)
* **2:** Berak encer
* **3:** Berak berdarah
* **6:** Merasa mual dan sering muntah (lebih dari 1 kali)
* **7:** Merasa sakit di bagian perut


**General & Physical Condition:**
* **4:** Lesu dan tidak bergairah
* **5:** Tidak selera makan
* **8:** Tekanan darah rendah
* **9:** Pusing
* **10:** Pingsan
* **11:** Suhu badan tinggi
* **12:** Luka di bagian tertentu
* **13:** Tidak dapat menggerakkan anggota badan tertentu


**Dietary History:**
* **14:** Memakan sesuatu
* **15:** Memakan daging
* **16:** Memakan jamur
* **17:** Memakan makanan kaleng
* **18:** Membeli susu
* **19:** Meminum susu