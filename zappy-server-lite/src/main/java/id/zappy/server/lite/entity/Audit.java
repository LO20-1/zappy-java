package id.zappy.server.lite.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * The type Audit.
 */
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
@MappedSuperclass
public class Audit {

    @CreatedBy
    @Column(name = "created_by", length = 100, nullable = false)
    private String createdBy;

    @CreatedDate
    @Column(name = "created_on", nullable = false)
    private LocalDateTime createdOn;

    @LastModifiedBy
    @Column(name = "modified_by", length = 100, nullable = false)
    private String modifiedBy;

    @LastModifiedDate
    @Column(name = "modified_on", nullable = false)
    private LocalDateTime modifiedOn;

}
