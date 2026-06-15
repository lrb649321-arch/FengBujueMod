package fengbujue.cards;

import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.localization.CardStrings;
import fengbujue.FengBujueMod;

import static com.megacrit.cardcrawl.core.CardCrawlGame.languagePack;

public abstract class CardBase extends CustomCard {

    public CardBase(String id, int cost, CardType type, CardColor color,
                    CardRarity rarity, CardTarget target) {
        super(id, getStrings(id).NAME, getImagePath(id), cost,
              getStrings(id).DESCRIPTION, type, color, rarity, target);
        this.isCostModified = false;
        this.isDamageModified = false;
        this.isBlockModified = false;
        this.isMagicNumberModified = false;
    }

    public static String makeCardID(String simpleName) {
        return FengBujueMod.makeID("card." + simpleName);
    }

    private static CardStrings getStrings(String id) {
        return languagePack.getCardStrings(id);
    }

    public static String getImagePath(String id) {
        String simpleName = id.substring(id.lastIndexOf(".") + 1);
        return FengBujueMod.makeImagePath("cards/" + simpleName + ".png");
    }

    @Override
    public void upgrade() {
        if (!this.upgraded) {
            this.upgradeName();
            upgradeEffects();
        }
    }

    protected abstract void upgradeEffects();
}