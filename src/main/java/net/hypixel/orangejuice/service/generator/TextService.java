package net.hypixel.orangejuice.service.generator;

import net.aerh.imagegenerator.image.GeneratorImageBuilder;
import net.aerh.imagegenerator.image.MinecraftTooltip;
import net.aerh.imagegenerator.impl.tooltip.MinecraftTooltipGenerator;
import net.aerh.imagegenerator.item.GeneratedObject;
import net.aerh.imagegenerator.pack.PackId;
import org.jetbrains.annotations.Nullable;

public class TextService extends GeneratorService {

    public static GeneratedObject generate(
        String text,
        @Nullable Boolean centered,
        @Nullable Integer alpha,
        @Nullable Integer padding,
        @Nullable Integer maxLineLength,
        @Nullable Boolean renderBorder,
        @Nullable String texturePack,
        @Nullable String tooltipStyle
    ) {
        MinecraftTooltipGenerator tooltipGenerator = createTooltipGenerator(
            text, centered, alpha, padding, maxLineLength, renderBorder, texturePack, tooltipStyle
        );
        return new GeneratorImageBuilder().addGenerator(tooltipGenerator).build();
    }

    public static String generateAnsi(
        String text,
        @Nullable Boolean centered,
        @Nullable Integer alpha,
        @Nullable Integer padding,
        @Nullable Integer maxLineLength,
        @Nullable Boolean renderBorder,
        @Nullable String texturePack,
        @Nullable String tooltipStyle
    ) {
        return createTooltipGenerator(
            text, centered, alpha, padding, maxLineLength, renderBorder, texturePack, tooltipStyle
        ).renderAnsi();
    }

    private static MinecraftTooltipGenerator createTooltipGenerator(
        String text,
        @Nullable Boolean centered,
        @Nullable Integer alpha,
        @Nullable Integer padding,
        @Nullable Integer maxLineLength,
        @Nullable Boolean renderBorder,
        @Nullable String texturePack,
        @Nullable String tooltipStyle
    ) {
        centered = centered != null && centered;
        alpha = alpha == null ? MinecraftTooltip.DEFAULT_ALPHA : alpha;
        padding = padding == null ? MinecraftTooltip.DEFAULT_PADDING : padding;
        maxLineLength = maxLineLength == null ? MinecraftTooltipGenerator.DEFAULT_MAX_LINE_LENGTH : maxLineLength;
        renderBorder = renderBorder != null && renderBorder;

        GeneratorImageBuilder generatorImageBuilder = new GeneratorImageBuilder();
        PackId packId = getPackId(texturePack);
        MinecraftTooltipGenerator.Builder tooltipGenerator = new MinecraftTooltipGenerator.Builder()
            .withItemLore(text)
            .withAlpha(alpha)
            .withPadding(padding)
            .withMaxLineLength(maxLineLength)
            .isTextCentered(centered)
            .hasFirstLinePadding(false)
            .withRenderBorder(renderBorder)
            .withTooltipStyle(tooltipStyle)
            .withPack(packId);

        if (ShouldApplyHypixelSkyblockTextColor(packId)){
            tooltipGenerator = tooltipGenerator.withTextColorRemap(InventoryService.SKYBLOCK_TEXT_COLOR_REMAP);
        }

        return tooltipGenerator.build();
    }
}
