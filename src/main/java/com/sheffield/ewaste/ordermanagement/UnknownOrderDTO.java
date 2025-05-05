package com.sheffield.ewaste.ordermanagement;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for exposing UnknownOrderEntity to the client.
 */
@Data
public class UnknownOrderDTO {

    /** 对应 UnknownOrderEntity.id */
    private Long id;

    /** 前端上传的 deviceClassification（通常是 "UNKNOWN"） */
    private String deviceClassification;

    /** 用户提交的描述 */
    private String description;

    /** 用户上传的图片 URL 列表 */
    private List<String> imageUrls;

    /** 提交后生成的唯一订单号 */
    private String orderNumber;

    /** 订单状态：IN_PROGRESS / CANCELLED / REPLIED */
    private OrderStatus status;

    /** 审核人员回复内容（仅当 status == REPLIED 时有值） */
    private String replyText;

    /** 记录的创建时间 */
    private LocalDateTime createdAt;

}
