package net.quedoom.quet.api.rrv;

import cc.cassian.rrv.api.recipe.ReliableClientRecipe;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import net.minecraft.resources.Identifier;

public abstract class ReliableClientRecipeWithoutTransfer implements ReliableClientRecipe {
    private final Identifier identifier;
    private final ReliableClientRecipeType type;
    @Deprecated
    public ReliableClientRecipeWithoutTransfer(Identifier identifier, ReliableClientRecipeType type) {
        this.identifier = identifier;
        this.type = type;
    }
    @Override
    public boolean supportsItemTransfer() {
        return false;
    }

    @Override
    public ReliableClientRecipeType getType() {
        return type;
    }

    @Override
    public Identifier getId() {
        return identifier;
    };
}
