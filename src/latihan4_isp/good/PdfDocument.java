package latihan4_isp.good;

// PDF only implements Readable and Printable
// It is NOT forced to implement edit(), calculate(), or resize()
public class PdfDocument implements Readable, Printable {
    private String filename;

    public PdfDocument(String filename) {
        this.filename = filename;
    }

    @Override
    public void read() {
        System.out.println("[PdfDocument] Reading PDF: " + filename);
    }

    @Override
    public void print() {
        System.out.println("[PdfDocument] Printing PDF: " + filename);
    }
}