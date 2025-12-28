package com.example.Pagination.Controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class APIResponse<T> {
//    Count all the records from my product
    int recordCount;
    T response;

    public APIResponse(int size, T allProducts) {
        this.recordCount=size;
        this.response=allProducts;
    }

    public int getRecordCount() {
        return recordCount;
    }

    public void setRecordCount(int recordCount) {
        this.recordCount = recordCount;
    }

    public T getResponse() {
        return response;
    }

    public void setResponse(T response) {
        this.response = response;
    }

    public APIResponse() {
    }
}
