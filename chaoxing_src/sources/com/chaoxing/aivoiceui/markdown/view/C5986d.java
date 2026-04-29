package com.chaoxing.aivoiceui.markdown.view;

import android.content.Context;
import p617h7.AbstractC33592e;
import p617h7.C33588a;
import p617h7.C33589b;
import p617h7.C33590c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.markdown.view.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5986d {
    /* renamed from: a */
    public static InterfaceC5983a m20545a(Context context, AbstractC33592e abstractC33592e) {
        return abstractC33592e instanceof C33588a ? new AiMarkdownCodeBlock(context) : abstractC33592e instanceof C33590c ? new AiMarkdownTable(context) : abstractC33592e instanceof C33589b ? new AiMarkdownImage(context) : new AiMarkdownText(context);
    }
}
