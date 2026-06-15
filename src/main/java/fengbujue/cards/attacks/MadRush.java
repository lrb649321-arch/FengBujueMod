package fengbujue.cards.attacks;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;
import fengbujue.powers.MadnessStancePower;

public class MadRush extends CardBase {

    public static final String ID = makeCardID("MadRush");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 2;
    private static final int MADNESS_DAMAGE = 21;
    private static final int NORMAL_DAMAGE = 7;

    public MadRush() {
        super(ID, COST, CardType.ATTACK,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.UNCOMMON, CardTarget.ENEMY);
        this.baseDamage = NORMAL_DAMAGE;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        if (p.hasPower(MadnessStancePower.POWER_ID)) {
            addToBot(new DamageAction(m,
                new DamageInfo(p, MADNESS_DAMAGE, this.damageTypeForTurn),
                AbstractGameAction.AttackEffect.SLASH_HEAVY));
            addToBot(new RemoveSpecificPowerAction(p, p,
                MadnessStancePower.POWER_ID));
        } else {
            addToBot(new DamageAction(m,
                new DamageInfo(p, NORMAL_DAMAGE, this.damageTypeForTurn),
                AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
            addToBot(new ApplyPowerAction(p, p,
                new MadnessStancePower(p)));
        }
    }

    @Override
    protected void upgradeEffects() {
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override
    public AbstractCard makeCopy() { return new MadRush(); }
}
