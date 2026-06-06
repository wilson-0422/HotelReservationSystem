package com.hotel.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomDTO {

    private Long id;

    @NotBlank(message = "房间号不能为空")
    private String roomNumber;

    @NotBlank(message = "房间类型不能为空")
    private String roomType;

    @NotNull(message = "价格不能为空")
    @DecimalMin(value = "0.01", message = "价格必须大于0")
    private BigDecimal price;

    @NotNull(message = "容量不能为空")
    @Min(value = 1, message = "容量至少为1")
    private Integer capacity;

    @NotNull(message = "楼层不能为空")
    @Min(value = 1, message = "楼层至少为1")
    private Integer floor;

    private String description;
    private String imageUrl;
    private Boolean available;
}