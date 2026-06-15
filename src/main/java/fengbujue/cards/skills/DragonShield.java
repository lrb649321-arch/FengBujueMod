package fengbujue.cards.skills;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.ThornsPower;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;

public class DragonShield extends CardBase {

    public static final String ID = makeCardID("DragonShield");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 2;
    private static final int BLOCK = 15;
    private static final int THORNS = 3;

    public DragonShield() {
        super(ID, COST, CardType.SKILL,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.RARE, CardTarget.SELF);
        this.baseBlock = BLOCK;
        this.baseMagicNumber = THORNS;
        this.magicNumber = this.baseMagicNumber;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, this.block));
        addToBot(new ApplyPowerAction(p, p,
            new ThornsPower(p, this.magicNumber), this.magicNumber));
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeBlock(5);
        this.upgradeMagicNumber(2);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override public AbstractCard makeCopy() { return new DragonShield(); }
}
