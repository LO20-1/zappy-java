package id.zappy.server.controller;

import org.springframework.web.bind.annotation.RestController;
import id.zappy.common.util.JpaSortUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("v1")
public class HealthController {

    @GetMapping("health")
    public ResponseEntity<String> getMethodName(@RequestParam String param) {

        return ResponseEntity.ok().body(JpaSortUtils.testCommonImport());
    }


}
