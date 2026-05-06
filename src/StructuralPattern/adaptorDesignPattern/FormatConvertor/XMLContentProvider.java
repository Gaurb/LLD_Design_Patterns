package StructuralPattern.adaptorDesignPattern.FormatConvertor;

public class XMLContentProvider implements XmlAdaptor {
    XmlContentGenerator xmlContentGenerator;

    public XMLContentProvider(XmlContentGenerator xmlContentGenerator) {
        this.xmlContentGenerator = xmlContentGenerator;
    }

    @Override
    public String xmlToJson(String xmlData) {
        if (xmlData == null || xmlData.trim().isEmpty()) {
            return "{}";
        }

        // Remove XML declaration and trim whitespace
        String cleanedXml = xmlData.replaceAll("<\\?.*?\\?>", "").trim();

        // Parse the root element and convert to JSON
        StringBuilder json = new StringBuilder();
        parseXmlToJson(cleanedXml, json);

        return json.toString();
    }

    private void parseXmlToJson(String xml, StringBuilder json) {
        // Remove leading/trailing whitespace
        xml = xml.trim();

        // Extract root element
        int closeTagStart = xml.lastIndexOf("</");
        if (closeTagStart == -1) {
            return;
        }

        // Get opening tag
        int openTagEnd = xml.indexOf(">");
        if (openTagEnd == -1) {
            return;
        }

        String openTag = xml.substring(1, openTagEnd);
        String rootName = openTag.split("\\s")[0];

        json.append("{");
        json.append("\"").append(rootName).append("\":{");

        // Extract content between opening and closing tags
        String content = xml.substring(openTagEnd + 1, closeTagStart).trim();

        if (!content.isEmpty()) {
            // Check if content contains child elements or just text
            if (content.startsWith("<")) {
                // Contains child elements
                parseChildElements(content, json);
            } else {
                // Text content
                json.append("\"#text\":\"").append(escapeJson(content)).append("\"");
            }
        }

        json.append("}}");
    }

    private void parseChildElements(String content, StringBuilder json) {
        int elementCount = 0;
        int i = 0;

        while (i < content.length()) {
            if (content.charAt(i) == '<' && !content.startsWith("</", i)) {
                if (elementCount > 0) {
                    json.append(",");
                }

                // Find the matching closing tag
                int openTagEnd = content.indexOf('>', i);
                int closeTagStart = findMatchingCloseTag(content, i);

                if (openTagEnd != -1 && closeTagStart != -1) {
                    String openTag = content.substring(i + 1, openTagEnd);
                    String elementName = openTag.split("\\s")[0];

                    json.append("\"").append(elementName).append("\":");

                    // Extract element content
                    int contentStart = openTagEnd + 1;
                    String elementContent = content.substring(contentStart, closeTagStart).trim();

                    if (elementContent.isEmpty()) {
                        json.append("\"\"");
                    } else if (elementContent.startsWith("<")) {
                        json.append("{");
                        parseChildElements(elementContent, json);
                        json.append("}");
                    } else {
                        json.append("\"").append(escapeJson(elementContent)).append("\"");
                    }

                    i = closeTagStart + content.substring(closeTagStart).indexOf('>') + 1;
                    elementCount++;
                } else {
                    i++;
                }
            } else {
                i++;
            }
        }
    }

    private int findMatchingCloseTag(String content, int startIndex) {
        String openTag = content.substring(startIndex + 1, content.indexOf('>', startIndex));
        String tagName = openTag.split("\\s")[0];
        String closeTagPattern = "</" + tagName + ">";

        return content.indexOf(closeTagPattern, startIndex);
    }

    private String escapeJson(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
