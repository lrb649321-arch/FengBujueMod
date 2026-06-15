package fengbujue.cards.skills;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.EnergizedPower;
import fengbujue.actions.PreviewAction;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;

public class PuzzleTime extends CardBase {

    public static final String ID = makeCardID("PuzzleTime");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 1;
    private static final int ENERGY_NEXT = 1;

    public PuzzleTime() {
        super(ID, COST, CardType.SKILL,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.RARE, CardTarget.SELF);
        this.baseMagicNumber = ENERGY_NEXT;
        this.magicNumber = this.baseMagicNumber;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p,
            new EnergizedPower(p, this.magicNumber), this.magicNumber));
        addToBot(new PreviewAction(5));
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeMagicNumber(1);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override
    public AbstractCard makeCopy() { return new PuzzleTime(); }
}
