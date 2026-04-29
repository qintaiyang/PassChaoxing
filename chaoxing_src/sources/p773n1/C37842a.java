package p773n1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.reader.AbstractC4030k;
import com.alibaba.fastjson2.reader.C4058m5;
import com.alibaba.fastjson2.reader.C4150u9;
import com.alibaba.fastjson2.reader.C4205z9;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.util.C4271s0;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.function.Function;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import p1035w1.C41018p2;
import p1035w1.C41043s3;
import p1035w1.InterfaceC41010o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37842a {

    /* renamed from: a */
    public static Class f139724a;

    /* renamed from: b */
    public static Class f139725b;

    /* renamed from: c */
    public static Class f139726c;

    /* renamed from: d */
    public static Class f139727d;

    /* renamed from: e */
    public static Class f139728e;

    /* renamed from: f */
    public static Class f139729f;

    /* renamed from: g */
    public static Method f139730g;

    /* renamed from: h */
    public static Method f139731h;

    /* renamed from: i */
    public static Method f139732i;

    /* renamed from: j */
    public static Method f139733j;

    /* renamed from: k */
    public static Method f139734k;

    /* renamed from: l */
    public static Method f139735l;

    /* renamed from: m */
    public static Method f139736m;

    /* renamed from: n */
    public static Method f139737n;

    /* renamed from: a */
    public static InterfaceC4144u3 m155667a() {
        if (f139724a == null) {
            f139724a = C4271s0.m11198n("javax.money.Monetary");
        }
        if (f139729f == null) {
            f139729f = C4271s0.m11198n("javax.money.CurrencyUnit");
        }
        if (f139736m == null) {
            try {
                f139736m = f139724a.getMethod("getCurrency", String.class, String[].class);
            } catch (NoSuchMethodException e11) {
                throw new JSONException("method not found : javax.money.Monetary.getCurrency", e11);
            }
        }
        return C4150u9.m10975c(f139729f, String.class, f139736m);
    }

    /* renamed from: b */
    public static Object m155668b(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f139728e == null) {
            f139728e = C4271s0.m11198n("javax.money.NumberValue");
        }
        if (f139729f == null) {
            f139729f = C4271s0.m11198n("javax.money.CurrencyUnit");
        }
        if (f139724a == null) {
            f139724a = C4271s0.m11198n("javax.money.Monetary");
        }
        if (f139726c == null) {
            f139726c = C4271s0.m11198n("javax.money.MonetaryAmountFactory");
        }
        if (f139732i == null) {
            try {
                f139732i = f139724a.getMethod("getDefaultAmountFactory", null);
            } catch (NoSuchMethodException e11) {
                throw new JSONException("method not found : javax.money.Monetary.getDefaultAmountFactory", e11);
            }
        }
        if (f139733j == null) {
            try {
                f139733j = f139726c.getMethod("setCurrency", f139729f);
            } catch (NoSuchMethodException e12) {
                throw new JSONException("method not found : \"javax.money.MonetaryAmountFactory.setCurrency", e12);
            }
        }
        if (f139734k == null) {
            try {
                f139734k = f139726c.getMethod("setNumber", Number.class);
            } catch (NoSuchMethodException e13) {
                throw new JSONException("method not found : \"javax.money.MonetaryAmountFactory.setNumber", e13);
            }
        }
        if (f139735l == null) {
            try {
                f139735l = f139726c.getMethod("create", null);
            } catch (NoSuchMethodException e14) {
                throw new JSONException("method not found : \"javax.money.MonetaryAmountFactory.create", e14);
            }
        }
        try {
            Object objInvoke = f139732i.invoke(null, null);
            if (obj != null) {
                try {
                    f139733j.invoke(objInvoke, obj);
                } catch (Exception e15) {
                    throw new JSONException("setCurrency error", e15);
                }
            }
            if (obj2 != null) {
                try {
                    f139734k.invoke(objInvoke, obj2);
                } catch (Exception e16) {
                    throw new JSONException("setCurrency error", e16);
                }
            }
            try {
                return f139735l.invoke(objInvoke, null);
            } catch (Exception e17) {
                throw new JSONException("create error", e17);
            }
        } catch (IllegalAccessException | InvocationTargetException e18) {
            throw new JSONException("numberValue error", e18);
        }
    }

    /* renamed from: c */
    public static InterfaceC4144u3 m155669c() throws NoSuchMethodException, SecurityException {
        if (f139728e == null) {
            f139728e = C4271s0.m11198n("javax.money.NumberValue");
        }
        if (f139729f == null) {
            f139729f = C4271s0.m11198n("javax.money.CurrencyUnit");
        }
        try {
            Method method = C37842a.class.getMethod("b", Object.class, Object.class);
            String[] strArr = {"currency", OPPOHomeBader.f139275e};
            C4058m5 c4058m5 = C4058m5.f8377a;
            Function functionM10933j = c4058m5.m10933j(method, strArr);
            Class cls = f139729f;
            AbstractC4030k abstractC4030kM10946w = c4058m5.m10946w(C37842a.class, C37842a.class, "currency", 0, 0L, null, cls, cls, "currency", null, null);
            Class cls2 = f139727d;
            return new C4205z9(null, null, null, 0L, functionM10933j, null, strArr, new AbstractC4030k[]{abstractC4030kM10946w, c4058m5.m10946w(C37842a.class, C37842a.class, OPPOHomeBader.f139275e, 0, 0L, null, cls2, cls2, OPPOHomeBader.f139275e, null, null)}, null);
        } catch (NoSuchMethodException e11) {
            throw new JSONException("createMonetaryAmountReader error", e11);
        }
    }

    /* renamed from: d */
    public static InterfaceC41010o2 m155670d() {
        if (f139724a == null) {
            f139724a = C4271s0.m11198n("javax.money.Monetary");
        }
        if (f139725b == null) {
            f139725b = C4271s0.m11198n("javax.money.MonetaryAmount");
        }
        if (f139728e == null) {
            f139728e = C4271s0.m11198n("javax.money.NumberValue");
        }
        if (f139729f == null) {
            f139729f = C4271s0.m11198n("javax.money.CurrencyUnit");
        }
        if (f139730g == null) {
            try {
                f139730g = f139725b.getMethod("getCurrency", null);
            } catch (NoSuchMethodException e11) {
                throw new JSONException("method not found : javax.money.Monetary.getCurrency", e11);
            }
        }
        if (f139731h == null) {
            try {
                f139731h = f139725b.getMethod("getNumber", null);
            } catch (NoSuchMethodException e12) {
                throw new JSONException("method not found : javax.money.Monetary.getCurrency", e12);
            }
        }
        C41043s3 c41043s3 = C41043s3.f149170a;
        return new C41018p2(f139725b, Arrays.asList(c41043s3.m166155f(f139724a, "currency", null, f139730g), c41043s3.m166155f(f139724a, OPPOHomeBader.f139275e, null, f139731h)));
    }

    /* renamed from: e */
    public static InterfaceC4144u3 m155671e() {
        if (f139727d == null) {
            f139727d = C4271s0.m11198n("org.javamoney.moneta.spi.DefaultNumberValue");
        }
        if (f139737n == null) {
            try {
                f139737n = f139727d.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, Number.class);
            } catch (NoSuchMethodException e11) {
                throw new JSONException("method not found : org.javamoney.moneta.spi.DefaultNumberValue.of", e11);
            }
        }
        if (f139728e == null) {
            f139728e = C4271s0.m11198n("javax.money.NumberValue");
        }
        return C4150u9.m10975c(f139728e, BigDecimal.class, f139737n);
    }

    /* renamed from: f */
    public static InterfaceC41010o2 m155672f() {
        return new C37843b();
    }
}
