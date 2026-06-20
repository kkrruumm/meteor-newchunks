/*
 * contains the newchunks module, originally from meteor rejects
 * (https://github.com/AntiCope/meteor-rejects), licensed under GPL-3.0
 */

package newchunks;

import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NewChunksAddon extends MeteorAddon {
    public static final Logger LOG = LoggerFactory.getLogger("NewChunks");
    public static final Category CATEGORY = new Category("New Chunks", Items.GRASS_BLOCK.getDefaultInstance());

    @Override
    public void onInitialize() {
        LOG.info("Initializing NewChunks addon");

        Modules.get().add(new NewChunks());
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(CATEGORY);
    }

    @Override
    public String getPackage() {
        return "newchunks";
    }

    // no getRepo() / getWebsite() override: with getRepo() returning null (the default),
    // meteors addon update checker has no repository to query, so this addon will never
    // attempt to auto-update
}
