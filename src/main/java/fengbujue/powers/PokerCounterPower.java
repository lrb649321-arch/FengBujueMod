package fengbujue.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import com.megacrit.cardcrawl.powers.WeakPower;
import com.megacrit.cardcrawl.vfx.combat.GrandFinalEffect;
import fengbujue.FengBujueMod;
import fengbujue.util.TextureLoader;

public class PokerCounterPower extends AbstractPower implements CloneablePowerInterface {

    public static final String POWER_ID = FengBujueMod.makeID("PokerCounter");
    private static final PowerStrings powerStrings =
        CardCrawlGame.languagePack.getPowerStrings(POWER_ID);

    private static final int MAX_COUNT = 5;
    private static final int FLUSH_DAMAGE = 20;

    public PokerCounterPower(AbstractCreature owner) {
        this.name = powerStrings.NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = 0;
        this.type = PowerType.BUFF;
        this.priority = 99;

        Texture tex = TextureLoader.getTexture(
            "fengbujuemod/images/powers/poker_counter.png");
        this.region128 = new TextureAtlas.AtlasRegion(tex, 0, 0, 84, 84);
        this.region48 = new TextureAtlas.AtlasRegion(tex, 0, 0, 32, 32);

        updateDescription();
    }

    public void increment(int amt) {
        this.amount += amt;
        if (this.amount >= MAX_COUNT) {
            triggerStraightFlush();
            this.amount = 0;
        }
        this.flash();
        updateDescription();
    }

    public int getCount() {
        return this.amount;
    }

    public int getMaxCount() {
        return MAX_COUNT;
    }

    private void triggerStraightFlush() {
        for (AbstractMonster m : AbstractDungeon.getMonsters().monsters) {
            if (!m.isDeadOrEscaped()) {
                addToBot(new DamageAction(m,
                    new DamageInfo(this.owner, FLUSH_DAMAGE,
                        DamageInfo.DamageType.THORNS),
                    AbstractGameAction.AttackEffect.SLASH_HEAVY));
                addToBot(new ApplyPowerAction(m, this.owner,
                    new WeakPower(m, 2, false), 2));
                addToBot(new ApplyPowerAction(m, this.owner,
                    new VulnerablePower(m, 1, false), 1));
            }
        }
        addToBot(new VFXAction(new GrandFinalEffect(), 0.5f));
        addToBot(new ApplyPowerAction(this.owner, this.owner,
            new MadnessStancePower(this.owner)));
    }

    @Override
    public void updateDescription() {
        this.description = powerStrings.DESCRIPTIONS[0] + this.amount
            + "/" + MAX_COUNT;
    }

    @Override
    public AbstractPower makeCopy() {
        return new PokerCounterPower(this.owner);
    }
}
