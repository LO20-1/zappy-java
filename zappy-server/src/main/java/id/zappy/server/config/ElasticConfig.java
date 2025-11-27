package id.zappy.server.config;

import id.zappy.server.config.properties.ElasticProperties;
import id.zappy.server.config.properties.ZappyProperties;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestClientBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;

/**
 * Configuration for elastic.
 */
@Configuration
@EnableElasticsearchRepositories(basePackages = "id.zappy.server.repository.elastic")
public class ElasticConfig {

    private final ElasticProperties elasticProps;

    public ElasticConfig(ZappyProperties properties) {
        this.elasticProps = properties.getElastic();
    }

    /**
     * Bean Configuration for elastic.
     */
    @Bean
    @Profile("!test")
    public RestClient restClient() {
        final BasicCredentialsProvider credentialsProvider = new BasicCredentialsProvider();
        credentialsProvider.setCredentials(AuthScope.ANY,
            new UsernamePasswordCredentials(
                elasticProps.getUsername(),
                elasticProps.getPassword()));

        RestClientBuilder builder = RestClient.builder(
                new HttpHost(
                    elasticProps.getHost(),
                    elasticProps.getPort(),
                    elasticProps.getSchema()
                ))
            .setHttpClientConfigCallback(
                httpClientBuilder -> httpClientBuilder
                    .setDefaultCredentialsProvider(credentialsProvider));

        return builder.build();
    }
}
