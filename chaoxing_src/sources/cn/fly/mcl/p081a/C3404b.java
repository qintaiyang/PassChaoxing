package cn.fly.mcl.p081a;

import android.os.Bundle;
import android.text.TextUtils;
import cn.fly.commons.C3386m;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.network.StringPart;
import cn.fly.tools.utils.HashonHelper;
import java.io.Serializable;
import java.util.HashMap;

/* renamed from: cn.fly.mcl.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3404b implements Serializable {

    /* renamed from: a */
    public String f5225a;

    /* renamed from: b */
    public String f5226b;

    /* renamed from: c */
    public String f5227c;

    /* renamed from: d */
    public String f5228d;

    /* renamed from: e */
    public int f5229e;

    /* renamed from: f */
    public int f5230f;

    /* renamed from: g */
    public int f5231g;

    /* renamed from: a */
    public static HashMap<String, String> m7031a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return HashonHelper.fromJson(str);
    }

    /* renamed from: a */
    public static C3404b m7030a(Bundle bundle) {
        C3404b c3404b = new C3404b();
        if (bundle != null) {
            c3404b.f5225a = bundle.getString(C3386m.m6881a("004k9ge_lh"));
            c3404b.f5226b = bundle.getString("url");
            c3404b.f5227c = bundle.getString("headers");
            c3404b.f5229e = bundle.getInt("chunkLength");
            c3404b.f5228d = bundle.getString("body");
            c3404b.f5230f = bundle.getInt("readTimout");
            c3404b.f5231g = bundle.getInt("connectionTimeout");
        }
        return c3404b;
    }

    /* renamed from: a */
    public static Bundle m7029a(String str, String str2, HashMap<String, String> map, StringPart stringPart, int i11, NetworkHelper.NetworkTimeOut networkTimeOut) {
        Bundle bundle = new Bundle();
        bundle.putString(C3386m.m6881a("004k-geJlh"), str);
        bundle.putString("url", str2);
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        new HashonHelper();
        bundle.putString("headers", HashonHelper.fromHashMap(map2));
        bundle.putInt("chunkLength", i11);
        if (stringPart != null) {
            bundle.putString("body", stringPart.toString());
        }
        bundle.putInt("readTimout", networkTimeOut.readTimout);
        bundle.putInt("connectionTimeout", networkTimeOut.connectionTimeout);
        return bundle;
    }
}
