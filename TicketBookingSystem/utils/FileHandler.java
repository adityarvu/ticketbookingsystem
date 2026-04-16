package utils;

import java.io.*;
import java.util.*;

public class FileHandler {

    // 🔹 WRITE DATA (APPEND MODE)
    public static void write(String file, String data) {

        try {
            File f = new File(file);

            // 📁 Create parent folder if not exists
            if (f.getParentFile() != null) {
                f.getParentFile().mkdirs();
            }

            FileWriter fw = new FileWriter(f, true);
            fw.write(data + "\n");
            fw.close();

        } catch (IOException e) {
            System.out.println("Error writing file: " + file);
            e.printStackTrace();
        }
    }

    // 🔹 READ DATA
    public static List<String> read(String file) {

        List<String> list = new ArrayList<>();

        try {
            File f = new File(file);

            // 📁 If file doesn't exist → create it
            if (!f.exists()) {
                if (f.getParentFile() != null) {
                    f.getParentFile().mkdirs();
                }
                f.createNewFile();
                return list;
            }

            BufferedReader br = new BufferedReader(new FileReader(f));

            String line;
            while ((line = br.readLine()) != null) {
                list.add(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading file: " + file);
            e.printStackTrace();
        }

        return list;
    }

    // 🔹 OVERWRITE FILE (USEFUL FOR CANCEL / RESET)
    public static void overwrite(String file, List<String> data) {

        try {
            File f = new File(file);

            if (f.getParentFile() != null) {
                f.getParentFile().mkdirs();
            }

            FileWriter fw = new FileWriter(f, false);

            for (String line : data) {
                fw.write(line + "\n");
            }

            fw.close();

        } catch (IOException e) {
            System.out.println("Error overwriting file: " + file);
            e.printStackTrace();
        }
    }
}