package cn.fly.commons.p044b;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.commons.C2804ac;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2811c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.AbstractRunnableC3008i;
import cn.fly.tools.utils.C3006g;
import cn.fly.tools.utils.C3007h;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p284n2.C6273f;

/* renamed from: cn.fly.commons.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2809a {

    /* renamed from: a */
    private Context f3137a;

    /* renamed from: b */
    private void m3231b(String str, String str2) {
        C2806ae.m3141b().m3153a(str, str2);
    }

    /* renamed from: c */
    private String m3234c(String str, String str2) {
        return C3006g.m4981a().m5017b(str, str2);
    }

    /* renamed from: b */
    private boolean m3232b(String str) {
        boolean zM3235d;
        try {
            zM3235d = m3235d(m3233c(str));
        } catch (Throwable th) {
            m3225a(th);
            zM3235d = false;
        }
        m3236e("ck tgt: " + str + " ext: " + zM3235d);
        return zM3235d;
    }

    /* renamed from: c */
    private String m3233c(String str) {
        return this.f3137a.getApplicationInfo().dataDir + "/shared_prefs/" + str + ".xml";
    }

    /* renamed from: d */
    private boolean m3235d(String str) {
        return new File(str).exists();
    }

    public C2809a(Context context) {
        this.f3137a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m3236e(String str) {
        FlyLog.getInstance().m4628d("[3GTH] " + str, new Object[0]);
    }

    /* renamed from: a */
    public void m3237a() {
        C2804ac.f3080a.execute(new AbstractRunnableC3008i() { // from class: cn.fly.commons.b.a.1
            @Override // cn.fly.tools.utils.AbstractRunnableC3008i
            /* renamed from: a */
            public void mo2871a() throws Throwable {
                C2809a.this.m3236e("=====>");
                try {
                    Map mapM3230b = C2809a.this.m3230b();
                    if (mapM3230b != null && !mapM3230b.isEmpty()) {
                        for (Map.Entry entry : mapM3230b.entrySet()) {
                            List list = (List) entry.getKey();
                            if (((Boolean) entry.getValue()).booleanValue()) {
                                C2809a.this.m3226a((List<String>) list);
                            } else {
                                C2809a.this.m3236e("ign: " + list);
                            }
                        }
                    }
                } catch (Throwable th) {
                    C2809a.this.m3225a(th);
                }
                C2809a.this.m3236e("<=====");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3226a(List<String> list) {
        m3236e("=> " + list);
        if (list != null && list.size() == 4) {
            try {
                String str = list.get(0);
                String str2 = list.get(1);
                String str3 = list.get(2);
                String str4 = list.get(3);
                int iM3215a = m3215a(str3);
                if (m3229a(str3, iM3215a) && !m3228a(m3217a(str3, str4, iM3215a, (String) null), (Object) null)) {
                    String strM3218a = m3218a(str, str2, (String) null);
                    if (!TextUtils.isEmpty(strM3218a) && !m3228a(m3217a(str3, str4, iM3215a, (String) null), (Object) null)) {
                        m3224a(str3, str4, strM3218a, iM3215a);
                    }
                }
            } catch (Throwable th) {
                m3225a(th);
            }
        } else {
            m3236e("oops");
        }
        m3236e("<= " + list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Map<List<String>, Boolean> m3230b() {
        String[] strArrSplit;
        String[] strArrSplit2;
        HashMap map = new HashMap();
        try {
            String str = (String) C2811c.m3241a("spcfg", "");
            m3236e("ori-cfg: " + str);
            if (str != null && !TextUtils.isEmpty(str.trim()) && (strArrSplit = str.split(C6273f.f19308b)) != null && strArrSplit.length > 0) {
                for (String str2 : strArrSplit) {
                    if (!TextUtils.isEmpty(str2) && (strArrSplit2 = str2.split(",")) != null && strArrSplit2.length > 0) {
                        ArrayList arrayList = new ArrayList();
                        boolean z9 = true;
                        for (String str3 : strArrSplit2) {
                            if (TextUtils.isEmpty(str3)) {
                                z9 = false;
                            }
                            arrayList.add(str3);
                        }
                        if (arrayList.size() != 4) {
                            z9 = false;
                        }
                        map.put(arrayList, Boolean.valueOf(z9));
                    }
                }
            }
        } catch (Throwable th) {
            m3225a(th);
        }
        m3236e("ana-cfg: " + map);
        return map;
    }

    /* renamed from: a */
    private boolean m3228a(Object obj, Object obj2) {
        boolean z9 = (m3227a(obj) || Objects.equals(obj, obj2)) ? false : true;
        m3236e("val: " + obj + ", def: " + obj2 + ", val ext: " + z9);
        return z9;
    }

    /* renamed from: a */
    private boolean m3227a(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() == -1;
        }
        if (obj instanceof Long) {
            return ((Long) obj).longValue() == -1;
        }
        if (obj instanceof Map) {
            return ((Map) obj).isEmpty();
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).isEmpty();
        }
        return false;
    }

    /* renamed from: a */
    private int m3215a(String str) {
        if (C2806ae.m3140a().equals(str)) {
            return 1;
        }
        if (C3006g.m4982b().equals(str)) {
            return 2;
        }
        m3236e("unsupported: " + str);
        return 0;
    }

    /* renamed from: a */
    private boolean m3229a(String str, int i9) {
        boolean zM4983c = false;
        try {
            if (i9 == 1) {
                zM4983c = C2806ae.m3142c();
            } else if (i9 == 2) {
                zM4983c = C3006g.m4983c();
            } else {
                m3236e("unsupported: " + str + ", tp: " + i9);
            }
        } catch (Throwable th) {
            m3225a(th);
        }
        m3236e("ck slf: " + str + ", t: " + i9 + ", ext: " + zM4983c);
        return zM4983c;
    }

    /* renamed from: a */
    private String m3217a(String str, String str2, int i9, String str3) {
        if (i9 == 1) {
            return m3216a(str2, str3);
        }
        if (i9 == 2) {
            return m3234c(str2, str3);
        }
        m3236e("unsupported: " + str + ", tp: " + i9);
        return str3;
    }

    /* renamed from: a */
    private void m3224a(String str, String str2, String str3, int i9) {
        m3236e("w2s f: " + str + ", k: " + str2 + ", v: " + str3 + "t: " + i9);
        if (i9 == 1) {
            m3231b(str2, str3);
            return;
        }
        if (i9 == 2) {
            m3223a(str2, str3, System.currentTimeMillis() + 604800000);
            return;
        }
        m3236e("unsupported: " + str + ", tp: " + i9);
    }

    /* renamed from: a */
    private String m3218a(String str, String str2, String str3) {
        try {
            return m3232b(str) ? new C3007h(this.f3137a, str).m5037b(str2, str3) : str3;
        } catch (Throwable th) {
            m3225a(th);
            return str3;
        }
    }

    /* renamed from: a */
    private String m3216a(String str, String str2) {
        return C2806ae.m3141b().m3160b(str, str2);
    }

    /* renamed from: a */
    private void m3223a(String str, String str2, long j9) {
        C3006g.m4981a().m5005a(str, str2, j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3225a(Throwable th) {
        FlyLog.getInstance().m4635e(th, "[3GTH]", new Object[0]);
    }
}
