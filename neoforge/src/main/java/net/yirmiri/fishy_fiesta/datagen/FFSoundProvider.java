package net.yirmiri.fishy_fiesta.datagen;

import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.SoundDefinition;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.util.AutoDiscoverSound;
import net.yirmiri.fishy_fiesta.core.registry.FFSounds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class FFSoundProvider extends SoundDefinitionsProvider {
    final ResourceManager manager;
    final List<ResourceLocation> discoveredSounds;

    protected FFSoundProvider(PackOutput output, ExistingFileHelper helper, ResourceManager manager) {
        super(output, FishyFiesta.MOD_ID, helper);
        this.manager = manager;
        this.discoveredSounds = discoverAllSounds();
    }

    @Override
    public void registerSounds() {
        add(FFSounds.MISC, "entity/zeus",
                "bleh",
                "collect",
                "dox",
                "dox2",
                "dox3",
                "dox4",
                "funny",
                "gulp",
                "help",
                "nah",
                "sand",
                "scp",
                "sukuna",
                "whats_going_on",
                "rot",
                "bedrock",
                "fishy",
                "misc1"
        );
        add(FFSounds.RARE, "entity/zeus",
                "claude",
                "hey_robert",
                "jackpot",
                "mojo",
                "nisha",
                "baldur",
                "warn",
                "drdog",
                "dontevenjokelad"
        );

        //BLOCKS
        add(FFSounds.PINEAPPLE_SMACK, "block/pineapple", "smack");

        //why
        addSound(
                FFSounds.MESSAGE_BOTTLE_DEPOSIT,
                SoundDefinition.definition()
                        .subtitle("sounds.frontiers.bottled_message.splash")
                        .with(
                                SoundDefinition.Sound.sound(
                                        ResourceLocation.withDefaultNamespace("random/splash"),
                                        SoundDefinition.SoundType.SOUND
                                )
                )
        );

        add(FFSounds.CRATE_OPEN, "block/crate/misc", "open1");

        add(FFSounds.ILMENITE_BREAK, "block/ilmenite", "break1", "break2", "break3", "break4");
        add(FFSounds.ILMENITE_PLACE, "block/ilmenite", "break1", "break2", "break3", "break4");
        add(FFSounds.ILMENITE_STEP, "block/ilmenite", "step1", "step2", "step3", "step4");
        add(FFSounds.ILMENITE_HIT, "block/ilmenite", "step1", "step2", "step3", "step4");
        add(FFSounds.ILMENITE_FALL, "block/ilmenite", "break1", "break2", "break3", "break4");

        add(FFSounds.ILMENITE_NOTE, "block/ilmenite/misc", "note");
        add(FFSounds.VALVE_TURN, "block/ilmenite/misc", "valve_turn");
        add(FFSounds.ARMOR_EQUIP_ILMENITE, "misc/armor", "ilmenite1", "ilmenite2", "ilmenite3", "ilmenite4");

        add(FFSounds.PUFFER_BLOCK_BREAK, "block/puffer_block", "break1", "break2", "break3", "break4");
        add(FFSounds.PUFFER_BLOCK_PLACE, "block/puffer_block", "place1", "place2", "place3");
        add(FFSounds.PUFFER_BLOCK_STEP, "block/puffer_block", "step1");
        add(FFSounds.PUFFER_BLOCK_HIT, "block/puffer_block", "hit1", "hit2", "hit3");
        add(FFSounds.PUFFER_BLOCK_FALL, "block/puffer_block", "step1");

        add(FFSounds.PUFFER_BLOCK_BURP, "block/puffer_block/misc", "burp1");

        add(FFSounds.SUCCESS, "misc/joke", "success");

        add(FFSounds.SOFT_ROCK_BREAK, "block/soft_rock", "place1", "place2", "place3");
        add(FFSounds.SOFT_ROCK_PLACE, "block/soft_rock", "place1", "place2", "place3");
        add(FFSounds.SOFT_ROCK_STEP, "block/soft_rock", "hit1", "hit2", "hit3");
        add(FFSounds.SOFT_ROCK_HIT, "block/soft_rock", "hit1", "hit2", "hit3");
        add(FFSounds.SOFT_ROCK_FALL, "block/soft_rock", "hit1", "hit2", "hit3");

        add(FFSounds.ILMENITE_CHAIN_BREAK, "block/ilmenite_chain", "break1", "break2", "break3", "break4");
        add(FFSounds.ILMENITE_CHAIN_PLACE, "block/ilmenite_chain", "break1", "break2", "break3", "break4");
        add(FFSounds.ILMENITE_CHAIN_STEP, "block/ilmenite_chain", "step1", "step2", "step3", "step4");
        add(FFSounds.ILMENITE_CHAIN_HIT, "block/ilmenite_chain", "step1", "step2", "step3", "step4");
        add(FFSounds.ILMENITE_CHAIN_FALL, "block/ilmenite_chain", "break1", "break2", "break3", "break4");

        add(FFSounds.MUSIC_BRINELANDS, "music/biome", "siren");
        add(FFSounds.AMBIENCE_SIREN, "music/jukebox", "siren_mono");

        add(FFSounds.MUSIC_DEEP_END, "music/biome", "arrhythmia");
        add(FFSounds.AMBIENCE_ARRHYTHMIA, "music/jukebox", "arrhythmia_mono");

        add(FFSounds.CHA, "music/jukebox", "cha");
        add(FFSounds.PROPEL, "music/jukebox", "propel");
        add(FFSounds.PUFFER, "music/jukebox", "puffer");

        registerAllDiscoverables();
    }

    // made by uhh Zeus --Zeus
    @SuppressWarnings("unchecked")
    public void registerAllDiscoverables() {
        for (var field : FFSounds.class.getDeclaredFields()) {
            if (!field.isAnnotationPresent(AutoDiscoverSound.class)) continue;
            try {
                var sound = (Holder<SoundEvent>) field.get(null);
                var soundLocation = sound.value().getLocation();
                var soundID = soundLocation.getPath().substring(soundLocation.getPath().lastIndexOf('/') + 1);
                List<ResourceLocation> matchedSounds = new ArrayList<>();
                // match any id* --Zeus
                for (var discoveredSound : discoveredSounds) {
                    if (discoveredSound.getPath().contains(soundID)) matchedSounds.add(discoveredSound);
                }
                if (matchedSounds.isEmpty()) {
                    FishyFiesta.LOGGER.warn("No discovered sounds matched for auto register sound {}", field.getName());
                    continue;
                }
                var basePath = matchedSounds.getFirst().getPath().substring(0, matchedSounds.getFirst().getPath().lastIndexOf('/')).replaceFirst("sounds/", "");
                var ids = matchedSounds.stream().map((rl) -> rl.getPath().substring(rl.getPath().lastIndexOf('/') + 1)).toArray(String[]::new);
                add(sound, basePath, ids);
            } catch (IllegalAccessException e) {
                FishyFiesta.LOGGER.error("Failed to auto register sound {}", field.getName(), e);
            }
        }
    }

    public List<ResourceLocation> discoverAllSounds() {
        return discoverAllSounds("sounds");
    }

    // recursive sound discovery --Zeus
    public List<ResourceLocation> discoverAllSounds(String currFolder) {
        var soundList = new ArrayList<ResourceLocation>();
        var stack = manager.listResources(currFolder, (loc) -> loc.getNamespace().equals(FishyFiesta.MOD_ID));
        stack.forEach((rl, resource) -> {
            var path = rl.getPath();
            if (path.endsWith(".ogg")) soundList.add(
                    rl.withPath(path.substring(0, path.length() - 4))
            );
            else soundList.addAll(discoverAllSounds(path));
        });
        return soundList;
    }

    private void addSound(Holder<SoundEvent> soundEvent, SoundDefinition def) {
        add(soundEvent.value().getLocation(), def);
    }

    private void addSound(Holder<SoundEvent> soundEvent, SoundDefinition.Sound... sounds) {
        SoundDefinition definition = SoundDefinition.definition();
        definition.with(sounds);
        add(soundEvent.value().getLocation(), definition);
    }

    private void add(Holder<SoundEvent> bart, String prefix, String... sounds) {
        addSound(bart, Arrays.stream(sounds).map((s) -> this.create("%s/%s".formatted(prefix, s), null)).toArray(SoundDefinition.Sound[]::new));
    }

    private void addSound(Holder<SoundEvent> joe, Consumer<SoundDefinition.Sound> define, String... sounds) {
        addSound(joe, Arrays.stream(sounds).map((str) -> create(str, define)).toArray(SoundDefinition.Sound[]::new));
    }

    private void add(Holder<SoundEvent> bart, Consumer<SoundDefinition.Sound> define, String prefix, String... sounds) {
        addSound(bart, Arrays.stream(sounds).map((s) -> this.create("%s/%s".formatted(prefix, s), define)).toArray(SoundDefinition.Sound[]::new));
    }

    private void addSound(Holder<SoundEvent> joe, String... sounds) {
        addSound(joe, Arrays.stream(sounds).map((str) -> create(str, null)).toArray(SoundDefinition.Sound[]::new));
    }

    private SoundDefinition.Sound create(String path, Consumer<SoundDefinition.Sound> define) {
        SoundDefinition.Sound sound = sound(FishyFiesta.id(path));
        if (define != null) define.accept(sound);
        return sound;
    }
}
