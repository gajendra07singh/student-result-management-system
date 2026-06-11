import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private static final String FILE_PATH = "data/students.csv";

    // ── SAVE ─────────────────────────────────────────
    public static void saveToFile(ArrayList<Student> studentList) {
        try {
            // data/ folder exist nahi hai to bana do
            File dir = new File("data");
            if (!dir.exists()) dir.mkdirs();

            FileWriter fw = new FileWriter(FILE_PATH);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Student s : studentList) {
                String line = s.getName()         + "," +
                              s.getRollNo()        + "," +
                              s.getMathMarks()     + "," +
                              s.getScienceMarks()  + "," +
                              s.getEnglishMarks();
                bw.write(line);
                bw.newLine();
            }

            bw.close();

        } catch (IOException e) {
            System.out.println("  ❌ File save error: " + e.getMessage());
        }
    }

    // ── LOAD ─────────────────────────────────────────
    public static ArrayList<Student> loadFromFile() {
        ArrayList<Student> list = new ArrayList<>();

        File file = new File(FILE_PATH);
        if (!file.exists()) return list;   // pehli baar — empty list return karo

        try {
            FileReader fr = new FileReader(FILE_PATH);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                if (parts.length != 5) continue;   // corrupt row skip karo

                String name     = parts[0];
                String rollNo   = parts[1];
                double math     = Double.parseDouble(parts[2]);
                double science  = Double.parseDouble(parts[3]);
                double english  = Double.parseDouble(parts[4]);

                list.add(new Student(name, rollNo, math, science, english));
            }

            br.close();

        } catch (IOException e) {
            System.out.println("  ❌ File load error: " + e.getMessage());
        }

        return list;
    }
}