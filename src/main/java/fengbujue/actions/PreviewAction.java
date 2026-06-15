package fengbujue.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.UIStrings;
import fengbujue.FengBujueMod;
import java.util.ArrayList;

public class PreviewAction extends AbstractGameAction {

    private static final UIStrings uiStrings =
        CardCrawlGame.languagePack.getUIString(FengBujueMod.makeID("PreviewAction"));
    public static final String[] TEXT = uiStrings.TEXT;

    private AbstractPlayer p;
    private int previewAmount;
    private ArrayList<AbstractCard> previewCards;
    private CardGroup previewGroup;
    private boolean initialStep = true;

    public PreviewAction(int amount) {
        this.p = AbstractDungeon.player;
        this.previewAmount = amount;
        this.actionType = ActionType.CARD_MANIPULATION;
        this.duration = Settings.ACTION_DUR_FAST;
        this.previewCards = new ArrayList<>();
        this.previewGroup = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
    }

    @Override
    public void update() {
        if (this.initialStep) {
            this.initialStep = false;

            if (this.p.drawPile.isEmpty()) {
                this.isDone = true;
                return;
            }

            int actualAmount = Math.min(this.previewAmount, this.p.drawPile.size());

            // Temporarily move top X cards from draw pile to preview group
            for (int i = 0; i < actualAmount; i++) {
                AbstractCard c = this.p.drawPile.getTopCard();
                this.p.drawPile.removeTopCard();
                this.previewCards.add(c);
                this.previewGroup.addToTop(c);
            }

            if (actualAmount == 1) {
                // Only one card: play it immediately without opening grid
                AbstractCard card = this.previewCards.get(0);
                this.previewCards.clear();
                this.previewGroup.clear();
                if (this.p.hand.size() < 10) {
                    this.p.hand.addToTop(card);
                    card.freeToPlayOnce = true;
                    addToBot(new com.megacrit.cardcrawl.actions.utility.NewQueueCardAction(card, true, false, true));
                }
                this.isDone = true;
                return;
            }

            // Open grid selection with the preview cards
            AbstractDungeon.gridSelectScreen.open(
                this.previewGroup, 1, TEXT[0], false, false, false, false);
            return;
        }

        // Wait for grid selection to complete
        if (!AbstractDungeon.isScreenUp) {
            // Grid screen has closed
            if (!AbstractDungeon.gridSelectScreen.selectedCards.isEmpty()) {
                // Player confirmed a selection
                AbstractCard selected = AbstractDungeon.gridSelectScreen.selectedCards.get(0);
                AbstractDungeon.gridSelectScreen.selectedCards.clear();

                selected.freeToPlayOnce = true;
                if (this.p.hand.size() < 10) {
                    this.p.hand.addToTop(selected);
                    addToBot(new com.megacrit.cardcrawl.actions.utility.NewQueueCardAction(selected, true, false, true));
                }
                this.previewCards.remove(selected);
            }
            // Player cancelled or confirmed - always return remaining cards
            returnRemainingToDrawPile();
            this.previewGroup.clear();
            this.isDone = true;
        }
    }

    private void returnRemainingToDrawPile() {
        // Return in reverse order to preserve original order
        for (int i = this.previewCards.size() - 1; i >= 0; i--) {
            this.p.drawPile.addToTop(this.previewCards.get(i));
        }
        this.previewCards.clear();
    }
}