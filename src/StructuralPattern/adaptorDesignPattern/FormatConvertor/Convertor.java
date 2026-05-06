package StructuralPattern.adaptorDesignPattern.FormatConvertor;

public class Convertor {
    public static void main(String[] args) {
        // Create the XML generator
        XmlContentGenerator xmlGenerator = new XmlContentGenerator();

        // Create the adapter that converts XML to JSON
        XmlAdaptor adaptor = new XMLContentProvider(xmlGenerator);

        // Example 1: Simple XML conversion
        System.out.println("=== Example 1: Simple Book XML to JSON ===");
        String simpleXml = xmlGenerator.generateSimpleXmlContent();
        System.out.println("Original XML:\n" + simpleXml);
        String simpleJson = adaptor.xmlToJson(simpleXml);
        System.out.println("\nConverted JSON:\n" + simpleJson);

        // Example 2: Complex XML with nested elements
        System.out.println("\n\n=== Example 2: Complex Person XML to JSON ===");
        String complexXml = xmlGenerator.generateXmlContent();
        System.out.println("Original XML:\n" + complexXml);
        String complexJson = adaptor.xmlToJson(complexXml);
        System.out.println("\nConverted JSON:\n" + complexJson);

        // Example 3: Custom XML conversion
        System.out.println("\n\n=== Example 3: Custom XML to JSON ===");
        String customXml = "<?xml version=\"1.0\"?>\n" +
                "<student>\n" +
                "    <id>101</id>\n" +
                "    <name>Alice Smith</name>\n" +
                "    <courses>\n" +
                "        <course>Java Programming</course>\n" +
                "        <course>Design Patterns</course>\n" +
                "    </courses>\n" +
                "</student>";
        System.out.println("Original XML:\n" + customXml);
        String customJson = adaptor.xmlToJson(customXml);
        System.out.println("\nConverted JSON:\n" + customJson);
    }
}
