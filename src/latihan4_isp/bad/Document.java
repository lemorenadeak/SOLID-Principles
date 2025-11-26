package latihan4_isp.bad;

public interface Document {

    // Everyone needs this
    void read();

    // Only Word & Spreadsheet need this
    void edit(String content);

    // PDF, Word, Spreadsheet need this. Image does NOT.
    void print();

    // Only Spreadsheet needs this
    void calculate(String formula);

    // Only Image needs this
    void resize(int width, int height);
}