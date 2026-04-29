package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.ClipData;
import android.content.Context;
import android.widget.Toast;
import com.chaoxing.aicommon.utils.C5132c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5511q {
    /* renamed from: a */
    public static void m17813a(Context context, String str) {
        C5132c.m15530c(context).m15538i(ClipData.newPlainText(null, str != null ? str.trim() : ""));
        Toast.makeText(context, "复制成功", 0).show();
    }
}
