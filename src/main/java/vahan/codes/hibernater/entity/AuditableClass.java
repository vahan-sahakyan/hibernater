package vahan.codes.hibernater.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.MappedSuperclass;
import java.io.Serializable;
import java.time.Instant;

@Getter
@Setter
@MappedSuperclass
public abstract class AuditableClass<T extends Serializable> implements BaseEntity<T> {

    private Instant createdAt;

    private String createdBy;

}
