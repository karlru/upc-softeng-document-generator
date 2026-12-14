public class DocumentHtmlExporter implements DocumentVisitor {
    private final StringBuilder html = new StringBuilder();
    private final String elementSeparator = "\n";

    public String getHtml() {
        return html.toString().trim();
    }

    @Override
    public void visit(BulletList bulletList) {
        html.append("<ul>");
        for (String itemText : bulletList.getItems()) {
            html.append("\n\t<li>");
            html.append(itemText);
            html.append("</li>");
        }
        html.append("\n</ul>");
        html.append(elementSeparator);
    }

    @Override
    public void visit(Document document) {
        for (DocumentElement element : document.getElements()) {
            element.accept(this);
        }
    }

    @Override
    public void visit(Heading heading) {
        html.append("<h");
        html.append(heading.getLevel());
        html.append(">");
        html.append(heading.getText());
        html.append("</h");
        html.append(heading.getLevel());
        html.append(">");
        html.append(elementSeparator);
    }

    @Override
    public void visit(Image image) {
        html.append("<img src=\"");
        html.append(image.getUrl());
        html.append("\" alt=\"");
        html.append(image.getAltText());
        html.append("\">");
        html.append(elementSeparator);
    }

    @Override
    public void visit(Paragraph paragraph) {
        html.append("<p>");
        html.append(paragraph.getText());
        html.append("</p>");
        html.append(elementSeparator);
    }
}
