package net.hypixel.orangejuice.controller.generator;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.log4j.Log4j2;
import net.hypixel.orangejuice.requestmodel.generator.AnsiTextGeneratorRequest;
import net.hypixel.orangejuice.service.generator.TextService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Ansi Generator", description = "APIs for ansi text generation")
@Log4j2
@RestController
@RequestMapping("/generator/ansi")
public class AnsiGeneratorController {

    @Operation(summary = "Generate ANSI text", description = "Generates ANSI-rendered text using only the required inputs")
    @PostMapping("")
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