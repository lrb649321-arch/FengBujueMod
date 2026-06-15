package fengbujue.cards.skills;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;

public class FearRatingGift extends CardBase {

    public static final String ID = makeCardID("FearRatingGift");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 1;
    private static final int VULN = 5;
    private static final int BLOCK = 8;

    public FearRatingGift() {
        super(ID, COST, CardType.SKILL,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.RARE, CardTarget.ENEMY);
        this.baseMagicNumber = VULN;
        this.magicNumber = this.baseMagicNumber;
        this.baseBlock = BLOCK;
        this.exhaust = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(m, p,
            new VulnerablePower(m, this.magicNumber, false),
            this.magicNumber));
        addToBot(new GainBlockAction(p, p, this.block));
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeMagicNumber(2);
        this.upgradeBlock(3);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override public AbstractCard makeCopy() { return new FearRatingGift(); }
}
