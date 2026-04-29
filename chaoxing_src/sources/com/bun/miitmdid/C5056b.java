package com.bun.miitmdid;

import android.content.Context;
import com.baidu.speech.asr.SpeechConstant;
import com.bun.miitmdid.interfaces.IIdConfig;
import org.json.JSONObject;

/* renamed from: com.bun.miitmdid.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5056b implements IIdConfig {

    /* renamed from: a */
    public static String f14826a = "";

    /* renamed from: b */
    public a f14827b = new a();

    /* renamed from: com.bun.miitmdid.b$a */
    public class a {

        /* renamed from: a */
        public C5059c0 f14828a;

        public a() {
        }
    }

    /* renamed from: a */
    public static native C5056b m15117a(Context context);

    /* renamed from: a */
    public static boolean m15118a(C5056b c5056b, JSONObject jSONObject) {
        if (jSONObject != null && c5056b != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("vivo");
            C5059c0 c5059c0 = new C5059c0();
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString(SpeechConstant.APP_ID);
                c5059c0.f14861a = strOptString;
                f14826a = strOptString;
                c5056b.f14827b.f14828a = c5059c0;
            }
            if (c5056b.f14827b.f14828a != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bun.miitmdid.interfaces.IIdConfig
    public native String getVivoAppID();
}
