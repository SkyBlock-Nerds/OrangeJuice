package net.hypixel.orangejuice.requestmodel.generator;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import static net.hypixel.orangejuice.requestmodel.ApiDocsConstants.*;

@EqualsAndHashCode(callSuper = false)
@Schema(description = "Request model for text generation")
@Data
public class AnsiTextGeneratorRequest {

    @Schema(description = "Text to generate", example = "Hello, Hydar?", requiredMode = Schema.RequiredMode.REQUIRED)
    private String text;

    @Schema(description = MAX_LINE_LENGTH_DESCRIPTION, example = MAX_LINE_LENGTH_EXAMPLE, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private Integer maxLineLength;

    @Schema(description = TEXTURE_PACK_DESCRIPTION, example = TEXTURE_PACK_EXAMPLE, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String texturePack;
}
