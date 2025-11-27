package id.zappy.server.entity.elastic;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import org.springframework.stereotype.Component;

/**
 * ElasticIndex class.
 * This class is used to create date time suffix for elasticsearch index.
 */
@Component("elasticIndex")
public class ElasticIndex {

    /**
     * Gets elastic index date time suffix.
     *
     * @param prefix the prefix
     * @return the elastic index date
     */
    public String generate(String prefix) {
        Instant now = Instant.now();
        String date = DateTimeFormatter.ofPattern("yyyy-MM-dd")
            .withZone(ZoneId.systemDefault())
            .format(now);
        return "%s-%s".formatted(prefix, date);
    }
}