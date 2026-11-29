package net.quedoom.quet.init;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ModRegistrator {
    private final String NAMESPACE;
    public final Logger LOGGER;

    public ModRegistrator(@NonNull String namespace) {
        this.NAMESPACE = namespace;
        this.LOGGER = LoggerFactory.getLogger(namespace);
    }

    public String namespace() {
        return NAMESPACE;
    }

    public Identifier of(String path) {
        return Identifier.fromNamespaceAndPath(namespace(), path);
    }

    public  Component translatable(String prefix, String suffix) {
        return Component.translatable(translationString(prefix, suffix));
    }
    public  Component translatable(String prefix, String suffix, String... suffixes) {
        return Component.translatable(translationString(prefix, suffix, suffixes));
    }

    public  String translationString(String prefix, String suffix) {
        return prefix + '.' + namespace() + '.' + suffix;
    }
    public  String translationString(String prefix, String suffix, String... suffixes) {
        StringBuilder builder = new StringBuilder(translationString(prefix, suffix));
        for (String string : suffixes) {
            builder.append(".").append(string);
        }
        return builder.toString();
    }

    public void logInfo(String toLog) {
        LOGGER.info(toLog);
    }
}
