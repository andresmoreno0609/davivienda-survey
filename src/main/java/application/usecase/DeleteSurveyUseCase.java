package application.usecase;

import infrastructure.persistence.repository.SurveyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

@ApplicationScoped
public class DeleteSurveyUseCase {

    @Inject SurveyRepository surveyRepo;

    /**
     * Elimina la encuesta por id.
     * - Si tu esquema tiene FK con ON DELETE CASCADE, se van preguntas/respuestas en cascada.
     * - Si no, puedes implementar un pre-borrado de hijos aquí antes del delete (comentado abajo).
     */
    @Transactional
    public void execute(Long id) {
        boolean ok = surveyRepo.deleteById(id);
        if (!ok) {
            throw new NotFoundException();
        }

        // Si en tu BD no hay cascada y prefieres hacerlo manual:
        // answerRepo.delete("responseId in (select id from SurveyResponseEntity where surveyId = ?1)", id);
        // responseRepo.delete("surveyId", id);
        // questionRepo.delete("surveyId", id);
        // surveyRepo.deleteById(id);
    }
}
