package fengbujue.cards.attacks;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.WeakPower;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;

public class ColdBloodHeadshot extends CardBase {

    public static final String ID = makeCardID("ColdBloodHeadshot");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 2;
    private static final int DAMAGE = 12;
    private static final int UPGRADE_DAMAGE = 16;
    private static final int WEAK_DAMAGE = 24;
    private static final int UPGRADE_WEAK_DAMAGE = 32;

    public ColdBloodHeadshot() {
        super(ID, COST, CardType.ATTACK,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.RARE, CardTarget.ENEMY);
        this.baseDamage = DAMAGE;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int dmg = this.damage;
        if (m.hasPower(WeakPower.POWER_ID)) {
            dmg = this.upgraded ? UPGRADE_WEAK_DAMAGE : WEAK_DAMAGE;
        }
        addToBot(new DamageAction(m,
            new DamageInfo(p, dmg, this.damageTypeForTurn),
            AbstractGameAction.AttackEffect.BLUNT_HEAVY));
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeDamage(UPGRADE_DAMAGE - DAMAGE);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override
    public AbstractCard makeCopy() { return new ColdBloodHeadshot(); }
}
