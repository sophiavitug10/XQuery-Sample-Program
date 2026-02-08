
import java.io.File;

public class Processor {
    // Licensing mode

    public Processor(boolean licensing) {
        // Licensing mode
    }

    public XQueryCompiler newXQueryCompiler() {
        return new XQueryCompiler();
    }

    public Serializer newSerializer(File outputFile) {
        return new Serializer(outputFile);
    }
}
