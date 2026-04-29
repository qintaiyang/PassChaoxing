package com.bun.miitmdid;

import android.content.Context;
import com.bun.miitmdid.interfaces.IIdConfig;
import org.json.JSONObject;

/* renamed from: com.bun.miitmdid.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5582b implements IIdConfig {

    /* renamed from: a */
    public static String f16553a = "";

    /* renamed from: b */
    public a f16554b = new a();

    /* renamed from: com.bun.miitmdid.b$a */
    public class a {

        /* renamed from: a */
        public C5585c0 f16555a;

        public a() {
        }
    }

    /* renamed from: a */
    public static native C5582b m18387a(Context context);

    /* renamed from: a */
    public static boolean m18388a(C5582b c5582b, JSONObject jSONObject) {
        if (jSONObject != null && c5582b != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("vivo");
            C5585c0 c5585c0 = new C5585c0();
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("appid");
                c5585c0.f16588a = strOptString;
                f16553a = strOptString;
                c5582b.f16554b.f16555a = c5585c0;
            }
            if (c5582b.f16554b.f16555a != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bun.miitmdid.interfaces.IIdConfig
    public native String getVivoAppID();
}
