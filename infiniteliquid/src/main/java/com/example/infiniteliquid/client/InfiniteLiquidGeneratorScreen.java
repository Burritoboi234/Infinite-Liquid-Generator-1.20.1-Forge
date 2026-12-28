package com.example.infiniteliquid.client;

import com.example.infiniteliquid.InfiniteLiquidMod;
import com.example.infiniteliquid.menu.InfiniteLiquidGeneratorMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class InfiniteLiquidGeneratorScreen extends AbstractContainerScreen<InfiniteLiquidGeneratorMenu> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(
            InfiniteLiquidMod.MOD_ID, "textures/gui/infinite_liquid_generator.png");
    private static final int TEXT_COLOR = 0xE0E0E0;

    public InfiniteLiquidGeneratorScreen(InfiniteLiquidGeneratorMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void init() {
        super.init();
        titleLabelX = (imageWidth - font.width(title)) / 2;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight);
        int width = menu.getScaledProgress();
        if (width > 0) {
            graphics.blit(TEXTURE, leftPos + 96, topPos + 35, 176, 0, width, 16);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, titleLabelX, titleLabelY, TEXT_COLOR, false);
        graphics.drawString(font, playerInventoryTitle, inventoryLabelX, inventoryLabelY, TEXT_COLOR, false);
        drawCentered(graphics, "source", 43);
        drawCentered(graphics, "empty", 79);
        drawCentered(graphics, "output", 142);
    }

    private void drawCentered(GuiGraphics graphics, String key, int centerX) {
        Component text = Component.translatable("gui.infinite_liquid_generator." + key);
        graphics.drawString(font, text, centerX - font.width(text) / 2, 56, TEXT_COLOR, false);
    }
}
