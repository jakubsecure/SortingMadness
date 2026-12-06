package pl.put.poznan.sorting.rest.Requests;

public class StringSortRequest {
    private String[] data;
    private String algorithm = "bubble";
    private String order = "asc";
    private Integer iterations;

    public String[] getData() { return data; }
    public void setData(String[] data) { this.data = data; }
    public String getAlgorithm() { return algorithm; }
    public void setAlgorithm(String algorithm) { this.algorithm = algorithm; }
    public String getOrder() { return order; }
    public void setOrder(String order) { this.order = order; }
    public Integer getIterations() { return iterations; }
    public void setIterations(Integer iterations) { this.iterations = iterations; }
}
