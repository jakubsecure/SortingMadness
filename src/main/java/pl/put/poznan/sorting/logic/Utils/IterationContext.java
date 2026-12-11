package pl.put.poznan.sorting.logic.Utils;


/**
 * Tracks the iteration count and checks whether a configured step limit has been reached.
 * <p>
 * If no iteration limit is specified ({@code null}), every subsequent step is permitted.
 * Once the maximum number of iterations is exceeded, the limit-reached flag is set to
 * {@code true}.
 */
public class IterationContext {

    /**
     * Stores iterations limit, if ({@code null}) then every step is permitted.
     */
    private Integer maxIterations = null;
    /**
     * Stores current iteration count.
     */
    private int currentIterations = 0;
    /**
     * Flag storing whether the limit of iterations has been reached.
     */
    private boolean isLimitReached = false;


    /**
     * Creates a new iteration context with an optional step limit.
     *
     * @param maxIterations the maximum number of allowed iterations, or {@code null} if no limit is enforced
     */
    public IterationContext(Integer maxIterations){
        this.maxIterations = maxIterations;
    }

    /**
     * Checks whether another iteration step is allowed and increments the iteration counter.
     *
     * @return {@code true} if the next step is permitted;
     *         {@code false} if the iteration limit has been exceeded
     */
    public boolean NextStep(){
        // if max limit is not set then always allow next step
        if (maxIterations == null) return true;

        if(currentIterations++ >= maxIterations){
            isLimitReached = true;
            return false;
        }
        return  true;
    }

    /**
     * Returns whether the iteration limit has been reached.
     *
     * @return {@code true} if the iteration limit has been reached;
     *         {@code false} otherwise
     */
    public boolean getIsLimitReached(){
        return isLimitReached;
    }
}
