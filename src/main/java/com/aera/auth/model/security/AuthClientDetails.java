package com.aera.auth.model.security;

import org.springframework.security.oauth2.provider.client.BaseClientDetails;

public class AuthClientDetails extends BaseClientDetails {

    @org.codehaus.jackson.annotate.JsonProperty("project_id")
    @com.fasterxml.jackson.annotation.JsonProperty("project_id")
    private String projectId;

    public AuthClientDetails(String projectId, String clientId, String resourceIds,
                             String scopes, String grantTypes, String authorities) {
        super(clientId, resourceIds, scopes, grantTypes, authorities, null);
        this.projectId = projectId;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }


}
