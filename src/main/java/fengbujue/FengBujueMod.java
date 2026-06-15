package fengbujue;

import basemod.*;
import basemod.abstracts.CustomCard;
import basemod.abstracts.CustomRelic;
import basemod.helpers.RelicType;
import basemod.interfaces.*;
import com.badlogic.gdx.graphics.Color;
import com.evacipated.cardcrawl.modthespire.lib.SpireInitializer;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.localization.*;
import fengbujue.characters.FengBujueCharacter;
import fengbujue.characters.FengBujueEnum;
import fengbujue.relics.DeathPokerRelic;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@SpireInitializer
public class FengBujueMod implements
        EditCardsSubscriber,
        EditRelicsSubscriber,
        EditCharactersSubscriber,
        EditStringsSubscriber,
        EditKeywordsSubscriber,
        PostInitializeSubscriber {

    public static final String MOD_ID = "fengbujuemod";
    public static final Logger logger = LogManager.getLogger(FengBujueMod.class.getName());

    public static final Color CARD_COLOR = new Color(0.15f, 0.12f, 0.18f, 1.0f);
    public static final Color CHARACTER_COLOR = new Color(0.22f, 0.18f, 0.25f, 1.0f);

    private static final String BUTTON = makeImagePath("character/button.png");
    private static final String PORTRAIT = makeImagePath("character/portrait.jpg");
    private static final String BG_ATTACK_512 = makeImagePath("512/bg_attack_512.png");
    private static final String BG_SKILL_512 = makeImagePath("512/bg_skill_512.png");
    private static final String BG_POWER_512 = makeImagePath("512/bg_power_512.png");
    private static final String ENERGY_ORB = makeImagePath("ui/energy_orb.png");
    private static final String BG_ATTACK_1024 = makeImagePath("1024/bg_attack.png");
    private static final String BG_SKILL_1024 = makeImagePath("1024/bg_skill.png");
    private static final String BG_POWER_1024 = makeImagePath("1024/bg_power.png");
    private static final String CARD_ORB = makeImagePath("ui/card_orb.png");
    private static final String SMALL_ORB = makeImagePath("ui/small_orb.png");

    private static boolean colorRegistered = false;

    public FengBujueMod() {
        BaseMod.subscribe(this);
    }

    @SuppressWarnings("unused")
    public static void initialize() {
        logger.info("Initializing FengBujueMod");
        new FengBujueMod();
    }

    public static String makeID(String id) {
        return MOD_ID + ":" + id;
    }

    public static String makeImagePath(String path) {
        return MOD_ID + "/images/" + path;
    }

    private static void ensureColorRegistered() {
        if (!colorRegistered) {
            // Must register BEFORE any cards are constructed, otherwise
            // BaseMod's CreateCardImageSwitch calls getBgColor() which returns null
            BaseMod.addColor(
                FengBujueEnum.FENG_BUJUE,
                CHARACTER_COLOR, CHARACTER_COLOR, CHARACTER_COLOR,
                CHARACTER_COLOR, CHARACTER_COLOR, CHARACTER_COLOR,
                CHARACTER_COLOR,
                BG_ATTACK_512, BG_SKILL_512, BG_POWER_512, ENERGY_ORB,
                BG_ATTACK_1024, BG_SKILL_1024, BG_POWER_1024, CARD_ORB, SMALL_ORB
            );
            colorRegistered = true;
            logger.info("Card color registered early");
        }
    }

    @Override
    public void receiveEditCharacters() {
        ensureColorRegistered();
        BaseMod.addCharacter(new FengBujueCharacter(), BUTTON, PORTRAIT,
            FengBujueEnum.FENG_BUJUE_CLASS);
    }

    @Override
    public void receiveEditCards() {
        // CRITICAL: Register color BEFORE AutoAdd constructs cards
        ensureColorRegistered();
        new AutoAdd(MOD_ID)
            .packageFilter("fengbujue.cards")
            .any(CustomCard.class, (info, card) -> BaseMod.addCard(card));
    }

    @Override
    public void receiveEditRelics() {
        new AutoAdd(MOD_ID)
            .packageFilter(DeathPokerRelic.class)
            .any(CustomRelic.class, (info, relic) -> {
                if (relic.relicId.equals(DeathPokerRelic.ID)) {
                    BaseMod.addRelicToCustomPool(relic,
                        FengBujueEnum.FENG_BUJUE);
                } else {
                    BaseMod.addRelic(relic, RelicType.SHARED);
                }
            });
    }

    @Override
    public void receiveEditStrings() {
        String lang = getLang();
        BaseMod.loadCustomStringsFile(RelicStrings.class,
            "fengbujuemod/localization/" + lang + "/relics.json");
        BaseMod.loadCustomStringsFile(CardStrings.class,
            "fengbujuemod/localization/" + lang + "/cards.json");
        BaseMod.loadCustomStringsFile(PowerStrings.class,
            "fengbujuemod/localization/" + lang + "/powers.json");
        BaseMod.loadCustomStringsFile(UIStrings.class,
            "fengbujuemod/localization/" + lang + "/ui.json");
    }

    @Override
    public void receiveEditKeywords() {
        String lang = getLang();
        BaseMod.loadCustomStringsFile(KeywordStrings.class,
            "fengbujuemod/localization/" + lang + "/keywords.json");
    }

    @Override
    public void receivePostInitialize() {
        logger.info("FengBujueMod post-initialize complete");
    }

    private String getLang() {
        return Settings.language == Settings.GameLanguage.ZHS ? "zhs" : "eng";
    }
}