import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

public class Serializer {
    private final File outputFile;
    private final Map<String, String> properties;

    public enum Property {
        INDENT("indent"),
        METHOD("method");

        private final String value;

        Property(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    public Serializer(File outputFile) {
        this.outputFile = outputFile;
        this.properties = new HashMap<>();
    }

    public void setOutputProperty(Property property, String value) {
        properties.put(property.getValue(), value);
    }

    public void serialize(String content) throws Exception {
        try (FileWriter writer = new FileWriter(outputFile)) {
            boolean indent = "yes".equals(properties.get("indent"));
            if (indent) {
                writer.write(formatXML(content));
            } else {
                writer.write(content);
            }
        }
    }

    private String formatXML(String xml) {
        // Simple XML formatting
        StringBuilder formatted = new StringBuilder();
        int indent = 0;
        boolean inTag = false;

        for (int i = 0; i < xml.length(); i++) {
            char c = xml.charAt(i);

            if (c == '<') {
                if (inTag && i > 0 && xml.charAt(i - 1) != '\n') {
                    formatted.append('\n');
                    for (int j = 0; j < indent; j++) formatted.append("  ");
                }
                if (xml.charAt(i + 1) == '/') {
                    indent = Math.max(0, indent - 1);
                }
                inTag = true;
                formatted.append(c);
            } else if (c == '>') {
                formatted.append(c);
                inTag = false;
                if (i + 1 < xml.length() && xml.charAt(i + 1) == '<' 
                    && xml.charAt(i + 2) != '/') {
                    indent++;
                }
                if (i + 1 < xml.length() && xml.charAt(i + 1) != '<') {
                    formatted.append('\n');
                    for (int j = 0; j < indent; j++) formatted.append("  ");
                }
            } else if (!inTag && !Character.isWhitespace(c)) {
                formatted.append(c);
            } else if (inTag) {
                formatted.append(c);
            }
        }

        return formatted.toString();
    }

    @Override
    public String toString() {
        return "Serializer [outputFile=" + outputFile + "]";
    }
}
