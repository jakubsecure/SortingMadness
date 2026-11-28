package pl.put.poznan.sorting.rest.Responses;

public class ObjectSortResponse {
    private final long[][] result;
    private final String algorithm;
    private final double time;

    public ObjectSortResponse(long[][] result, String algorithm, double time) {
        this.result = result;
        this.algorithm = algorithm;
        this.time = time;
    }

    public long[][] getResult() { return result; }
    public String getAlgorithm() { return algorithm; }
    public double getTime() { return time; }
}
