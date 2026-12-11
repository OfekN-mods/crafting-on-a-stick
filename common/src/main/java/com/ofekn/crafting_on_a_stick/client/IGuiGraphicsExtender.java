package com.ofekn.crafting_on_a_stick.client;

import net.minecraft.client.gui.GuiPipeline;
import org.joml.Vector2f;

public interface IGuiGraphicsExtender {
	void coas$renderColoredPolygon(GuiPipeline pipeline, Vector2f[] points, int color);
}
