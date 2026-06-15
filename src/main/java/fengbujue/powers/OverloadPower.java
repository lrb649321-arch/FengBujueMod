package fengbujue.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import fengbujue.util.TextureLoader;

public class OverloadPower extends AbstractPower implements CloneablePowerInterface {

    public static final String POWER_ID = fengbujue.FengBujueMod.makeID("Overload");
    private static final PowerStrings powerStrings =
        CardCrawlGame.languagePack.getPowerStrings(POWER_ID);

    public OverloadPower(AbstractCreature owner, int amount) {
        this.name = powerStrings.NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = amount;
        this.type = PowerType.BUFF;
        Texture tex = TextureLoader.getTexture(
            "fengbujuemod/images/powers/overload.png");
        this.region128 = new TextureAtlas.AtlasRegion(tex, 0, 0, 84, 84);
        this.region48 = new TextureAtlas.AtlasRegion(tex, 0, 0, 32, 32);
        updateDescription();
    }

    @Override
    public void onAfterCardPlayed(AbstractCard card) {
        if (card.cardID.equals(fengbujue.FengBujueMod.makeID("PokerCard"))) {
            flash();
            AbstractMonster m = AbstractDungeon.getRandomMonster();
            if (m != null) {
                addToBot(new DamageAction(m,
                    new DamageInfo(this.owner, this.amount,
                        DamageInfo.DamageType.THORNS),
                    AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
            }
        }
    }

    @Override
    public void updateDescription() {
        this.description = powerStrings.DESCRIPTIONS[0] + this.amount + powerStrings.DESCRIPTIONS[1];
    }

    @Override
    public AbstractPower makeCopy() {
        return new OverloadPower(this.owner, this.amount);
    }
}
