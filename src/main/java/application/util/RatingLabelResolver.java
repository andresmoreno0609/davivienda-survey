package application.util;

import infrastructure.persistence.entity.SurveyQuestionEntity;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class RatingLabelResolver {
    private RatingLabelResolver(){}

    private static final Map<Integer,String> DEFAULTS = Map.of(
            1, "Muy insatisfecho",
            2, "Insatisfecho",
            3, "Neutral",
            4, "Satisfecho",
            5, "Muy satisfecho"
    );

    // Busca patrones tipo "1 = Texto" dentro de description
    private static final Pattern PAIR = Pattern.compile("(\\d+)\\s*=\\s*([^;\\n]+)");

    public static String resolveLabel(SurveyQuestionEntity q, Integer value){
        if (value == null) return null;
        if (q.getDescription() != null) {
            Matcher m = PAIR.matcher(q.getDescription());
            while (m.find()) {
                int v = Integer.parseInt(m.group(1).trim());
                String label = m.group(2).trim();
                if (v == value) return label;
            }
        }
        return DEFAULTS.getOrDefault(value, String.valueOf(value));
    }
}
