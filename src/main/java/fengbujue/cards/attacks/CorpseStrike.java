package fengbujue.cards.attacks;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;
import fengbujue.powers.MadnessStancePower;

public class CorpseStrike extends CardBase {

    public static final String ID = makeCardID("CorpseStrike");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int COST = 1;
    private static final int DAMAGE = 16;
    private static final int HP_LOSS = 3;
    private static final int MADNESS_MULT = 3;

    public CorpseStrike() {
        super(ID, COST, CardType.ATTACK,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.COMMON, CardTarget.ENEMY);
        this.baseDamage = DAMAGE;
        this.baseMagicNumber = HP_LOSS;
        this.magicNumber = this.baseMagicNumber;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new LoseHPAction(p, p, this.magicNumber));
        int finalDamage = this.damage;
        boolean inMadness = p.hasPower(MadnessStancePower.POWER_ID);
        if (inMadness) {
            finalDamage = this.damage * MADNESS_MULT;
            addToBot(new RemoveSpecificPowerAction(p, p,
                MadnessStancePower.POWER_ID));
        }
        addToBot(new DamageAction(m,
            new DamageInfo(p, finalDamage, this.damageTypeForTurn),
            AbstractGameAction.AttackEffect.SLASH_HEAVY));
    }

    @Override
    public void applyPowers() {
        AbstractPlayer p = AbstractDungeon.player;
        if (p != null && p.hasPower(MadnessStancePower.POWER_ID)) {
            this.damage = this.baseDamage * MADNESS_MULT;
            this.isDamageModified = true;
        } else {
            this.damage = this.baseDamage;
            this.isDamageModified = false;
        }
        super.applyPowers();
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        AbstractPlayer p = AbstractDungeon.player;
        if (p != null && p.hasPower(MadnessStancePower.POWER_ID)) {
            this.damage = this.baseDamage * MADNESS_MULT;
            this.isDamageModified = true;
        }
        super.calculateCardDamage(mo);
    }

    @Override
    protected void upgradeEffects() {
        this.upgradeMagicNumber(-1);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override
    public AbstractCard makeCopy() { return new CorpseStrike(); }
}
