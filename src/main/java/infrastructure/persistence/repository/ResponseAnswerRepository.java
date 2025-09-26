package infrastructure.persistence.repository;

import infrastructure.persistence.entity.ResponseAnswerEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ResponseAnswerRepository implements PanacheRepositoryBase<ResponseAnswerEntity, Long> { }
