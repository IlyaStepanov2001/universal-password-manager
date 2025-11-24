package org.ilya.universalpasswordmanager.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SiteCredentialsDTO {
    private String url;
    private String login;
    private String password;
    private String note;
}
