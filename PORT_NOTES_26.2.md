# 26.2 Peaceful rewrite notes

This build changes strategy from trying to catch one saved-entity load hook to
rewriting the Peaceful rule in two layers:

1. `EntityType#isAllowedInPeaceful()` is allowed to return true so Minecraft can
   create saved entity objects from NBT during world/relog load.
2. `ServerLevel` entity-add methods then enforce Peaceful using the actual entity
   instance:
   - if difficulty is Peaceful and the entity category is `MONSTER`, unnamed
     entities are rejected;
   - custom-named monster entities are allowed to exist.

This means vanilla Peaceful should still block general hostile spawning, but
already-saved/nametagged hostile mobs should survive relogging.


## Peaceful cleanup gate

Added a Mob tick/checkDespawn cleanup path that immediately discards unnamed Monster entities while the level difficulty is Peaceful. This keeps the working reload bypass for custom-named saved mobs, while preventing newly spawned or unnamed hostile mobs from persisting.
