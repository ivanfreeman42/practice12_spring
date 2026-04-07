import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class InboxArchiver {
    public static void archiveTempFiles(Path inboxDir, Path archiveDir) {
        try(DirectoryStream<Path> stream = Files.newDirectoryStream(inboxDir, "*.{tmp}")) {
            Files.createDirectory(archiveDir);
            for(Path path : stream) {
                Files.move(path, archiveDir.resolve(path.getFileName()));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);

        }
    }
}
