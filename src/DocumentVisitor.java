public interface DocumentVisitor {
    void visit(BulletList bulletList);

    void visit(Document document);

    void visit(Heading heading);

    void visit(Image image);

    void visit(Paragraph paragraph);
}
