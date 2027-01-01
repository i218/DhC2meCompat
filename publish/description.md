

## License

Copyright (c) 2026, Distant Horizons C2ME Compatibility contributors — [https://github.com/i218/DhC2meCompat](https://github.com/i218/DhC2meCompat)

All rights reserved.

Licensed under the [BSD 3-Clause License](https://github.com/i218/DhC2meCompat/blob/main/LICENSE).

<!-- Draft listing text for Modrinth and CurseForge. Not published yet. -->

# Distant Horizons C2ME Compatibility

Lets **Distant Horizons** keep its rough surface cache when **C2ME** is installed, so distant
terrain is generated faster.

With C2ME, Distant Horizons logs `Failed to create cached rough sampler, falling back to slower
uncached version` and generates the rough surface without its cache. This mod fixes that with a
single mixin and does nothing else.

## Why it happens

C2ME compiles the world generator's density functions. Distant Horizons builds its cache by
walking those functions and wrapping their cache markers; C2ME's compiled code expects its own
cache type there, the cast fails, and DH gives up on the cache. This mod tells C2ME to show DH the
original, uncompiled functions, which C2ME already supports. Minecraft's own world generation
keeps using C2ME's compiled code.

## Measured

Dedicated server, fresh world, `/dh pregen` of a 64-chunk radius with the rough surface generator
only, three runs each:

| Setup | Pregen time | CPU time |
|---|---|---|
| Distant Horizons + C2ME | 155 s | 464 s |
| Distant Horizons + C2ME + this mod | **126 s** | **410 s** |

The generated LOD data is the same as without C2ME.

## Details

- NeoForge 1.21.1. Tested with Distant Horizons 3.5.0 and C2ME 0.4.0-alpha.0.124.
- Install wherever both Distant Horizons and C2ME run: the server for a dedicated server, the
  client for single player.
- Without either mod it does nothing. No content, no packets: clients and servers do not need to
  match.
- Logs one line at server start saying whether the fix was applied.

Source and issues: https://github.com/i218/DhC2meCompat · License: BSD-3-Clause

<!--
Listing fields:
  Name: Distant Horizons C2ME Compatibility
  Slug: dh-c2me-compat
  Summary (Modrinth, <=256 chars): Keeps the rough surface cache of Distant Horizons working with C2ME, so distant terrain generates faster.
  Categories: Optimization, Utility (compatibility)
  Environment: server optional, client optional (wherever Distant Horizons and C2ME run)
  Loader: NeoForge · Game version: 1.21.1
  Dependencies: Distant Horizons (optional), C2ME (optional)
  License: BSD-3-Clause
-->
