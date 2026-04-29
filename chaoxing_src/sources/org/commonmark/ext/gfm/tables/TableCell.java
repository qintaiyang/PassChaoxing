package org.commonmark.ext.gfm.tables;

import org.commonmark.node.CustomNode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class TableCell extends CustomNode {
    private Alignment alignment;
    private boolean header;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Alignment {
        LEFT,
        CENTER,
        RIGHT
    }

    public Alignment getAlignment() {
        return this.alignment;
    }

    public boolean isHeader() {
        return this.header;
    }

    public void setAlignment(Alignment alignment) {
        this.alignment = alignment;
    }

    public void setHeader(boolean z11) {
        this.header = z11;
    }
}
