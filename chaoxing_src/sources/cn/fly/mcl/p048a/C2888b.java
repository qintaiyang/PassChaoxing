package cn.fly.mcl.p048a;

import android.os.Bundle;
import android.text.TextUtils;
import cn.fly.commons.C2870m;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.network.StringPart;
import cn.fly.tools.utils.HashonHelper;
import java.io.Serializable;
import java.util.HashMap;

/* renamed from: cn.fly.mcl.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2888b implements Serializable {

    /* renamed from: a */
    public String f3518a;

    /* renamed from: b */
    public String f3519b;

    /* renamed from: c */
    public String f3520c;

    /* renamed from: d */
    public String f3521d;

    /* renamed from: e */
    public int f3522e;

    /* renamed from: f */
    public int f3523f;

    /* renamed from: g */
    public int f3524g;

    /* renamed from: a */
    public static HashMap<String, String> m3740a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return HashonHelper.fromJson(str);
    }

    /* renamed from: a */
    public static C2888b m3739a(Bundle bundle) {
        C2888b c2888b = new C2888b();
        if (bundle != null) {
            c2888b.f3518a = bundle.getString(C2870m.m3590a("004k9ge_lh"));
            c2888b.f3519b = bundle.getString("url");
            c2888b.f3520c = bundle.getString("headers");
            c2888b.f3522e = bundle.getInt("chunkLength");
            c2888b.f3521d = bundle.getString("body");
            c2888b.f3523f = bundle.getInt("readTimout");
            c2888b.f3524g = bundle.getInt("connectionTimeout");
        }
        return c2888b;
    }

    /* renamed from: a */
    public static Bundle m3738a(String str, String str2, HashMap<String, String> map, StringPart stringPart, int i9, NetworkHelper.NetworkTimeOut networkTimeOut) {
        Bundle bundle = new Bundle();
        bundle.putString(C2870m.m3590a("004k-geJlh"), str);
        bundle.putString("url", str2);
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        new HashonHelper();
        bundle.putString("headers", HashonHelper.fromHashMap(map2));
        bundle.putInt("chunkLength", i9);
        if (stringPart != null) {
            bundle.putString("body", stringPart.toString());
        }
        bundle.putInt("readTimout", networkTimeOut.readTimout);
        bundle.putInt("connectionTimeout", networkTimeOut.connectionTimeout);
        return bundle;
    }
}
