package ru.psb.mock.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.psb.mock.response.Profile;
import ru.psb.mock.service.BasicService;

@RestController
public class BasicController {
    @Autowired
    BasicService basicService;
    @GetMapping(path = "/testGetQuery")
    public String mockGetQuery() {
        return "\"result\":\"success\"";
    }

    @GetMapping(path = "/testWithPathVar/{profileID}")
    public String mockGetPdfFile(@PathVariable String profileID) {
        return basicService.processRequest(profileID);
    }

    @PostMapping(path = "/testWithJsonBody")
    public Profile mockPostInfo(@RequestBody String json){
        return basicService.processPostRequest(json);
    }
}
