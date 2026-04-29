package org.commonmark.node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class BulletList extends ListBlock {
    private char bulletMarker;

    public char getBulletMarker() {
        return this.bulletMarker;
    }

    public void setBulletMarker(char c11) {
        this.bulletMarker = c11;
    }

    @Override // org.commonmark.node.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
