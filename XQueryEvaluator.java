
public class XQueryEvaluator {
    private final String queryString;

    public XQueryEvaluator(String queryString) {
        this.queryString = queryString;
    }

    public void run(Serializer serializer) throws Exception {
        serializer.serialize(queryString);
    }

    @Override
    public String toString() {
        return "XQueryEvaluator []";
    }
}
