package m90;

import android.text.TextUtils;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.util.HashMap;
import java.util.Map;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C37700a {

    /* renamed from: a */
    public HashMap<String, String> f138845a = new HashMap<>();

    public C37700a() {
    }

    /* renamed from: n */
    public void m154849n(String str, String str2) {
        m154843f(str, str2, true);
    }

    /* renamed from: k */
    public static int m154834k(String str, int i11) {
        if (str != null) {
            try {
                return Integer.parseInt(str);
            } catch (Exception unused) {
            }
        }
        return i11;
    }

    /* renamed from: l */
    public static long m154835l(String str, long j11) {
        if (str != null) {
            try {
                return Long.parseLong(str);
            } catch (Exception unused) {
            }
        }
        return j11;
    }

    /* renamed from: p */
    public static boolean m154836p(String str, boolean z11) {
        if (str != null) {
            if (str.equals(C40111a.f146200j) || str.equals("1")) {
                return true;
            }
            if (str.equals("false") || str.equals("0")) {
                return false;
            }
        }
        return z11;
    }

    /* renamed from: a */
    public int m154838a(String str, int i11) {
        return m154834k(this.f138845a.get(str), i11);
    }

    /* renamed from: b */
    public long m154839b(String str, long j11) {
        return m154835l(this.f138845a.get(str), j11);
    }

    /* renamed from: c */
    public String m154840c(String str) {
        return this.f138845a.get(str);
    }

    /* renamed from: d */
    public String m154841d(String str, String str2) {
        String str3 = this.f138845a.get(str);
        return str3 == null ? str2 : str3;
    }

    /* renamed from: e */
    public void m154842e() {
        this.f138845a.clear();
    }

    /* renamed from: g */
    public void m154844g(C37700a c37700a) {
        if (c37700a != null) {
            this.f138845a.putAll(c37700a.m154851q());
        }
    }

    /* renamed from: h */
    public void m154845h(C37700a c37700a, String str) {
        if (c37700a == null) {
            return;
        }
        m154849n(str, c37700a.m154840c(str));
    }

    /* renamed from: i */
    public void m154846i(String[][] strArr) {
        if (strArr == null) {
            return;
        }
        for (String[] strArr2 : strArr) {
            if (this.f138845a.containsKey(strArr2[0])) {
                String str = this.f138845a.get(strArr2[0]);
                this.f138845a.remove(strArr2[0]);
                for (int i11 = 1; i11 < strArr2.length; i11++) {
                    this.f138845a.put(strArr2[i11], str);
                }
            }
        }
    }

    /* renamed from: j */
    public boolean m154847j(String str, boolean z11) {
        return m154836p(this.f138845a.get(str), z11);
    }

    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C37700a clone() {
        C37700a c37700a = new C37700a();
        c37700a.f138845a = (HashMap) this.f138845a.clone();
        return c37700a;
    }

    /* renamed from: o */
    public boolean m154850o(String str) {
        return this.f138845a.containsKey(str);
    }

    /* renamed from: q */
    public HashMap<String, String> m154851q() {
        return this.f138845a;
    }

    /* renamed from: r */
    public void m154852r(String str) {
        this.f138845a.clear();
        m154854t(str);
    }

    /* renamed from: s */
    public void m154853s() {
        for (Map.Entry<String, String> entry : this.f138845a.entrySet()) {
            entry.setValue(m154837w(entry.getValue()));
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : this.f138845a.entrySet()) {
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
    public String m154855u(String str) {
        return this.f138845a.remove(str);
    }

    /* renamed from: v */
    public Boolean m154856v(String str) {
        return Boolean.valueOf(this.f138845a.remove(str) != null);
    }

    public C37700a(String str, String[][] strArr) {
        m154852r(str);
        m154846i(strArr);
    }

    /* renamed from: w */
    public static String m154837w(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.replaceAll("[,\n ]", "|");
    }

    /* renamed from: f */
    public void m154843f(String str, String str2, boolean z11) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (z11 || !this.f138845a.containsKey(str)) {
                this.f138845a.put(str, str2);
            }
        }
    }

    /* renamed from: t */
    public void m154854t(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                int iIndexOf = str2.indexOf("=");
                if (iIndexOf > 0 && iIndexOf < str2.length()) {
                    this.f138845a.put(str2.substring(0, iIndexOf), str2.substring(iIndexOf + 1));
                }
            }
        }
    }
}
