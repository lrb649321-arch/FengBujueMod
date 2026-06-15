package fengbujue.cards.skills;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;

public class CarelessRepair extends CardBase {

    public static final String ID = makeCardID("CarelessRepair");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 1;
    private static final int BLOCK = 5;
    private static final int HEAL = 2;

    public CarelessRepair() {
        super(ID, COST, CardType.SKILL,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.COMMON, CardTarget.SELF);
        this.baseBlock = BLOCK;
        this.baseMagicNumber = HEAL;
        this.magicNumber = this.baseMagicNumber;
        this.exhaust = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, this.block));
        addToBot(new HealAction(p, p, this.magicNumber));
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeBlock(3);
        this.upgradeMagicNumber(1);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override public AbstractCard makeCopy() { return new CarelessRepair(); }
}
