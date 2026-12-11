package com.ofekn.crafting_on_a_stick.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import org.joml.Vector2f;

public record WheelPolygon(Vector2f[] points, Vector2f center) {
	public void fill(GuiGraphicsExtractor guiGraphics, GuiPipeline pipeline, float z, int color) {
        // TODO support z
		((IGuiGraphicsExtender)guiGraphics).coas$renderColoredPolygon(pipeline, points, color);
	}
}
