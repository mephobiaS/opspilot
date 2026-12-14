
package com.opspilot.model;

public class ApplicationService {

    private String id;
    private String name;
    private String environment;

    public ApplicationService(String id, String name, String environment) {
        this.id = id;
        this.name = name;
        this.environment = environment;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEnvironment() {
        return environment;
    }

    @Override
    public String toString() {
        return "ApplicationService{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", environment='" + environment + '\'' +
                '}';
    }
}
