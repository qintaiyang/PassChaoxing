package cn.fly.commons;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p086b.C3449c;
import java.io.ObjectInputStream;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;

/* renamed from: cn.fly.commons.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3397x {

    /* renamed from: a */
    public static volatile String f5173a = null;

    /* renamed from: b */
    public static volatile String f5174b = null;

    /* renamed from: c */
    public static volatile String f5175c = null;

    /* renamed from: d */
    public static volatile String f5176d = null;

    /* renamed from: e */
    public static volatile InternationalDomain f5177e = null;

    /* renamed from: f */
    public static volatile boolean f5178f = true;

    /* renamed from: g */
    public static volatile boolean f5179g = false;

    /* renamed from: h */
    public static volatile boolean f5180h = false;

    /* renamed from: i */
    public static volatile boolean f5181i = true;

    /* renamed from: j */
    public static volatile boolean f5182j = false;

    /* renamed from: k */
    public static volatile boolean f5183k = true;

    /* renamed from: l */
    public static volatile String f5184l;

    /* renamed from: m */
    private static AtomicBoolean f5185m = new AtomicBoolean(false);

    /* renamed from: n */
    private static final String f5186n = m6972b("011GdkUgcYciDe dkekhbckce$h");

    /* renamed from: o */
    private static final String f5187o = m6972b("010)gbcjeefkcfeh)gRckceIh");

    /* renamed from: p */
    private static final String f5188p = m6972b("0121dk eb3fjDe!cichdedbckceCh");

    /* renamed from: q */
    private static final String f5189q = m6972b("009OdkgbdkdkekhbckceXh");

    /* renamed from: r */
    private static final String f5190r = m6972b("010LgbcjeeedchFd%dgckce.h");

    /* renamed from: s */
    private static HashMap<String, HashMap<String, Object>> f5191s = new HashMap<>();

    /* renamed from: a */
    public static void m6971a(Context context) {
        try {
            if (f5185m.compareAndSet(false, true)) {
                try {
                    if (f5173a == null) {
                        String str = (String) FlyMeta.get(null, "custom-AppKey", String.class, null);
                        if (TextUtils.isEmpty(str)) {
                            str = (String) FlyMeta.get(null, m6972b("010RgbcjeegjecNii[hb4e5db"), String.class, null);
                        }
                        if (TextUtils.isEmpty(str)) {
                            String strM6477o = C3322ae.m6432b().m6477o();
                            if (TextUtils.isEmpty(strM6477o)) {
                                strM6477o = C3318aa.m6386i();
                            }
                            if (!TextUtils.isEmpty(strM6477o)) {
                                f5175c = strM6477o;
                                C3322ae.m6432b().m6464e(strM6477o);
                            }
                        } else {
                            f5173a = str;
                            f5175c = str;
                            C3322ae.m6432b().m6464e(str);
                        }
                    }
                    if (f5174b == null) {
                        String str2 = (String) FlyMeta.get(null, "custom-AppSecret", String.class, null);
                        if (TextUtils.isEmpty(str2)) {
                            str2 = (String) FlyMeta.get(null, m6972b("013ZgbcjeegjecMiiEdkMebHci8eh"), String.class, null);
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = (String) FlyMeta.get(null, m6972b("012Cgbcjeegjec3ii[dk'eJci;eh"), String.class, null);
                        }
                        if (TextUtils.isEmpty(str2)) {
                            String strM6478p = C3322ae.m6432b().m6478p();
                            if (!TextUtils.isEmpty(strM6478p)) {
                                f5176d = strM6478p;
                            }
                        } else {
                            f5174b = str2;
                            f5176d = str2;
                            C3322ae.m6432b().m6467f(str2);
                        }
                    }
                } catch (Throwable unused) {
                }
                try {
                    String str3 = (String) FlyMeta.get(null, "custom-Domain", String.class, null);
                    if (TextUtils.isEmpty(str3)) {
                        str3 = (String) FlyMeta.get(null, m6972b("006<ekcjce+c:ch?d"), String.class, null);
                    }
                    if (str3 != null) {
                        f5177e = InternationalDomain.domainOf(str3);
                    }
                } catch (Throwable unused2) {
                    f5177e = InternationalDomain.DEFAULT;
                }
                f5184l = (String) FlyMeta.get(null, "custom-OdVivoAppId", String.class, null);
                if (TextUtils.isEmpty(f5184l)) {
                    f5184l = (String) FlyMeta.get(null, m6972b("015Ngbcjeegjfgcbfjchcccjec8iiKddcb"), String.class, null);
                }
                Class cls = Boolean.TYPE;
                Boolean bool = Boolean.FALSE;
                f5178f = ((Boolean) FlyMeta.get(null, "custom-Https", cls, bool)).booleanValue();
                f5179g = ((Boolean) FlyMeta.get(null, m6972b("009.gbcjeegjejVhhiNeh"), cls, bool)).booleanValue();
                Object obj = FlyMeta.get(null, "custom-V6", cls);
                if (obj != null) {
                    f5180h = ((Boolean) obj).booleanValue();
                } else {
                    f5180h = ((Boolean) FlyMeta.get(null, m6972b("006;gbcjeegjfjgg"), cls, bool)).booleanValue();
                }
                Object obj2 = FlyMeta.get(null, "custom-elog", cls);
                if (obj2 != null) {
                    f5181i = ((Boolean) obj2).booleanValue();
                } else {
                    f5181i = ((Boolean) FlyMeta.get(null, m6972b("008!gbcjeegj_ef5cjdi"), cls, Boolean.TRUE)).booleanValue();
                }
                Object obj3 = FlyMeta.get(null, "custom-GPP", cls);
                if (obj3 != null) {
                    f5182j = ((Boolean) obj3).booleanValue();
                } else {
                    f5182j = ((Boolean) FlyMeta.get(null, m6972b("007-gbcjeegjhcfkfk"), cls, bool)).booleanValue();
                }
                Object obj4 = FlyMeta.get(null, "custom-Nerr", cls);
                if (obj4 != null) {
                    f5183k = ((Boolean) obj4).booleanValue();
                }
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    /* renamed from: b */
    public static String m6972b(String str) {
        return C3391r.m6917a(str, 98);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> T m6969a(String str, Class<T> cls, FlyProduct flyProduct) {
        T t11;
        GZIPInputStream gZIPInputStream;
        HashMap<String, Object> map;
        GZIPInputStream gZIPInputStream2;
        Object obj;
        T tCast = null;
        try {
            String strM6970a = m6970a(flyProduct);
            if (f5191s.containsKey(strM6970a)) {
                map = f5191s.get(strM6970a);
                gZIPInputStream = null;
            } else {
                try {
                    gZIPInputStream = new GZIPInputStream(FlySDK.getContext().getResources().getAssets().open(strM6970a));
                    try {
                        ObjectInputStream objectInputStream = new ObjectInputStream(gZIPInputStream);
                        try {
                            HashMap<String, Object> map2 = (HashMap) objectInputStream.readObject();
                            if (map2 != null) {
                                try {
                                    if (!map2.isEmpty()) {
                                        f5191s.put(strM6970a, map2);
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
                            if (m6972b("009;gbcjeegjejRhhi3eh").equals(str) && obj != 0 && (obj instanceof String)) {
                                tCast = (T) Boolean.valueOf(m6972b("003XdbGe;eh").equalsIgnoreCase(String.valueOf(obj)) || m6972b("004hTcicf8e").equalsIgnoreCase(String.valueOf(obj)));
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
                                    } catch (Throwable th2) {
                                        try {
                                            FlyLog.getInstance().m7920d(th2);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            tCast = (T) gZIPInputStream2;
                                            t11 = obj;
                                            try {
                                                FlyLog.getInstance().m7920d(th);
                                                C3391r.m6924a(tCast, gZIPInputStream);
                                                return t11;
                                            } catch (Throwable th4) {
                                                C3391r.m6924a(tCast, gZIPInputStream);
                                                throw th4;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        obj = 0;
                    }
                }
                C3391r.m6924a(gZIPInputStream2, gZIPInputStream);
                return tCast;
            }
            gZIPInputStream2 = gZIPInputStream;
            if (map != null) {
            }
            C3391r.m6924a(gZIPInputStream2, gZIPInputStream);
            return tCast;
        } catch (Throwable th6) {
            th = th6;
            t11 = null;
            gZIPInputStream = null;
        }
    }

    /* renamed from: a */
    public static <T> T m6968a(String str) {
        try {
            Bundle bundle = C3449c.m7704a(FlySDK.getContext()).m7709d().mo7508a(FlySDK.getContext().getPackageName(), 128).metaData;
            if (bundle != null) {
                T t11 = (T) bundle.get(str);
                if (m6972b("009Cgbcjeegjej-hhi5eh").equals(str) && t11 != null && (t11 instanceof String)) {
                    return (T) Boolean.valueOf(m6972b("003;db=e>eh").equalsIgnoreCase(String.valueOf(t11)));
                }
                if (t11 != null) {
                    return t11;
                }
            }
            return null;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    /* renamed from: a */
    private static String m6970a(FlyProduct flyProduct) {
        if (flyProduct != null) {
            try {
                String productTag = flyProduct.getProductTag();
                if (m6972b("008Tdkejecfifhdkekhb").equals(productTag)) {
                    return f5186n;
                }
                if (m6972b("0062dkgbdkdkekhb").equals(productTag)) {
                    return f5189q;
                }
                if (m6972b("007Vgbfgeieddddfhb").equals(productTag)) {
                    return f5190r;
                }
                if (m6972b("007Kgbfgeifkdjdkej").equals(productTag)) {
                    return f5187o;
                }
                if (m6972b("009Wdkfhdcfjfhfiddfbhk").equals(productTag)) {
                    return f5188p;
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return "FlySDK.mt";
    }
}
