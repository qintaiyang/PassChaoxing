package com.chaoxing.study.screencast;

import ae.C0133a;
import android.content.Context;
import com.chaoxing.study.account.AccountManager;
import ie.C33960f;
import ie.C33967m;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.screencast.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24781d {

    /* renamed from: a */
    public static final String f94173a = "sp_client_setting_";

    /* renamed from: b */
    public static final String f94174b = "config";

    /* renamed from: a */
    public static boolean m101314a(Context context) {
        String strM137208o = C33967m.m137208o(context, "sp_client_setting_", m101315b("config"), "");
        Map map = new HashMap();
        if (!C33960f.m137127c(strM137208o)) {
            map = (Map) C0133a.m637b(strM137208o, Map.class);
        }
        try {
            return new JSONObject((String) map.get("setting_class_task")).optInt("enableShake", 1) == 1;
        } catch (Exception e11) {
            e11.printStackTrace();
            return true;
        }
    }

    /* renamed from: b */
    public static String m101315b(String str) {
        return str + "_" + AccountManager.m97946E().m97969F().getPuid();
    }
}
