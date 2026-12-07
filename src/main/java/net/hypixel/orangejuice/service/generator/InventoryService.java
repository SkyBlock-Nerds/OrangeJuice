package net.hypixel.orangejuice.service.generator;

import net.aerh.imagegenerator.image.GeneratorImageBuilder;
import net.aerh.imagegenerator.image.MinecraftTooltip;
import net.aerh.imagegenerator.impl.MinecraftInventoryGenerator;
import net.aerh.imagegenerator.impl.tooltip.MinecraftTooltipGenerator;
import net.aerh.imagegenerator.item.GeneratedObject;
import net.aerh.imagegenerator.pack.PackId;
import org.jetbrains.annotations.Nullable;

public class InventoryService extends GeneratorService {

    public static GeneratedObject generate(
        @Nullable String inventoryString,
        int rows,
        int slotsPerRow,
        @Nullable String hoveredItemString,
        @Nullable String containerName,
        @Nullable Boolean drawBorder,
        @Nullable String texturePack,
        @Nullable String tooltipStyle
    ) {
        drawBorder = drawBorder == null || drawBorder;
        inventoryString = inventoryString == null ? "" : inventoryString;

        GeneratorImageBuilder generatedObject = new GeneratorImageBuilder()
            .addGenerator(new MinecraftInventoryGenerator.Builder()
                .withRows(rows)
                .withSlotsPerRow(slotsPerRow)
                .drawBorder(drawBorder)
                .drawBackground(true)
                .withContainerTitle(containerName)
                .withInventoryString(inventoryString)
                .build());

        if (hoveredItemString != null) {
            PackId packId = getPackId(texturePack);
            generatedObject.addGenerator(createHoveredItemTooltip(hoveredItemString, packId, tooltipStyle));
        }

        return generatedObject.build();
    }

    public static String generateAnsi(
        @Nullable String hoveredItemString,
        @Nullable String texturePack,
        @Nullable String tooltipStyle
    ) {
        if (hoveredItemString == null) {
            throw new IllegalArgumentException("hoveredItemString is required to generate ANSI output");
        }

        PackId packId = getPackId(texturePack);
        return createHoveredItemTooltip(hoveredItemString, packId, tooltipStyle).renderAnsi();
    }

    private static MinecraftTooltipGenerator createHoveredItemTooltip(String hoveredItemString, @Nullable PackId packId, @Nullable String tooltipStyle) {
        MinecraftTooltipGenerator.Builder tooltipGenerator = new MinecraftTooltipGenerator.Builder()
            .withItemLore(hoveredItemString)
            .withAlpha(MinecraftTooltip.DEFAULT_ALPHA)
            .withPadding(MinecraftTooltip.DEFAULT_PADDING)
            .hasFirstLinePadding(false)
            .withRenderBorder(true)
            .withTooltipStyle(tooltipStyle)
            .withPack(packId);

        if (ShouldApplyHypixelSkyblockTextColor(packId)) {
            tooltipGenerator = tooltipGenerator.withTextColorRemap(InventoryService.SKYBLOCK_TEXT_COLOR_REMAP);
        }

        return tooltipGenerator.build();
    }
}
