import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class GuildSystem {
    public static void main(String[] args) {
        
        // ==========================================
        // 2. Implementasi Set (Pencegah KTP Dobel)
        // ==========================================
        HashSet<String> registeredID = new HashSet<>();
        
        // Memasukkan 3 ID (A01 dimasukkan dua kali untuk tes duplikasi)
        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); 

        // ==========================================
        // 3. Implementasi List (History Log)
        // ==========================================
        ArrayList<String> loginHistory = new ArrayList<>();
        
        // Memasukkan data log login
        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // ==========================================
        // 4. Implementasi Map (Database Cepat)
        // ==========================================
        HashMap<String, String> memberJob = new HashMap<>();
        
        // Memasukkan data (Key: ID, Value: Pekerjaan/Job)
        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        // ==========================================
        // 5. Output (Print ke Terminal)
        // ==========================================
        
        // A. Print ukuran dari registeredID
        System.out.println("Ukuran registeredID: " + registeredID.size());
        
        // B. Looping (foreach) pada loginHistory dan print isinya
        System.out.println("\n--- History Log ---");
        for (String log : loginHistory) {
            System.out.println(log);
        }
        
        // C. Ambil data Job dari ID "A02" secara instan menggunakan .get()
        System.out.println("\n--- Pencarian Job ---");
        // // SYARAT MUTLAK: Mengambil data job berdasarkan ID "A02" secara instan dari HashMap tanpa looping
        String jobA02 = memberJob.get("A02");
        System.out.println("Job dari ID A02: " + jobA02);
    }
}