package infrastructure.persistence.repository;

import infrastructure.persistence.entity.SurveyResponseEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class SurveyResponseRepository implements PanacheRepositoryBase<SurveyResponseEntity, Long> {
    public Optional<SurveyResponseEntity> findBySurveyAndUser(Long surveyId, Long userId){
        return find("surveyId = ?1 AND userId = ?2", surveyId, userId).firstResultOptional();
    }
}
