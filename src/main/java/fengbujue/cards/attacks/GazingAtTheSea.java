package fengbujue.cards.attacks;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import fengbujue.cards.CardBase;
import fengbujue.cards.specials.PokerCard;
import fengbujue.characters.FengBujueEnum;

public class GazingAtTheSea extends CardBase {

    public static final String ID = makeCardID("GazingAtTheSea");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 3;
    private static final int DAMAGE = 20;
    private static final int BONUS = 3;

    public GazingAtTheSea() {
        super(ID, COST, CardType.ATTACK,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.RARE, CardTarget.ENEMY);
        this.baseDamage = DAMAGE;
        this.exhaust = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int bonusAmt = this.upgraded ? 5 : 3;
        PokerCard.globalBonus += bonusAmt;
        addToBot(new DamageAction(m,
            new DamageInfo(p, this.damage, this.damageTypeForTurn),
            AbstractGameAction.AttackEffect.SLASH_HEAVY));
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeDamage(8);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override public AbstractCard makeCopy() { return new GazingAtTheSea(); }
}
