package com.chaoxing.fanya.common.model;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Card extends BaseGearBean implements Comparable<Card> {
    private static final long serialVersionUID = -3311642835249410011L;
    public int cardIndex;
    public int cardorder;
    public String description;
    public String knowledgeTitile;
    public String knowledgeid;
    public String theme;
    public String title;

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public String appendUrlParms() {
        return null;
    }

    @Override // java.lang.Comparable
    public int compareTo(Card another) {
        return this.cardorder - another.cardorder;
    }

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public String toString() {
        return "Card [knowledgeid=" + this.knowledgeid + ", title=" + this.title + ", description=" + this.description + ", cardorder=" + this.cardorder + ", theme=" + this.theme + "]";
    }

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public void parseJsonData() {
    }
}
