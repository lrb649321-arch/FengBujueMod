package fengbujue.cards.attacks;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import fengbujue.actions.PreviewAction;
import fengbujue.cards.CardBase;
import fengbujue.characters.FengBujueEnum;

public class ScriptRewrite extends CardBase {

    public static final String ID = makeCardID("ScriptRewrite");
    private static final CardStrings cardStrings =
        CardCrawlGame.languagePack.getCardStrings(ID);
    private static final int DMG_PER_ENERGY = 5;

    public ScriptRewrite() {
        super(ID, -1, CardType.ATTACK,
              FengBujueEnum.FENG_BUJUE,
              CardRarity.RARE, CardTarget.ENEMY);
        this.baseDamage = DMG_PER_ENERGY;
        this.exhaust = true;
        this.baseMagicNumber = 2;
        this.magicNumber = this.baseMagicNumber;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int effect = this.energyOnUse;
        if (p.hasRelic("Chemical X")) {
            effect += 2;
        }
        int dmg = effect * DMG_PER_ENERGY;
        if (this.upgraded) {
            dmg = effect * 7;
        }
        addToBot(new DamageAction(m,
            new DamageInfo(p, dmg, this.damageTypeForTurn),
            AbstractGameAction.AttackEffect.SLASH_HEAVY));
        // Preview (energy spent + 1) cards from draw pile
        addToBot(new PreviewAction(effect + 1));
    }

    @Override
    protected void upgradeEffects() {
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override public AbstractCard makeCopy() { return new ScriptRewrite(); }
}