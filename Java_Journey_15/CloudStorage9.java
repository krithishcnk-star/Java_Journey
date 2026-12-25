
abstract class CloudFile {

    int fileId;
    String fileName;
    double storageSize;

    static final double MAX_FILE_SIZE = 1000;

    CloudFile(int id, String name, double size) {
        fileId = id;
        fileName = name;
        storageSize = size;
    }

    void validateFile() {
        System.out.println("File ID: " + fileId);
        System.out.println("File Name: " + fileName);

        if (storageSize <= MAX_FILE_SIZE) {
            System.out.println("File Validation Successful");
        } else {
            System.out.println("File Size Exceeds Maximum Limit");
        }
    }

    abstract double calculateCost();
}

class ImageFile extends CloudFile {

    ImageFile(int id, String name, double size) {
        super(id, name, size);
    }

    double calculateCost() {
        return storageSize * 2;
    }
}

class VideoFile extends CloudFile {

    VideoFile(int id, String name, double size) {
        super(id, name, size);
    }

    double calculateCost() {
        return storageSize * 5;
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(int id, String name, double size) {
        super(id, name, size);
    }

    double calculateCost() {
        return storageSize * 1;
    }
}

public class CloudStorage9 {
    public static void main(String[] args) {

        ImageFile img = new ImageFile(101, "Photo.jpg", 100);

        VideoFile vid = new VideoFile(102, "Movie.mp4", 200);

        DocumentFile doc = new DocumentFile(103, "Report.pdf", 50);

        System.out.println("IMAGE FILE");
        img.validateFile();
        System.out.println("Storage Cost: Rs." + img.calculateCost());

        System.out.println("\nVIDEO FILE");
        vid.validateFile();
        System.out.println("Storage Cost: Rs." + vid.calculateCost());

        System.out.println("\nDOCUMENT FILE");
        doc.validateFile();
        System.out.println("Storage Cost: Rs." + doc.calculateCost());
    }
}
