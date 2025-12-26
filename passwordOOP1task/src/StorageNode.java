public interface StorageNode {
    void savePart(String id, String data) throws Exception;
    String loadPart(String id) throws Exception;
}
