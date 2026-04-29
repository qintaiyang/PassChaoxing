package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fo */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC32018fo {

    /* renamed from: a */
    public static final DateFormat f122768a;

    /* renamed from: b */
    private static long f122769b;

    /* renamed from: c */
    private static String f122771c;

    /* renamed from: a */
    public long f122772a;

    /* renamed from: a */
    private C32022fs f122773a;

    /* renamed from: a */
    private List<C32015fl> f122774a;

    /* renamed from: a */
    private final Map<String, Object> f122775a;

    /* renamed from: d */
    private String f122776d;

    /* renamed from: e */
    private String f122777e;

    /* renamed from: f */
    private String f122778f;

    /* renamed from: g */
    private String f122779g;

    /* renamed from: h */
    private String f122780h;

    /* renamed from: i */
    private String f122781i;

    /* renamed from: a */
    protected static final String f122767a = Locale.getDefault().getLanguage().toLowerCase();

    /* renamed from: b */
    private static String f122770b = null;

    public AbstractC32018fo() {
        this.f122776d = f122770b;
        this.f122777e = null;
        this.f122778f = null;
        this.f122779g = null;
        this.f122780h = null;
        this.f122781i = null;
        this.f122774a = new CopyOnWriteArrayList();
        this.f122775a = new HashMap();
        this.f122773a = null;
    }

    /* renamed from: a */
    public C32022fs m129739a() {
        return this.f122773a;
    }

    /* renamed from: a */
    public abstract String mo129710a();

    /* renamed from: b */
    public synchronized Collection<String> m129744b() {
        if (this.f122775a == null) {
            return Collections.EMPTY_SET;
        }
        return Collections.unmodifiableSet(new HashSet(this.f122775a.keySet()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC32018fo abstractC32018fo = (AbstractC32018fo) obj;
            C32022fs c32022fs = this.f122773a;
            if (c32022fs == null ? abstractC32018fo.f122773a != null : !c32022fs.equals(abstractC32018fo.f122773a)) {
                return false;
            }
            String str = this.f122779g;
            if (str == null ? abstractC32018fo.f122779g != null : !str.equals(abstractC32018fo.f122779g)) {
                return false;
            }
            if (!this.f122774a.equals(abstractC32018fo.f122774a)) {
                return false;
            }
            String str2 = this.f122777e;
            if (str2 == null ? abstractC32018fo.f122777e != null : !str2.equals(abstractC32018fo.f122777e)) {
                return false;
            }
            String str3 = this.f122780h;
            if (str3 == null ? abstractC32018fo.f122780h != null : !str3.equals(abstractC32018fo.f122780h)) {
                return false;
            }
            Map<String, Object> map = this.f122775a;
            if (map == null ? abstractC32018fo.f122775a != null : !map.equals(abstractC32018fo.f122775a)) {
                return false;
            }
            String str4 = this.f122778f;
            if (str4 == null ? abstractC32018fo.f122778f != null : !str4.equals(abstractC32018fo.f122778f)) {
                return false;
            }
            String str5 = this.f122776d;
            String str6 = abstractC32018fo.f122776d;
            if (str5 == null ? str6 == null : str5.equals(str6)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public void m129747k(String str) {
        this.f122777e = str;
    }

    /* renamed from: l */
    public void m129749l(String str) {
        this.f122780h = str;
    }

    /* renamed from: m */
    public void m129751m(String str) {
        this.f122778f = str;
    }

    /* renamed from: n */
    public void m129753n(String str) {
        this.f122779g = str;
    }

    /* renamed from: o */
    public void m129755o(String str) {
        this.f122781i = str;
    }

    /* renamed from: i */
    public static synchronized String m129735i() {
        StringBuilder sb2;
        sb2 = new StringBuilder();
        sb2.append(f122771c);
        long j11 = f122769b;
        f122769b = 1 + j11;
        sb2.append(Long.toString(j11));
        return sb2.toString();
    }

    /* renamed from: q */
    public static String m129736q() {
        return f122767a;
    }

    /* renamed from: a */
    public void m129743a(C32022fs c32022fs) {
        this.f122773a = c32022fs;
    }

    public int hashCode() {
        String str = this.f122776d;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f122777e;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f122778f;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f122779g;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f122780h;
        int iHashCode5 = (((((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f122774a.hashCode()) * 31) + this.f122775a.hashCode()) * 31;
        C32022fs c32022fs = this.f122773a;
        return iHashCode5 + (c32022fs != null ? c32022fs.hashCode() : 0);
    }

    /* renamed from: j */
    public String m129745j() {
        if ("ID_NOT_AVAILABLE".equals(this.f122777e)) {
            return null;
        }
        if (this.f122777e == null) {
            this.f122777e = m129735i();
        }
        return this.f122777e;
    }

    /* renamed from: k */
    public String m129746k() {
        return this.f122780h;
    }

    /* renamed from: l */
    public String m129748l() {
        return this.f122778f;
    }

    /* renamed from: m */
    public String m129750m() {
        return this.f122779g;
    }

    /* renamed from: n */
    public String m129752n() {
        return this.f122781i;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:35|(2:93|36)|(6:95|37|91|38|85|39)|80|40|106) */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011b A[EXC_TOP_SPLITTER, PHI: r4
  0x011b: PHI (r4v7 java.io.ByteArrayOutputStream) = (r4v6 java.io.ByteArrayOutputStream), (r4v8 java.io.ByteArrayOutputStream), (r4v8 java.io.ByteArrayOutputStream) binds: [B:60:0x013b, B:78:0x011b, B:39:0x0118] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String m129754o() {
        StringBuilder sb2;
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        Exception e11;
        try {
            sb2 = new StringBuilder();
            Iterator<C32015fl> it = m129741a().iterator();
            while (it.hasNext()) {
                sb2.append(it.next().mo129707d());
            }
            Map<String, Object> map = this.f122775a;
            if (map != null && !map.isEmpty()) {
                sb2.append(C31893ay.m128726b("PHByb3BlcnRpZXMgeG1sbnM9Imh0dHA6Ly93d3cuaml2ZXNvZnR3YXJlLmNvbS94bWxucy94bXBwL3Byb3BlcnRpZXMiPg=="));
                for (String str : m129744b()) {
                    Object objM129740a = m129740a(str);
                    sb2.append("<property>");
                    sb2.append("<name>");
                    sb2.append(C32027fx.m129782a(str));
                    sb2.append("</name>");
                    sb2.append("<value type=\"");
                    if (objM129740a instanceof Integer) {
                        sb2.append("integer\">");
                        sb2.append(objM129740a);
                        sb2.append("</value>");
                    } else if (objM129740a instanceof Long) {
                        sb2.append("long\">");
                        sb2.append(objM129740a);
                        sb2.append("</value>");
                    } else if (objM129740a instanceof Float) {
                        sb2.append("float\">");
                        sb2.append(objM129740a);
                        sb2.append("</value>");
                    } else if (objM129740a instanceof Double) {
                        sb2.append("double\">");
                        sb2.append(objM129740a);
                        sb2.append("</value>");
                    } else if (objM129740a instanceof Boolean) {
                        sb2.append("boolean\">");
                        sb2.append(objM129740a);
                        sb2.append("</value>");
                    } else if (objM129740a instanceof String) {
                        sb2.append("string\">");
                        sb2.append(C32027fx.m129782a((String) objM129740a));
                        sb2.append("</value>");
                    } else {
                        ObjectOutputStream objectOutputStream2 = null;
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                        } catch (Exception e12) {
                            e = e12;
                            byteArrayOutputStream = null;
                            objectOutputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStream = null;
                        }
                        try {
                            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                            try {
                                try {
                                    objectOutputStream.writeObject(objM129740a);
                                    sb2.append("java-object\">");
                                    sb2.append(C32027fx.m129784a(byteArrayOutputStream.toByteArray()));
                                    sb2.append("</value>");
                                    try {
                                        objectOutputStream.close();
                                    } catch (Exception unused) {
                                    }
                                } catch (Exception e13) {
                                    e11 = e13;
                                    e11.printStackTrace();
                                    if (objectOutputStream != null) {
                                        try {
                                            objectOutputStream.close();
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    if (byteArrayOutputStream == null) {
                                        byteArrayOutputStream.close();
                                    }
                                    sb2.append("</property>");
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                objectOutputStream2 = objectOutputStream;
                                if (objectOutputStream2 != null) {
                                    try {
                                        objectOutputStream2.close();
                                    } catch (Exception unused3) {
                                    }
                                }
                                if (byteArrayOutputStream == null) {
                                    throw th;
                                }
                                try {
                                    byteArrayOutputStream.close();
                                    throw th;
                                } catch (Exception unused4) {
                                    throw th;
                                }
                            }
                        } catch (Exception e14) {
                            e = e14;
                            objectOutputStream = null;
                            e11 = e;
                            e11.printStackTrace();
                            if (objectOutputStream != null) {
                            }
                            if (byteArrayOutputStream == null) {
                            }
                            sb2.append("</property>");
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        byteArrayOutputStream.close();
                    }
                    sb2.append("</property>");
                }
                sb2.append("</properties>");
            }
        } catch (Throwable th5) {
            throw th5;
        }
        return sb2.toString();
    }

    /* renamed from: p */
    public String m129756p() {
        return this.f122776d;
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        f122768a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(C41784a.f151568a));
        f122771c = C32027fx.m129781a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        f122769b = 0L;
    }

    /* renamed from: a */
    public synchronized Collection<C32015fl> m129741a() {
        if (this.f122774a == null) {
            return Collections.EMPTY_LIST;
        }
        return Collections.unmodifiableList(new ArrayList(this.f122774a));
    }

    /* renamed from: a */
    public C32015fl m129737a(String str) {
        return m129738a(str, null);
    }

    /* renamed from: a */
    public C32015fl m129738a(String str, String str2) {
        for (C32015fl c32015fl : this.f122774a) {
            if (str2 == null || str2.equals(c32015fl.m129705b())) {
                if (str.equals(c32015fl.m129701a())) {
                    return c32015fl;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m129742a(C32015fl c32015fl) {
        this.f122774a.add(c32015fl);
    }

    public AbstractC32018fo(Bundle bundle) {
        this.f122776d = f122770b;
        this.f122777e = null;
        this.f122778f = null;
        this.f122779g = null;
        this.f122780h = null;
        this.f122781i = null;
        this.f122774a = new CopyOnWriteArrayList();
        this.f122775a = new HashMap();
        this.f122773a = null;
        this.f122778f = bundle.getString("ext_to");
        this.f122779g = bundle.getString("ext_from");
        this.f122780h = bundle.getString("ext_chid");
        this.f122777e = bundle.getString("ext_pkt_id");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f122774a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                C32015fl c32015flM129696a = C32015fl.m129696a((Bundle) parcelable);
                if (c32015flM129696a != null) {
                    this.f122774a.add(c32015flM129696a);
                }
            }
        }
        Bundle bundle2 = bundle.getBundle("ext_ERROR");
        if (bundle2 != null) {
            this.f122773a = new C32022fs(bundle2);
        }
    }

    /* renamed from: a */
    public synchronized Object m129740a(String str) {
        Map<String, Object> map = this.f122775a;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: a */
    public Bundle mo129708a() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.f122776d)) {
            bundle.putString("ext_ns", this.f122776d);
        }
        if (!TextUtils.isEmpty(this.f122779g)) {
            bundle.putString("ext_from", this.f122779g);
        }
        if (!TextUtils.isEmpty(this.f122778f)) {
            bundle.putString("ext_to", this.f122778f);
        }
        if (!TextUtils.isEmpty(this.f122777e)) {
            bundle.putString("ext_pkt_id", this.f122777e);
        }
        if (!TextUtils.isEmpty(this.f122780h)) {
            bundle.putString("ext_chid", this.f122780h);
        }
        C32022fs c32022fs = this.f122773a;
        if (c32022fs != null) {
            bundle.putBundle("ext_ERROR", c32022fs.m129762a());
        }
        List<C32015fl> list = this.f122774a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            Iterator<C32015fl> it = this.f122774a.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                Bundle bundleM129699a = it.next().m129699a();
                if (bundleM129699a != null) {
                    bundleArr[i11] = bundleM129699a;
                    i11++;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }
}
