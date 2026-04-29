package cn.fly.commons.p029b;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.commons.C2721ac;
import cn.fly.commons.C2723ae;
import cn.fly.commons.C2728c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.g;
import cn.fly.tools.utils.h;
import cn.fly.tools.utils.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: cn.fly.commons.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2726a {

    /* renamed from: a */
    private Context f2895a;

    /* renamed from: b */
    private void m2942b(String str, String str2) {
        C2723ae.m2847b().m2859a(str, str2);
    }

    /* renamed from: c */
    private String m2945c(String str, String str2) {
        return g.a().b(str, str2);
    }

    /* renamed from: b */
    private boolean m2943b(String str) {
        boolean zM2946d;
        try {
            zM2946d = m2946d(m2944c(str));
        } catch (Throwable th) {
            m2936a(th);
            zM2946d = false;
        }
        m2947e("ck tgt: " + str + " ext: " + zM2946d);
        return zM2946d;
    }

    /* renamed from: c */
    private String m2944c(String str) {
        return this.f2895a.getApplicationInfo().dataDir + "/shared_prefs/" + str + ".xml";
    }

    /* renamed from: d */
    private boolean m2946d(String str) {
        return new File(str).exists();
    }

    public C2726a(Context context) {
        this.f2895a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m2947e(String str) {
        FlyLog.getInstance().d("[3GTH] " + str, new Object[0]);
    }

    /* renamed from: a */
    public void m2948a() {
        C2721ac.f2838a.execute(new i() { // from class: cn.fly.commons.b.a.1
            /* renamed from: a */
            public void m2949a() throws Throwable {
                C2726a.this.m2947e("=====>");
                try {
                    Map mapM2941b = C2726a.this.m2941b();
                    if (mapM2941b != null && !mapM2941b.isEmpty()) {
                        for (Map.Entry entry : mapM2941b.entrySet()) {
                            List list = (List) entry.getKey();
                            if (((Boolean) entry.getValue()).booleanValue()) {
                                C2726a.this.m2937a((List<String>) list);
                            } else {
                                C2726a.this.m2947e("ign: " + list);
                            }
                        }
                    }
                } catch (Throwable th) {
                    C2726a.this.m2936a(th);
                }
                C2726a.this.m2947e("<=====");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2937a(List<String> list) {
        m2947e("=> " + list);
        if (list != null && list.size() == 4) {
            try {
                String str = list.get(0);
                String str2 = list.get(1);
                String str3 = list.get(2);
                String str4 = list.get(3);
                int iM2926a = m2926a(str3);
                if (m2940a(str3, iM2926a) && !m2939a(m2928a(str3, str4, iM2926a, (String) null), (Object) null)) {
                    String strM2929a = m2929a(str, str2, (String) null);
                    if (!TextUtils.isEmpty(strM2929a) && !m2939a(m2928a(str3, str4, iM2926a, (String) null), (Object) null)) {
                        m2935a(str3, str4, strM2929a, iM2926a);
                    }
                }
            } catch (Throwable th) {
                m2936a(th);
            }
        } else {
            m2947e("oops");
        }
        m2947e("<= " + list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Map<List<String>, Boolean> m2941b() {
        String[] strArrSplit;
        String[] strArrSplit2;
        HashMap map = new HashMap();
        try {
            String str = (String) C2728c.m2953a("spcfg", "");
            m2947e("ori-cfg: " + str);
            if (str != null && !TextUtils.isEmpty(str.trim()) && (strArrSplit = str.split(";")) != null && strArrSplit.length > 0) {
                for (String str2 : strArrSplit) {
                    if (!TextUtils.isEmpty(str2) && (strArrSplit2 = str2.split(",")) != null && strArrSplit2.length > 0) {
                        ArrayList arrayList = new ArrayList();
                        boolean z = true;
                        for (String str3 : strArrSplit2) {
                            if (TextUtils.isEmpty(str3)) {
                                z = false;
                            }
                            arrayList.add(str3);
                        }
                        if (arrayList.size() != 4) {
                            z = false;
                        }
                        map.put(arrayList, Boolean.valueOf(z));
                    }
                }
            }
        } catch (Throwable th) {
            m2936a(th);
        }
        m2947e("ana-cfg: " + map);
        return map;
    }

    /* renamed from: a */
    private boolean m2939a(Object obj, Object obj2) {
        boolean z = (m2938a(obj) || Objects.equals(obj, obj2)) ? false : true;
        m2947e("val: " + obj + ", def: " + obj2 + ", val ext: " + z);
        return z;
    }

    /* renamed from: a */
    private boolean m2938a(Object obj) {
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
    private int m2926a(String str) {
        if (C2723ae.m2846a().equals(str)) {
            return 1;
        }
        if (g.b().equals(str)) {
            return 2;
        }
        m2947e("unsupported: " + str);
        return 0;
    }

    /* renamed from: a */
    private boolean m2940a(String str, int i2) {
        boolean zC = false;
        try {
            if (i2 == 1) {
                zC = C2723ae.m2848c();
            } else if (i2 == 2) {
                zC = g.c();
            } else {
                m2947e("unsupported: " + str + ", tp: " + i2);
            }
        } catch (Throwable th) {
            m2936a(th);
        }
        m2947e("ck slf: " + str + ", t: " + i2 + ", ext: " + zC);
        return zC;
    }

    /* renamed from: a */
    private String m2928a(String str, String str2, int i2, String str3) {
        if (i2 == 1) {
            return m2927a(str2, str3);
        }
        if (i2 == 2) {
            return m2945c(str2, str3);
        }
        m2947e("unsupported: " + str + ", tp: " + i2);
        return str3;
    }

    /* renamed from: a */
    private void m2935a(String str, String str2, String str3, int i2) {
        m2947e("w2s f: " + str + ", k: " + str2 + ", v: " + str3 + "t: " + i2);
        if (i2 == 1) {
            m2942b(str2, str3);
            return;
        }
        if (i2 == 2) {
            m2934a(str2, str3, System.currentTimeMillis() + 604800000);
            return;
        }
        m2947e("unsupported: " + str + ", tp: " + i2);
    }

    /* renamed from: a */
    private String m2929a(String str, String str2, String str3) {
        try {
            return m2943b(str) ? new h(this.f2895a, str).b(str2, str3) : str3;
        } catch (Throwable th) {
            m2936a(th);
            return str3;
        }
    }

    /* renamed from: a */
    private String m2927a(String str, String str2) {
        return C2723ae.m2847b().m2866b(str, str2);
    }

    /* renamed from: a */
    private void m2934a(String str, String str2, long j2) {
        g.a().a(str, str2, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2936a(Throwable th) {
        FlyLog.getInstance().e(th, "[3GTH]", new Object[0]);
    }
}
