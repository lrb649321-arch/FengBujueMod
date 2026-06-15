package fengbujue.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.StrengthPower;
import fengbujue.util.TextureLoader;

public class OrderCollapsePower extends AbstractPower implements CloneablePowerInterface {

    public static final String POWER_ID = fengbujue.FengBujueMod.makeID("OrderCollapse");
    private static final PowerStrings powerStrings =
        CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    private static final int DEATH_DAMAGE = 12;

    public OrderCollapsePower(AbstractCreature owner, int amount) {
        this.name = powerStrings.NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = amount;
        this.type = PowerType.BUFF;
        Texture tex = TextureLoader.getTexture(
            "fengbujuemod/images/powers/ordercollapse.png");
        this.region128 = new TextureAtlas.AtlasRegion(tex, 0, 0, 84, 84);
        this.region48 = new TextureAtlas.AtlasRegion(tex, 0, 0, 32, 32);
        updateDescription();
    }

    @Override
    public void onInitialApplication() {
        for (AbstractMonster m : AbstractDungeon.getMonsters().monsters) {
            if (!m.isDeadOrEscaped()) {
                addToBot(new ApplyPowerAction(m, this.owner,
                    new StrengthPower(m, -this.amount), -this.amount));
            }
        }
    }

    @Override
    public void onDeath() {
        flash();
        addToBot(new DamageAllEnemiesAction(null,
            DamageInfo.createDamageMatrix(DEATH_DAMAGE, true),
            DamageInfo.DamageType.THORNS,
            AbstractGameAction.AttackEffect.SLASH_HEAVY));
    }

    @Override
    public void updateDescription() {
        this.description = powerStrings.DESCRIPTIONS[0] + this.amount
            + powerStrings.DESCRIPTIONS[1] + DEATH_DAMAGE + powerStrings.DESCRIPTIONS[2];
    }

    @Override
    public AbstractPower makeCopy() {
        return new OrderCollapsePower(this.owner, this.amount);
    }
}
