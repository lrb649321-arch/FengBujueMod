package fengbujue.cards.skills;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import com.megacrit.cardcrawl.powers.WeakPower;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;
import fengbujue.powers.PokerCounterPower;

public class PokerCashSuppress extends CardBase {

    public static final String ID = makeCardID("PokerCashSuppress");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 1;
    private static final int NEED = 2;
    private static final int WEAK = 3;
    private static final int VULN = 2;

    public PokerCashSuppress() {
        super(ID, COST, CardType.SKILL,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.UNCOMMON, CardTarget.ALL_ENEMY);
        this.baseMagicNumber = WEAK;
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
        int vAmt = this.upgraded ? 3 : 2;
        for (AbstractMonster mo : AbstractDungeon.getCurrRoom().monsters.monsters) {
            if (!mo.isDeadOrEscaped()) {
                addToBot(new ApplyPowerAction(mo, p,
                    new WeakPower(mo, this.magicNumber, false),
                    this.magicNumber));
                addToBot(new ApplyPowerAction(mo, p,
                    new VulnerablePower(mo, vAmt, false), vAmt));
            }
        }
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeMagicNumber(1);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override public AbstractCard makeCopy() { return new PokerCashSuppress(); }
}
