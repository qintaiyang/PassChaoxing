package m90;

import android.text.TextUtils;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.util.HashMap;
import java.util.Map;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6252a {

    /* renamed from: a */
    public HashMap<String, String> f19207a = new HashMap<>();

    public C6252a() {
    }

    /* renamed from: n */
    public void m20758n(String str, String str2) {
        m20752f(str, str2, true);
    }

    /* renamed from: k */
    public static int m20743k(String str, int i9) {
        if (str != null) {
            try {
                return Integer.parseInt(str);
            } catch (Exception unused) {
            }
        }
        return i9;
    }

    /* renamed from: l */
    public static long m20744l(String str, long j9) {
        if (str != null) {
            try {
                return Long.parseLong(str);
            } catch (Exception unused) {
            }
        }
        return j9;
    }

    /* renamed from: p */
    public static boolean m20745p(String str, boolean z9) {
        if (str != null) {
            if (str.equals(C7227a.f22670j) || str.equals("1")) {
                return true;
            }
            if (str.equals(C7227a.f22671k) || str.equals("0")) {
                return false;
            }
        }
        return z9;
    }

    /* renamed from: a */
    public int m20747a(String str, int i9) {
        return m20743k(this.f19207a.get(str), i9);
    }

    /* renamed from: b */
    public long m20748b(String str, long j9) {
        return m20744l(this.f19207a.get(str), j9);
    }

    /* renamed from: c */
    public String m20749c(String str) {
        return this.f19207a.get(str);
    }

    /* renamed from: d */
    public String m20750d(String str, String str2) {
        String str3 = this.f19207a.get(str);
        return str3 == null ? str2 : str3;
    }

    /* renamed from: e */
    public void m20751e() {
        this.f19207a.clear();
    }

    /* renamed from: g */
    public void m20753g(C6252a c6252a) {
        if (c6252a != null) {
            this.f19207a.putAll(c6252a.m20760q());
        }
    }

    /* renamed from: h */
    public void m20754h(C6252a c6252a, String str) {
        if (c6252a == null) {
            return;
        }
        m20758n(str, c6252a.m20749c(str));
    }

    /* renamed from: i */
    public void m20755i(String[][] strArr) {
        if (strArr == null) {
            return;
        }
        for (String[] strArr2 : strArr) {
            if (this.f19207a.containsKey(strArr2[0])) {
                String str = this.f19207a.get(strArr2[0]);
                this.f19207a.remove(strArr2[0]);
                for (int i9 = 1; i9 < strArr2.length; i9++) {
                    this.f19207a.put(strArr2[i9], str);
                }
            }
        }
    }

    /* renamed from: j */
    public boolean m20756j(String str, boolean z9) {
        return m20745p(this.f19207a.get(str), z9);
    }

    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C6252a clone() {
        C6252a c6252a = new C6252a();
        c6252a.f19207a = (HashMap) this.f19207a.clone();
        return c6252a;
    }

    /* renamed from: o */
    public boolean m20759o(String str) {
        return this.f19207a.containsKey(str);
    }

    /* renamed from: q */
    public HashMap<String, String> m20760q() {
        return this.f19207a;
    }

    /* renamed from: r */
    public void m20761r(String str) {
        this.f19207a.clear();
        m20763t(str);
    }

    /* renamed from: s */
    public void m20762s() {
        for (Map.Entry<String, String> entry : this.f19207a.entrySet()) {
            entry.setValue(m20746w(entry.getValue()));
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : this.f19207a.entrySet()) {
            stringBuffer.append(entry.getKey());
            stringBuffer.append("=");
            stringBuffer.append(entry.getValue());
            stringBuffer.append(",");
        }
        if (stringBuffer.length() > 0) {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        String string = stringBuffer.toString();
        DebugLog.LogS(string);
        return string;
    }

    /* renamed from: u */
    public String m20764u(String str) {
        return this.f19207a.remove(str);
    }

    /* renamed from: v */
    public Boolean m20765v(String str) {
        return Boolean.valueOf(this.f19207a.remove(str) != null);
    }

    public C6252a(String str, String[][] strArr) {
        m20761r(str);
        m20755i(strArr);
    }

    /* renamed from: w */
    public static String m20746w(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.replaceAll("[,\n ]", "|");
    }

    /* renamed from: f */
    public void m20752f(String str, String str2, boolean z9) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (z9 || !this.f19207a.containsKey(str)) {
                this.f19207a.put(str, str2);
            }
        }
    }

    /* renamed from: t */
    public void m20763t(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                int iIndexOf = str2.indexOf("=");
                if (iIndexOf > 0 && iIndexOf < str2.length()) {
                    this.f19207a.put(str2.substring(0, iIndexOf), str2.substring(iIndexOf + 1));
                }
            }
        }
    }
}
