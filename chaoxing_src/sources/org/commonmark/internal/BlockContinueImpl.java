package org.commonmark.internal;

import org.commonmark.parser.block.BlockContinue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class BlockContinueImpl extends BlockContinue {
    private final boolean finalize;
    private final int newColumn;
    private final int newIndex;

    public int getNewColumn() {
        return this.newColumn;
    }

    public int getNewIndex() {
        return this.newIndex;
    }

    public boolean isFinalize() {
        return this.finalize;
    }

    public BlockContinueImpl(int i11, int i12, boolean z11) {
        this.newIndex = i11;
        this.newColumn = i12;
        this.finalize = z11;
    }
}
