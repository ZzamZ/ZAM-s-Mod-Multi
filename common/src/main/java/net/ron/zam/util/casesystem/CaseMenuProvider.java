package net.ron.zam.util.casesystem;

import net.minecraft.world.MenuProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.ron.zam.common.gui.cases.CaseMenu;

public record CaseMenuProvider(CaseEntry entry, Component title) implements MenuProvider {

    @Override
    public Component getDisplayName() {
        return title;
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new CaseMenu(id, inventory, player, entry);
    }
}
