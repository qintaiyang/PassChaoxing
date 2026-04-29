package org.commonmark.parser.block;

import org.commonmark.internal.BlockContinueImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class BlockContinue {
    public static BlockContinue none() {
        return null;
    }

    public static BlockContinue atColumn(int i11) {
        return new BlockContinueImpl(-1, i11, false);
    }

    public static BlockContinue atIndex(int i11) {
        return new BlockContinueImpl(i11, -1, false);
    }

    public static BlockContinue finished() {
        return new BlockContinueImpl(-1, -1, true);
    }
}
