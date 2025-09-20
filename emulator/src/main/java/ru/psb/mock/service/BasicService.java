package ru.psb.mock.service;
import org.springframework.stereotype.Service;
import ru.psb.mock.response.Profile;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class BasicService {

    public String processRequest(String profileID) {
        String response = "profileID=" + profileID + " was waved successfuly!";
        return response;
    }


    public Profile processPostRequest(String json) {
        String profileID = "";
        Pattern p = Pattern.compile("\"profileID\":\"(.*)\",");
        Matcher matcher = p.matcher(json);
        if (matcher.find()){
            if (matcher.group(1) != null){
                profileID = matcher.group(1);
            }
        }
        return new Profile("success", profileID);
    }
}