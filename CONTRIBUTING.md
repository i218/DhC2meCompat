# Contributing

Thanks for your interest. This mod does one thing: it lets the rough surface cache of Distant
Horizons work when C2ME compiles the density functions. Changes that keep it that small are the
easiest to accept.

## Reporting a problem

Open an issue and include:

- the versions of NeoForge, Distant Horizons, C2ME and this mod;
- other mods that change world generation or density functions;
- whether it happens on a dedicated server or in single player;
- the line this mod writes to the log at server start (`Rough surface cache of Distant Horizons
  enabled with C2ME` or `Fix NOT applied ...`);
- `logs/latest.log`, or a crash report, from the side where the problem shows.

Problems that also happen without this mod belong to
[Distant Horizons](https://gitlab.com/distant-horizons-team/distant-horizons/-/issues) or
[C2ME](https://github.com/RelativityMC/C2ME-fabric/issues).

## Building

Java 21 is required.

```
./gradlew build
```

The jar is written to `build/libs/`. `src/stubs` holds a compile-only copy of the C2ME interface
the mixin names; it is not packaged.

## Pull requests

- Keep a pull request to one change, and describe what it fixes and how you tested it.
- Test on a dedicated server with Distant Horizons and C2ME: check the log line above, and that
  `/dh pregen` runs without `Failed to create cached rough sampler`.
- Commit messages follow [Conventional Commits](https://www.conventionalcommits.org/)
  (`fix: ...`, `feat: ...`, `docs: ...`).
- Add an entry to `CHANGELOG.md` under an `Unreleased` heading.
- The mod has no content, no packets and no hard dependencies; please keep it that way.

## License

By contributing, you agree that your contribution is licensed under the
[BSD 3-Clause License](LICENSE) of this project.
