package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.utils.C30965d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.idtracking.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30944k extends AbstractC30934a {

    /* renamed from: a */
    private static final String f119254a = "utdid";

    /* renamed from: b */
    private Context f119255b;

    /* renamed from: g */
    private String m126273g() {
        try {
            return this.f119255b.getSharedPreferences("Alvin2", 0).getString("UTDID2", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: h */
    private String m126274h() {
        try {
            return this.f119255b.getSharedPreferences("um_push_ut", 0).getString("d_id", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC30934a
    /* renamed from: f */
    public String mo126253f() {
        try {
            if (FieldManager.allow(C30965d.f119470u)) {
                String strM126274h = m126274h();
                return TextUtils.isEmpty(strM126274h) ? m126273g() : strM126274h;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public C30944k(Context context) {
        super("utdid");
        this.f119255b = context;
    }
}
