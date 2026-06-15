package fengbujue.cards.powers;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;
import fengbujue.powers.PlanTheWorldPower;

public class PlanTheWorld extends CardBase {

    public static final String ID = makeCardID("PlanTheWorld");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);

    public PlanTheWorld() {
        super(ID, 2, CardType.POWER,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.RARE, CardTarget.SELF);
        this.baseMagicNumber = 3;
        this.magicNumber = this.baseMagicNumber;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p,
            new PlanTheWorldPower(p, this.magicNumber), this.magicNumber));
    }

    @Override protected void upgradeEffects() {
        this.upgradeMagicNumber(1);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }
    @Override public AbstractCard makeCopy() { return new PlanTheWorld(); }
}
