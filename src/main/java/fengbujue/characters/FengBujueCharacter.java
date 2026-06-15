package fengbujue.characters;

import basemod.abstracts.CustomPlayer;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.MathUtils;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.EnergyManager;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.helpers.FontHelper;
import com.megacrit.cardcrawl.helpers.ScreenShake;
import com.megacrit.cardcrawl.screens.CharSelectInfo;
import fengbujue.FengBujueMod;
import fengbujue.cards.skills.SpiritAwakening;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import java.util.ArrayList;

public class FengBujueCharacter extends CustomPlayer {

    private static final String CHAR_PATH = "fengbujuemod/images/character/";
    private static final String[] ORB_TEXTURES = {
        "fengbujuemod/images/ui/energy_orb_layer1.png",
        "fengbujuemod/images/ui/energy_orb_layer2.png",
        "fengbujuemod/images/ui/energy_orb_layer3.png",
        "fengbujuemod/images/ui/energy_orb_layer4.png",
        "fengbujuemod/images/ui/energy_orb_layer5.png",
        "fengbujuemod/images/ui/energy_orb_layer6.png",
        "fengbujuemod/images/ui/energy_orb_layer7.png"
    };

    public FengBujueCharacter() {
        super("Feng Bujue", FengBujueEnum.FENG_BUJUE_CLASS, ORB_TEXTURES,
              CHAR_PATH + "energy_orb_vfx.png", (String) null, null);

        this.dialogX = this.drawX + 0.0f * Settings.scale;
        this.dialogY = this.drawY + 220.0f * Settings.scale;

        // portrait.jpg is used as the in-battle character image
        initializeClass(CHAR_PATH + "portrait.jpg",
            CHAR_PATH + "shoulder2.png",
            CHAR_PATH + "shoulder1.png",
            CHAR_PATH + "corpse.png",
            getLoadout(), 20.0f, -10.0f, 220.0f, 290.0f,
            new EnergyManager(3));
    }

    @Override
    public ArrayList<String> getStartingDeck() {
        ArrayList<String> deck = new ArrayList<>();
        for (int i = 0; i < 4; i++) { deck.add("Strike_R"); }
        for (int i = 0; i < 4; i++) { deck.add("Defend_R"); }
        deck.add(SpiritAwakening.ID);
        return deck;
    }

    @Override
    public ArrayList<String> getStartingRelics() {
        ArrayList<String> relics = new ArrayList<>();
        relics.add("fengbujuemod:DeathPoker");
        return relics;
    }

    @Override
    public CharSelectInfo getLoadout() {
        return new CharSelectInfo(
            "Feng Bujue",
            "A calculating novelist from Thriller Paradise. NL Uses poker cards and madness to his advantage.",
            70, 70, 0, 99, 5,
            this, getStartingRelics(), getStartingDeck(), false
        );
    }

    @Override public String getTitle(PlayerClass pc) { return "Feng Bujue"; }
    @Override public AbstractCard.CardColor getCardColor() { return FengBujueEnum.FENG_BUJUE; }
    @Override public Color getCardRenderColor() { return FengBujueMod.CARD_COLOR; }
    @Override public AbstractCard getStartCardForEvent() { return new SpiritAwakening(); }
    @Override public Color getCardTrailColor() { return FengBujueMod.CARD_COLOR; }
    @Override public int getAscensionMaxHPLoss() { return 5; }
    @Override public BitmapFont getEnergyNumFont() { return FontHelper.energyNumFontRed; }

    @Override
    public void doCharSelectScreenSelectEffect() {
        CardCrawlGame.sound.playA("ATTACK_HEAVY", MathUtils.random(-0.2f, 0.2f));
        CardCrawlGame.screenShake.shake(ScreenShake.ShakeIntensity.LOW,
            ScreenShake.ShakeDur.SHORT, false);
    }

    @Override public String getCustomModeCharacterButtonSoundKey() { return "ATTACK_HEAVY"; }
    @Override public String getLocalizedCharacterName() { return "Feng Bujue"; }
    @Override public AbstractPlayer newInstance() { return new FengBujueCharacter(); }
    @Override public String getSpireHeartText() {
        return "NL You stand before the Spire's heart... NL But you feel no fear, only the thrill of calculation.";
    }
    @Override public Color getSlashAttackColor() { return new Color(0.6f, 0.2f, 0.6f, 1.0f); }
    @Override public AbstractGameAction.AttackEffect[] getSpireHeartSlashEffect() {
        return new AbstractGameAction.AttackEffect[]{
            AbstractGameAction.AttackEffect.SLASH_HEAVY,
            AbstractGameAction.AttackEffect.SLASH_HEAVY,
            AbstractGameAction.AttackEffect.SLASH_HEAVY
        };
    }
    @Override public String getVampireText() {
        return "Navigating an unlit street, you come across several hooded "
            + "figures in the midst of some dark ritual. NL ~\"Join us, "
            + "strange one...\"~ NL You respond with a calculated smile "
            + "and a card trick.";
    }
}