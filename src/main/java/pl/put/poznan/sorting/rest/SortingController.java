package pl.put.poznan.sorting.rest;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import pl.put.poznan.sorting.logic.Utils.SortingMechanism;
import pl.put.poznan.sorting.rest.Requests.ObjectSortRequest;
import pl.put.poznan.sorting.rest.Requests.SortRequest;
import pl.put.poznan.sorting.rest.Requests.StringSortRequest;
import pl.put.poznan.sorting.rest.Requests.StringObjectSortRequest;
import pl.put.poznan.sorting.rest.Responses.ObjectSortResponse;
import pl.put.poznan.sorting.rest.Responses.SortResponse;
import pl.put.poznan.sorting.rest.Responses.StringSortResponse;
import pl.put.poznan.sorting.rest.Responses.StringObjectSortResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;


/**
 * REST controller exposing endpoints for sorting numeric arrays, string arrays and complex objects (string based and numeric).
 * <p>
 * Handles input validation, normalizes optional request parameters (such as default
 * algorithm {@code "bubble"} and default sort order {@code "asc"}), delegates execution
 * to {@link SortingMechanism}, and maps validation or argument errors to HTTP 400
 * {@link ResponseStatusException}.
 */
@RestController
@RequestMapping("/api")
public class SortingController {

    /**
     * Logger for SortingController class
     */
    private static final Logger log = LoggerFactory.getLogger(SortingController.class);

    /**
     * Sorts an array of numbers using the requested algorithm and sort order.
     *
     * @param request the JSON request payload containing numeric data and optional
     *                sorting parameters ({@code algorithm}, {@code order}, {@code iterations})
     * @return a {@link SortResponse} containing the sorted numbers, resolved algorithm name,
     *         and elapsed execution time
     * @throws ResponseStatusException if {@code request} or its {@code data} array is missing/empty,
     *                                if {@code order} is invalid, or if {@link SortingMechanism}
     *                                rejects the input or algorithm
     */
    @PostMapping(path = {"/sort", "/numbers-sort"}, consumes = "application/json", produces = "application/json")
    public SortResponse sort(@RequestBody SortRequest request) {

        if (request == null || request.getData() == null || request.getData().length == 0) {
            log.info("Rejected numeric sorting request: missing or empty data");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Field 'data' is required.");
        }

        String algorithm = normalize(request.getAlgorithm(), "bubble");
        String order = validateOrder(normalize(request.getOrder(), "asc"));
        log.info("Numeric sort requested: size={}, algorithm={}, order={}", request.getData().length, algorithm, order);
        try {
            SortingMechanism sorter = new SortingMechanism(request.getData().clone(), order, request.getIterations());
            double time = sorter.sort(algorithm);
            log.info("Numeric sort completed: usedAlgorithm={}, elapsedSeconds={}", sorter.getUsedAlgorithm(), time);
            return new SortResponse(sorter.getNumbers(), sorter.getUsedAlgorithm(), time);
        } catch (IllegalArgumentException e) {
            log.info("Numeric sort failed: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage(), e);
        }
    }

    /**
     * Sorts an array of objects using the requested algorithm, sort order, and field index.
     *
     * @param request the JSON request payload containing object data, optional field
     *                {@code index}, and optional sorting parameters ({@code algorithm},
     *                {@code order}, {@code iterations})
     * @return an {@link ObjectSortResponse} containing the sorted objects, resolved algorithm
     *         name, and elapsed execution time
     * @throws ResponseStatusException if {@code request} or its {@code data} array is missing/empty,
     *                                if {@code order} is invalid, or if {@link SortingMechanism}
     *                                rejects the input or algorithm
     */
    @PostMapping(path = "/objects-sort", consumes = "application/json", produces = "application/json")
    public ObjectSortResponse sortObjects(@RequestBody ObjectSortRequest request) {

        if (request == null || request.getData() == null || request.getData().length == 0) {
            log.info("Rejected object sorting request: missing or empty data");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Field 'data' is required.");
        }

        String algorithm = normalize(request.getAlgorithm(), "bubble");
        String order = validateOrder(normalize(request.getOrder(), "asc"));
        log.info("Object sort requested: size={}, algorithm={}, order={}", request.getData().length, algorithm, order);
        int index = request.getIndex() == null ? 0 : request.getIndex();
        try {
            SortingMechanism sorter = new SortingMechanism(request.getData().clone(), order, index, request.getIterations());
            double time = sorter.sort(algorithm);
            log.info("Object sort completed: usedAlgorithm={}, elapsedSeconds={}", sorter.getUsedAlgorithm(), time);
            return new ObjectSortResponse(sorter.getObjects(), sorter.getUsedAlgorithm(), time);
        } catch (IllegalArgumentException e) {
            log.info("Object sort failed: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage(), e);
        }
    }

    /**
     * Sorts an array of strings in lexicographical order using the requested algorithm and sort order.
     *
     * @param request the JSON request payload containing string data and optional
     *                sorting parameters ({@code algorithm}, {@code order}, {@code iterations})
     * @return a {@link StringSortResponse} containing the sorted strings, resolved algorithm name,
     *         and elapsed execution time
     * @throws ResponseStatusException if {@code request} or its {@code data} array is missing/empty,
     *                                 if any element in {@code data} is {@code null},
     *                                 if {@code order} is invalid, or if {@link SortingMechanism}
     *                                 rejects the input or algorithm
     */
    @PostMapping(path = "/strings-sort", consumes = "application/json", produces = "application/json")
    public StringSortResponse sortStrings(@RequestBody StringSortRequest request) {
        if (request == null || request.getData() == null || request.getData().length == 0) {
            log.info("Rejected string sorting request: missing or empty data");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Field 'data' is required.");
        }

        String algorithm = normalize(request.getAlgorithm(), "bubble");
        String order = validateOrder(normalize(request.getOrder(), "asc"));
        log.info("String sort requested: size={}, algorithm={}, order={}", request.getData().length, algorithm, order);
        String[] data = request.getData().clone();
        for (int i = 0; i < data.length; i++) {
            if (data[i] == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "String at index " + i + " cannot be null.");
            }
        }

        try {
            SortingMechanism sorter = new SortingMechanism(data, order, request.getIterations());
            double time = sorter.sort(algorithm);
            log.info("String sort completed: usedAlgorithm={}, elapsedSeconds={}", sorter.getUsedAlgorithm(), time);
            return new StringSortResponse(sorter.getStrings(), sorter.getUsedAlgorithm(), time);
        } catch (IllegalArgumentException e) {
            log.info("String sort failed: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage(), e);
        }
    }

    /**
     * Sorts an array of string-based objects in lexicographical order using the requested
     * algorithm, sort order, and field index.
     *
     * @param request the JSON request payload containing string-based object data, optional field
     *                {@code index} (defaults to {@code 0}), and optional sorting parameters
     *                ({@code algorithm}, {@code order}, {@code iterations})
     * @return a {@link StringObjectSortResponse} containing the sorted string objects, resolved
     *         algorithm name, and elapsed execution time
     * @throws ResponseStatusException if {@code request} or its {@code data} array is missing/empty,
     *                                 if {@code order} is invalid, or if {@link SortingMechanism}
     *                                 rejects the input, field index, or algorithm
     */
    @PostMapping(path = "/string-objects-sort", consumes = "application/json", produces = "application/json")
    public StringObjectSortResponse sortStringObjects(@RequestBody StringObjectSortRequest request) {
        if (request == null || request.getData() == null || request.getData().length == 0) {
            log.info("Rejected string-based object sorting request: missing or empty data");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Field 'data' is required.");
        }

        String algorithm = normalize(request.getAlgorithm(), "bubble");
        String order = validateOrder(normalize(request.getOrder(), "asc"));
        log.info("String-based object sort requested: size={}, algorithm={}, order={}", request.getData().length, algorithm, order);
        int index = request.getIndex() == null ? 0 : request.getIndex();

        try {
            SortingMechanism sorter = new SortingMechanism(request.getData().clone(), order, index, request.getIterations());
            double time = sorter.sort(algorithm);
            log.info("String-based object sort completed: usedAlgorithm={}, elapsedSeconds={}", sorter.getUsedAlgorithm(), time);
            return new StringObjectSortResponse(sorter.getStringObjects(), sorter.getUsedAlgorithm(), time);
        } catch (IllegalArgumentException e) {
            log.info("String-based object sort failed: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage(), e);
        }
    }


    /**
     * Normalizes a string value by trimming whitespace and converting to lowercase,
     * falling back to {@code defaultValue} when the input is {@code null} or blank.
     *
     * @param value        the raw input string to normalize
     * @param defaultValue the fallback value used when {@code value} is {@code null} or blank
     * @return the normalized lowercase string, or {@code defaultValue}
     */
    private String normalize(String value, String defaultValue) {
        return (value == null || value.isBlank()) ? defaultValue : value.trim().toLowerCase();
    }


    /**
     * Validates that the normalized sort order is either {@code "asc"} or {@code "desc"}.
     *
     * @param orderName the normalized sort order string to validate
     * @return the validated {@code orderName}
     * @throws ResponseStatusException with {@link HttpStatus#BAD_REQUEST} if {@code orderName}
     *                                is neither {@code "asc"} nor {@code "desc"}
     */
    private String validateOrder(String orderName){
        if (!Objects.equals(orderName, "asc") && !Objects.equals(orderName, "desc"))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, orderName + " is not a valid sorting order.");
        return orderName;
    }
}
