package com.github.gtnewhorizons.townyrec.persistence;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldSavedData;

import com.github.gtnewhorizons.townyrec.manager.TownyManager;

public class DataManager extends WorldSavedData {

    public static final String NAME = "townyrec_data";

    private static DataManager instance;

    public DataManager(String name) {
        super(name);
    }

    public static DataManager getOrCreate(World world) {
        if (instance == null) {
            instance = (DataManager) world.loadItemData(DataManager.class, NAME);
            if (instance == null) {
                instance = new DataManager(NAME);
                world.setItemData(NAME, instance);
            }
        }
        return instance;
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
    }

    @Override
    public void writeToNBT(NBTTagCompound nbt) {
    }

    public void saveData() {
        this.markDirty();
    }

    public void loadData() {
    }
}
