package cn.fly.commons;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p053b.C2933c;
import java.io.ObjectInputStream;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;

/* renamed from: cn.fly.commons.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2881x {

    /* renamed from: a */
    public static volatile String f3466a = null;

    /* renamed from: b */
    public static volatile String f3467b = null;

    /* renamed from: c */
    public static volatile String f3468c = null;

    /* renamed from: d */
    public static volatile String f3469d = null;

    /* renamed from: e */
    public static volatile InternationalDomain f3470e = null;

    /* renamed from: f */
    public static volatile boolean f3471f = true;

    /* renamed from: g */
    public static volatile boolean f3472g = false;

    /* renamed from: h */
    public static volatile boolean f3473h = false;

    /* renamed from: i */
    public static volatile boolean f3474i = true;

    /* renamed from: j */
    public static volatile boolean f3475j = false;

    /* renamed from: k */
    public static volatile boolean f3476k = true;

    /* renamed from: l */
    public static volatile String f3477l;

    /* renamed from: m */
    private static AtomicBoolean f3478m = new AtomicBoolean(false);

    /* renamed from: n */
    private static final String f3479n = m3681b("011GdkUgcYciDe dkekhbckce$h");

    /* renamed from: o */
    private static final String f3480o = m3681b("010)gbcjeefkcfeh)gRckceIh");

    /* renamed from: p */
    private static final String f3481p = m3681b("0121dk eb3fjDe!cichdedbckceCh");

    /* renamed from: q */
    private static final String f3482q = m3681b("009OdkgbdkdkekhbckceXh");

    /* renamed from: r */
    private static final String f3483r = m3681b("010LgbcjeeedchFd%dgckce.h");

    /* renamed from: s */
    private static HashMap<String, HashMap<String, Object>> f3484s = new HashMap<>();

    /* renamed from: a */
    public static void m3680a(Context context) {
        try {
            if (f3478m.compareAndSet(false, true)) {
                try {
                    if (f3466a == null) {
                        String str = (String) FlyMeta.get(null, "custom-AppKey", String.class, null);
                        if (TextUtils.isEmpty(str)) {
                            str = (String) FlyMeta.get(null, m3681b("010RgbcjeegjecNii[hb4e5db"), String.class, null);
                        }
                        if (TextUtils.isEmpty(str)) {
                            String strM3186o = C2806ae.m3141b().m3186o();
                            if (TextUtils.isEmpty(strM3186o)) {
                                strM3186o = C2802aa.m3095i();
                            }
                            if (!TextUtils.isEmpty(strM3186o)) {
                                f3468c = strM3186o;
                                C2806ae.m3141b().m3173e(strM3186o);
                            }
                        } else {
                            f3466a = str;
                            f3468c = str;
                            C2806ae.m3141b().m3173e(str);
                        }
                    }
                    if (f3467b == null) {
                        String str2 = (String) FlyMeta.get(null, "custom-AppSecret", String.class, null);
                        if (TextUtils.isEmpty(str2)) {
                            str2 = (String) FlyMeta.get(null, m3681b("013ZgbcjeegjecMiiEdkMebHci8eh"), String.class, null);
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = (String) FlyMeta.get(null, m3681b("012Cgbcjeegjec3ii[dk'eJci;eh"), String.class, null);
                        }
                        if (TextUtils.isEmpty(str2)) {
                            String strM3187p = C2806ae.m3141b().m3187p();
                            if (!TextUtils.isEmpty(strM3187p)) {
                                f3469d = strM3187p;
                            }
                        } else {
                            f3467b = str2;
                            f3469d = str2;
                            C2806ae.m3141b().m3176f(str2);
                        }
                    }
                } catch (Throwable unused) {
                }
                try {
                    String str3 = (String) FlyMeta.get(null, "custom-Domain", String.class, null);
                    if (TextUtils.isEmpty(str3)) {
                        str3 = (String) FlyMeta.get(null, m3681b("006<ekcjce+c:ch?d"), String.class, null);
                    }
                    if (str3 != null) {
                        f3470e = InternationalDomain.domainOf(str3);
                    }
                } catch (Throwable unused2) {
                    f3470e = InternationalDomain.DEFAULT;
                }
                f3477l = (String) FlyMeta.get(null, "custom-OdVivoAppId", String.class, null);
                if (TextUtils.isEmpty(f3477l)) {
                    f3477l = (String) FlyMeta.get(null, m3681b("015Ngbcjeegjfgcbfjchcccjec8iiKddcb"), String.class, null);
                }
                Class cls = Boolean.TYPE;
                Boolean bool = Boolean.FALSE;
                f3471f = ((Boolean) FlyMeta.get(null, "custom-Https", cls, bool)).booleanValue();
                f3472g = ((Boolean) FlyMeta.get(null, m3681b("009.gbcjeegjejVhhiNeh"), cls, bool)).booleanValue();
                Object obj = FlyMeta.get(null, "custom-V6", cls);
                if (obj != null) {
                    f3473h = ((Boolean) obj).booleanValue();
                } else {
                    f3473h = ((Boolean) FlyMeta.get(null, m3681b("006;gbcjeegjfjgg"), cls, bool)).booleanValue();
                }
                Object obj2 = FlyMeta.get(null, "custom-elog", cls);
                if (obj2 != null) {
                    f3474i = ((Boolean) obj2).booleanValue();
                } else {
                    f3474i = ((Boolean) FlyMeta.get(null, m3681b("008!gbcjeegj_ef5cjdi"), cls, Boolean.TRUE)).booleanValue();
                }
                Object obj3 = FlyMeta.get(null, "custom-GPP", cls);
                if (obj3 != null) {
                    f3475j = ((Boolean) obj3).booleanValue();
                } else {
                    f3475j = ((Boolean) FlyMeta.get(null, m3681b("007-gbcjeegjhcfkfk"), cls, bool)).booleanValue();
                }
                Object obj4 = FlyMeta.get(null, "custom-Nerr", cls);
                if (obj4 != null) {
                    f3476k = ((Boolean) obj4).booleanValue();
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }

    /* renamed from: b */
    public static String m3681b(String str) {
        return C2875r.m3626a(str, 98);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> T m3678a(String str, Class<T> cls, FlyProduct flyProduct) {
        T t9;
        GZIPInputStream gZIPInputStream;
        HashMap<String, Object> map;
        GZIPInputStream gZIPInputStream2;
        Object obj;
        T tCast = null;
        try {
            String strM3679a = m3679a(flyProduct);
            if (f3484s.containsKey(strM3679a)) {
                map = f3484s.get(strM3679a);
                gZIPInputStream = null;
            } else {
                try {
                    gZIPInputStream = new GZIPInputStream(FlySDK.getContext().getResources().getAssets().open(strM3679a));
                    try {
                        ObjectInputStream objectInputStream = new ObjectInputStream(gZIPInputStream);
                        try {
                            HashMap<String, Object> map2 = (HashMap) objectInputStream.readObject();
                            if (map2 != null) {
                                try {
                                    if (!map2.isEmpty()) {
                                        f3484s.put(strM3679a, map2);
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
                            if (m3681b("009;gbcjeegjejRhhi3eh").equals(str) && obj != 0 && (obj instanceof String)) {
                                tCast = (T) Boolean.valueOf(m3681b("003XdbGe;eh").equalsIgnoreCase(String.valueOf(obj)) || m3681b("004hTcicf8e").equalsIgnoreCase(String.valueOf(obj)));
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
                                            FlyLog.getInstance().m4629d(th);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            tCast = (T) gZIPInputStream2;
                                            t9 = obj;
                                            try {
                                                FlyLog.getInstance().m4629d(th);
                                                C2875r.m3633a(tCast, gZIPInputStream);
                                                return t9;
                                            } catch (Throwable th3) {
                                                C2875r.m3633a(tCast, gZIPInputStream);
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
                C2875r.m3633a(gZIPInputStream2, gZIPInputStream);
                return tCast;
            }
            gZIPInputStream2 = gZIPInputStream;
            if (map != null) {
            }
            C2875r.m3633a(gZIPInputStream2, gZIPInputStream);
            return tCast;
        } catch (Throwable th5) {
            th = th5;
            t9 = null;
            gZIPInputStream = null;
        }
    }

    /* renamed from: a */
    public static <T> T m3677a(String str) {
        try {
            Bundle bundle = C2933c.m4413a(FlySDK.getContext()).m4418d().mo4217a(FlySDK.getContext().getPackageName(), 128).metaData;
            if (bundle != null) {
                T t9 = (T) bundle.get(str);
                if (m3681b("009Cgbcjeegjej-hhi5eh").equals(str) && t9 != null && (t9 instanceof String)) {
                    return (T) Boolean.valueOf(m3681b("003;db=e>eh").equalsIgnoreCase(String.valueOf(t9)));
                }
                if (t9 != null) {
                    return t9;
                }
            }
            return null;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    /* renamed from: a */
    private static String m3679a(FlyProduct flyProduct) {
        if (flyProduct != null) {
            try {
                String productTag = flyProduct.getProductTag();
                if (m3681b("008Tdkejecfifhdkekhb").equals(productTag)) {
                    return f3479n;
                }
                if (m3681b("0062dkgbdkdkekhb").equals(productTag)) {
                    return f3482q;
                }
                if (m3681b("007Vgbfgeieddddfhb").equals(productTag)) {
                    return f3483r;
                }
                if (m3681b("007Kgbfgeifkdjdkej").equals(productTag)) {
                    return f3480o;
                }
                if (m3681b("009Wdkfhdcfjfhfiddfbhk").equals(productTag)) {
                    return f3481p;
                }
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
        return "FlySDK.mt";
    }
}
