import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DocumentStatisticsVisitorTest {
    @Test
    void countsElementsInMixedDocument() {
        Document document = new Document();
        document.add(new Heading("Design Patterns", 1));
        document.add(new Paragraph("Design patterns provide reusable solutions."));
        document.add(new Heading("Available patterns", 2));
        document.add(new BulletList(List.of("Observer", "Visitor", "Strategy")));
        document.add(new Paragraph("Another paragraph."));
        document.add(new BulletList(List.of("Creational", "Structural")));
        document.add(new Image("diagram.png", "Class diagram"));

        DocumentStatisticsVisitor visitor = new DocumentStatisticsVisitor();
        document.accept(visitor);

        assertEquals(2, visitor.getNumHeadings());
        assertEquals(2, visitor.getNumParagraphs());
        assertEquals(2, visitor.getNumBulletLists());
        assertEquals(1, visitor.getNumImages());
        assertEquals(7, visitor.getNumElements());
    }

    @Test
    void countsNoElementsInEmptyDocument() {
        Document document = new Document();

        DocumentStatisticsVisitor visitor = new DocumentStatisticsVisitor();
        document.accept(visitor);

        assertEquals(0, visitor.getNumHeadings());
        assertEquals(0, visitor.getNumParagraphs());
        assertEquals(0, visitor.getNumBulletLists());
        assertEquals(0, visitor.getNumImages());
        assertEquals(0, visitor.getNumElements());
    }
}
