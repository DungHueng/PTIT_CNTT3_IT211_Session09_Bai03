package re.session09_bai03.controller;

import org.springframework.web.bind.annotation.*;
import re.session09_bai03.service.InventoryService;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/update")
    public String updateStock(@RequestParam String productId,
                              @RequestParam int qty) {
        return inventoryService.updateStock(productId, qty);
    }
}
