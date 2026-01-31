package com.yaoreo.commonProducer;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
@JsonIgnoreProperties(ignoreUnknown = true)
public class MyData {

    @JsonProperty("user_name")
    private String name;
    @JsonProperty("user_role")
    private String role;

    // ✅ Required by Jackson
    public MyData() {
    }

    public MyData(String name, String role) {
        this.name = name;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
