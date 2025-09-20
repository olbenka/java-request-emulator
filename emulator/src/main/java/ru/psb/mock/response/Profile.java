package ru.psb.mock.response;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Profile {
    private String status;
    private String profileID;
}
