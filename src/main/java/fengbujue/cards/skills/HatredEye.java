package fengbujue.cards.skills;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;

public class HatredEye extends CardBase {

    public static final String ID = makeCardID("HatredEye");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 1;
    private static final int VULN = 2;
    private static final int BLOCK = 5;

    public HatredEye() {
        super(ID, COST, CardType.SKILL,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.UNCOMMON, CardTarget.ALL_ENEMY);
        this.baseMagicNumber = VULN;
        this.magicNumber = this.baseMagicNumber;
        this.baseBlock = BLOCK;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        for (AbstractMonster mo : AbstractDungeon.getCurrRoom().monsters.monsters) {
            if (!mo.isDeadOrEscaped()) {
                addToBot(new ApplyPowerAction(mo, p,
                    new VulnerablePower(mo, this.magicNumber, false),
                    this.magicNumber));
            }
        }
        addToBot(new GainBlockAction(p, p, this.block));
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeMagicNumber(1);
        this.upgradeBlock(2);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override public AbstractCard makeCopy() { return new HatredEye(); }
}
