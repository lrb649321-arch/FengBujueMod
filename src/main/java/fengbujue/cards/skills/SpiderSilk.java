package fengbujue.cards.skills;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.WeakPower;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;

public class SpiderSilk extends CardBase {

    public static final String ID = makeCardID("SpiderSilk");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 0;
    private static final int WEAK = 1;

    public SpiderSilk() {
        super(ID, COST, CardType.SKILL,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.COMMON, CardTarget.ENEMY);
        this.baseMagicNumber = WEAK;
        this.magicNumber = this.baseMagicNumber;
        this.exhaust = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(m, p,
            new WeakPower(m, this.magicNumber, false), this.magicNumber));
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeMagicNumber(1);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override public AbstractCard makeCopy() { return new SpiderSilk(); }
}
