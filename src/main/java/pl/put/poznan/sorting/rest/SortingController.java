package pl.put.poznan.sorting.rest;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import pl.put.poznan.sorting.logic.SortingMechanism;
import pl.put.poznan.sorting.rest.Requests.ObjectSortRequest;
import pl.put.poznan.sorting.rest.Requests.SortRequest;
import pl.put.poznan.sorting.rest.Responses.ObjectSortResponse;
import pl.put.poznan.sorting.rest.Responses.SortResponse;

import java.util.Objects;


@RestController
@RequestMapping("/api")
public class SortingController {

    @PostMapping(path = {"/sort", "/numbers-sort"}, consumes = "application/json", produces = "application/json")
    public SortResponse sort(@RequestBody SortRequest request) {

        if (request == null || request.getData() == null || request.getData().length == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Field 'data' is required.");
        }

        String algorithm = normalize(request.getAlgorithm(), "bubble");
        String order = validateOrder(normalize(request.getOrder(), "asc"));

        try {
            SortingMechanism sorter = new SortingMechanism(request.getData().clone(), order, request.getIterations());
            double time = sorter.sort(algorithm);
            return new SortResponse(sorter.getNumbers(), algorithm, time);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage(), e);
        }
    }

    @PostMapping(path = "/objects-sort", consumes = "application/json", produces = "application/json")
    public ObjectSortResponse sortObjects(@RequestBody ObjectSortRequest request) {

        if (request == null || request.getData() == null || request.getData().length == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Field 'data' is required.");
        }

        String algorithm = normalize(request.getAlgorithm(), "bubble");
        String order = validateOrder(normalize(request.getOrder(), "asc"));
        int index = request.getIndex() == null ? 0 : request.getIndex();

        try {
            SortingMechanism sorter = new SortingMechanism(request.getData().clone(), order, index, request.getIterations());
            double time = sorter.sort(algorithm);
            return new ObjectSortResponse(sorter.getObjects(), algorithm, time);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage(), e);
        }
    }

    private String normalize(String value, String defaultValue) {
        return (value == null || value.isBlank()) ? defaultValue : value.trim().toLowerCase();
    }
    
    private String validateOrder(String orderName){
        if (!Objects.equals(orderName, "asc") && !Objects.equals(orderName, "desc"))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, orderName + " is not a valid sorting order.");
        return orderName;
    }
}
