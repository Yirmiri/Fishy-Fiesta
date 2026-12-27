package net.yirmiri.fishy_fiesta.common.menu;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.client.GameNarrator;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.component.BottleContentComponent;
import net.yirmiri.fishy_fiesta.common.networking.BottleMessageWritePayload;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import org.lwjgl.glfw.GLFW;

/**
 * Ported from Frontiers by Artyrian. May the Message in a Bottle live on forever. :}
 *
 * @author Artyrian
 */
public class BottledMessageScreen extends Screen {
    private static final ResourceLocation PAPER_TEX = FishyFiesta.id("container/bottled_message/paper");
    private static final int[] PAPER_XYS = new int[]{200, 36};

    private Button doneButton;
    private Button signButton;

    private int frame;

    private final Player player;
    private final ItemStack itemStack;
    private final InteractionHand hand;
    private final boolean is_signed;
    private String message;

    public BottledMessageScreen(Player player, ItemStack itemStack, InteractionHand hand, String message) {
        super((itemStack.is(FFItems.BOTTLED_MESSAGE.get())) ? GameNarrator.NO_TITLE : Component.translatable("container.fishy_fiesta.bottled_message.title"));
        this.player = player;
        this.itemStack = itemStack;
        this.hand = hand;
        this.message = message;

        this.is_signed = itemStack.is(FFItems.BOTTLED_MESSAGE.get());
    }

    private void finishBottle() {
        int slot = (this.hand == InteractionHand.MAIN_HAND) ? this.player.getInventory().selected : Inventory.SLOT_OFFHAND;
        RLServices.NETWORK.sendToServer(new BottleMessageWritePayload(slot, this.message));

        if (this.minecraft != null) this.minecraft.setScreen(null);
    }

    @Override
    protected void init() {
        this.doneButton = this
                .addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button ->
                {
                    if (this.minecraft != null) this.minecraft.setScreen(null);
                }
        ).bounds((this.width / 2) - 40, (this.height / 2) + 32, 80, 20).build());
        this.signButton = this
                .addRenderableWidget(Button.builder(Component.translatable("container.fishy_fiesta.bottled_message.write"), button ->
                        {
                            this.finishBottle();
                        }
                ).bounds((this.width / 2) - 40, (this.height / 2) + 32, 80, 20).build());

        this.doneButton.visible = this.is_signed;
        this.signButton.visible = !this.is_signed;
        this.signButton.active = !StringUtil.isBlank(this.message);
    }

    @Override
    public void tick()
    {
        ++this.frame;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (super.keyPressed(keyCode, scanCode, modifiers)) return true;
        else if (!this.is_signed) {
            return switch (keyCode) {
                case GLFW.GLFW_KEY_BACKSPACE -> {
                    if (!message.isEmpty()) {
                        int par = this.message.length();
                        this.message = new StringBuilder(this.message).deleteCharAt(par - 1).toString();

                        this.signButton.active = !StringUtil.isBlank(this.message);
                    }
                    yield true;
                }

                case GLFW.GLFW_KEY_ENTER -> {
                    this.finishBottle();
                    yield true;
                }

                default -> false;
            };
        }
        else return false;
    }

    @Override
    public boolean charTyped(char chr, int modifiers)
    {
        if (super.charTyped(chr, modifiers)) return true;
        else if (StringUtil.isAllowedChatCharacter(chr) && this.message.length() < 32 && !this.is_signed) {
            this.message = this.message.concat(Character.toString(chr));
            this.signButton.active = !StringUtil.isBlank(this.message);
            return true;
        }
        else return false;
    }

    @Override
    public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        this.setFocused(null);

        Component displayed = Component.literal(this.message);

        int x = ((this.width) / 2) - (font.width(displayed) / 2);
        int y = ((this.height) / 2) - 4;

        if (!this.is_signed) {
            context.drawCenteredString(this.font, this.title, this.width / 2, (this.height / 2) - (PAPER_XYS[1] / 2) - 28, 16777215);
        }

        context.drawString(this.font, displayed, x, y, 0, false);

        if (this.message.length() < BottleContentComponent.MAX_TEXT && !this.is_signed) {
            boolean flag = this.frame / 6 % 2 == 0;
            if (flag) {
                int l1 = this.font.width(this.message);
                context.drawString(this.font, "_", x + l1, y, 0, false);
            }
        }
    }

    @Override
    public void renderBackground(GuiGraphics context, int mouseX, int mouseY, float delta) {
        this.renderTransparentBackground(context);

        int x = ((this.width) / 2) - (PAPER_XYS[0] / 2);
        int y = ((this.height) / 2) - (PAPER_XYS[1] / 2);

        context.blitSprite(PAPER_TEX, x, y, PAPER_XYS[0], PAPER_XYS[1]);
    }
}
