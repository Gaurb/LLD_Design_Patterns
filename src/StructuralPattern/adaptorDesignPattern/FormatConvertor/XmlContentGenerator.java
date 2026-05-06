package StructuralPattern.adaptorDesignPattern.FormatConvertor;

public class XmlContentGenerator {
    public String generateXmlContent() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
                "<person>\n" +
                "    <name>John Doe</name>\n" +
                "    <age>30</age>\n" +
                "    <email>john@example.com</email>\n" +
                "    <address>\n" +
                "        <street>123 Main St</street>\n" +
                "        <city>New York</city>\n" +
                "        <country>USA</country>\n" +
                "    </address>\n" +
                "</person>";
    }

    public String generateSimpleXmlContent() {
        return "<?xml version=\"1.0\"?>\n" +
                "<book>\n" +
                "    <title>Design Patterns</title>\n" +
                "    <author>Gang of Four</author>\n" +
                "    <year>1994</year>\n" +
                "</book>";
    }
}
