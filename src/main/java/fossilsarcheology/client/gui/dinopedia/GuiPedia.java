package fossilsarcheology.client.gui.dinopedia;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.architectury.hooks.client.screen.ScreenAccess;
import fossilsarcheology.Revival;
import fossilsarcheology.mixin.LevelRendererAccessor;
import fossilsarcheology.server.entity.EntityDinosaurEgg;
import fossilsarcheology.server.entity.EntityFishBase;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.EntityQuagga;
import fossilsarcheology.server.entity.utility.FossilsMammalProperties;
import fossilsarcheology.server.fabric.EntityProperties;
import fossilsarcheology.server.util.FoodMappings;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

@Environment(EnvType.CLIENT)
public class GuiPedia extends Screen {
    private static final ResourceLocation background_image = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/gui/dinopedia.png");
    private static final ResourceLocation moods = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/gui/dinopedia_mood.png");
    public final int xGui = 390;
    public final int yGui = 320;
    public final int bookPagesTotal = 1;
    private final FoodSorter sorter;
    public ButtonDinopediaPage buttonNextPage;
    public ButtonDinopediaPage buttonPreviousPage;
    public int bookPages;
    public ButtonDinopedia buttonIcon;
    protected int imageWidth = 176;
    protected int imageHeight = 166;
    protected int guiLeft;
    protected int guiTop;
    int left;// counter for text added on the left side
    int right;// same for the right side
    int items;// counter for the minipics down
    private ItemRenderer itemRender;
    private float mouseX;
    private float mouseY;
    private Component renderText = Component.empty();

    public GuiPedia() {
        super(Component.empty());
        left = 0;
        right = 0;
        items = 0;
        imageWidth = 390;
        imageHeight = 245;
        sorter = new FoodSorter();
    }


    public static void renderDinosaur(GuiGraphics guiGraphics, int posX, int posY, int scaleValue, float renderPitch, LivingEntity mob) {
        guiGraphics.pose().pushPose();
        RenderSystem.enableDepthTest();
        guiGraphics.pose().translate((float) posX, (float) posY, 50.0F);
        scaleValue -= scaleValue * 0.25F;
        if (mob instanceof EntityPrehistoric) {
            guiGraphics.pose().scale((float) -scaleValue, -(float) scaleValue, (float) scaleValue);
        } else {
            guiGraphics.pose().scale((float) scaleValue, (float) scaleValue, (float) scaleValue);
        }
        guiGraphics.pose().mulPose(new Quaternionf(new AxisAngle4f(-90.0F, 0.0F, 1.0F, 0.0F)));
        //RenderHelper.enableStandardItemLighting();
        guiGraphics.pose().mulPose(new Quaternionf(new AxisAngle4f(-135.0F, 0.0F, 0.0F, 0.0F)));
        guiGraphics.pose().mulPose(new Quaternionf(new AxisAngle4f(-((float) Math.atan(renderPitch / 40.0F)) * 20.0F, 1.0F, 0.0F, 0.0F)));
        guiGraphics.pose().translate(0.0F, 0.0F, 0.0F);
        // TODO: ???
        //Minecraft.getInstance().getRenderManager().playerViewY = 180.0F;
        if (mob instanceof EntityPrehistoric) {
            EntityPrehistoric prehistoric = (EntityPrehistoric) mob;
            float scale = prehistoric.getGender() == 1 ? prehistoric.getMaleSize() * prehistoric.getAgeScale() : 1 * prehistoric.getAgeScale();
            guiGraphics.pose().scale(1 / scale, -1 / scale, -1 / scale);
        }
        guiGraphics.pose().mulPose(new Quaternionf(new AxisAngle4f(-45.0F, 0.0F, 1.0F, -0.1F)));
        float partialTicks = Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(true);
        guiGraphics.pose().mulPose(new Quaternionf(new AxisAngle4f(Mth.lerp(mob.yBodyRotO, mob.yBodyRot, partialTicks), 0.0F, 1.0F, 0.0F)));
        ((LevelRendererAccessor) Minecraft.getInstance().levelRenderer).getEntityRenderDispatcher().render(mob, 0d, 0d, 0, 0f, partialTicks, guiGraphics.pose(), guiGraphics.bufferSource(), 0xFFFFFFFF);
        RenderSystem.disableDepthTest();
        guiGraphics.pose().popPose();
    }

    public static void renderEgg(GuiGraphics guiGraphics, int posX, int posY, int scaleValue, float renderYaw, float renderPitch, Entity mob) {
        //GlStateManager.enableColorMaterial();
        guiGraphics.pose().pushPose();
        RenderSystem.enableDepthTest();
        guiGraphics.pose().translate((float) posX, (float) posY, 50.0F);
        guiGraphics.pose().scale((float) (scaleValue), (float) scaleValue, (float) scaleValue);
        float f3 = mob.getYRot();
        float f4 = mob.getXRot();
        guiGraphics.pose().mulPose(new Quaternionf(new AxisAngle4f(-45.0F, 0.0F, 1.0F, 0.0F)));
        //RenderHelper.enableStandardItemLighting();
        guiGraphics.pose().mulPose(new Quaternionf(new AxisAngle4f(-135.0F, 0.0F, 0.0F, 0.0F)));
        guiGraphics.pose().mulPose(new Quaternionf(new AxisAngle4f(-((float) Math.atan(renderPitch / 40.0F)) * 20.0F, 1.0F, 0.0F, 0.0F)));
        mob.setYRot((float) Math.atan(renderYaw / 40.0F) * 40.0F);
        mob.setXRot(-((float) Math.atan(renderPitch / 40.0F)) * 20.0F);
        guiGraphics.pose().translate(0.0F, 0.0F, 0.0F);
        guiGraphics.pose().mulPose(new Quaternionf(new AxisAngle4f(mob.tickCount, 0.0F, 1.0F, 0.0F)));
        //Minecraft.getInstance().getRenderManager().playerViewY = 180.0F;
        ((LevelRendererAccessor) Minecraft.getInstance().levelRenderer).getEntityRenderDispatcher().render(mob, 0.0D, 0.0D, 0.0D, 0.0F, 0F, guiGraphics.pose(), guiGraphics.bufferSource(), 0xFFFFFFFF);
        mob.setYRot(f3);
        mob.setXRot(f4);
        RenderSystem.disableDepthTest();

        guiGraphics.pose().popPose();
        //RenderHelper.disableStandardItemLighting();
        //GlStateManager.disableRescaleNormal();
    }

    @Override
    public void init() {
        ((ScreenAccess) this).getRenderables().removeIf(a -> a instanceof Button);
        this.guiLeft = (this.width - this.imageWidth) / 2;
        this.guiTop = (this.height - this.imageHeight) / 2;
        int centerX = (this.width - this.xGui) / 2;
        int centerY = (this.height - this.yGui) / 2;
        this.addRenderableWidget(this.buttonNextPage = new ButtonDinopediaPage(0, centerX + 350, centerY + 240, true, bookPages));
        this.addRenderableWidget(this.buttonPreviousPage = new ButtonDinopediaPage(1, centerX + 7, centerY + 240, false, bookPages));
        this.itemRender = Minecraft.getInstance().getItemRenderer();
        addButtonByPage(bookPages);
        super.init();
    }

    @Override
    public void onClose() {
        super.onClose();
        if (!this.minecraft.player.isAlive() || this.minecraft.player.isDeadOrDying()) {
            this.minecraft.player.closeContainer();
        }
        renderText = Component.empty();
    }

    public void reset() {
        this.left = 0;
        this.right = 0;
        this.items = 0;
    }

    public void addStringLR(GuiGraphics guiGraphics, String string, boolean left0) {
        guiGraphics.drawString(font, string, 30 + (left0 ? 0 : 121), 12 * ((left0 ? this.left++ : this.right++) + 1), 4210752);
    }

    public void addStringLR(GuiGraphics guiGraphics, String string, int marginOffset, boolean left0) {
        guiGraphics.drawString(font, string, 30 + (left0 ? marginOffset : 121 + marginOffset), 12 * ((left0 ? this.left++ : this.right++) + 1), 0X9D7E67);
    }

    public void addStringLR(GuiGraphics guiGraphics, String string, boolean left0, int r, int g, int b) {
        int col = (r << 16) | (g << 8) | b;
        guiGraphics.drawString(font, string, 30 + (left0 ? 0 : 121), 12 * ((left0 ? this.left++ : this.right++) + 1), col);
    }

    public void printStringXY(GuiGraphics guiGraphics, String str0, int x0, int y0, int r, int g, int b) {
        int col = (r << 16) | (g << 8) | b;
        guiGraphics.drawString(font, str0, x0, y0, col);
    }

    public void printStringXY(GuiGraphics guiGraphics, Component component, int x0, int y0, int r, int g, int b) {
        int col = (r << 16) | (g << 8) | b;
        guiGraphics.drawString(font, component, x0, y0, col);
    }

    public boolean printItemXY(GuiGraphics guiGraphics, ItemStack item, int x, int y, int zoom) {
        if (item.getItem() instanceof BlockItem) {

        } else {
            var window = minecraft.getWindow();
            final int width = window.getGuiScaledWidth();
            final int height = window.getGuiScaledHeight();
            final int guiLeft = (width - this.imageWidth) / 2;
            final int guiTop = (height - this.imageHeight) / 2;
            final int mouseX = (int) (minecraft.mouseHandler.xpos() * width / minecraft.getWindow().getScreenWidth()) - guiLeft;
            final int mouseY = (int) (height - minecraft.mouseHandler.ypos() * height / minecraft.getWindow().getScreenHeight() - 1) - guiTop;

            int drawSize = zoom * 16;

            if (!item.isEmpty()) {
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                Font font = null;
                ItemModelShaper mesher = Minecraft.getInstance().getItemRenderer().getItemModelShaper();
                if (mesher.getItemModel(item) == mesher.getModelManager().getMissingModel()) {
                    return false;
                }
                guiGraphics.renderItem(item, x, y, 0, 0);
                guiGraphics.renderItemDecorations(this.font, item, x, y);
                if (mouseX > x && mouseX < x + drawSize) {
                    if (mouseY > y && mouseY < y + drawSize) {
                        renderText = item.getDisplayName();
                    }
                }
                return true;
            }

            if (drawSize < 0) {
                drawSize = 4;
            }

            if (drawSize == 0) {
                drawSize = 8;
            }

            if (drawSize > 160) {
                drawSize = 160;
            }
        }
        return false;
    }

    public void addMiniItem(GuiGraphics guiGraphics, ItemStack item) {
        if (this.printItemXY(guiGraphics, item, 230 + 16 * (items % 8), 70 + 16 * (items / 8), 1)) {
            items++;
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int p_73863_1_, int p_73863_2_, float p_73863_3_) {
        var mc = this.minecraft;
        if (mc != null && mc.level != null) {
            this.renderBackground(guiGraphics, p_73863_1_, p_73863_2_, p_73863_3_);
        } else {
            return;
        }
        int k = this.guiLeft;
        int l = this.guiTop;
        this.drawGuiContainerBackgroundLayer(guiGraphics, p_73863_3_, p_73863_1_, p_73863_2_);
        RenderSystem.disableDepthTest();
        super.render(guiGraphics, p_73863_1_, p_73863_2_, p_73863_3_);
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate((float) k, (float) l, 0.0F);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        //OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240.0F, 240.0F);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        this.drawGuiContainerForegroundLayer(guiGraphics, p_73863_1_, p_73863_2_);
        guiGraphics.pose().popPose();
        RenderSystem.enableDepthTest();

        if (!renderText.getString().isEmpty()) {
            guiGraphics.renderTooltip(font, renderText, p_73863_1_, p_73863_2_);
        }
    }

    protected void drawGuiContainerForegroundLayer(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        boolean flag = false;
        if (Revival.PEDIA_OBJECT instanceof EntityPrehistoric || Revival.PEDIA_OBJECT instanceof EntityFishBase || Revival.PEDIA_OBJECT instanceof EntityQuagga) {
            this.buttonNextPage.active = true;
        }
        if (bookPages == 0) {
            if (Revival.PEDIA_OBJECT instanceof Animal) {
                FossilsMammalProperties properties = EntityProperties.getProperties((Animal) Revival.PEDIA_OBJECT, FossilsMammalProperties.class);
                if (properties != null) {
                    if (properties.isPregnant()) {
                        flag = true;
                        Animal entity = (Animal) Revival.PEDIA_OBJECT;
                        String s2 = "prehistoric.pregnant";
                        int quot = (int) Math.floor(((float) properties.embryoProgress / (float) (Revival.CONFIG_OPTIONS.pregnancyTime + 1) * 100.0F));
                        var s3 = Component.translatable("prehistoric.pregnantTime").append(" " + quot + "%");
                        printStringXY(guiGraphics, s3, (-this.font.width(s3) / 2) + 100, 110, 157, 126, 103);
                        guiGraphics.pose().scale(1.5F, 1.5F, 1.5F);
                        printStringXY(guiGraphics, Component.translatable(s2).append(" " + entity.getName()), (-this.font.width(Component.translatable(s2).append(entity.getName())) / 2) + 65, 60, 66, 48, 36);
                        return;
                    }
                }
            }
            if (Revival.PEDIA_OBJECT instanceof LivingEntity) {
                renderFirstPage(guiGraphics, (LivingEntity) Revival.PEDIA_OBJECT);
            } else if (Revival.PEDIA_OBJECT instanceof EntityDinosaurEgg) {
                renderFirstPage(guiGraphics, (EntityDinosaurEgg) Revival.PEDIA_OBJECT);
            } else if (Revival.PEDIA_OBJECT instanceof EntityFishBase) {
                renderFirstPage(guiGraphics, (EntityFishBase) Revival.PEDIA_OBJECT);
            }
        }
        /*
         * if (Revival.PEDIA_OBJECT instanceof EntityDinoEgg) { ((EntityDinoEgg)
         * Revival.PEDIA_OBJECT).showPedia(this); } else if (Revival.PEDIA_OBJECT
         * instanceof EntityPregnantCow) { ((EntityPregnantCow)
         * Revival.PEDIA_OBJECT).showPedia(this); } else if (Revival.PEDIA_OBJECT
         * instanceof EntityPregnantPig) { ((EntityPregnantPig)
         * Revival.PEDIA_OBJECT).showPedia(this); } else if (Revival.PEDIA_OBJECT
         * instanceof EntityPregnantHorse) { ((EntityPregnantHorse)
         * Revival.PEDIA_OBJECT).showPedia(this); } else if (Revival.PEDIA_OBJECT
         * instanceof EntityPregnantSheep) { ((EntityPregnantSheep)
         * Revival.PEDIA_OBJECT).showPedia(this); } else if (Revival.PEDIA_OBJECT
         * instanceof EntityNewPrehistoric) { ((EntityNewPrehistoric)
         * Revival.PEDIA_OBJECT).showPedia(this); } else if (Revival.PEDIA_OBJECT
         * instanceof EntityFishBase) { ((EntityFishBase)
         * Revival.PEDIA_OBJECT).showPedia(this); } else if (Revival.PEDIA_OBJECT
         * instanceof EntityQuagga) { ((EntityQuagga)
         * Revival.PEDIA_OBJECT).showPedia(this); } else if (Revival.PEDIA_OBJECT
         * instanceof EntityTerrorBird) { ((EntityTerrorBird)
         * Revival.PEDIA_OBJECT).showPedia(this); }
         */
        else {
            if (Revival.PEDIA_OBJECT instanceof EntityPrehistoric) {
                showPrehistoricBio(guiGraphics, ((EntityPrehistoric) Revival.PEDIA_OBJECT).type.resourceName);
            } else if (Revival.PEDIA_OBJECT instanceof EntityFishBase) {
                showPrehistoricBio(guiGraphics, ((EntityFishBase) Revival.PEDIA_OBJECT).selfType.resourceName);
            } else if (Revival.PEDIA_OBJECT instanceof EntityQuagga) {
                showPrehistoricBio(guiGraphics, "quagga");
            }
        }

    }

    public void showPrehistoricBio(GuiGraphics guiGraphics, String mobName) {
        this.reset();
        this.addStringLR(guiGraphics, "", 150, false);
        String translatePath = "dinopedia/" + Minecraft.getInstance().options.languageCode.toLowerCase() + "/";
        String bioFile = mobName + ".txt";
        try {
            Resource resource = this.minecraft.getResourceManager().getResource(ResourceLocation.fromNamespaceAndPath("fossil", translatePath + bioFile)).orElseThrow();
            InputStream fileReader = resource.open();
            if (getClass().getClassLoader().getResourceAsStream(translatePath) == null) {
                translatePath = "assets/fossil/dinopedia/en_us/";
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileReader));
            String line;
            int linenumber = 0;
            this.addStringLR(guiGraphics, "", 250, true);
            while ((line = bufferedReader.readLine()) != null) {
                guiGraphics.pose().pushPose();
                guiGraphics.pose().scale(0.75F, 0.75F, 0.75F);
                if (linenumber <= 20) {
                    this.addStringLR(guiGraphics, line, -125, false);
                } else {
                    this.addStringLR(guiGraphics, line, 250, true);
                }
                linenumber++;
                guiGraphics.pose().popPose();
            }
            fileReader.close();
        } catch (IOException e) {
            e.printStackTrace();
            this.addStringLR(guiGraphics, "File not found.", -125, false);
            guiGraphics.pose().pushPose();
            guiGraphics.pose().scale(0.5F, 0.5F, 0.5F);
            this.addStringLR(guiGraphics, translatePath + bioFile, 0, false);
            guiGraphics.pose().popPose();
        }

    }

    public void renderFirstPage(GuiGraphics guiGraphics, Entity entity) {
        reset();
        int wordLength = 90;
        if (entity instanceof EntityPrehistoric) {
            EntityPrehistoric dino = (EntityPrehistoric) entity;
            renderFirstPageRight(guiGraphics, dino);
            guiGraphics.pose().pushPose();
            var s = entity.getName();
            guiGraphics.pose().scale(1.5F, 1.5F, 1.5F);
            printStringXY(guiGraphics, entity.getName(), (-this.font.width(s) / 2) + 65, 60, 66, 48, 36);
            guiGraphics.pose().popPose();
            {
                var s1 = Component.translatable("pedia.age").append(" " + dino.getAgeInDays());
                printStringXY(guiGraphics, s1, wordLength / 2, 110, 157, 126, 103);
            }
            {
                var s1 = Component.translatable("pedia.health").append(" " + Math.min(Math.round(dino.getHealth()), dino.getMaxHealth()) + "/" + dino.getMaxHealth());
                printStringXY(guiGraphics, s1, wordLength / 2, 120, 157, 126, 103);
            }
            {
                var s1 = Component.translatable("pedia.hunger").append(" " + dino.getHunger() + "/" + dino.getMaxHunger());
                printStringXY(guiGraphics, s1, wordLength / 2, 130, 157, 126, 103);
            }
            {
                var scaledResolution = minecraft.getWindow();
                final int width = scaledResolution.getGuiScaledWidth();
                final int height = scaledResolution.getGuiScaledHeight();
                final int mouseX = (int) ((minecraft.mouseHandler.xpos() * width / minecraft.getWindow().getScreenWidth()) - guiLeft);
                final int mouseY = (int) ((height - minecraft.mouseHandler.ypos() * height / minecraft.getWindow().getScreenHeight() - 1) - guiTop);
                var s1 = Component.translatable("pedia.diet").append(" ").append(Component.translatable("pedia.diet." + dino.type.diet.toString().toLowerCase()));
                int x = wordLength / 2;
                int y = 140;
                printStringXY(guiGraphics, s1, x, y, 157, 126, 103);
                if (mouseX > x && mouseX < x + this.font.width(s1)) {
                    if (mouseY > y && mouseY < y + 10) {
                        List<Component> text = new ArrayList<>();
                        text.add(Component.translatable("pedia.diet." + dino.type.diet.toString().toLowerCase() + ".desc"));
                        guiGraphics.pose().pushPose();
                        guiGraphics.renderTooltip(font, text, Optional.empty(), mouseX, mouseY);
                        guiGraphics.pose().popPose();
                    }
                }
            }
            {
                var scaledResolution = minecraft.getWindow();
                final int width = scaledResolution.getGuiScaledWidth();
                final int height = scaledResolution.getGuiScaledHeight();
                final int mouseX = (int) ((minecraft.mouseHandler.xpos() * width / minecraft.getWindow().getScreenWidth()) - guiLeft);
                final int mouseY = (int) ((height - minecraft.mouseHandler.ypos() * height / minecraft.getWindow().getScreenHeight() - 1) - guiTop);
                var s1 = Component.translatable("pedia.temperament").append(" ").append(Component.translatable(dino.getTempermentString()));
                int x = wordLength / 2;
                int y = 150;
                printStringXY(guiGraphics, s1, x, y, 157, 126, 103);
                if (mouseX > x && mouseX < x + this.font.width(s1)) {
                    if (mouseY > y && mouseY < y + 10) {
                        List<Component> text = new ArrayList<>();
                        text.add(Component.translatable(dino.getTempermentString() + ".desc"));
                        guiGraphics.pose().pushPose();
                        guiGraphics.renderTooltip(font, text, Optional.empty(), mouseX, mouseY);
                        guiGraphics.pose().popPose();
                    }
                }
            }
            {
                String s1 = Component.translatable("pedia.gender") + " " + (dino.getGender() == 0 ? Component.translatable("pedia.gender.female") : Component.translatable("pedia.gender.male"));
                printStringXY(guiGraphics, s1, wordLength / 2, 160, 157, 126, 103);
            }
            {
                Component name = dino.getOwner() == null ? Component.empty() : dino.getOwner().getName();
                Component s1 = Component.translatable("pedia.untame");
                Component s2 = Component.translatable("pedia.owner").append(" " + name);
                printStringXY(guiGraphics, !name.getString().isEmpty() ? s2 : s1, wordLength / 2, 170, 157, 126, 103);
            }
            {
                var scaledResolution = minecraft.getWindow();
                final int width = scaledResolution.getGuiScaledWidth();
                final int height = scaledResolution.getGuiScaledHeight();minecraft.getWindow().getScreenWidth();
                final int mouseX = (int) ((minecraft.mouseHandler.xpos() * width / minecraft.getWindow().getScreenWidth()) - guiLeft);
                final int mouseY = (int) ((height - minecraft.mouseHandler.ypos() * height / minecraft.getWindow().getScreenHeight() - 1) - guiTop);
                var s1 = Component.translatable("pedia.order").append(" ").append(Component.translatable("pedia.order." + dino.currentOrder.toString().toLowerCase()));
                int x = wordLength / 2;
                int y = 180;
                printStringXY(guiGraphics, s1, x, y, 157, 126, 103);
                if (mouseX > x && mouseX < x + this.font.width(s1)) {
                    if (mouseY > y && mouseY < y + 10) {
                        List<Component> text = new ArrayList<>();
                        text.add(Component.translatable("pedia.order." + dino.currentOrder.toString().toLowerCase() + ".desc"));
                        guiGraphics.pose().pushPose();
                        guiGraphics.renderTooltip(font, text, Optional.empty(), mouseX, mouseY);
                        guiGraphics.pose().popPose();
                    }
                }
            }
            {
                var scaledResolution = minecraft.getWindow();
                final int width = scaledResolution.getGuiScaledWidth();
                final int height = scaledResolution.getGuiScaledHeight();minecraft.getWindow().getScreenWidth();
                final int mouseX = (int) ((minecraft.mouseHandler.xpos() * width / minecraft.getWindow().getScreenWidth()) - guiLeft);
                final int mouseY = (int) ((height - minecraft.mouseHandler.ypos() * height / minecraft.getWindow().getScreenHeight() - 1) - guiTop);
                var s1 = Component.translatable("pedia.order.item").append(": ").append(new ItemStack(dino.getOrderItem()).getDisplayName());
                int x = wordLength / 2;
                int y = 190;
                printStringXY(guiGraphics, s1, x, y, 157, 126, 103);
            }
            {
                var scaledResolution = minecraft.getWindow();
                final int width = scaledResolution.getGuiScaledWidth();
                final int height = scaledResolution.getGuiScaledHeight();minecraft.getWindow().getScreenWidth();
                final int mouseX = (int) ((minecraft.mouseHandler.xpos() * width / minecraft.getWindow().getScreenWidth()) - guiLeft);
                final int mouseY = (int) ((height - minecraft.mouseHandler.ypos() * height / minecraft.getWindow().getScreenHeight() - 1) - guiTop);
                var s1 = Component.translatable("pedia.activity").append(" ").append(Component.translatable("pedia.activity." + dino.aiActivityType().toString().toLowerCase()));
                int x = wordLength / 2;
                int y = 200;
                printStringXY(guiGraphics, s1, x, y, 157, 126, 103);
                if (mouseX > x && mouseX < x + this.font.width(s1)) {
                    if (mouseY > y && mouseY < y + 10) {
                        List<Component> text = new ArrayList<>();
                        text.add(Component.translatable("pedia.activity." + dino.aiActivityType().toString().toLowerCase() + ".desc"));
                        guiGraphics.pose().pushPose();
                        guiGraphics.renderTooltip(font, text, Optional.empty(), mouseX, mouseY);
                        guiGraphics.pose().popPose();
                    }
                }
            }
        }
        if (entity instanceof EntityDinosaurEgg) {
            EntityDinosaurEgg egg = (EntityDinosaurEgg) entity;
            guiGraphics.pose().pushPose();
            var s = Component.translatable(egg.selfType.friendlyName).append(" ").append(Component.translatable("pedia.egg"));
            guiGraphics.pose().scale(1.5F, 1.5F, 1.5F);
            printStringXY(guiGraphics, s, (-this.font.width(s) / 2) + 65, 60, 66, 48, 36);
            guiGraphics.pose().popPose();
            {
                int time = (int) Math.floor(((float) egg.getBirthTick() / (float) egg.totalHatchTime * 100.0F));
                var s1 = Component.translatable("pedia.egg.time").append(" " + Math.max(time, 0) + "%");
                printStringXY(guiGraphics, s1, wordLength / 2, 120, 157, 126, 103);
            }
            {
                Component s1;
                if (egg.isInWater()) {
                    s1 = Component.translatable("pedia.egg.status" + " " + ChatFormatting.AQUA + Component.translatable("pedia.egg.status.wet"));
                } else {
                    if (!egg.isCold()) {
                        s1 = Component.translatable("pedia.egg.status").append(" ").append(Component.translatable("pedia.egg.status.warm").withStyle(ChatFormatting.GOLD));
                    } else {
                        s1 = Component.translatable("pedia.egg.status").append(Component.translatable("pedia.egg.status.cold").withStyle(ChatFormatting.BLUE));
                    }
                }
                printStringXY(guiGraphics, s1, wordLength / 2, 140, 157, 126, 103);
            }
        }
        if (entity instanceof EntityFishBase) {
            var s1 = entity.getName();
            guiGraphics.pose().scale(1.5F, 1.5F, 1.5F);
            printStringXY(guiGraphics, entity.getName(), (-this.font.width(s1) / 2) + 65, 60, 66, 48, 36);
        }
        if (entity instanceof EntityQuagga) {
            var s1 = entity.getName();
            guiGraphics.pose().scale(1.5F, 1.5F, 1.5F);
            printStringXY(guiGraphics, entity.getName(), (-this.font.width(s1) / 2) + 65, 60, 66, 48, 36);
        }
    }

    private void renderFirstPageRight(GuiGraphics guiGraphics, LivingEntity entity) {
        if (entity instanceof EntityPrehistoric) {
            EntityPrehistoric dino = (EntityPrehistoric) entity;
            {

                float scale = 1.75F;
                guiGraphics.pose().pushPose();
                guiGraphics.pose().translate(1F, 0, 0);
                guiGraphics.pose().scale(scale, scale, scale);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                guiGraphics.blit(moods, 160, 7, dino.getMoodFace().uv, 10, 16, 15);
                guiGraphics.pose().popPose();
            }
            {
                float scale = 0.75F;
                guiGraphics.pose().pushPose();
                guiGraphics.pose().scale(scale, scale, scale);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                guiGraphics.blit(moods, 290, 60, 0, 0, 206, 9);
                guiGraphics.pose().popPose();
            }
            {
                guiGraphics.pose().pushPose();
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                guiGraphics.blit(moods, 293 - dino.getScaledMood(), 43, 0, 26, 4, 10);
                guiGraphics.pose().popPose();
            }
            var scaledResolution = minecraft.getWindow();
            final int width = scaledResolution.getGuiScaledWidth();
            final int height = scaledResolution.getGuiScaledHeight();
            final int mouseX = (int) ((minecraft.mouseHandler.xpos() * width / minecraft.getWindow().getScreenWidth()) - guiLeft);
            final int mouseY = (int) ((height - minecraft.mouseHandler.ypos() * height / minecraft.getWindow().getScreenHeight() - 1) - guiTop);
            {

                int x = 218;
                int y = 40;
                if (mouseX > x && mouseX < x + 154) {
                    if (mouseY > y && mouseY < y + 13) {
                        List<Component> text = new ArrayList<>();
                        text.add(Component.translatable("pedia.moodstatus").append(" " + dino.getMoodFace().color + dino.getMood()));
                        guiGraphics.pose().pushPose();
                        guiGraphics.renderTooltip(font, text, Optional.empty(), mouseX, mouseY);
                        guiGraphics.pose().popPose();
                    }
                }
            }
            {
                int x = 280;
                int y = 10;
                if (mouseX > x && mouseX < x + 28) {
                    if (mouseY > y && mouseY < y + 28) {
                        List<Component> text = new ArrayList<>();
                        text.add(Component.translatable("pedia." + dino.getMoodFace().toString().toLowerCase()).withStyle(dino.getMoodFace().color));
                        text.add(Component.translatable("pedia." + dino.getMoodFace().toString().toLowerCase() + ".desc").withStyle(ChatFormatting.GRAY));
                        guiGraphics.pose().pushPose();
                        guiGraphics.renderTooltip(font, text, Optional.empty(), mouseX, mouseY);
                        guiGraphics.pose().popPose();
                    }
                }

                Map<ItemStack, Integer> foodMap = FoodMappings.INSTANCE.getFoodRenderList(dino.type.diet);
                List<ItemStack> keys = Collections.list(Collections.enumeration(foodMap.keySet()));
                List<ItemStack> displayedKeys = new ArrayList<ItemStack>();
                keys.sort(this.sorter);
                ItemStack[] keyArray = keys.toArray(new ItemStack[0]);
                for (ItemStack item : keyArray) {
                    if (!item.isEmpty() && shouldShowItem(item, displayedKeys)) {
                        if (items < 64) {
                            addMiniItem(guiGraphics, item);
                            displayedKeys.add(item);
                        }
                    }
                }
            }
        }
    }

    private boolean shouldShowItem(ItemStack item, List<ItemStack> keys) {
        for (ItemStack stack : keys) {
            if (ItemStack.isSameItemSameComponents(stack, item)) {
                return false;
            }
        }
        return true;
    }

    public void renderSecondPage(LivingEntity entity) {

    }

    protected void drawGuiContainerBackgroundLayer(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        int k = (this.width - this.imageWidth) / 2;
        int l = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(background_image, k, l, 0, 0, this.imageWidth, this.imageHeight, 391, 391);
        if (bookPages == 0) {
            guiGraphics.pose().pushPose();
            if (Revival.PEDIA_OBJECT instanceof EntityDinosaurEgg) {
                renderEgg(guiGraphics, k + 100, l + 80, 150, 0, 0, (EntityDinosaurEgg) Revival.PEDIA_OBJECT);
            } else if (Revival.PEDIA_OBJECT instanceof LivingEntity) {
                if (Revival.PEDIA_OBJECT instanceof EntityPrehistoric) {
                    renderDinosaur(guiGraphics, k + 100, l + 80 - ((EntityPrehistoric) Revival.PEDIA_OBJECT).pediaY, Math.round(2 * ((EntityPrehistoric) Revival.PEDIA_OBJECT).pediaScale), 0, (LivingEntity) Revival.PEDIA_OBJECT);
                } else {
                    if (Revival.PEDIA_OBJECT instanceof AbstractHorse) {
                        renderDinosaur(guiGraphics, k + 100, l + 80, 60, 0, (LivingEntity) Revival.PEDIA_OBJECT);
                    } else {
                        renderDinosaur(guiGraphics, k + 100, l + 80, 80, 0, (LivingEntity) Revival.PEDIA_OBJECT);
                    }
                }
            }

            guiGraphics.pose().popPose();
        }
    }

    public void addButtonByPage(int page) {
        int centerX = (this.width - this.imageWidth) / 2;
        int centerY = (this.height - this.imageHeight) / 2;

        if (page == 0) {
            this.addRenderableWidget(this.buttonIcon = new ButtonDinopedia(2, centerX + 35, centerY + 55, 0, this::triggerButtons));
            this.addRenderableWidget(this.buttonIcon = new ButtonDinopedia(3, centerX + 75, centerY + 55, 2, this::triggerButtons));
            this.addRenderableWidget(this.buttonIcon = new ButtonDinopedia(4, centerX + 115, centerY + 55, 4, this::triggerButtons));
            this.addRenderableWidget(this.buttonIcon = new ButtonDinopedia(5, centerX + 55, centerY + 95, 6, this::triggerButtons));
            this.addRenderableWidget(this.buttonIcon = new ButtonDinopedia(6, centerX + 95, centerY + 95, 8, this::triggerButtons));
        }
    }

    public void triggerButtons(ButtonDinopedia button) {
        if (button.id == 0 && bookPages < bookPagesTotal) {
            bookPages += 1;
        } else if (button.id == 1 && bookPages > 0) {
            bookPages -= 1;
        }

        switch (button.id) {
            case 2:
                this.bookPages = 1;
                break;

            case 3:
                this.bookPages = 2;
                break;
        }

        this.rebuildWidgets();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    public class FoodSorter implements Comparator<ItemStack> {
        @Override
        public int compare(ItemStack stack1, ItemStack stack2) {
            int stackId1 = Item.getId(stack1.getItem());
            int stackId2 = Item.getId(stack2.getItem());
            if (stackId1 == stackId2) {
                return Double.compare(stack1.getDamageValue(), stack2.getDamageValue());
            } else {
                return Integer.compare(stackId1, stackId2);
            }
        }
    }
}
