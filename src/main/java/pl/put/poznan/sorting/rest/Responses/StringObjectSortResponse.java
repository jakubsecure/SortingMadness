package pl.put.poznan.sorting.rest.Responses;

public class StringObjectSortResponse {
    private final String[][] result;
    private final String algorithm;
    private final double time;

    public StringObjectSortResponse(String[][] result, String algorithm, double time) {
        this.result = result;
        this.algorithm = algorithm;
        this.time = time;
    }

    public String[][] getResult() { return result; }
    public String getAlgorithm() { return algorithm; }
    public double getTime() { return time; }
}
