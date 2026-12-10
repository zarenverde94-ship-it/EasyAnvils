package com.custom;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Iterator;

public class EasyAnvil extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();

        if (!getConfig().getBoolean("enabled", true)) {
            getLogger().info("EasyAnvil is disabled in config.yml.");
            return;
        }

        removeVanillaAnvilRecipe();
        addEasyAnvilRecipe();
    }

    private void removeVanillaAnvilRecipe() {
        Iterator<Recipe> it = Bukkit.recipeIterator();
        while (it.hasNext()) {
            Recipe recipe = it.next();
            if (recipe != null && recipe.getResult().getType() == Material.ANVIL) {
                it.remove();
            }
        }
    }

    private void addEasyAnvilRecipe() {
        String matName = getConfig().getString("ingredient", "IRON_INGOT").toUpperCase();
        Material material = Material.matchMaterial(matName);

        if (material == null) {
            getLogger().warning("Invalid material '" + matName + "' in config.yml! Defaulting to IRON_INGOT.");
            material = Material.IRON_INGOT;
        }

        int amount = getConfig().getInt("result-amount", 1);
        ItemStack anvil = new ItemStack(Material.ANVIL, amount);
        NamespacedKey key = new NamespacedKey(this, "easy_anvil");
        ShapedRecipe recipe = new ShapedRecipe(key, anvil);

        recipe.shape("III");
        recipe.setIngredient('I', material);

        Bukkit.addRecipe(recipe);
        getLogger().info("EasyAnvil enabled! Anvils now cost 3x " + material.name() + ".");
    }
}
