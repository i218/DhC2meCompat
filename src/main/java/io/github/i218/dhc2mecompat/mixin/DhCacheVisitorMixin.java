package io.github.i218.dhc2mecompat.mixin;

import com.ishland.c2me.opts.dfc.common.ducks.IBlendingAwareVisitor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/**
 * Lets the rough surface cache of Distant Horizons see the uncompiled density functions.
 * <p>
 * DH builds its cache by running this visitor over the noise router and wrapping every cache
 * marker in its own {@code DhCachedFunction}. With C2ME the router holds compiled functions, and
 * {@code CompiledDensityFunction.mapAll} feeds the visited arguments back into the compiled class,
 * whose constructor casts each marker to C2ME's {@code IFastCacheLike}. DH's wrapper is not one, so
 * the cast fails and DH falls back to sampling without its cache.
 * <p>
 * A visitor that reports blending as enabled is given C2ME's own fallback instead: the original,
 * uncompiled function, visited in the vanilla way. DH then builds the same cache it builds without
 * C2ME. Nothing else in C2ME changes: world generation keeps using the compiled functions.
 */
@Pseudo
@Mixin(targets = "com.seibel.distanthorizons.common.wrappers.worldGeneration.roughSurface.height.DhRoughSurfaceDensitySampler$DhCacheVisitor_neoforge")
public abstract class DhCacheVisitorMixin implements IBlendingAwareVisitor {
    @Override
    public boolean c2me$isBlendingEnabled() {
        return true;
    }
}
