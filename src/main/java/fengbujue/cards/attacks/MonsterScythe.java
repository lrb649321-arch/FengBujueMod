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
import fengbujue.characters.FengBujueEnum;

public class MonsterScythe extends CardBase {

    public static final String ID = makeCardID("MonsterScythe");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 2;
    private static final int DAMAGE = 15;
    private static final int LOW_HP_DAMAGE = 22;

    public MonsterScythe() {
        super(ID, COST, CardType.ATTACK,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.RARE, CardTarget.ENEMY);
        this.baseDamage = DAMAGE;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int dmg = this.damage;
        if (m.currentHealth <= m.maxHealth / 2) {
            dmg = LOW_HP_DAMAGE;
        }
        addToBot(new DamageAction(m,
            new DamageInfo(p, dmg, this.damageTypeForTurn),
            AbstractGameAction.AttackEffect.SLASH_HEAVY));
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeDamage(5);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override
    public AbstractCard makeCopy() { return new MonsterScythe(); }
}
