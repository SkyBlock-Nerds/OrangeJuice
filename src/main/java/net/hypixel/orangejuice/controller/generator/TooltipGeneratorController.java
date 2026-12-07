package net.hypixel.orangejuice.controller.generator;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.log4j.Log4j2;
import net.hypixel.orangejuice.requestmodel.generator.TooltipGeneratorRequest;
import net.hypixel.orangejuice.requestmodel.generator.submodels.InventoryItem;
import net.hypixel.orangejuice.service.generator.TooltipService;
import net.hypixel.orangejuice.util.HttpUtil;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Log4j2
@RestController
@RequestMapping("/generator/tooltip")
@Tag(name = "Tooltip Generator", description = "APIs for tooltip generation")
public class TooltipGeneratorController {

    @Operation(summary = "Generate tooltip", description = "Generates a tooltip image based on the provided request")
    @PostMapping("")
    public ResponseEntity generate(@RequestBody TooltipGeneratorRequest request) {
        try {
            return HttpUtil.properApiImageReturn(
                TooltipService.generate(
                    request.getItemName(),
                    request.getItemLore(),
                    request.getItemType(),
                    request.getRarity(),
                    request.getItemId(),
                    request.getSkinValue(),
                    InventoryItem.toStringFromArray(request.getRecipe()),
                    request.getAlpha(),
                    request.getPadding(),
                    request.getEnchanted(),
                    request.getCentered(),
                    request.getPaddingFirstLine(),
                    request.getMaxLineLength(),
                    request.getTooltipSide(),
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

    @Operation(summary = "Generate ANSI tooltip", description = "Generates an ANSI-rendered tooltip using the same options as the image endpoint")
    @PostMapping("/ansi")
    public ResponseEntity generateAnsi(@RequestBody TooltipGeneratorRequest request) {
        try {
            return ResponseEntity.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(TooltipService.generateAnsi(
                    request.getItemName(),
                    request.getItemLore(),
                    request.getItemType(),
                    request.getRarity(),
                    request.getTexturePack(),
                    request.getAlpha(),
                    request.getPadding(),
                    request.getCentered(),
                    request.getPaddingFirstLine(),
                    request.getMaxLineLength(),
                    request.getRenderBorder(),
                    request.getTooltipStyle()
                ));
        } catch (Exception exception) {
            log.error("Encountered an error while generating ANSI tooltip", exception);
            return ResponseEntity.status(500).body("An error occurred during ANSI generation: " + exception.getCause());
        }
    }
}