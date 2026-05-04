//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.*;
public class Main {
    public static void main(String[] args)throws IOException {
        BinarySearchTree tree = new BinarySearchTree();

        try {
            BufferedReader reader = new BufferedReader(new FileReader("C:\\Users\\klaas\\IdeaProjects\\22Practical\\src\\test.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" ");
                String command = parts[0];

                try {
                    switch (command) {

                        case "BUILD":
                            for (int i = 1; i < parts.length; i++) {
                                tree.insert(Integer.parseInt(parts[i]));
                            }
                            break;

                        case "IN_ORDER":
                            System.out.print("IN_ORDER: ");
                            tree.print_in_order();
                            break;

                        case "INSERT":
                            tree.insert(Integer.parseInt(parts[1]));
                            break;

                        case "DELETE":
                            tree.delete(Integer.parseInt(parts[1]));
                            break;

                        case "SIZE":
                            System.out.println("SIZE: " + tree.getSize());
                            break;

                        case "HEIGHT":
                            System.out.println("HEIGHT: " + tree.height());
                            break;

                        case "KTH_SMALLEST":
                            System.out.print("KTH_SMALLEST: ");
                            tree.find_kth_smallest(Integer.parseInt(parts[1]));
                            break;

                        case "SEARCH":
                            boolean found = tree.search(Integer.parseInt(parts[1]));
                            System.out.println("SEARCH " + parts[1] + ": " + found);
                            break;

                        default:
                            System.out.println("Input not valid");
                    }

                } catch (Exception e) {
                    System.out.println("Input not valid");
                }
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("File not found");
        }
    }
}