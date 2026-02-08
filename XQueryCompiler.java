
public class XQueryCompiler {

    public XQueryCompiler() {
    }

    public XQueryExecutable compileQuery(String queryString) {
        return new XQueryExecutable(queryString);
    }

    @Override
    public String toString() {
        return "XQueryCompiler []";
    }
}
