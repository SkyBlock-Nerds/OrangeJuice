package net.hypixel.orangejuice.controller.generator;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.log4j.Log4j2;
import net.hypixel.orangejuice.requestmodel.generator.AnsiTextGeneratorRequest;
import net.hypixel.orangejuice.requestmodel.generator.TextGeneratorRequest;
import net.hypixel.orangejuice.service.generator.TextService;
import net.hypixel.orangejuice.util.HttpUtil;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Text Generator", description = "APIs for text generation")
@Log4j2
@RestController
@RequestMapping("/generator/text")
public class TextGeneratorController {

    @Operation(summary = "Generate text", description = "Generates text based on the provided request")
    @PostMapping("")
    public ResponseEntity generate(@RequestBody TextGeneratorRequest request) {
        try {
            return HttpUtil.properApiImageReturn(
                TextService.generate(
                    request.getText(),
                    request.getCentered(),
                    request.getAlpha(),
                    request.getPadding(),
                    request.getMaxLineLength(),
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

    @Operation(summary = "Generate ANSI text", description = "Generates ANSI-rendered text using the same options as the image endpoint")
    @PostMapping("/ansi/from-full")
    public ResponseEntity generateAnsiFromFull(@RequestBody TextGeneratorRequest request) {
        try {
            return ResponseEntity.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(TextService.generateAnsi(
                    request.getText(),
                    request.getMaxLineLength(),
                    request.getTexturePack()
                ));
        } catch (Exception exception) {
            log.error("Encountered an error while generating ANSI text", exception);
            return ResponseEntity.status(500).body("An error occurred during ANSI generation: " + exception.getCause());
        }
    }

    @Operation(summary = "Generate ANSI text", description = "Generates ANSI-rendered text using only the required inputs")
    @PostMapping("/ansi")
    public ResponseEntity generateAnsi(@RequestBody AnsiTextGeneratorRequest request) {
        try {
            return ResponseEntity.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(TextService.generateAnsi(
                    request.getText(),
                    request.getMaxLineLength(),
                    request.getTexturePack()
                ));
        } catch (Exception exception) {
            log.error("Encountered an error while generating ANSI text", exception);
            return ResponseEntity.status(500).body("An error occurred during ANSI generation: " + exception.getCause());
        }
    }
}