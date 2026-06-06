package com.hotel.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewDTO {

    private Long id;

    @NotNull(message = "请选择客户")
    private Long customerId;

    @NotNull(message = "请选择房间")
    private Long roomId;

    private Long reservationId;

    @NotNull(message = "评分不能为空")
    @Min(value = 1, message = "评分最低为1")
    @Max(value = 5, message = "评分最高为5")
    private Integer rating;

    @NotBlank(message = "评价内容不能为空")
    @Size(min = 2, max = 2000, message = "评价内容2-2000字符")
    private String comment;
}