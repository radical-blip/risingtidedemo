package com.risingtide.demo.model.records;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public record CreateAccountResponseRecord(Integer customerNumber, Integer transactionStatusCode, String transactionStatusDescriptioString) {
}