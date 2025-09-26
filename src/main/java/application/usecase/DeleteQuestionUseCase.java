package application.usecase;

import infrastructure.persistence.repository.SurveyQuestionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

@ApplicationScoped
public class DeleteQuestionUseCase {

    @Inject SurveyQuestionRepository questionRepo;

    @Transactional
    public void execute(Long questionId) {
        boolean ok = questionRepo.deleteById(questionId);
        if (!ok) throw new NotFoundException();
    }
}
