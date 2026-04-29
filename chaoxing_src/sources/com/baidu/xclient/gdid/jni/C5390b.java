package com.baidu.xclient.gdid.jni;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.baidu.mshield.p155b.p160e.C5043c;
import com.baidu.mshield.p155b.p161f.C5046c;
import com.baidu.xclient.gdid.C5374d;
import com.baidu.xclient.gdid.C5377e;
import com.baidu.xclient.gdid.p206j.C5386d;
import com.umeng.analytics.pro.C30777bt;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.jni.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5390b {

    /* renamed from: a */
    public static volatile C5390b f15509a;

    /* renamed from: b */
    public C5391c f15510b;

    /* renamed from: c */
    public Context f15511c;

    /* renamed from: a */
    public static C5390b m17151a(Context context) {
        if (f15509a == null) {
            synchronized (C5390b.class) {
                try {
                    if (f15509a == null) {
                        f15509a = new C5390b(context);
                    }
                } finally {
                }
            }
        }
        return f15509a;
    }

    /* renamed from: a */
    public String m17152a() {
        try {
            JSONObject jSONObject = new JSONObject(C5377e.m17018e().m17072k());
            JSONObject jSONObject2 = new JSONObject();
            m17157a(jSONObject2);
            m17159a(jSONObject2, jSONObject);
            m17161b(jSONObject2, jSONObject);
            m17155a(this.f15511c, jSONObject2, jSONObject);
            m17162c(jSONObject2, jSONObject);
            m17156a(this.f15511c, jSONObject2, true);
            m17156a(this.f15511c, jSONObject2, false);
            m17160a(jSONObject2, true);
            m17160a(jSONObject2, false);
            byte[] bArrM17167a = this.f15510b.m17167a(jSONObject2.toString().getBytes());
            return bArrM17167a == null ? "" : Base64.encodeToString(bArrM17167a, 10);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return "";
        }
    }

    /* renamed from: b */
    public final void m17161b(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (C5389a.m17149a(this.f15511c, jSONObject2, "2", 0, 1, jSONObject2.optInt("4", 0))) {
                String[] strArrSplit = this.f15510b.m17175e(Environment.getDataDirectory().getAbsolutePath()).split("\\|");
                if (TextUtils.isEmpty(strArrSplit[0])) {
                    jSONObject.put(String.valueOf(12), 0);
                } else {
                    jSONObject.put(String.valueOf(12), Long.valueOf(strArrSplit[0]));
                }
                if (!TextUtils.isEmpty(strArrSplit[1])) {
                    jSONObject.put(String.valueOf(13), Long.valueOf(strArrSplit[1]));
                    return;
                }
            } else {
                jSONObject.put(String.valueOf(12), 0);
            }
            jSONObject.put(String.valueOf(13), 0);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: c */
    public final void m17162c(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (C5389a.m17149a(this.f15511c, jSONObject2, "s", 1, 1, jSONObject2.optInt("4", 0))) {
                String strM17006c = C5374d.m16988a().m17006c("sl");
                if (TextUtils.isEmpty(strM17006c)) {
                    jSONObject.put(String.valueOf(57), 0);
                } else if (TextUtils.isEmpty(strM17006c)) {
                    jSONObject.put(String.valueOf(57), 0);
                } else {
                    jSONObject.put(String.valueOf(57), C5046c.m15333a(strM17006c));
                }
            }
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    public C5390b(Context context) {
        this.f15511c = context;
        this.f15510b = C5391c.m17163a(context);
    }

    /* renamed from: a */
    public final JSONObject m17153a(Context context, JSONObject jSONObject, int i11, int i12) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            Iterator itKeys = jSONObject.keys();
            int i13 = 1;
            while (itKeys.hasNext()) {
                String str = (String) itKeys.next();
                if (i13 < i11) {
                    i13++;
                } else {
                    if (i13 >= i11 + i12) {
                        break;
                    }
                    i13++;
                    String strOptString = jSONObject.optString(str);
                    if (!TextUtils.isEmpty(strOptString)) {
                        PackageInfo packageInfoM15323a = C5043c.m15323a(context, strOptString, 0);
                        JSONObject jSONObject3 = new JSONObject();
                        if (packageInfoM15323a == null) {
                            jSONObject3.put("0", -1);
                            jSONObject3.put("1", "");
                            jSONObject3.put("2", 0);
                            jSONObject3.put("3", 0);
                        } else {
                            jSONObject3.put("0", 0);
                            jSONObject3.put("1", packageInfoM15323a.versionName);
                            jSONObject3.put("2", packageInfoM15323a.firstInstallTime);
                            jSONObject3.put("3", packageInfoM15323a.lastUpdateTime);
                        }
                        jSONObject2.put(str, jSONObject3);
                    }
                }
            }
            return jSONObject2;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return jSONObject2;
        }
    }

    /* renamed from: a */
    public final JSONObject m17154a(JSONObject jSONObject, int i11, int i12) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            Iterator itKeys = jSONObject.keys();
            int i13 = 1;
            while (itKeys.hasNext()) {
                String str = (String) itKeys.next();
                if (i13 < i11) {
                    i13++;
                } else {
                    if (i13 >= i11 + i12) {
                        break;
                    }
                    i13++;
                    String strOptString = jSONObject.optString(str);
                    if (!TextUtils.isEmpty(strOptString)) {
                        jSONObject2.put(str, new JSONObject(this.f15510b.m17166a(strOptString)));
                    }
                }
            }
            return jSONObject2;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return jSONObject2;
        }
    }

    /* renamed from: a */
    public final void m17155a(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        PackageInfo packageInfoM15323a;
        try {
            if (!C5389a.m17149a(this.f15511c, jSONObject2, "1", 0, 1, jSONObject2.optInt("4", 0)) || (packageInfoM15323a = C5043c.m15323a(context, C5374d.m16988a().m16991a(context), 0)) == null) {
                jSONObject.put(String.valueOf(20), 0);
            } else {
                jSONObject.put(String.valueOf(20), packageInfoM15323a.firstInstallTime);
            }
            m17158a(jSONObject, 52, this.f15510b.m17172d());
            jSONObject.put(String.valueOf(54), this.f15510b.m17170c());
            m17158a(jSONObject, 58, this.f15510b.m17168b());
            String[] strArrM17150a = C5389a.m17150a(this.f15510b.m17169b("/proc/cpuinfo"));
            m17158a(jSONObject, 60, strArrM17150a[0]);
            m17158a(jSONObject, 61, strArrM17150a[1]);
            jSONObject.put(String.valueOf(62), C5386d.m17135c());
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: a */
    public final void m17156a(Context context, JSONObject jSONObject, boolean z11) {
        String strM17081r;
        int iOptInt;
        int iM17089z;
        int i11;
        try {
            JSONObject jSONObject2 = new JSONObject(C5377e.m17018e().m17072k());
            int i12 = 20;
            if (z11) {
                strM17081r = jSONObject2.optString("9");
                iOptInt = jSONObject2.optInt("x", 20);
                iM17089z = C5377e.m17018e().m17019A();
                i11 = 22;
            } else {
                strM17081r = C5377e.m17018e().m17081r();
                iOptInt = jSONObject2.optInt("y", 20);
                iM17089z = C5377e.m17018e().m17089z();
                i11 = 21;
            }
            String strM17173d = strM17081r;
            int i13 = iM17089z;
            if (iOptInt <= 20 && iOptInt != 0) {
                i12 = iOptInt;
            }
            if (C5389a.m17149a(this.f15511c, jSONObject2, "", 0, 1, jSONObject2.optInt("4", 0))) {
                if (!TextUtils.isEmpty(strM17173d)) {
                    strM17173d = this.f15510b.m17173d(strM17173d);
                }
                if (TextUtils.isEmpty(strM17173d)) {
                    jSONObject.put(String.valueOf(i11), new JSONObject());
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(strM17173d);
                int length = jSONObject3.length();
                Pair<Integer, Integer> pairM17147a = C5389a.m17147a(i13, length, i12);
                int iIntValue = ((Integer) pairM17147a.first).intValue();
                int iIntValue2 = ((Integer) pairM17147a.second).intValue();
                jSONObject.put(String.valueOf(i11), m17153a(context, jSONObject3, iIntValue, iIntValue2));
                int i14 = iIntValue + iIntValue2;
                if (i14 <= length) {
                    length = i14;
                }
                if (z11) {
                    C5377e.m17018e().m17063h(length);
                } else {
                    C5377e.m17018e().m17058g(length);
                }
            }
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: a */
    public final void m17157a(JSONObject jSONObject) {
        try {
            m17158a(jSONObject, 3, this.f15510b.m17176f());
            m17158a(jSONObject, 4, C5374d.m16988a().m17006c("mod"));
            m17158a(jSONObject, 5, this.f15510b.m17181k());
            m17158a(jSONObject, 6, this.f15510b.m17180j());
            m17158a(jSONObject, 7, this.f15510b.m17179i());
            m17158a(jSONObject, 8, this.f15510b.m17178h());
            m17158a(jSONObject, 9, this.f15510b.m17177g());
            m17158a(jSONObject, 50, this.f15510b.m17171c("ro.build.fingerprint"));
            m17158a(jSONObject, 53, C5374d.m16988a().m17006c("arv"));
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: a */
    public final void m17158a(JSONObject jSONObject, int i11, String str) {
        try {
            String strValueOf = String.valueOf(i11);
            if (str == null) {
                str = "";
            }
            jSONObject.put(strValueOf, str);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: a */
    public final void m17159a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (C5389a.m17149a(this.f15511c, jSONObject2, "2", 0, 1, jSONObject2.optInt("4", 0))) {
                String[] strArrSplit = this.f15510b.m17175e(Environment.getExternalStorageDirectory().getAbsolutePath()).split("\\|");
                if (TextUtils.isEmpty(strArrSplit[0])) {
                    jSONObject.put(String.valueOf(10), 0);
                } else {
                    jSONObject.put(String.valueOf(10), Long.valueOf(strArrSplit[0]));
                }
                if (!TextUtils.isEmpty(strArrSplit[1])) {
                    jSONObject.put(String.valueOf(11), Long.valueOf(strArrSplit[1]));
                    return;
                }
            } else {
                jSONObject.put(String.valueOf(10), 0);
            }
            jSONObject.put(String.valueOf(11), 0);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: a */
    public final void m17160a(JSONObject jSONObject, boolean z11) {
        boolean zM17149a;
        String strM17082s;
        int iOptInt;
        int iM17020a;
        int i11;
        try {
            JSONObject jSONObject2 = new JSONObject(C5377e.m17018e().m17072k());
            int iOptInt2 = jSONObject2.optInt("4", 0);
            int i12 = 20;
            if (z11) {
                zM17149a = C5389a.m17149a(this.f15511c, jSONObject2, "", 0, 1, iOptInt2);
                strM17082s = jSONObject2.optString("10");
                iOptInt = jSONObject2.optInt(C30777bt.f117964aN, 20);
                iM17020a = C5377e.m17018e().m17029b();
                i11 = 59;
            } else {
                zM17149a = C5389a.m17149a(this.f15511c, jSONObject2, "", 0, 1, iOptInt2);
                strM17082s = C5377e.m17018e().m17082s();
                iOptInt = jSONObject2.optInt("z", 20);
                iM17020a = C5377e.m17018e().m17020a();
                i11 = 56;
            }
            if (iOptInt <= 20 && iOptInt != 0) {
                i12 = iOptInt;
            }
            if (zM17149a) {
                if (!TextUtils.isEmpty(strM17082s)) {
                    strM17082s = this.f15510b.m17173d(strM17082s);
                }
                if (TextUtils.isEmpty(strM17082s)) {
                    jSONObject.put(String.valueOf(i11), new JSONObject());
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(strM17082s);
                int length = jSONObject3.length();
                Pair<Integer, Integer> pairM17147a = C5389a.m17147a(iM17020a, length, i12);
                int iIntValue = ((Integer) pairM17147a.first).intValue();
                int iIntValue2 = ((Integer) pairM17147a.second).intValue();
                jSONObject.put(String.valueOf(i11), m17154a(jSONObject3, iIntValue, iIntValue2));
                int i13 = iIntValue + iIntValue2;
                if (i13 <= length) {
                    length = i13;
                }
                if (z11) {
                    C5377e.m17018e().m17070j(length);
                } else {
                    C5377e.m17018e().m17067i(length);
                }
            }
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }
}
