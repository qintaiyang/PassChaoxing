package com.chaoxing.mobile.notify.bean;

import android.content.Context;
import com.chaoxing.mobile.common.C10880b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.bean.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19062a extends C10880b {

    /* renamed from: c */
    public static C19062a f69655c;

    /* renamed from: b */
    public int f69656b;

    /* renamed from: a */
    public static C19062a m74953a(Context mContext) {
        if (f69655c == null) {
            f69655c = new C19062a(mContext);
        }
        return f69655c;
    }

    /* renamed from: b */
    public int m74954b() {
        return this.f69656b;
    }

    /* renamed from: c */
    public void m74955c(int receiver_type) {
        this.f69656b = receiver_type;
    }

    public C19062a(Context mContext) {
        super(mContext);
    }
}
