package com.exemple.Cert.DTO;

import lombok.Data;

@Data
public class SmsRequest {
    private String message;
    private Long itineraryId;
    private String phoneNumber;
}
