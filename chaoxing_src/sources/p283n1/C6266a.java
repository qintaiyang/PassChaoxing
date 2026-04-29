package p283n1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.reader.AbstractC3504k;
import com.alibaba.fastjson2.reader.C3532m5;
import com.alibaba.fastjson2.reader.C3624u9;
import com.alibaba.fastjson2.reader.C3679z9;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import com.alibaba.fastjson2.util.C3745s0;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.function.Function;
import p379w1.C7585p2;
import p379w1.C7610s3;
import p379w1.InterfaceC7577o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6266a {

    /* renamed from: a */
    public static Class f19268a;

    /* renamed from: b */
    public static Class f19269b;

    /* renamed from: c */
    public static Class f19270c;

    /* renamed from: d */
    public static Class f19271d;

    /* renamed from: e */
    public static Class f19272e;

    /* renamed from: f */
    public static Class f19273f;

    /* renamed from: g */
    public static Method f19274g;

    /* renamed from: h */
    public static Method f19275h;

    /* renamed from: i */
    public static Method f19276i;

    /* renamed from: j */
    public static Method f19277j;

    /* renamed from: k */
    public static Method f19278k;

    /* renamed from: l */
    public static Method f19279l;

    /* renamed from: m */
    public static Method f19280m;

    /* renamed from: n */
    public static Method f19281n;

    /* renamed from: a */
    public static InterfaceC3618u3 m20855a() {
        if (f19268a == null) {
            f19268a = C3745s0.m7916n("javax.money.Monetary");
        }
        if (f19273f == null) {
            f19273f = C3745s0.m7916n("javax.money.CurrencyUnit");
        }
        if (f19280m == null) {
            try {
                f19280m = f19268a.getMethod("getCurrency", String.class, String[].class);
            } catch (NoSuchMethodException e10) {
                throw new JSONException("method not found : javax.money.Monetary.getCurrency", e10);
            }
        }
        return C3624u9.m7693c(f19273f, String.class, f19280m);
    }

    /* renamed from: b */
    public static Object m20856b(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f19272e == null) {
            f19272e = C3745s0.m7916n("javax.money.NumberValue");
        }
        if (f19273f == null) {
            f19273f = C3745s0.m7916n("javax.money.CurrencyUnit");
        }
        if (f19268a == null) {
            f19268a = C3745s0.m7916n("javax.money.Monetary");
        }
        if (f19270c == null) {
            f19270c = C3745s0.m7916n("javax.money.MonetaryAmountFactory");
        }
        if (f19276i == null) {
            try {
                f19276i = f19268a.getMethod("getDefaultAmountFactory", null);
            } catch (NoSuchMethodException e10) {
                throw new JSONException("method not found : javax.money.Monetary.getDefaultAmountFactory", e10);
            }
        }
        if (f19277j == null) {
            try {
                f19277j = f19270c.getMethod("setCurrency", f19273f);
            } catch (NoSuchMethodException e11) {
                throw new JSONException("method not found : \"javax.money.MonetaryAmountFactory.setCurrency", e11);
            }
        }
        if (f19278k == null) {
            try {
                f19278k = f19270c.getMethod("setNumber", Number.class);
            } catch (NoSuchMethodException e12) {
                throw new JSONException("method not found : \"javax.money.MonetaryAmountFactory.setNumber", e12);
            }
        }
        if (f19279l == null) {
            try {
                f19279l = f19270c.getMethod("create", null);
            } catch (NoSuchMethodException e13) {
                throw new JSONException("method not found : \"javax.money.MonetaryAmountFactory.create", e13);
            }
        }
        try {
            Object objInvoke = f19276i.invoke(null, null);
            if (obj != null) {
                try {
                    f19277j.invoke(objInvoke, obj);
                } catch (Exception e14) {
                    throw new JSONException("setCurrency error", e14);
                }
            }
            if (obj2 != null) {
                try {
                    f19278k.invoke(objInvoke, obj2);
                } catch (Exception e15) {
                    throw new JSONException("setCurrency error", e15);
                }
            }
            try {
                return f19279l.invoke(objInvoke, null);
            } catch (Exception e16) {
                throw new JSONException("create error", e16);
            }
        } catch (IllegalAccessException | InvocationTargetException e17) {
            throw new JSONException("numberValue error", e17);
        }
    }

    /* renamed from: c */
    public static InterfaceC3618u3 m20857c() throws NoSuchMethodException, SecurityException {
        if (f19272e == null) {
            f19272e = C3745s0.m7916n("javax.money.NumberValue");
        }
        if (f19273f == null) {
            f19273f = C3745s0.m7916n("javax.money.CurrencyUnit");
        }
        try {
            Method method = C6266a.class.getMethod("b", Object.class, Object.class);
            String[] strArr = {"currency", "number"};
            C3532m5 c3532m5 = C3532m5.f6650a;
            Function functionM7651j = c3532m5.m7651j(method, strArr);
            Class cls = f19273f;
            AbstractC3504k abstractC3504kM7664w = c3532m5.m7664w(C6266a.class, C6266a.class, "currency", 0, 0L, null, cls, cls, "currency", null, null);
            Class cls2 = f19271d;
            return new C3679z9(null, null, null, 0L, functionM7651j, null, strArr, new AbstractC3504k[]{abstractC3504kM7664w, c3532m5.m7664w(C6266a.class, C6266a.class, "number", 0, 0L, null, cls2, cls2, "number", null, null)}, null);
        } catch (NoSuchMethodException e10) {
            throw new JSONException("createMonetaryAmountReader error", e10);
        }
    }

    /* renamed from: d */
    public static InterfaceC7577o2 m20858d() {
        if (f19268a == null) {
            f19268a = C3745s0.m7916n("javax.money.Monetary");
        }
        if (f19269b == null) {
            f19269b = C3745s0.m7916n("javax.money.MonetaryAmount");
        }
        if (f19272e == null) {
            f19272e = C3745s0.m7916n("javax.money.NumberValue");
        }
        if (f19273f == null) {
            f19273f = C3745s0.m7916n("javax.money.CurrencyUnit");
        }
        if (f19274g == null) {
            try {
                f19274g = f19269b.getMethod("getCurrency", null);
            } catch (NoSuchMethodException e10) {
                throw new JSONException("method not found : javax.money.Monetary.getCurrency", e10);
            }
        }
        if (f19275h == null) {
            try {
                f19275h = f19269b.getMethod("getNumber", null);
            } catch (NoSuchMethodException e11) {
                throw new JSONException("method not found : javax.money.Monetary.getCurrency", e11);
            }
        }
        C7610s3 c7610s3 = C7610s3.f23513a;
        return new C7585p2(f19269b, Arrays.asList(c7610s3.m25099f(f19268a, "currency", null, f19274g), c7610s3.m25099f(f19268a, "number", null, f19275h)));
    }

    /* renamed from: e */
    public static InterfaceC3618u3 m20859e() {
        if (f19271d == null) {
            f19271d = C3745s0.m7916n("org.javamoney.moneta.spi.DefaultNumberValue");
        }
        if (f19281n == null) {
            try {
                f19281n = f19271d.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, Number.class);
            } catch (NoSuchMethodException e10) {
                throw new JSONException("method not found : org.javamoney.moneta.spi.DefaultNumberValue.of", e10);
            }
        }
        if (f19272e == null) {
            f19272e = C3745s0.m7916n("javax.money.NumberValue");
        }
        return C3624u9.m7693c(f19272e, BigDecimal.class, f19281n);
    }

    /* renamed from: f */
    public static InterfaceC7577o2 m20860f() {
        return new C6267b();
    }
}
