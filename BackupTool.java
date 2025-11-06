import java.util.Scanner;

public class BackupTool {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Backup Tool started. Type 'help' for instructions.");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) continue;

            String[] parts = input.split("\\s+");
            String command = parts[0];

            switch (command.toLowerCase()) {
                case "backup":
                    if (parts.length < 2) {
                        System.out.println("Usage: backup <source_path> [destination_dir]");
                    } else {
                        String sourcePath = parts[1];
                        String destPath = parts.length >= 3 ? parts[2] : ".";
                        try {
                            String archiveName = BackupManager.createBackup(sourcePath, destPath);
                            System.out.println("Backup created: " + archiveName);
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                    break;

                case "help":
                    System.out.println("Commands:");
                    System.out.println("  backup <source_path> [destination_dir]  - Create backup of file or folder");
                    System.out.println("  help                                   - Show this help message");
                    System.out.println("  quit                                   - Exit application");
                    System.out.println("Example:");
                    System.out.println("  backup C:\\Projects");
                    System.out.println("  backup /home/user/docs /home/user/backups");
                    break;

                case "quit":
                    System.out.println("Exiting Backup Tool...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Unknown command. Type 'help' for help.");
            }
        }
    }
}
