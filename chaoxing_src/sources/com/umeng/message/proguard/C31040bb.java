package com.umeng.message.proguard;

import android.content.Context;
import com.umeng.commonsdk.utils.UMUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.bb */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31040bb {

    /* renamed from: b */
    public static boolean f119801b;

    /* renamed from: c */
    public static volatile C31040bb f119802c;

    /* renamed from: a */
    public final Context f119803a;

    /* renamed from: a */
    public static C31040bb m126673a(Context context) {
        if (f119802c == null) {
            synchronized (C31040bb.class) {
                try {
                    if (f119802c == null) {
                        f119802c = new C31040bb(context);
                    }
                } finally {
                }
            }
        }
        return f119802c;
    }

    public C31040bb(Context context) {
        this.f119803a = context.getApplicationContext();
    }

    /* renamed from: a */
    public static JSONObject m126674a(C31040bb c31040bb, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("header", AbstractC31269v5.m126859a());
        jSONObject.put("msg_id", str);
        jSONObject.put("msg_type", i11);
        jSONObject.put("num_display", i12);
        jSONObject.put("num_open_full", i13);
        jSONObject.put("num_open_top", i14);
        jSONObject.put("num_open_bottom", i15);
        jSONObject.put("num_close", i16);
        jSONObject.put("num_duration", i17);
        jSONObject.put("num_custom", i18);
        return AbstractC31298y1.m126895a(jSONObject, "https://msg.umengcloud.com/admsg/v3/stats", UMUtils.getAppkey(AbstractC31313z5.m126914a()), true);
    }
}
