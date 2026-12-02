package pl.put.poznan.sorting.logic.Utils;

public class IterationContext {
    private Integer maxIterations = null;
    private int currentIterations = 0;
    private boolean isLimitReached = false;

    public IterationContext(Integer maxIterations){
        this.maxIterations = maxIterations;
    }

    // check for every iteration step
    public boolean NextStep(){
        // if max limit is not set then always allow next step
        if (maxIterations == null) return true;

        if(currentIterations++ >= maxIterations){
            isLimitReached = true;
            return false;
        }
        return  true;
    }

    public boolean getIsLimitReached(){
        return isLimitReached;
    }
}
