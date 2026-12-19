package com.marzman232.ipp.common.compat.jei;

import com.marzman232.ipp.common.crafting.MusicalInstrumentShadowRecipe;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.AbstractRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import static com.marzman232.ipp.InstrumentPlusPlus.MODID;

public class MusicalInstrumentCategory extends AbstractRecipeCategory<MusicalInstrumentShadowRecipe> {
	public static final int width = 96;
	public static final int height = 32;
	public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(MODID, "musical_instrument");
	public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(MODID, "textures/gui/musical_instrument.png");
	public int slotWidth;

	private final IDrawable background;

	public MusicalInstrumentCategory(IGuiHelper guiHelper) {
        super(
				JeiHelper.INSTRUMENTS,
				Component.translatable("jei.ipp.musical_instrument"),
				guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(Items.NOTE_BLOCK)),
				width,
				height
		);
		this.background = getBackground(guiHelper);
	}

	public IDrawable getBackground(IGuiHelper guiHelper) {
		return guiHelper.createDrawable(TEXTURE, 0, 0, width, height);
	}

	@Override
	public void draw(MusicalInstrumentShadowRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics transform, double mouseX, double mouseY) {
		Component instrument;
		if(recipe.instrument.isTunable()) {
			instrument = Component.translatable("gui.ipp.jei.instrument.%s".formatted(recipe.instrument.getSerializedName()));
		} else {
			instrument = Component.translatable("gui.ipp.jei.mob.%s".formatted(recipe.instrument.getSerializedName()));
		}
		// obtain and translate the source of the instrument
		Component source = Component.translatable(recipe.source);

		Minecraft minecraft = Minecraft.getInstance();
		// get the length of the text.
		int length = minecraft.font.width(instrument);
		// Determine the maximum size of the text area
		int textArea = width - (slotWidth + 5);
		// Calculate how many times the instrument text will wrap for positioning
		int wrappedCount = (int) Math.floor((double) length / textArea);
		// Draw Text (GUI spaghetti math)
		transform.drawWordWrap(minecraft.font, instrument, slotWidth + 5, 12 - ((minecraft.font.lineHeight / 2) * (wrappedCount + 1) + 1), textArea, 0xFF636363);
		transform.drawString(minecraft.font, source, slotWidth + 5, 12 + ((minecraft.font.lineHeight / 2) * (wrappedCount + 1) + 1) , 0xAA800000, false);
	}

	@Override
	public void setRecipe(IRecipeLayoutBuilder builder, MusicalInstrumentShadowRecipe recipe, IFocusGroup focuses) {
		IRecipeSlotBuilder slot = builder.addSlot(RecipeIngredientRole.INPUT, 3, 8).addIngredients(recipe.bottom);
		slotWidth = slot.getWidth();
	}
}
