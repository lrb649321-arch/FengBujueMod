package fengbujue.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.WeakPower;
import fengbujue.FengBujueMod;
import fengbujue.util.TextureLoader;

public class MadnessStancePower extends AbstractPower implements CloneablePowerInterface {

    public static final String POWER_ID = FengBujueMod.makeID("MadnessStance");
    private static final PowerStrings powerStrings =
        CardCrawlGame.languagePack.getPowerStrings(POWER_ID);

    public MadnessStancePower(AbstractCreature owner) {
        this.name = powerStrings.NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = -1;
        this.type = PowerType.BUFF;
        this.isTurnBased = false;

        Texture tex = TextureLoader.getTexture(
            "fengbujuemod/images/powers/madness_stance.png");
        this.region128 = new TextureAtlas.AtlasRegion(tex, 0, 0, 84, 84);
        this.region48 = new TextureAtlas.AtlasRegion(tex, 0, 0, 32, 32);

        this.description = powerStrings.DESCRIPTIONS[0];
    }

    @Override
    public boolean canPlayCard(AbstractCard card) {
        return card.type != AbstractCard.CardType.SKILL;
    }

    @Override
    public float atDamageGive(float damage, DamageInfo.DamageType type) {
        if (type == DamageInfo.DamageType.NORMAL) {
            return damage * 2.0f;
        }
        return damage;
    }

    @Override
    public void atEndOfRound() {
        addToBot(new LoseHPAction(this.owner, this.owner, 3));
        addToBot(new ApplyPowerAction(this.owner, this.owner,
            new WeakPower(this.owner, 1, false), 1));
        addToBot(new RemoveSpecificPowerAction(this.owner, this.owner, POWER_ID));
    }

    @Override
    public void updateDescription() {
        this.description = powerStrings.DESCRIPTIONS[0];
    }

    @Override
    public AbstractPower makeCopy() {
        return new MadnessStancePower(this.owner);
    }
}
