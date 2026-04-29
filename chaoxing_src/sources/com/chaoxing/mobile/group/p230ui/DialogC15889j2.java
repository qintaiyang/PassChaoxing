package com.chaoxing.mobile.group.p230ui;

import android.app.Dialog;
import android.content.Context;
import androidx.annotation.NonNull;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.j2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC15889j2 extends Dialog {
    public DialogC15889j2(@NonNull Context context) {
        this(context, 0);
    }

    public DialogC15889j2(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        m61348a();
    }

    /* renamed from: a */
    public final void m61348a() {
        super.setContentView(C25727R.layout.page_loading_circle);
        setCancelable(false);
    }
}
