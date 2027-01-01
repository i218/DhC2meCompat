# Distant Horizons C2ME Compatibility

A tiny NeoForge 1.21.1 mod that keeps the cached rough surface sampler of
[Distant Horizons](https://gitlab.com/distant-horizons-team/distant-horizons) working when
[C2ME](https://github.com/RelativityMC/C2ME-fabric) compiles the world generator's density functions.

Without it, Distant Horizons logs this once per world when C2ME is installed and then samples
the rough surface without its cache:

```
[DistantHorizons-LOD World Gen - Rough Surface Sampler/]: Failed to create cached rough sampler, falling back to slower uncached version.
java.lang.ClassCastException: class ...DhRoughSurfaceDensitySampler$DhCachedFunction_neoforge cannot be cast to class ...IFastCacheLike
	at DfcCompiled_0.<init>(Unknown Source)
	at ...CompiledDensityFunction.mapAll(CompiledDensityFunction.java:99)
	at ...DhRoughSurfaceDensitySampler_neoforge.createThreadLocal(...)
```

## The cause

Distant Horizons builds its rough surface cache by visiting the noise router with
`DensityFunction.mapAll` and wrapping every cache marker in its own `DhCachedFunction`.

C2ME's density function compiler (`c2me_opts_dfc`) replaces the router's functions with compiled
classes. `CompiledDensityFunction.mapAll` hands the visited arguments back to the compiled
class, whose constructor casts each cache marker to C2ME's `IFastCacheLike`. DH's wrapper is not
one, so the cast fails and DH gives up on the cache.

## The fix

C2ME already has a path for visitors that need the vanilla tree: when the visitor implements
`IBlendingAwareVisitor` and reports blending as enabled, `mapAll` visits the original, uncompiled
function instead. The mod adds that interface to DH's cache visitor with one mixin. DH then builds
the same cache it builds without C2ME.

Only DH's rough surface sampler sees the uncompiled functions. Minecraft's own world generation
keeps using C2ME's compiled code.

At server start the log shows whether the fix reached DH:

```
[Distant Horizons C2ME Compatibility/]: Rough surface cache of Distant Horizons enabled with C2ME
```

If a future DH or C2ME version renames the classes involved, the mod logs an error instead of
crashing.

## Installation

Install it next to Distant Horizons and C2ME, wherever both run:

| Setup | Install on |
|---|---|
| Dedicated server with C2ME | the server |
| Single player with C2ME | the client |

Both mods are optional dependencies: without either of them this mod does nothing. It adds no
blocks, items, packets or registry entries, and its `displayTest` is `IGNORE_ALL_VERSION`, so
clients and servers do not need to match.

## Tested

NeoForge 21.1.269, Distant Horizons 3.5.0, C2ME 0.4.0-alpha.0.124, on a dedicated server with a
modpack of 84 other mods. Each run created a fresh world (same seed) and ran
`/dh pregen start minecraft:overworld 20000 20000 64` with `generatorPlan = "SURFACE_ONLY"`, so
only DH's rough surface generator worked. The server was limited to four logical CPUs at a fixed
CPU cap. Three runs per setup, mean ± standard deviation:

| Setup | Rough sampler | Pregen time | CPU time |
|---|---|---|---|
| DH without C2ME | cached | 167.3 ± 3.1 s | 472 ± 4 s |
| DH + C2ME | uncached (fallback) | 155.3 ± 1.5 s | 464 ± 7 s |
| DH + C2ME + this mod | cached | **126.0 ± 1.0 s** | **410 ± 4 s** |

With the mod the pregen finished 19 % sooner and used 12 % less CPU time than with C2ME alone.
Memory use did not change.

The LOD data was compared section by section. Of the 1439 sections in the pregen area, 57 already
differ between repeated runs of the same setup. Every other section is byte-identical in all three
setups, so the mod does not change the generated terrain.

## Building

```
./gradlew build
```

The jar is written to `build/libs/`. `src/stubs` holds a compile-only copy of the one C2ME
interface the mixin names; it is not packaged.

## License

Copyright (c) 2026, Distant Horizons C2ME Compatibility contributors — [https://github.com/i218/DhC2meCompat](https://github.com/i218/DhC2meCompat)

All rights reserved.

BSD 3-Clause, see [LICENSE](LICENSE).
