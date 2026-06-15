package fengbujue.cards.powers;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;
import fengbujue.powers.DerivatorContractPower;

public class DerivatorContract extends CardBase {

    public static final String ID = makeCardID("DerivatorContract");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);

    public DerivatorContract() {
        super(ID, 1, CardType.POWER,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.RARE, CardTarget.SELF);
        this.baseMagicNumber = 1;
        this.magicNumber = this.baseMagicNumber;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p,
            new DerivatorContractPower(p, this.magicNumber), this.magicNumber));
    }

    @Override protected void upgradeEffects() { this.upgradeBaseCost(0); }
    @Override public AbstractCard makeCopy() { return new DerivatorContract(); }
}
