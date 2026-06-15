package fengbujue.cards.attacks;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;
import fengbujue.powers.PokerCounterPower;

public class RoyalFlush extends CardBase {

    public static final String ID = makeCardID("RoyalFlush");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 3;
    private static final int BASE_DAMAGE = 30;
    private static final int PER_CHARGE = 10;
    private static final int MIN_CHARGES = 3;

    public RoyalFlush() {
        super(ID, COST, CardType.ATTACK,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.RARE, CardTarget.ENEMY);
        this.baseDamage = BASE_DAMAGE;
        this.exhaust = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int charges = 0;
        int perCharge = this.upgraded ? 15 : 10;
        if (p.hasPower(PokerCounterPower.POWER_ID)) {
            PokerCounterPower pc = (PokerCounterPower) p.getPower(
                PokerCounterPower.POWER_ID);
            charges = pc.getCount();
            pc.amount = 0;
            pc.updateDescription();
        }
        int totalDmg = BASE_DAMAGE + (charges * perCharge);
        addToBot(new DamageAction(m,
            new DamageInfo(p, totalDmg, this.damageTypeForTurn),
            AbstractGameAction.AttackEffect.SLASH_HEAVY));
    }

    @Override
    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        int charges = 0;
        if (p.hasPower(PokerCounterPower.POWER_ID)) {
            PokerCounterPower pc = (PokerCounterPower) p.getPower(
                PokerCounterPower.POWER_ID);
            charges = pc.getCount();
        }
        if (charges < MIN_CHARGES) {
            this.cantUseMessage = "Need at least " + MIN_CHARGES + " Poker charges.";
            return false;
        }
        return super.canUse(p, m);
    }

    @Override
    protected void upgradeEffects() {
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override public AbstractCard makeCopy() { return new RoyalFlush(); }
}
