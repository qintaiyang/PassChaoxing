package cn.fly.commons.p077b;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.commons.C3320ac;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3327c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import cn.fly.tools.utils.C3522g;
import cn.fly.tools.utils.C3523h;
import com.chaoxing.mobile.office.utils.C20074a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: cn.fly.commons.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3325a {

    /* renamed from: a */
    private Context f4844a;

    /* renamed from: b */
    private void m6522b(String str, String str2) {
        C3322ae.m6432b().m6444a(str, str2);
    }

    /* renamed from: c */
    private String m6525c(String str, String str2) {
        return C3522g.m8272a().m8308b(str, str2);
    }

    /* renamed from: b */
    private boolean m6523b(String str) {
        boolean zM6526d;
        try {
            zM6526d = m6526d(m6524c(str));
        } catch (Throwable th2) {
            m6516a(th2);
            zM6526d = false;
        }
        m6527e("ck tgt: " + str + " ext: " + zM6526d);
        return zM6526d;
    }

    /* renamed from: c */
    private String m6524c(String str) {
        return this.f4844a.getApplicationInfo().dataDir + "/shared_prefs/" + str + ".xml";
    }

    /* renamed from: d */
    private boolean m6526d(String str) {
        return new File(str).exists();
    }

    public C3325a(Context context) {
        this.f4844a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m6527e(String str) {
        FlyLog.getInstance().m7919d("[3GTH] " + str, new Object[0]);
    }

    /* renamed from: a */
    public void m6528a() {
        C3320ac.f4787a.execute(new AbstractRunnableC3524i() { // from class: cn.fly.commons.b.a.1
            @Override // cn.fly.tools.utils.AbstractRunnableC3524i
            /* renamed from: a */
            public void mo6162a() throws Throwable {
                C3325a.this.m6527e("=====>");
                try {
                    Map mapM6521b = C3325a.this.m6521b();
                    if (mapM6521b != null && !mapM6521b.isEmpty()) {
                        for (Map.Entry entry : mapM6521b.entrySet()) {
                            List list = (List) entry.getKey();
                            if (((Boolean) entry.getValue()).booleanValue()) {
                                C3325a.this.m6517a((List<String>) list);
                            } else {
                                C3325a.this.m6527e("ign: " + list);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    C3325a.this.m6516a(th2);
                }
                C3325a.this.m6527e("<=====");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6517a(List<String> list) {
        m6527e("=> " + list);
        if (list != null && list.size() == 4) {
            try {
                String str = list.get(0);
                String str2 = list.get(1);
                String str3 = list.get(2);
                String str4 = list.get(3);
                int iM6506a = m6506a(str3);
                if (m6520a(str3, iM6506a) && !m6519a(m6508a(str3, str4, iM6506a, (String) null), (Object) null)) {
                    String strM6509a = m6509a(str, str2, (String) null);
                    if (!TextUtils.isEmpty(strM6509a) && !m6519a(m6508a(str3, str4, iM6506a, (String) null), (Object) null)) {
                        m6515a(str3, str4, strM6509a, iM6506a);
                    }
                }
            } catch (Throwable th2) {
                m6516a(th2);
            }
        } else {
            m6527e("oops");
        }
        m6527e("<= " + list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Map<List<String>, Boolean> m6521b() {
        String[] strArrSplit;
        String[] strArrSplit2;
        HashMap map = new HashMap();
        try {
            String str = (String) C3327c.m6532a("spcfg", "");
            m6527e("ori-cfg: " + str);
            if (str != null && !TextUtils.isEmpty(str.trim()) && (strArrSplit = str.split(";")) != null && strArrSplit.length > 0) {
                for (String str2 : strArrSplit) {
                    if (!TextUtils.isEmpty(str2) && (strArrSplit2 = str2.split(",")) != null && strArrSplit2.length > 0) {
                        ArrayList arrayList = new ArrayList();
                        boolean z11 = true;
                        for (String str3 : strArrSplit2) {
                            if (TextUtils.isEmpty(str3)) {
                                z11 = false;
                            }
                            arrayList.add(str3);
                        }
                        if (arrayList.size() != 4) {
                            z11 = false;
                        }
                        map.put(arrayList, Boolean.valueOf(z11));
                    }
                }
            }
        } catch (Throwable th2) {
            m6516a(th2);
        }
        m6527e("ana-cfg: " + map);
        return map;
    }

    /* renamed from: a */
    private boolean m6519a(Object obj, Object obj2) {
        boolean z11 = (m6518a(obj) || Objects.equals(obj, obj2)) ? false : true;
        m6527e("val: " + obj + ", def: " + obj2 + ", val ext: " + z11);
        return z11;
    }

    /* renamed from: a */
    private boolean m6518a(Object obj) {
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
    private int m6506a(String str) {
        if (C3322ae.m6431a().equals(str)) {
            return 1;
        }
        if (C3522g.m8273b().equals(str)) {
            return 2;
        }
        m6527e("unsupported: " + str);
        return 0;
    }

    /* renamed from: a */
    private boolean m6520a(String str, int i11) {
        boolean zM8274c = false;
        try {
            if (i11 == 1) {
                zM8274c = C3322ae.m6433c();
            } else if (i11 == 2) {
                zM8274c = C3522g.m8274c();
            } else {
                m6527e("unsupported: " + str + ", tp: " + i11);
            }
        } catch (Throwable th2) {
            m6516a(th2);
        }
        m6527e("ck slf: " + str + ", t: " + i11 + ", ext: " + zM8274c);
        return zM8274c;
    }

    /* renamed from: a */
    private String m6508a(String str, String str2, int i11, String str3) {
        if (i11 == 1) {
            return m6507a(str2, str3);
        }
        if (i11 == 2) {
            return m6525c(str2, str3);
        }
        m6527e("unsupported: " + str + ", tp: " + i11);
        return str3;
    }

    /* renamed from: a */
    private void m6515a(String str, String str2, String str3, int i11) {
        m6527e("w2s f: " + str + ", k: " + str2 + ", v: " + str3 + "t: " + i11);
        if (i11 == 1) {
            m6522b(str2, str3);
            return;
        }
        if (i11 == 2) {
            m6514a(str2, str3, System.currentTimeMillis() + C20074a.f73703d);
            return;
        }
        m6527e("unsupported: " + str + ", tp: " + i11);
    }

    /* renamed from: a */
    private String m6509a(String str, String str2, String str3) {
        try {
            return m6523b(str) ? new C3523h(this.f4844a, str).m8328b(str2, str3) : str3;
        } catch (Throwable th2) {
            m6516a(th2);
            return str3;
        }
    }

    /* renamed from: a */
    private String m6507a(String str, String str2) {
        return C3322ae.m6432b().m6451b(str, str2);
    }

    /* renamed from: a */
    private void m6514a(String str, String str2, long j11) {
        C3522g.m8272a().m8296a(str, str2, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6516a(Throwable th2) {
        FlyLog.getInstance().m7926e(th2, "[3GTH]", new Object[0]);
    }
}
