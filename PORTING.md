The shipped content manifest was compared with the original 1.5.0 CurseForge JAR
(547 assets/data files, no missing entries, no binary changes to PNG or OGG resources).
The NeoForge runtime check (source in qa/PortQA.java, separate test-only mod) checked
registered item types, all 21 gun definitions, ammunition references,
52 workstation recipes and non-empty ingredients, 11 component-bearing variants,
and a save/load round trip for gun ammo, visual state and a dyed attachment.
No test code or dependency JAR is bundled in the release binary.

The in-game check also reloaded the Heavy Assault Rifle with the addon ammo through
the CGM network path (0 to 30), fired a shot (30 to 29), and rendered the creative
tab (52 stacks, including variants). The run used an integrated single-player
server, not a separately hosted dedicated server. See qa/results.txt.
