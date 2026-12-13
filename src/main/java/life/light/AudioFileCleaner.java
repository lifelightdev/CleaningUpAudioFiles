package life.light;

public class AudioFileCleaner {
    public String cleanName(String name) {
        return name.trim();
    }

    public String cleanFileName(String fileName) {
        return cleanName(fileName);
    }
}
