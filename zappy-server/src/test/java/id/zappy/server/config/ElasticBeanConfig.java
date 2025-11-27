package id.zappy.server.config;

import org.apache.http.HttpHost;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestClientBuilder;
import org.junit.jupiter.api.AfterAll;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.annotation.DirtiesContext;
import org.testcontainers.elasticsearch.ElasticsearchContainer;
import org.testcontainers.utility.DockerImageName;

/**
 * The type Elastic bean config.
 */
@TestConfiguration
public class ElasticBeanConfig {
    /**
     * The Elastic.
     */
    public static final String ELASTIC_IMAGE
        = "docker.elastic.co/elasticsearch/elasticsearch:7.17.10";
    static ElasticsearchContainer elastic =
        new ElasticsearchContainer(DockerImageName.parse(ELASTIC_IMAGE));

    static {
        elastic.start();
    }

    /**
     * The setup for the tests.
     */
    @Bean
    public RestClient restClient() {
        RestClientBuilder builder = RestClient.builder(
                new HttpHost(
                    elastic.getHost(),
                    elastic.getMappedPort(9200)
                ));
        return builder.build();
    }

    /**
     * Cleanup.
     */
    @DirtiesContext
    @AfterAll
    public static void cleanup() {
        elastic.stop();
    }
}
