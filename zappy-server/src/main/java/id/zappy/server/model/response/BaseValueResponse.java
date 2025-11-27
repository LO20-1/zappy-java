package id.zappy.server.model.response;

import lombok.AllArgsConstructor;
import lombok.Builder.Default;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * A response class with a single value.
 * 
 * @param <K> Type of data contained within a response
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
