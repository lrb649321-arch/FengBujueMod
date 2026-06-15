package fengbujue.cards.skills;

import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;

public class WoodyDeal extends CardBase {

    public static final String ID = makeCardID("WoodyDeal");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 1;
    private static final int HP_LOSS = 3;
    private static final int ENERGY = 2;
    private static final int DRAW = 3;

    public WoodyDeal() {
        super(ID, COST, CardType.SKILL,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.RARE, CardTarget.SELF);
        this.baseMagicNumber = HP_LOSS;
        this.magicNumber = this.baseMagicNumber;
        this.exhaust = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new LoseHPAction(p, p, this.magicNumber));
        addToBot(new GainEnergyAction(ENERGY));
        addToBot(new DrawCardAction(p, DRAW));
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeMagicNumber(-1);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override public AbstractCard makeCopy() { return new WoodyDeal(); }
}
