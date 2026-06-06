package com.hotel.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationDTO {

    private Long id;
    private String reservationNumber;

    @NotNull(message = "请选择房间")
    private Long roomId;

    @NotNull(message = "请选择客户")
    private Long customerId;

    @NotNull(message = "入住日期不能为空")
    @FutureOrPresent(message = "入住日期不能是过去日期")
    private LocalDate checkInDate;

    @NotNull(message = "退房日期不能为空")
    @Future(message = "退房日期必须是将来的日期")
    private LocalDate checkOutDate;

    private BigDecimal totalPrice;
    private String status;
    private String specialRequests;

    @Min(value = 1, message = "住客数量至少为1")
    private Integer guestCount;
}