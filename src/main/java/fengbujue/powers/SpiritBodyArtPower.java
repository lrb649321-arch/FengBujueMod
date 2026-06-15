package fengbujue.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import fengbujue.util.TextureLoader;

public class SpiritBodyArtPower extends AbstractPower implements CloneablePowerInterface {

    public static final String POWER_ID = fengbujue.FengBujueMod.makeID("SpiritBodyArt");
    private static final PowerStrings powerStrings =
        CardCrawlGame.languagePack.getPowerStrings(POWER_ID);

    public SpiritBodyArtPower(AbstractCreature owner, int amount) {
        this.name = powerStrings.NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = amount;
        this.type = PowerType.BUFF;
        Texture tex = TextureLoader.getTexture(
            "fengbujuemod/images/powers/spiritbodyart.png");
        this.region128 = new TextureAtlas.AtlasRegion(tex, 0, 0, 84, 84);
        this.region48 = new TextureAtlas.AtlasRegion(tex, 0, 0, 32, 32);
        updateDescription();
    }

    @Override
    public void onAfterCardPlayed(AbstractCard card) {
        if (card.type == AbstractCard.CardType.ATTACK
            && owner.hasPower(MadnessStancePower.POWER_ID)) {
            flash();
            addToBot(new GainBlockAction(AbstractDungeon.player,
                AbstractDungeon.player, this.amount));
        }
    }

    @Override
    public void updateDescription() {
        this.description = powerStrings.DESCRIPTIONS[0] + this.amount + powerStrings.DESCRIPTIONS[1];
    }

    @Override
    public AbstractPower makeCopy() {
        return new SpiritBodyArtPower(this.owner, this.amount);
    }
}
