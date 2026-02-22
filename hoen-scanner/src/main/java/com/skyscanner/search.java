package com.skyscanner;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotEmpty;

/**
 * Represents a search request submitted by the user.
 * Example JSON:
 * {
 *   "city": "petalborough"
 * }
 */
public class Search {

    @JsonProperty
    @NotEmpty
    private String city;

    // Default constructor required by Jackson
    public Search() {
    }

    public Search(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }
}