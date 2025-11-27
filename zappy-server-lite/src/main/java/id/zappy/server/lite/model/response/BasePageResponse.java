package id.zappy.server.lite.model.response;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;


/**
 * The type Base page response.
 *
 * @param <T> the type parameter
 */
@JsonIgnoreProperties({
    "pageable",
    "number",
    "numberOfElements",
    "first",
    "last",
    "empty"
})
public class BasePageResponse<T> extends PageImpl<T> {

    /**
     * Instantiates a new Base page response.
     *
     * @param content       the content
     * @param totalElements the total elements
     * @param totalPages    the total pages
     * @param page          the page
     * @param size          the size
     * @param sort          the sort
     */
    @JsonCreator
    public BasePageResponse(@JsonProperty("content") final List<T> content,
            @JsonProperty("totalElements") final long totalElements,
            @JsonProperty("totalPages") final int totalPages,
            @JsonProperty("page") final int page,
            @JsonProperty("size") final int size,
            @JsonProperty("sort") final List<String> sort) {
        super(content, PageRequest.of(page, size, Sort.by(
                sort.stream()
                        .map(el -> el.split(","))
                        .map(ar -> new Sort.Order(Sort.Direction.fromString(ar[1]), ar[0]))
                        .toList())),
                totalElements);
    }

    /**
     * Instantiates a new Base page response.
     *
     * @param content       the content
     * @param pageable      the pageable
     * @param totalElements the total elements
     */
    public BasePageResponse(final List<T> content, final Pageable pageable, final long totalElements) {
        super(content, pageable, totalElements);
    }

    /**
     * Gets page.
     *
     * @return the page
     */
    public int getPage() {
        return getNumber();
    }

    /**
     * Gets sort list.
     *
     * @return the sort list
     */
    @JsonProperty("sort")
    public List<String> getSortList() {
        return getSort().stream()
                .map(order -> order.getProperty() + "," + order.getDirection().name())
                .toList();
    }

    /**
     * Build base page response.
     *
     * @param <T>  the type parameter
     * @param page the page
     * @return the base page response
     */
    public static <T> BasePageResponse<T> build(Page<T> page) {
        List<T> list = page.stream().toList();
        return new BasePageResponse<>(list, page.getPageable(), page.getTotalElements());
    }

}