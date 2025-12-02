// java
package com.langchain4j.practice.structured_output;

import com.fasterxml.jackson.annotation.JsonProperty;

public record JobDetails(
        @JsonProperty("title") String title,
        @JsonProperty("company") String company,
        @JsonProperty("location") String location,
        @JsonProperty("salary") String salary) {
}