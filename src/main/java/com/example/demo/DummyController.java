package com.example.demo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class DummyController {

    private final JdbcTemplate jdbcTemplate;

    public DummyController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/hi")
    public String testControoler() {
        System.out.println("Hitting the endpoint");
        return "Ok\n";
    }
    @GetMapping("/inventory")
    public Map<String, Object> getSampleInventory() {
        Map<String, Object> response = new HashMap<>();
        try {
            // Query MTL_SYSTEM_ITEMS (inventory items) - common EBS table
            String sql = "SELECT INVENTORY_ITEM_ID, SEGMENT1 as ITEM_CODE, " +
                    "DESCRIPTION, PRIMARY_UOM_CODE, " +
                    "CREATION_DATE " +
                    "FROM MTL_SYSTEM_ITEMS_B " +
                    "WHERE ROWNUM <= 5";

            List<Map<String, Object>> items = jdbcTemplate.queryForList(sql);

            response.put("success", true);
            response.put("count", items.size());
            response.put("items", items);
            response.put("timestamp", LocalDateTime.now().toString());

        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            response.put("timestamp", LocalDateTime.now().toString());
        }
        return response;
    }

}
