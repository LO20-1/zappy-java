package id.zappy.server.lite.model.response;

import lombok.AllArgsConstructor;
import lombok.Builder.Default;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;

/**
 * The type Base list response.
 *
 * @param <K> the type parameter
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class BaseListResponse<K> {

    @Default
    private Boolean success = true;

    private List<K> list;

}
