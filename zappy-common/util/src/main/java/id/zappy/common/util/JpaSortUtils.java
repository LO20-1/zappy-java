package id.zappy.common.util;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;
import org.springframework.data.jpa.domain.JpaSort;

public class JpaSortUtils {

    private JpaSortUtils() {
        throw new IllegalStateException("Utility class");
    }

    public static Sort mapSortProperties(Sort sort, Map<String, String> columnMap) {
        Sort newSort = Sort.unsorted();

        for (Order order : sort) {
            String property = order.getProperty();
            if (columnMap.containsKey(order.getProperty())) {
                property = columnMap.get(order.getProperty());
            }

            if (newSort.isEmpty()) {
                newSort = JpaSort.unsafe(order.getDirection(), property);
            } else {
                newSort.and(JpaSort.unsafe(order.getDirection(), property));
            }
        }

        return newSort;
    }

    public static <T> Page<T> toPage(List<T> results, Pageable pageable) {
        Page<T> pageResponses = new PageImpl<>(Collections.emptyList(), pageable, results.size());

        try {
            int start = (int) pageable.getOffset();
            int end = Math.min((start + pageable.getPageSize()), results.size());
            pageResponses = new PageImpl<>(results.subList(start, end), pageable, results.size());
        } catch (Exception ignored) {
            // index out of bound
        }

        return pageResponses;
    }

    public static String testCommonImport() {
        return "from id.zappy.common.util,JpaSortUtils";
    }
}


