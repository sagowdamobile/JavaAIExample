package com.example.jaiai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QueryResponse {
    private String query;
    private String interpretation;
    private Object data;
    private String dataType; // "tasks" or "history"
    private int resultCount;
    private String error;

    public QueryResponse(String error) {
        this.error = error;
    }

    public QueryResponse(String query, String interpretation, Object data, String dataType, int resultCount) {
        this.query = query;
        this.interpretation = interpretation;
        this.data = data;
        this.dataType = dataType;
        this.resultCount = resultCount;
    }
}
