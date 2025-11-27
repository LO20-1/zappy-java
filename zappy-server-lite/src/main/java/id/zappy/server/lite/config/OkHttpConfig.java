package id.zappy.server.lite.config;

import lombok.extern.slf4j.Slf4j;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * The type Ok http config.
 */
@Slf4j
@Configuration
public class OkHttpConfig {

    /**
     * Ok http client ok http client.
     *
     * @return the ok http client
     */
    @Bean
    OkHttpClient okHttpClient() {
        return new OkHttpClient().newBuilder()
                .addInterceptor(interceptor())
                .build();
    }

    private Interceptor interceptor() {
        return chain -> {
            Request request = chain.request();

            long t1 = System.nanoTime();
            log.info(String.format("Sending request %s on %s%n%s",
                    request.url(), chain.connection(), request.headers()));
            Response response = chain.proceed(request);

            long t2 = System.nanoTime();
            log.info(String.format("[%s] Received response for %s in %.1fms%n%s",
                    response.code(), response.request().url(), (t2 - t1) / 1e6d, response.headers()));

            return response;
        };
    }
}
