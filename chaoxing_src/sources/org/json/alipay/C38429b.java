package org.json.alipay;

import com.alibaba.android.arouter.utils.C3734b;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: org.json.alipay.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C38429b {

    /* renamed from: a */
    public static final Object f141330a = new a(0);

    /* renamed from: b */
    public Map f141331b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.json.alipay.b$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }

        public final boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public final String toString() {
            return "null";
        }

        public final Object clone() {
            return this;
        }
    }

    public C38429b() {
        this.f141331b = new HashMap();
    }

    /* renamed from: b */
    public static void m158128b(Object obj) throws JSONException {
        if (obj != null) {
            if (obj instanceof Double) {
                Double d11 = (Double) obj;
                if (d11.isInfinite() || d11.isNaN()) {
                    throw new JSONException("JSON does not allow non-finite numbers.");
                }
                return;
            }
            if (obj instanceof Float) {
                Float f11 = (Float) obj;
                if (f11.isInfinite() || f11.isNaN()) {
                    throw new JSONException("JSON does not allow non-finite numbers.");
                }
            }
        }
    }

    /* renamed from: a */
    public final Object m158130a(String str) throws JSONException {
        Object obj = str == null ? null : this.f141331b.get(str);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONObject[" + m158129c(str) + "] not found.");
    }

    public C38429b(String str) {
        this(new C38430c(str));
    }

    /* renamed from: a */
    public static String m158127a(Object obj) throws JSONException {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (!(obj instanceof Number)) {
            return ((obj instanceof Boolean) || (obj instanceof C38429b) || (obj instanceof C38428a)) ? obj.toString() : obj instanceof Map ? new C38429b((Map) obj).toString() : obj instanceof Collection ? new C38428a((Collection) obj).toString() : obj.getClass().isArray() ? new C38428a(obj).toString() : m158129c(obj.toString());
        }
        Number number = (Number) obj;
        m158128b(number);
        String string = number.toString();
        if (string.indexOf(46) <= 0 || string.indexOf(101) >= 0 || string.indexOf(69) >= 0) {
            return string;
        }
        while (string.endsWith("0")) {
            string = string.substring(0, string.length() - 1);
        }
        return string.endsWith(C3734b.f7400h) ? string.substring(0, string.length() - 1) : string;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0034. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m158129c(String str) {
        String str2;
        if (str == null || str.length() == 0) {
            return "\"\"";
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 4);
        stringBuffer.append(C36700v0.f136558b);
        int i11 = 0;
        char c11 = 0;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '\f') {
                str2 = "\\f";
            } else if (cCharAt != '\r') {
                if (cCharAt == '\"') {
                    stringBuffer.append('\\');
                    stringBuffer.append(cCharAt);
                } else if (cCharAt != '/') {
                    if (cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                str2 = "\\b";
                                break;
                            case '\t':
                                str2 = "\\t";
                                break;
                            case '\n':
                                str2 = "\\n";
                                break;
                            default:
                                if (cCharAt < ' ' || ((cCharAt >= 128 && cCharAt < 160) || (cCharAt >= 8192 && cCharAt < 8448))) {
                                    str2 = "\\u" + ("000" + Integer.toHexString(cCharAt)).substring(r4.length() - 4);
                                    break;
                                }
                                break;
                        }
                    }
                    stringBuffer.append(cCharAt);
                } else {
                    if (c11 == '<') {
                    }
                    stringBuffer.append(cCharAt);
                }
                i11++;
                c11 = cCharAt;
            } else {
                str2 = "\\r";
            }
            stringBuffer.append(str2);
            i11++;
            c11 = cCharAt;
        }
        stringBuffer.append(C36700v0.f136558b);
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public final boolean m158132b(String str) {
        return this.f141331b.containsKey(str);
    }

    public C38429b(Map map) {
        this.f141331b = map == null ? new HashMap() : map;
    }

    /* renamed from: a */
    public final Iterator m158131a() {
        return this.f141331b.keySet().iterator();
    }

    public String toString() {
        try {
            Iterator itM158131a = m158131a();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (itM158131a.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                Object next = itM158131a.next();
                stringBuffer.append(m158129c(next.toString()));
                stringBuffer.append(':');
                stringBuffer.append(m158127a(this.f141331b.get(next)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public C38429b(C38430c c38430c) throws JSONException {
        this();
        if (c38430c.m158137c() != '{') {
            throw c38430c.m158134a("A JSONObject text must begin with '{'");
        }
        while (true) {
            char cM158137c = c38430c.m158137c();
            if (cM158137c == 0) {
                throw c38430c.m158134a("A JSONObject text must end with '}'");
            }
            if (cM158137c == '}') {
                return;
            }
            c38430c.m158135a();
            String string = c38430c.m158138d().toString();
            char cM158137c2 = c38430c.m158137c();
            if (cM158137c2 == '=') {
                if (c38430c.m158136b() != '>') {
                    c38430c.m158135a();
                }
            } else if (cM158137c2 != ':') {
                throw c38430c.m158134a("Expected a ':' after a key");
            }
            Object objM158138d = c38430c.m158138d();
            if (string == null) {
                throw new JSONException("Null key.");
            }
            if (objM158138d != null) {
                m158128b(objM158138d);
                this.f141331b.put(string, objM158138d);
            } else {
                this.f141331b.remove(string);
            }
            char cM158137c3 = c38430c.m158137c();
            if (cM158137c3 != ',' && cM158137c3 != ';') {
                if (cM158137c3 != '}') {
                    throw c38430c.m158134a("Expected a ',' or '}'");
                }
                return;
            } else if (c38430c.m158137c() == '}') {
                return;
            } else {
                c38430c.m158135a();
            }
        }
    }
}
