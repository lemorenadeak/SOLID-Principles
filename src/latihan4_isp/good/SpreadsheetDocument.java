package latihan4_isp.good;

// Spreadsheet is the most feature-rich, implementing 4 interfaces
public class SpreadsheetDocument implements Readable, Editable, Printable, Calculable {
    private String filename;

    public SpreadsheetDocument(String filename) {
        this.filename = filename;
    }

    @Override
    public void read() {
        System.out.println("[SpreadsheetDocument] Reading Spreadsheet: " + filename);
    }

    @Override
    public void edit(String content) {
        System.out.println("[SpreadsheetDocument] Editing Spreadsheet: " + filename + " with content: " + content);
    }

    @Override
    public void print() {
        System.out.println("[SpreadsheetDocument] Printing Spreadsheet: " + filename);
    }

    @Override
    public void calculate(String formula) {
        // Simulating a calculation result
        System.out.println("[SpreadsheetDocument] Calculating formula: " + formula + " = 5500");
    }
}