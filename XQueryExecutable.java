
public class XQueryExecutable {
    private final String queryString;

    public XQueryExecutable(String queryString) {
        this.queryString = queryString;
    }

    public XQueryEvaluator load() {
        return new XQueryEvaluator(queryString);
    }

    @Override
    public String toString() {
        return "XQueryExecutable []";
    }
}
