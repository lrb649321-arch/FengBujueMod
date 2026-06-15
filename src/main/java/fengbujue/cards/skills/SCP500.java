package fengbujue.cards.skills;

import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import java.util.Iterator;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;

public class SCP500 extends CardBase {

    public static final String ID = makeCardID("SCP500");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 0;
    private static final int HEAL = 5;

    public SCP500() {
        super(ID, COST, CardType.SKILL,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.RARE, CardTarget.SELF);
        this.baseMagicNumber = HEAL;
        this.magicNumber = this.baseMagicNumber;
        this.exhaust = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new HealAction(p, p, this.magicNumber));
        Iterator<AbstractPower> iter = p.powers.iterator();
        while (iter.hasNext()) {
            AbstractPower pow = iter.next();
            if (pow.type == AbstractPower.PowerType.DEBUFF) {
                addToBot(new RemoveSpecificPowerAction(p, p, pow.ID));
            }
        }
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeMagicNumber(3);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override public AbstractCard makeCopy() { return new SCP500(); }
}
