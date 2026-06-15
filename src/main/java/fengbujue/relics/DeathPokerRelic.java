package fengbujue.relics;

import basemod.abstracts.CustomRelic;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import fengbujue.FengBujueMod;
import fengbujue.cards.specials.PokerCard;
import fengbujue.powers.PokerCounterPower;
import fengbujue.util.TextureLoader;

public class DeathPokerRelic extends CustomRelic {

    public static final String ID = FengBujueMod.makeID("DeathPoker");

    public DeathPokerRelic() {
        super(ID,
            TextureLoader.getTexture("fengbujuemod/images/relics/DeathPoker.png"),
            TextureLoader.getTexture("fengbujuemod/images/relics/DeathPoker_outline.png"),
            RelicTier.STARTER, LandingSound.FLAT);
    }

    @Override
    public void atBattleStart() {
        if (!AbstractDungeon.player.hasPower(PokerCounterPower.POWER_ID)) {
            addToBot(new ApplyPowerAction(AbstractDungeon.player,
                AbstractDungeon.player, new PokerCounterPower(AbstractDungeon.player)));
        }
        PokerCard.globalBonus = 0;
        this.flash();
    }

    @Override
    public void atTurnStart() {
        addToBot(new MakeTempCardInHandAction(new PokerCard(), 1));
        this.flash();
    }

    @Override
    public String getUpdatedDescription() { return DESCRIPTIONS[0]; }

    @Override
    public AbstractRelic makeCopy() { return new DeathPokerRelic(); }
}