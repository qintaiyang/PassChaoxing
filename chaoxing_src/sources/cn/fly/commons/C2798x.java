package cn.fly.commons;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import java.io.ObjectInputStream;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;

/* renamed from: cn.fly.commons.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2798x {

    /* renamed from: a */
    public static volatile String f3224a = null;

    /* renamed from: b */
    public static volatile String f3225b = null;

    /* renamed from: c */
    public static volatile String f3226c = null;

    /* renamed from: d */
    public static volatile String f3227d = null;

    /* renamed from: e */
    public static volatile InternationalDomain f3228e = null;

    /* renamed from: f */
    public static volatile boolean f3229f = true;

    /* renamed from: g */
    public static volatile boolean f3230g = false;

    /* renamed from: h */
    public static volatile boolean f3231h = false;

    /* renamed from: i */
    public static volatile boolean f3232i = true;

    /* renamed from: j */
    public static volatile boolean f3233j = false;

    /* renamed from: k */
    public static volatile boolean f3234k = true;

    /* renamed from: l */
    public static volatile String f3235l;

    /* renamed from: m */
    private static AtomicBoolean f3236m = new AtomicBoolean(false);

    /* renamed from: n */
    private static final String f3237n = m3412b("011GdkUgcYciDe dkekhbckce$h");

    /* renamed from: o */
    private static final String f3238o = m3412b("010)gbcjeefkcfeh)gRckceIh");

    /* renamed from: p */
    private static final String f3239p = m3412b("0121dk eb3fjDe!cichdedbckceCh");

    /* renamed from: q */
    private static final String f3240q = m3412b("009OdkgbdkdkekhbckceXh");

    /* renamed from: r */
    private static final String f3241r = m3412b("010LgbcjeeedchFd%dgckce.h");

    /* renamed from: s */
    private static HashMap<String, HashMap<String, Object>> f3242s = new HashMap<>();

    /* renamed from: a */
    public static void m3411a(Context context) {
        try {
            if (f3236m.compareAndSet(false, true)) {
                try {
                    if (f3224a == null) {
                        String str = (String) FlyMeta.get(null, "custom-AppKey", String.class, null);
                        if (TextUtils.isEmpty(str)) {
                            str = (String) FlyMeta.get(null, m3412b("010RgbcjeegjecNii[hb4e5db"), String.class, null);
                        }
                        if (TextUtils.isEmpty(str)) {
                            String strM2892o = C2723ae.m2847b().m2892o();
                            if (TextUtils.isEmpty(strM2892o)) {
                                strM2892o = C2719aa.m2798i();
                            }
                            if (!TextUtils.isEmpty(strM2892o)) {
                                f3226c = strM2892o;
                                C2723ae.m2847b().m2879e(strM2892o);
                            }
                        } else {
                            f3224a = str;
                            f3226c = str;
                            C2723ae.m2847b().m2879e(str);
                        }
                    }
                    if (f3225b == null) {
                        String str2 = (String) FlyMeta.get(null, "custom-AppSecret", String.class, null);
                        if (TextUtils.isEmpty(str2)) {
                            str2 = (String) FlyMeta.get(null, m3412b("013ZgbcjeegjecMiiEdkMebHci8eh"), String.class, null);
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = (String) FlyMeta.get(null, m3412b("012Cgbcjeegjec3ii[dk'eJci;eh"), String.class, null);
                        }
                        if (TextUtils.isEmpty(str2)) {
                            String strM2893p = C2723ae.m2847b().m2893p();
                            if (!TextUtils.isEmpty(strM2893p)) {
                                f3227d = strM2893p;
                            }
                        } else {
                            f3225b = str2;
                            f3227d = str2;
                            C2723ae.m2847b().m2882f(str2);
                        }
                    }
                } catch (Throwable unused) {
                }
                try {
                    String str3 = (String) FlyMeta.get(null, "custom-Domain", String.class, null);
                    if (TextUtils.isEmpty(str3)) {
                        str3 = (String) FlyMeta.get(null, m3412b("006<ekcjce+c:ch?d"), String.class, null);
                    }
                    if (str3 != null) {
                        f3228e = InternationalDomain.domainOf(str3);
                    }
                } catch (Throwable unused2) {
                    f3228e = InternationalDomain.DEFAULT;
                }
                f3235l = (String) FlyMeta.get(null, "custom-OdVivoAppId", String.class, null);
                if (TextUtils.isEmpty(f3235l)) {
                    f3235l = (String) FlyMeta.get(null, m3412b("015Ngbcjeegjfgcbfjchcccjec8iiKddcb"), String.class, null);
                }
                Class cls = Boolean.TYPE;
                Boolean bool = Boolean.FALSE;
                f3229f = ((Boolean) FlyMeta.get(null, "custom-Https", cls, bool)).booleanValue();
                f3230g = ((Boolean) FlyMeta.get(null, m3412b("009.gbcjeegjejVhhiNeh"), cls, bool)).booleanValue();
                Object obj = FlyMeta.get(null, "custom-V6", cls);
                if (obj != null) {
                    f3231h = ((Boolean) obj).booleanValue();
                } else {
                    f3231h = ((Boolean) FlyMeta.get(null, m3412b("006;gbcjeegjfjgg"), cls, bool)).booleanValue();
                }
                Object obj2 = FlyMeta.get(null, "custom-elog", cls);
                if (obj2 != null) {
                    f3232i = ((Boolean) obj2).booleanValue();
                } else {
                    f3232i = ((Boolean) FlyMeta.get(null, m3412b("008!gbcjeegj_ef5cjdi"), cls, Boolean.TRUE)).booleanValue();
                }
                Object obj3 = FlyMeta.get(null, "custom-GPP", cls);
                if (obj3 != null) {
                    f3233j = ((Boolean) obj3).booleanValue();
                } else {
                    f3233j = ((Boolean) FlyMeta.get(null, m3412b("007-gbcjeegjhcfkfk"), cls, bool)).booleanValue();
                }
                Object obj4 = FlyMeta.get(null, "custom-Nerr", cls);
                if (obj4 != null) {
                    f3234k = ((Boolean) obj4).booleanValue();
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    /* renamed from: b */
    public static String m3412b(String str) {
        return C2792r.m3354a(str, 98);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> T m3409a(String str, Class<T> cls, FlyProduct flyProduct) {
        T t2;
        GZIPInputStream gZIPInputStream;
        HashMap<String, Object> map;
        GZIPInputStream gZIPInputStream2;
        Object obj;
        T tCast = null;
        try {
            String strM3410a = m3410a(flyProduct);
            if (f3242s.containsKey(strM3410a)) {
                map = f3242s.get(strM3410a);
                gZIPInputStream = null;
            } else {
                try {
                    gZIPInputStream = new GZIPInputStream(FlySDK.getContext().getResources().getAssets().open(strM3410a));
                    try {
                        ObjectInputStream objectInputStream = new ObjectInputStream(gZIPInputStream);
                        try {
                            HashMap<String, Object> map2 = (HashMap) objectInputStream.readObject();
                            if (map2 != null) {
                                try {
                                    if (!map2.isEmpty()) {
                                        f3242s.put(strM3410a, map2);
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                            map = map2;
                            gZIPInputStream2 = objectInputStream;
                        } catch (Throwable unused2) {
                            map = null;
                            gZIPInputStream2 = objectInputStream;
                        }
                    } catch (Throwable unused3) {
                        map = null;
                        gZIPInputStream2 = null;
                    }
                } catch (Throwable unused4) {
                    map = null;
                    gZIPInputStream = null;
                }
                if (map != null) {
                    try {
                        if (!map.isEmpty()) {
                            obj = map.get(str);
                            if (m3412b("009;gbcjeegjejRhhi3eh").equals(str) && obj != 0 && (obj instanceof String)) {
                                tCast = (T) Boolean.valueOf(m3412b("003XdbGe;eh").equalsIgnoreCase(String.valueOf(obj)) || m3412b("004hTcicf8e").equalsIgnoreCase(String.valueOf(obj)));
                            } else if (obj != 0) {
                                if (cls == null) {
                                    tCast = obj;
                                } else if (cls != Void.class) {
                                    try {
                                        if (cls == Boolean.TYPE) {
                                            if (obj instanceof String) {
                                                tCast = (T) Boolean.valueOf((String) obj);
                                            } else {
                                                tCast = (T) Boolean.class.cast(obj);
                                            }
                                        } else if (cls == Integer.TYPE) {
                                            if (obj instanceof String) {
                                                tCast = (T) Integer.valueOf((String) obj);
                                            } else {
                                                tCast = (T) Integer.class.cast(obj);
                                            }
                                        } else if (cls == Byte.TYPE) {
                                            if (obj instanceof String) {
                                                tCast = (T) Byte.valueOf((String) obj);
                                            } else {
                                                tCast = (T) Byte.class.cast(obj);
                                            }
                                        } else {
                                            Class<T> cls2 = Character.TYPE;
                                            if (cls == cls2) {
                                                if (obj instanceof String) {
                                                    tCast = cls2.cast(obj);
                                                } else {
                                                    tCast = (T) Character.class.cast(obj);
                                                }
                                            } else if (cls == Short.TYPE) {
                                                if (obj instanceof String) {
                                                    tCast = (T) Short.valueOf((String) obj);
                                                } else {
                                                    tCast = (T) Short.class.cast(obj);
                                                }
                                            } else if (cls == Long.TYPE) {
                                                if (obj instanceof String) {
                                                    tCast = (T) Long.valueOf((String) obj);
                                                } else {
                                                    tCast = (T) Long.class.cast(obj);
                                                }
                                            } else if (cls == Float.TYPE) {
                                                if (obj instanceof String) {
                                                    tCast = (T) Float.valueOf((String) obj);
                                                } else {
                                                    tCast = (T) Float.class.cast(obj);
                                                }
                                            } else if (cls == Double.TYPE) {
                                                if (obj instanceof String) {
                                                    tCast = (T) Double.valueOf((String) obj);
                                                } else {
                                                    tCast = (T) Double.class.cast(obj);
                                                }
                                            } else {
                                                tCast = cls.cast(obj);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            FlyLog.getInstance().d(th);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            tCast = (T) gZIPInputStream2;
                                            t2 = obj;
                                            try {
                                                FlyLog.getInstance().d(th);
                                                C2792r.m3361a(tCast, gZIPInputStream);
                                                return t2;
                                            } catch (Throwable th3) {
                                                C2792r.m3361a(tCast, gZIPInputStream);
                                                throw th3;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = 0;
                    }
                }
                C2792r.m3361a(gZIPInputStream2, gZIPInputStream);
                return tCast;
            }
            gZIPInputStream2 = gZIPInputStream;
            if (map != null) {
            }
            C2792r.m3361a(gZIPInputStream2, gZIPInputStream);
            return tCast;
        } catch (Throwable th5) {
            th = th5;
            t2 = null;
            gZIPInputStream = null;
        }
    }

    /* renamed from: a */
    public static <T> T m3408a(String str) {
        try {
            Bundle bundle = cn.fly.tools.b.c.a(FlySDK.getContext()).d().a(FlySDK.getContext().getPackageName(), 128).metaData;
            if (bundle != null) {
                T t2 = (T) bundle.get(str);
                if (m3412b("009Cgbcjeegjej-hhi5eh").equals(str) && t2 != null && (t2 instanceof String)) {
                    return (T) Boolean.valueOf(m3412b("003;db=e>eh").equalsIgnoreCase(String.valueOf(t2)));
                }
                if (t2 != null) {
                    return t2;
                }
            }
            return null;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    /* renamed from: a */
    private static String m3410a(FlyProduct flyProduct) {
        if (flyProduct != null) {
            try {
                String productTag = flyProduct.getProductTag();
                if (m3412b("008Tdkejecfifhdkekhb").equals(productTag)) {
                    return f3237n;
                }
                if (m3412b("0062dkgbdkdkekhb").equals(productTag)) {
                    return f3240q;
                }
                if (m3412b("007Vgbfgeieddddfhb").equals(productTag)) {
                    return f3241r;
                }
                if (m3412b("007Kgbfgeifkdjdkej").equals(productTag)) {
                    return f3238o;
                }
                if (m3412b("009Wdkfhdcfjfhfiddfbhk").equals(productTag)) {
                    return f3239p;
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return "FlySDK.mt";
    }
}
