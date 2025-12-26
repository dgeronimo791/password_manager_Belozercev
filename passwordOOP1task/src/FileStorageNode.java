import java.nio.file.Files;
import java.nio.file.Path;

public class FileStorageNode implements StorageNode {

    private Path directory;

    public FileStorageNode(Path directory) throws Exception {
        this.directory = directory;
        Files.createDirectories(directory);
    }

    @Override
    public void savePart(String id, String data) throws Exception {
        Files.writeString(directory.resolve(id + ".part"), data);
    }

    @Override
    public String loadPart(String id) throws Exception {
        Path file = directory.resolve(id + ".part");
        if (!Files.exists(file)) return null;
        return Files.readString(file);
    }
}