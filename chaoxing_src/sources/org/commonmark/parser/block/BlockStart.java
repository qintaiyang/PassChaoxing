package org.commonmark.parser.block;

import org.commonmark.internal.BlockStartImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class BlockStart {
    public static BlockStart none() {
        return null;
    }

    public abstract BlockStart atColumn(int i11);

    public abstract BlockStart atIndex(int i11);

    public abstract BlockStart replaceActiveBlockParser();

    /* renamed from: of */
    public static BlockStart m158101of(BlockParser... blockParserArr) {
        return new BlockStartImpl(blockParserArr);
    }
}
