package application.adapter;

import java.util.Map;

public interface ListSurveysAdapter {
    Map<String, Object> list(String q, int page, int size);
}
