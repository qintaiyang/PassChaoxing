package com.chaoxing.aivoiceui.markdown.view;

import android.content.Context;
import p229h7.AbstractC5993e;
import p229h7.C5989a;
import p229h7.C5990b;
import p229h7.C5991c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.markdown.view.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5460d {
    /* renamed from: a */
    public static InterfaceC5457a m17286a(Context context, AbstractC5993e abstractC5993e) {
        return abstractC5993e instanceof C5989a ? new AiMarkdownCodeBlock(context) : abstractC5993e instanceof C5991c ? new AiMarkdownTable(context) : abstractC5993e instanceof C5990b ? new AiMarkdownImage(context) : new AiMarkdownText(context);
    }
}
