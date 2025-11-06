import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.time.format.*;
import java.util.zip.*;

public class BackupManager {

    public static String createBackup(String sourcePath, String destDir) throws IOException {
        Path source = Paths.get(sourcePath);
        if (!Files.exists(source) || !Files.isReadable(source)) {
            throw new IOException("Path not found or not readable");
        }

        Path destination = Paths.get(destDir);
        if (!Files.exists(destination)) {
            Files.createDirectories(destination);
        }

        String timestamp = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss").format(LocalDateTime.now());
        String archiveName = "backup_" + timestamp + ".zip";
        Path archivePath = destination.resolve(archiveName);

        try (FileOutputStream fos = new FileOutputStream(archivePath.toFile());
             ZipOutputStream zos = new ZipOutputStream(fos)) {
            if (Files.isDirectory(source)) {
                Files.walk(source).forEach(path -> {
                    try {
                        if (Files.isDirectory(path)) return;
                        String zipEntryName = source.relativize(path).toString();
                        zos.putNextEntry(new ZipEntry(zipEntryName));
                        Files.copy(path, zos);
                        zos.closeEntry();
                    } catch (IOException e) {
                        System.out.println("Warning: failed to add file " + path);
                    }
                });
            } else {
                zos.putNextEntry(new ZipEntry(source.getFileName().toString()));
                Files.copy(source, zos);
                zos.closeEntry();
            }
        } catch (IOException e) {
            throw new IOException("Failed to create backup: " + e.getMessage());
        }

        return archivePath.getFileName().toString();
    }
}
