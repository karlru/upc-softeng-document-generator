public class DocumentMarkdownExporter implements DocumentVisitor {
    private final StringBuilder markdown = new StringBuilder();
    private final String elementSeparator = "\n\n";

    public String getMarkdown() {
        return markdown.toString().trim();
    }

    @Override
    public void visit(BulletList bulletList) {
        for (int i = 0; i < bulletList.getItems().size(); i++) {
            markdown.append("- ");
            markdown.append(bulletList.getItems().get(i));
            if (i != bulletList.getItems().size() - 1) {
                markdown.append("\n");
            }
        }
        markdown.append(elementSeparator);
    }

    @Override
    public void visit(Document document) {
        for (DocumentElement element : document.getElements()) {
            element.accept(this);
        }
    }

    @Override
    public void visit(Heading heading) {
        markdown.repeat("#", heading.getLevel());
        markdown.append(" ");
        markdown.append(heading.getText());
        markdown.append(elementSeparator);
    }

    @Override
    public void visit(Image image) {
        markdown.append("![");
        markdown.append(image.getAltText());
        markdown.append("](");
        markdown.append(image.getUrl());
        markdown.append(")");
        markdown.append(elementSeparator);
    }

    @Override
    public void visit(Paragraph paragraph) {
        markdown.append(paragraph.getText());
        markdown.append(elementSeparator);
    }
}
