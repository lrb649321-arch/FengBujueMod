package fengbujue.cards.attacks;

import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;
import fengbujue.powers.MadnessStancePower;

public class Catharsis extends CardBase {

    public static final String ID = makeCardID("Catharsis");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 1;
    private static final int DMG = 5;
    private static final int BLK = 5;

    public Catharsis() {
        super(ID, COST, CardType.ATTACK,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.UNCOMMON, CardTarget.ENEMY);
        this.baseDamage = DMG;
        this.baseBlock = BLK;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int d = this.damage;
        int b = this.block;
        if (p.hasPower(MadnessStancePower.POWER_ID)) {
            d *= 2;
            b *= 2;
            addToBot(new RemoveSpecificPowerAction(p, p,
                MadnessStancePower.POWER_ID));
        }
        addToBot(new DamageAction(m,
            new DamageInfo(p, d, this.damageTypeForTurn),
            com.megacrit.cardcrawl.actions.AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
        addToBot(new GainBlockAction(p, p, b));
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeDamage(2);
        this.upgradeBlock(2);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override public AbstractCard makeCopy() { return new Catharsis(); }
}
