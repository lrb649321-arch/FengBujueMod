package fengbujue.cards.skills;

import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;
import fengbujue.powers.PokerCounterPower;

public class PokerCashSpeed extends CardBase {

    public static final String ID = makeCardID("PokerCashSpeed");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 0;
    private static final int NEED = 2;
    private static final int DRAW = 3;

    public PokerCashSpeed() {
        super(ID, COST, CardType.SKILL,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.UNCOMMON, CardTarget.SELF);
        this.baseMagicNumber = DRAW;
        this.magicNumber = this.baseMagicNumber;
    }

    @Override
    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        if (p.hasPower(PokerCounterPower.POWER_ID)) {
            PokerCounterPower pc = (PokerCounterPower) p.getPower(
                PokerCounterPower.POWER_ID);
            if (pc.getCount() >= NEED) {
                return super.canUse(p, m);
            }
        }
        this.cantUseMessage = "Need at least " + NEED + " Poker charges.";
        return false;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        if (p.hasPower(PokerCounterPower.POWER_ID)) {
            PokerCounterPower pc = (PokerCounterPower) p.getPower(
                PokerCounterPower.POWER_ID);
            pc.amount -= NEED;
            pc.updateDescription();
        }
        addToBot(new DrawCardAction(p, this.magicNumber));
        addToBot(new GainEnergyAction(1));
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeMagicNumber(1);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override public AbstractCard makeCopy() { return new PokerCashSpeed(); }
}
