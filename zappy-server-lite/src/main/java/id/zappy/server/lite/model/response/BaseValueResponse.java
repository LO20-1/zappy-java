package id.zappy.server.lite.model.response;

import lombok.AllArgsConstructor;
import lombok.Builder.Default;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * The type Base value response.
 *
 * @param <K> the type parameter
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class BaseValueResponse<K> {

    @Default
    private Boolean success = true;

    private K value;
}
