import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DocumentHtmlExporterTest {
    @Test
    void exportsFirstLevelHeadingAsHtml() {
        Document document = new Document();
        document.add(new Heading("Title", 1));

        DocumentHtmlExporter exporter = new DocumentHtmlExporter();
        document.accept(exporter);

        assertEquals("<h1>Title</h1>", exporter.getHtml());
    }

    @Test
    void exportsThirdLevelHeadingAsHtml() {
        Document document = new Document();
        document.add(new Heading("Title", 3));

        DocumentHtmlExporter exporter = new DocumentHtmlExporter();
        document.accept(exporter);

        assertEquals("<h3>Title</h3>", exporter.getHtml());
    }

    @Test
    void exportsSixthLevelHeadingAsHtml() {
        Document document = new Document();
        document.add(new Heading("Title", 6));

        DocumentHtmlExporter exporter = new DocumentHtmlExporter();
        document.accept(exporter);

        assertEquals("<h6>Title</h6>", exporter.getHtml());
    }

    @Test
    void exportsParagraph() {
        Document document = new Document();
        document.add(new Paragraph("This is sample text"));

        DocumentHtmlExporter exporter = new DocumentHtmlExporter();
        document.accept(exporter);

        assertEquals("<p>This is sample text</p>", exporter.getHtml());
    }

    @Test
    void exportsImageAsHtml() {
        Document document = new Document();
        document.add(new Image("image.png", "Sample image"));

        DocumentHtmlExporter exporter = new DocumentHtmlExporter();
        document.accept(exporter);

        assertEquals("<img src=\"image.png\" alt=\"Sample image\">", exporter.getHtml());
    }

    @Test
    void exportsBulletListWithMultipleItemsAsHtml() {
        Document document = new Document();
        document.add(new BulletList(List.of("First", "Second", "Third")));

        DocumentHtmlExporter exporter = new DocumentHtmlExporter();
        document.accept(exporter);

        assertEquals(
                "<ul>\n"
                        + "\t<li>First</li>\n"
                        + "\t<li>Second</li>\n"
                        + "\t<li>Third</li>\n"
                        + "</ul>",
                exporter.getHtml()
        );
    }

    @Test
    void exportsEmptyBulletListAsHtml() {
        Document document = new Document();
        document.add(new BulletList(List.of()));

        DocumentHtmlExporter exporter = new DocumentHtmlExporter();
        document.accept(exporter);

        assertEquals("<ul>\n</ul>", exporter.getHtml());
    }

    @Test
    void exportsCompleteDocumentAsHtml() {
        Document document = new Document();
        document.add(new Heading("Design Patterns", 1));
        document.add(new Paragraph("Design patterns provide reusable solutions."));
        document.add(new Heading("Available patterns", 2));
        document.add(new BulletList(List.of("Observer", "Visitor", "Strategy")));
        document.add(new Image("diagram.png", "Class diagram"));

        DocumentHtmlExporter exporter = new DocumentHtmlExporter();
        document.accept(exporter);

        assertEquals(
                "<h1>Design Patterns</h1>\n"
                        + "<p>Design patterns provide reusable solutions.</p>\n"
                        + "<h2>Available patterns</h2>\n"
                        + "<ul>\n"
                        + "\t<li>Observer</li>\n"
                        + "\t<li>Visitor</li>\n"
                        + "\t<li>Strategy</li>\n"
                        + "</ul>\n"
                        + "<img src=\"diagram.png\" alt=\"Class diagram\">",
                exporter.getHtml()
        );
    }

    @Test
    void exportsEmptyDocumentAsHtml() {
        Document document = new Document();

        DocumentHtmlExporter exporter = new DocumentHtmlExporter();
        document.accept(exporter);

        assertEquals("", exporter.getHtml());
    }

    @Test
    void repeatedHtmlExportsProduceIdenticalResults() {
        Document document = new Document();
        document.add(new Heading("Title", 1));
        document.add(new Paragraph("Some text"));
        document.add(new BulletList(List.of("One", "Two")));
        document.add(new Image("image.png", "Sample image"));

        DocumentHtmlExporter firstExporter = new DocumentHtmlExporter();
        document.accept(firstExporter);
        DocumentHtmlExporter secondExporter = new DocumentHtmlExporter();
        document.accept(secondExporter);

        assertEquals(firstExporter.getHtml(), secondExporter.getHtml());
    }

    @Test
    void exportOperationsDoNotModifyDocument() {
        Document document = new Document();
        document.add(new Heading("Title", 1));
        document.add(new Paragraph("Some text"));
        document.add(new BulletList(List.of("One", "Two")));
        document.add(new Image("image.png", "Sample image"));
        List<DocumentElement> elementsBefore = List.copyOf(document.getElements());

        DocumentHtmlExporter firstHtmlExporter = new DocumentHtmlExporter();
        document.accept(firstHtmlExporter);
        String firstHtml = firstHtmlExporter.getHtml();

        DocumentMarkdownExporter markdownExporter = new DocumentMarkdownExporter();
        document.accept(markdownExporter);

        DocumentHtmlExporter secondHtmlExporter = new DocumentHtmlExporter();
        document.accept(secondHtmlExporter);

        assertEquals(elementsBefore, document.getElements());
        assertEquals(firstHtml, secondHtmlExporter.getHtml());
    }
}
