package com.chaoxing.android.log;

import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TextLog extends Log {
    public final String text;

    @Override // com.chaoxing.android.log.Log
    @Nullable
    public String string() {
        return this.text;
    }

    public TextLog(@Nullable String str) {
        this.text = str;
    }
}
