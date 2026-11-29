package net.quedoom.quet.datagen.lang;

import net.darkhax.pricklemc.common.api.annotations.Value;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.painting.PaintingVariant;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.FlowingFluid;
import net.quedoom.quet.datagen.advancement.QTAdvancement;
import net.quedoom.quet.fluid.CompleteFluid;
import net.quedoom.quet.init.ModRegistrator;
import net.quedoom.quet.misc.LocalizedGetPath;
import net.quedoom.quet.misc.QueTObjectStorage;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Objects;

public record QTTranslationBuilder(FabricLanguageProvider.TranslationBuilder builder, String namespace) implements LocalizedGetPath {
    public static boolean SHOULD_AUTO_TRANSLATE_BY_DEFAULT = false;

    public static QTTranslationBuilder of(FabricLanguageProvider.TranslationBuilder builder, String namespace) {
        return new QTTranslationBuilder(builder, namespace);
    }

    private ModRegistrator registrator() {
        return new ModRegistrator(namespace);
    }

    public void auto(Block block) {
        String snakeCase = getPath(block);
        this.builder.add(block, snakeToTitleCase(snakeCase));
    }
    public void auto(Item item) {
        String snakeCase = getPath(item);
        this.builder.add(item, snakeToTitleCase(snakeCase));
    }
    public void auto(EntityType<?> entity) {
        Identifier key = EntityType.getKey(entity);
        String snakeCase = key.getPath();
        this.builder.add(entity, snakeToTitleCase(snakeCase));
    }
    public void auto(TagKey<?> tag) {
        String translateLeft = tag.getTranslationKey();
        String snakeCase = getPath(tag);
        this.builder.add(translateLeft, snakeToTitleCase(snakeCase));
    }

    public void auto(ResourceKey<CreativeModeTab> tab) {
        String translateLeft =  "creativeModeTab." + namespace + '.' + tab.identifier().getPath();
        this.builder.add(translateLeft, snakeToTitleCase(tab.identifier().getPath()));
    }

    public void auto(CompleteFluid fluid) {
        String name = fluid.name();

        this.builder.add(registrator().translationString("fluid", name), snakeToTitleCase(name));
        this.builder.add(registrator().translationString("block", name), snakeToTitleCase(name));
        this.builder.add(registrator().translationString("item", name + "_bucket"), snakeToTitleCase(name));
    }

    public void auto(QTAdvancement advancement) {
        ModRegistrator registrator = new ModRegistrator(namespace);
        AdvancementHolder holder = advancement.holder();
        String pathName = getLastPartOfPath(getLastPartOfPath(holder.id().getPath()));
        String translateLeftTitle = registrator.translationString("advancementTitle", pathName);
        String translateLeftDescription = registrator.translationString("advancementDescription", pathName);
        this.builder.add(translateLeftTitle, Objects.requireNonNullElseGet(advancement.translatedName, () -> snakeToTitleCase(getLastPartOfPath(pathName))));
        this.builder.add(translateLeftDescription, Objects.requireNonNullElseGet(advancement.translatedDescription, () -> "Auto translated description for " + snakeToTitleCase(getLastPartOfPath(pathName)) + ". Please add a translation!"));
    }

    public void autoTranslateAllAdvancements() {
        ModRegistrator registrator = new ModRegistrator(namespace);
        List<QTAdvancement> qtAdvancements = QueTObjectStorage.advancements();
        registrator.LOGGER.info("List: {}", qtAdvancements);
        if (qtAdvancements.isEmpty())
            registrator.LOGGER.info("No advancements generated for {}", QTTranslationBuilder.snakeToTitleCase(namespace));
        for (QTAdvancement qtAdvancement : qtAdvancements) {
            auto(qtAdvancement);
        }
    }


    public void addEffect(String name, String title, String description) {
        String translateLeft = "effect." + namespace + '.' + name;
        this.builder.add(translateLeft, title);
        this.builder.add(translateLeft, description);
    }

    public void addDisc(SoundEvent event, String title, String desc) {
        this.builder.add(event.location().toLanguageKey("jukebox_song"), title);
        this.builder.add(event.location().toLanguageKey("jukebox_song", "desc"), desc);
    }

    public void auto(Holder.Reference<Potion> potion) {
        add(potion, snakeToTitleCase(potion.key().identifier().getPath()));
    }

    public void add(Holder.Reference<Potion> potion, String translation) {
        builder.add(potion.key().identifier(), translation);
    }

    public void auto(DamageSource source) {
        add(source, snakeToTitleCase(source.type().deathMessageType().getSerializedName()));
    }

    public void add(DamageSource source, String translation) {
        builder.add(source.type().deathMessageType().getSerializedName(), translation);
    }

    /**
     * Auto translates all items set to be auto translated. <br>
     * You can add items to the list by appending true while registering items. <br>
     * <strong>Is automatically called if you extend {@link QueTLanguageProvider}</strong> <br>
     * Example: register("name", true);
     */
    public void autotranslateInStorage() {
        List<Item> items = QueTObjectStorage.autotranslateItems();
        List<Block> blocks = QueTObjectStorage.autotranslateBlocks();
        if (items.isEmpty()) {
            new ModRegistrator(namespace).logInfo("No Items set to be auto translated in " + QTTranslationBuilder.snakeToTitleCase(namespace + ". Skipping!"));
        } else {
            for (Item item : items) {
                auto(item);
            }
        }
        if (blocks.isEmpty()) {
            new ModRegistrator(namespace).logInfo("No Blocks set to be auto translated in " + QTTranslationBuilder.snakeToTitleCase(namespace) + ". Skipping!");
        } else {
            for (Block block : blocks ) {
                auto(block);
            }
        }
    }

    public void autoTranslatePrickleConfigs(String customNamespace, Class<?> configClass) {
        for (Field field : configClass.getDeclaredFields()) {
            Value meta = field.getAnnotation(Value.class);
            if (meta == null) continue;
            builder.add("options." + customNamespace + '.' + field.getName(), QTTranslationBuilder.snakeToTitleCase(field.getName()));
        }
        builder.add("options." + customNamespace, snakeToTitleCase(customNamespace + "_options"));
    }

    public void autoTranslatePrickleConfigs(Class<?> configClass) {
        autoTranslatePrickleConfigs(namespace, configClass);
    }

    public void translateAllTabs() {
        List<ResourceKey<CreativeModeTab>> tabs = QueTObjectStorage.getTabs();
        if (tabs.isEmpty()) {
            new ModRegistrator(namespace).logInfo("No tabs registered in " + QTTranslationBuilder.snakeToTitleCase(namespace) + ". Skipping!");
            return;
        }
        for (ResourceKey<CreativeModeTab> tab : tabs) {
            auto(tab);
        }
    }

    public void addTooltip(Item item, String translation) {
        this.builder.add("tooltip." + namespace + getPath(item), translation);
    }

    public void addPaintingTitle(ResourceKey<PaintingVariant> key, String translation) {
        this.builder.add(key.identifier().toLanguageKey("painting", "title"), translation);
    }
    public void addPaintingAuthor(ResourceKey<PaintingVariant> key, String translation) {
        this.builder.add(key.identifier().toLanguageKey("painting", "author"), translation);
    }
    public void addPainting(ResourceKey<PaintingVariant> key, String title, String author) {
        addPaintingTitle(key, title);
        addPaintingAuthor(key, author);
    }

    public void addStat(String name, String translation) {
        this.builder.add(Identifier.fromNamespaceAndPath(namespace, name).toLanguageKey("stat"), translation);
    }

    /**
     * Takes a string (snake_case) and makes it Title Case
     * @param snakeCase The string to make Title Case (example_string)
     * @return The Title Case version of the parameter
     */
    public static String snakeToTitleCase(String snakeCase) {
        String replaceDashes = snakeCase.replace('-', ' ');
        String replaceUnderscores = replaceDashes.replace('_', ' ');
        String[] words = replaceUnderscores.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }
        return result.toString().trim();
    }

    public static String getLastPartOfPath(String path) {
        int end = path.length();
        while (end > 0 && path.charAt(end - 1) == '/') {
            end--;
        }
        int start = path.lastIndexOf('/', end - 1) + 1;
        return path.substring(start, end);
    }

}