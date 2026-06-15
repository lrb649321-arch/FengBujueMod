package fengbujue.cards.specials;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import fengbujue.FengBujueMod;
import fengbujue.powers.PokerCounterPower;

public class PokerCard extends AbstractCard {
    public static int globalBonus = 0;

    public static final String ID = FengBujueMod.makeID("PokerCard");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final String IMG = FengBujueMod.makeImagePath("cards/PokerCard.png");

    public PokerCard() {
        super(ID, cardStrings.NAME, IMG, 0, cardStrings.DESCRIPTION,
              CardType.ATTACK, CardColor.COLORLESS, CardRarity.SPECIAL,
              CardTarget.ENEMY);
        this.baseDamage = 3 + globalBonus;
        this.exhaust = true;
        this.selfRetain = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int bonusDmg = this.baseDamage + globalBonus;
        addToBot(new DamageAction(m,
            new DamageInfo(p, bonusDmg, this.damageTypeForTurn),
            AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
        if (p.hasPower(PokerCounterPower.POWER_ID)) {
            PokerCounterPower counter =
                (PokerCounterPower) p.getPower(PokerCounterPower.POWER_ID);
            counter.increment(1);
        }
    }

    @Override
    public void upgrade() {
        if (!this.upgraded) {
            this.upgradeName();
            this.upgradeDamage(2);
        }
    }

    @Override
    public AbstractCard makeCopy() { return new PokerCard(); }
}
