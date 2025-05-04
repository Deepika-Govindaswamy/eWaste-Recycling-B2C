package com.sheffield.ewaste.ordermanagement;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "unknown_orders")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class UnknownOrderEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String description;

    @ElementCollection
    @CollectionTable(name = "unknown_order_images",
            joinColumns = @JoinColumn(name = "order_id"))
    @Column(name = "image_url")
    private List<String> imageUrls;

    /** 现在用公共枚举，只会是 IN_PROGRESS 或 REPLIED */
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @Column(columnDefinition = "TEXT")
    private String replyText;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}
