package net.hypixel.orangejuice.controller.generator;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.log4j.Log4j2;
import net.hypixel.orangejuice.requestmodel.generator.InventoryGeneratorRequest;
import net.hypixel.orangejuice.requestmodel.generator.submodels.InventoryItem;
import net.hypixel.orangejuice.service.generator.InventoryService;
import net.hypixel.orangejuice.util.HttpUtil;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Log4j2
@RestController
@RequestMapping("/generator/inventory")
@Tag(name = "Inventory Generator", description = "APIs for inventory generation")
public class InventoryGeneratorController {

    @Operation(summary = "Generate inventory", description = "Generates an inventory image based on the provided request")
    @PostMapping("")
    public ResponseEntity generate(@RequestBody InventoryGeneratorRequest request) {
        try {
            return HttpUtil.properApiImageReturn(
                InventoryService.generate(
                    InventoryItem.toStringFromArray(request.getInventoryItems()),
                    request.getRows(),
                    request.getColumns(),
                    request.getHoveredItemString(),
                    request.getContainerName(),
                    request.getRenderBorder(),
                    request.getTexturePack(),
                    request.getTooltipStyle()
                )
            );
        } catch (Exception exception) {
            log.error("Encountered an error while generating the image", exception);
            return ResponseEntity.status(500).body("An error occurred during image generation: " + exception.getCause());
        }
    }

    @Operation(summary = "Generate ANSI hovered-item tooltip", description = "Generates the hovered-item tooltip as ANSI text using the same options as the image endpoint")
    @PostMapping("/ansi")
    public ResponseEntity generateAnsi(@RequestBody InventoryGeneratorRequest request) {
        if (request.getHoveredItemString() == null) {
            return ResponseEntity.badRequest()
                .contentType(MediaType.TEXT_PLAIN)
                .body("hoveredItemString is required to generate ANSI output");
        }

        try {
            return ResponseEntity.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(InventoryService.generateAnsi(
                    request.getHoveredItemString(),
                    request.getTexturePack(),
                    request.getTooltipStyle()
                ));
        } catch (Exception exception) {
            log.error("Encountered an error while generating ANSI inventory tooltip", exception);
            return ResponseEntity.status(500).body("An error occurred during ANSI generation: " + exception.getCause());
        }
    }
}