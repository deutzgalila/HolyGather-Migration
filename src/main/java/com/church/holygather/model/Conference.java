package com.church.holygather.model;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class Conference {
    private Integer id;
    private String name;
    private String venue;
    private Integer capacity;
    private LocalDate startDate;
    private Integer durationDays;
    private BigDecimal priceReg;
    private BigDecimal priceHotel;
    private BigDecimal priceFood;
}
