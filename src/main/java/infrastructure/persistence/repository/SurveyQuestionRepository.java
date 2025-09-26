package infrastructure.persistence.repository;

import infrastructure.persistence.entity.SurveyQuestionEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class SurveyQuestionRepository implements PanacheRepositoryBase<SurveyQuestionEntity, Long> {
    public List<SurveyQuestionEntity> findBySurveyOrdered(Long surveyId){
        return find("surveyId = ?1 ORDER BY displayOrder", surveyId).list();
    }
}
