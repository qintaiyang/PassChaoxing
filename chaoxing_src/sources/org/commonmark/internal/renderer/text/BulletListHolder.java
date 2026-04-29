package org.commonmark.internal.renderer.text;

import org.commonmark.node.BulletList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class BulletListHolder extends ListHolder {
    private final char marker;

    public char getMarker() {
        return this.marker;
    }

    public BulletListHolder(ListHolder listHolder, BulletList bulletList) {
        super(listHolder);
        this.marker = bulletList.getBulletMarker();
    }
}
