import java.util.List;

public class DistributedStorage {

    private List<? extends StorageNode> nodes;

    public DistributedStorage(List<? extends StorageNode> nodes) {
        this.nodes = nodes;
    }

    public void save(String id, String data) throws Exception {
        int partSize = data.length() / nodes.size();
        for (int i = 0; i < nodes.size(); i++) {
            int start = i * partSize;
            int end = (i == nodes.size() - 1) ? data.length() : start + partSize;
            nodes.get(i).savePart(id, data.substring(start, end));
        }
    }

    public String load(String id) throws Exception {
        StringBuilder result = new StringBuilder();
        for (StorageNode node : nodes) {
            String part = node.loadPart(id);
            if (part == null) return null;
            result.append(part);
        }
        return result.toString();
    }
}
