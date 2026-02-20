import java.io.File;
import java.util.Scanner;

public class BriannaDionisio_COMP254Lab3_Ex3 {

    // searches for a specific file inside a folder and its subfolders
    public static void find(String path, String filename) {
        File folder = new File(path);
        File[] files = folder.listFiles();
        
        // if the folder exists and we can read it
        if (files != null) {
            for (File f : files) {
                // if it's a folder, search inside it 
                if (f.isDirectory()) {
                    find(f.getAbsolutePath(), filename);
                } 
                // if it's a file, check if the name matches what we want
                else if (f.getName().equals(filename)) {
                    System.out.println("Found it at: " + f.getAbsolutePath());
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter folder path: ");
        String path = input.nextLine();
        
        System.out.print("Enter file name: ");
        String filename = input.nextLine();
        
        System.out.println("Looking for your file...");
        find(path, filename);
        
        input.close();
    }
}