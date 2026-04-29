package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.ClipData;
import android.content.Context;
import android.widget.Toast;
import com.chaoxing.aicommon.utils.C5658c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6037q {
    /* renamed from: a */
    public static void m21064a(Context context, String str) {
        C5658c.m18800c(context).m18808i(ClipData.newPlainText(null, str != null ? str.trim() : ""));
        Toast.makeText(context, "复制成功", 0).show();
    }
}
