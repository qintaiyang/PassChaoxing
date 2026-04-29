package com.fanzhou.p295ui;

import android.content.Context;
import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26086b {

    /* renamed from: a */
    public Context f100184a;

    /* renamed from: b */
    public a f100185b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.ui.b$a */
    public interface a {
        /* renamed from: a */
        void mo106491a(String text);
    }

    @JavascriptInterface
    public void extractText(String text) {
        a aVar = this.f100185b;
        if (aVar != null) {
            aVar.mo106491a(text);
        }
    }

    public C26086b(Context context, a extractTextCallback) {
        this.f100184a = context.getApplicationContext();
        this.f100185b = extractTextCallback;
    }
}
