package com.church.holygather.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Member {
    private Integer id;
    private String uuid;
    private String name;
    private String church;
    private Integer conferenceId;
    private String packageType; // REG, HOTEL, FOOD
}
