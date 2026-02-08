import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

public class RunQuery {
    public static void main(String[] args) throws Exception {
        // Create a processor
        Processor processor = new Processor(false);
        
        // Create a query compiler
        XQueryCompiler compiler = processor.newXQueryCompiler();
        
        // Load the XQuery file
        String queryString = new String(Files.readAllBytes(
            Paths.get("books-query.xq")));
        
        // Compile the query using correct API
        XQueryExecutable executable = compiler.compileQuery(queryString);
        
        // Create evaluator from the compiled executable
        XQueryEvaluator evaluator = executable.load();
        
        // Create serializer for output
        Serializer serializer = processor.newSerializer(new File("results.xml"));
        serializer.setOutputProperty(Serializer.Property.INDENT, "yes");
        serializer.setOutputProperty(Serializer.Property.METHOD, "xml");
        
        // Run the query with the serializer destination
        evaluator.run(serializer);
        
        System.out.println("Query executed successfully!");
        System.out.println("Results written to results.xml");
    }
}
