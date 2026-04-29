package cn.fly.mcl.p033a;

import android.os.Bundle;
import android.text.TextUtils;
import cn.fly.commons.C2787m;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.network.StringPart;
import cn.fly.tools.utils.HashonHelper;
import java.io.Serializable;
import java.util.HashMap;

/* renamed from: cn.fly.mcl.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2805b implements Serializable {

    /* renamed from: a */
    public String f3276a;

    /* renamed from: b */
    public String f3277b;

    /* renamed from: c */
    public String f3278c;

    /* renamed from: d */
    public String f3279d;

    /* renamed from: e */
    public int f3280e;

    /* renamed from: f */
    public int f3281f;

    /* renamed from: g */
    public int f3282g;

    /* renamed from: a */
    public static HashMap<String, String> m3477a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return HashonHelper.fromJson(str);
    }

    /* renamed from: a */
    public static C2805b m3476a(Bundle bundle) {
        C2805b c2805b = new C2805b();
        if (bundle != null) {
            c2805b.f3276a = bundle.getString(C2787m.m3318a("004k9ge_lh"));
            c2805b.f3277b = bundle.getString("url");
            c2805b.f3278c = bundle.getString("headers");
            c2805b.f3280e = bundle.getInt("chunkLength");
            c2805b.f3279d = bundle.getString("body");
            c2805b.f3281f = bundle.getInt("readTimout");
            c2805b.f3282g = bundle.getInt("connectionTimeout");
        }
        return c2805b;
    }

    /* renamed from: a */
    public static Bundle m3475a(String str, String str2, HashMap<String, String> map, StringPart stringPart, int i2, NetworkHelper.NetworkTimeOut networkTimeOut) {
        Bundle bundle = new Bundle();
        bundle.putString(C2787m.m3318a("004k-geJlh"), str);
        bundle.putString("url", str2);
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        new HashonHelper();
        bundle.putString("headers", HashonHelper.fromHashMap(map2));
        bundle.putInt("chunkLength", i2);
        if (stringPart != null) {
            bundle.putString("body", stringPart.toString());
        }
        bundle.putInt("readTimout", networkTimeOut.readTimout);
        bundle.putInt("connectionTimeout", networkTimeOut.connectionTimeout);
        return bundle;
    }
}
