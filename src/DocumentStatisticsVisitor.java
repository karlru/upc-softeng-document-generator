public class DocumentStatisticsVisitor implements DocumentVisitor {
    private int numBulletLists = 0;
    private int numHeadings = 0;
    private int numImages = 0;
    private int numParagraphs = 0;

    public int getNumElements() {
        return numBulletLists + numHeadings + numImages + numParagraphs;
    }

    public int getNumBulletLists() {
        return numBulletLists;
    }

    public int getNumHeadings() {
        return numHeadings;
    }

    public int getNumImages() {
        return numImages;
    }

    public int getNumParagraphs() {
        return numParagraphs;
    }

    @Override
    public void visit(BulletList bulletList) {
        numBulletLists++;
    }

    @Override
    public void visit(Document document) {
        for (DocumentElement element : document.getElements()) {
            element.accept(this);
        }
    }

    @Override
    public void visit(Heading heading) {
        numHeadings++;
    }

    @Override
    public void visit(Image image) {
        numImages++;
    }

    @Override
    public void visit(Paragraph paragraph) {
        numParagraphs++;
    }
}
