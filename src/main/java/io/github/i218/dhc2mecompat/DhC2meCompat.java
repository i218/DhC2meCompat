package io.github.i218.dhc2mecompat;

import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(DhC2meCompat.MOD_ID)
public final class DhC2meCompat {
    public static final String MOD_ID = "dh_c2me_compat";
    public static final String NAME = "Distant Horizons C2ME Compatibility";
    static final String VISITOR = "com.seibel.distanthorizons.common.wrappers.worldGeneration.roughSurface.height.DhRoughSurfaceDensitySampler$DhCacheVisitor_neoforge";
    static final String BLENDING_AWARE = "com.ishland.c2me.opts.dfc.common.ducks.IBlendingAwareVisitor";
    private static final Logger LOG = LoggerFactory.getLogger(NAME);

    public DhC2meCompat() {
        NeoForge.EVENT_BUS.addListener(DhC2meCompat::onServerAboutToStart);
    }

    /** Reports in the log whether DH's cache visitor got the C2ME interface. */
    private static void onServerAboutToStart(ServerAboutToStartEvent event) {
        ModList mods = ModList.get();
        if (!mods.isLoaded("distanthorizons") || !mods.isLoaded("c2me_opts_dfc")) {
            LOG.info("Nothing to do: needs both Distant Horizons and C2ME (density function compiler)");
            return;
        }
        ClassLoader loader = DhC2meCompat.class.getClassLoader();
        try {
            Class<?> visitor = Class.forName(VISITOR, false, loader);
            Class<?> blendingAware = Class.forName(BLENDING_AWARE, false, loader);
            if (blendingAware.isAssignableFrom(visitor)) {
                LOG.info("Rough surface cache of Distant Horizons enabled with C2ME");
            } else {
                LOG.error("Fix NOT applied: {} was not patched. Distant Horizons will sample the rough"
                        + " surface without its cache; please report it.", VISITOR);
            }
        } catch (ClassNotFoundException | LinkageError e) {
            LOG.error("Fix NOT applied: this version of Distant Horizons or C2ME is not supported ({})", e.toString());
        }
    }
}
