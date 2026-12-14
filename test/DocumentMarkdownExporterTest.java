import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DocumentMarkdownExporterTest {
    @Test
    void exportsFirstLevelHeadingAsMarkdown() {
        Document document = new Document();
        document.add(new Heading("Title", 1));

        DocumentMarkdownExporter exporter = new DocumentMarkdownExporter();
        document.accept(exporter);

        assertEquals("# Title", exporter.getMarkdown());
    }

    @Test
    void exportsThirdLevelHeadingAsMarkdown() {
        Document document = new Document();
        document.add(new Heading("Title", 3));

        DocumentMarkdownExporter exporter = new DocumentMarkdownExporter();
        document.accept(exporter);

        assertEquals("### Title", exporter.getMarkdown());
    }

    @Test
    void exportsSixthLevelHeadingAsMarkdown() {
        Document document = new Document();
        document.add(new Heading("Title", 6));

        DocumentMarkdownExporter exporter = new DocumentMarkdownExporter();
        document.accept(exporter);

        assertEquals("###### Title", exporter.getMarkdown());
    }

    @Test
    void exportsParagraph() {
        Document document = new Document();
        document.add(new Paragraph("This is sample text"));

        DocumentMarkdownExporter exporter = new DocumentMarkdownExporter();
        document.accept(exporter);

        assertEquals("This is sample text", exporter.getMarkdown());
    }

    @Test
    void exportsImageAsMarkdown() {
        Document document = new Document();
        document.add(new Image("image.png", "Sample image"));

        DocumentMarkdownExporter exporter = new DocumentMarkdownExporter();
        document.accept(exporter);

        assertEquals("![Sample image](image.png)", exporter.getMarkdown());
    }

    @Test
    void exportsBulletListWithMultipleItemsAsMarkdown() {
        Document document = new Document();
        document.add(new BulletList(List.of("First", "Second", "Third")));

        DocumentMarkdownExporter exporter = new DocumentMarkdownExporter();
        document.accept(exporter);

        assertEquals(
                "- First\n"
                        + "- Second\n"
                        + "- Third",
                exporter.getMarkdown()
        );
    }

    @Test
    void exportsEmptyBulletListAsMarkdown() {
        Document document = new Document();
        document.add(new BulletList(List.of()));

        DocumentMarkdownExporter exporter = new DocumentMarkdownExporter();
        document.accept(exporter);

        assertEquals("", exporter.getMarkdown());
    }

    @Test
    void exportsCompleteDocumentAsMarkdown() {
        Document document = new Document();
        document.add(new Heading("Design Patterns", 1));
        document.add(new Paragraph("Design patterns provide reusable solutions."));
        document.add(new Heading("Available patterns", 2));
        document.add(new BulletList(List.of("Observer", "Visitor", "Strategy")));
        document.add(new Image("diagram.png", "Class diagram"));

        DocumentMarkdownExporter exporter = new DocumentMarkdownExporter();
        document.accept(exporter);

        assertEquals(
                "# Design Patterns\n"
                        + "\n"
                        + "Design patterns provide reusable solutions.\n"
                        + "\n"
                        + "## Available patterns\n"
                        + "\n"
                        + "- Observer\n"
                        + "- Visitor\n"
                        + "- Strategy\n"
                        + "\n"
                        + "![Class diagram](diagram.png)",
                exporter.getMarkdown()
        );
    }

    @Test
    void exportsEmptyDocumentAsMarkdown() {
        Document document = new Document();

        DocumentMarkdownExporter exporter = new DocumentMarkdownExporter();
        document.accept(exporter);

        assertEquals("", exporter.getMarkdown());
    }

    @Test
    void repeatedMarkdownExportsProduceIdenticalResults() {
        Document document = new Document();
        document.add(new Heading("Title", 1));
        document.add(new Paragraph("Some text"));
        document.add(new BulletList(List.of("One", "Two")));
        document.add(new Image("image.png", "Sample image"));

        DocumentMarkdownExporter firstExporter = new DocumentMarkdownExporter();
        document.accept(firstExporter);
        DocumentMarkdownExporter secondExporter = new DocumentMarkdownExporter();
        document.accept(secondExporter);

        assertEquals(firstExporter.getMarkdown(), secondExporter.getMarkdown());
    }

    @Test
    void exportOperationsDoNotModifyDocument() {
        Document document = new Document();
        document.add(new Heading("Title", 1));
        document.add(new Paragraph("Some text"));
        document.add(new BulletList(List.of("One", "Two")));
        document.add(new Image("image.png", "Sample image"));
        List<DocumentElement> elementsBefore = List.copyOf(document.getElements());

        DocumentMarkdownExporter firstMarkdownExporter = new DocumentMarkdownExporter();
        document.accept(firstMarkdownExporter);
        String firstMarkdown = firstMarkdownExporter.getMarkdown();

        DocumentHtmlExporter htmlExporter = new DocumentHtmlExporter();
        document.accept(htmlExporter);

        DocumentMarkdownExporter secondMarkdownExporter = new DocumentMarkdownExporter();
        document.accept(secondMarkdownExporter);

        assertEquals(elementsBefore, document.getElements());
        assertEquals(firstMarkdown, secondMarkdownExporter.getMarkdown());
    }
}
