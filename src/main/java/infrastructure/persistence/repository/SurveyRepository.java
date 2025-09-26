package infrastructure.persistence.repository;

import infrastructure.persistence.entity.SurveyEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class SurveyRepository implements PanacheRepositoryBase<SurveyEntity, Long> {
    public Optional<SurveyEntity> findByAccessCode(String code){ return find("accessCode", code).firstResultOptional(); }
    public Optional<SurveyEntity> findByInternalCode(String code){ return find("internalCode", code).firstResultOptional(); }
}
