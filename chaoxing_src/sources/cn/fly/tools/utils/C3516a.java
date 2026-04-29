package cn.fly.tools.utils;

import android.text.TextUtils;
import cn.fly.commons.C3387n;

/* renamed from: cn.fly.tools.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3516a {

    /* renamed from: cn.fly.tools.utils.a$a */
    public static class a {
        /* renamed from: A */
        public static int m8205A(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, "getDbm", -1, new Object[0])).intValue();
        }

        /* renamed from: q */
        public static int m8222q(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, "getBasestationId", -1, new Object[0])).intValue();
        }

        /* renamed from: z */
        public static Object m8231z(Object obj) {
            return ReflectHelper.invokeInstanceMethodNoThrow(obj, "getCellSignalStrength", null, new Object[0]);
        }

        /* renamed from: a */
        public static boolean m8206a(Object obj) {
            return ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(obj, "isRegistered", Boolean.FALSE, new Object[0])).booleanValue();
        }

        /* renamed from: b */
        public static boolean m8207b(Object obj) {
            return C3516a.m8204a(obj, C3387n.m6897a("029bcHbabhbibgbabjPgdedhfAbiRcScabjcb%deeEcc%cAcdbigbdgbd"));
        }

        /* renamed from: c */
        public static boolean m8208c(Object obj) {
            return C3516a.m8204a(obj, C3387n.m6897a("030bcSbabhbibgbabj3gdedhfUbiPc8cabjcb0deeScc*c2cdbicbbabd=b"));
        }

        /* renamed from: d */
        public static boolean m8209d(Object obj) {
            return C3516a.m8204a(obj, C3387n.m6897a("031bc(babhbibgbabjGgdedhfTbi)cMcabjcbRdeeAcc?cNcdbied1aEbabd.b"));
        }

        /* renamed from: e */
        public static boolean m8210e(Object obj) {
            return C3516a.m8204a(obj, C3387n.m6897a("029bc3babhbibgbabj[gdedhf biRc cabjcbJdeeAccUcYcdbidcMgd"));
        }

        /* renamed from: f */
        public static boolean m8211f(Object obj) {
            return C3516a.m8204a(obj, C3387n.m6897a("028bc+babhbibgbabjFgdedhfBbiHc8cabjcb$dee+cc'cAcdbicebh"));
        }

        /* renamed from: g */
        public static Object m8212g(Object obj) {
            return ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("015Xch6dgScbIdee9ccba2dcgMbg4gXca"), null, new Object[0]);
        }

        /* renamed from: h */
        public static int m8213h(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("006(ch*dgTfa@aa"), -1, new Object[0])).intValue();
        }

        /* renamed from: i */
        public static int m8214i(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("006,ch<dg>fa4ca"), -1, new Object[0])).intValue();
        }

        /* renamed from: j */
        public static int m8215j(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("0068ch6dg5dcSba"), -1, new Object[0])).intValue();
        }

        /* renamed from: k */
        public static int m8216k(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("006Qch[dgFcbbgba"), -1, new Object[0])).intValue();
        }

        /* renamed from: l */
        public static int m8217l(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("006Vch<dgDejdgBa"), -1, new Object[0])).intValue();
        }

        /* renamed from: m */
        public static int m8218m(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("011,ch0dg?cjcadgNgdHbdccba"), -1, new Object[0])).intValue();
        }

        /* renamed from: n */
        public static int m8219n(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("012YchQdg;ce_dgHdebibhcfccba"), -1, new Object[0])).intValue();
        }

        /* renamed from: o */
        public static int m8220o(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("011?chDdg:dcWbg]bg*gUbebaPd"), -1, new Object[0])).intValue();
        }

        /* renamed from: p */
        public static int m8221p(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("012%ch-dgOdcbiRc%chbgWgObebaFd"), -1, new Object[0])).intValue();
        }

        /* renamed from: r */
        public static int m8223r(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("006Ach3dg?daAba"), -1, new Object[0])).intValue();
        }

        /* renamed from: s */
        public static int m8224s(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("005=chDdg4cbbg"), -1, new Object[0])).intValue();
        }

        /* renamed from: t */
        public static int m8225t(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("006<ch)dgJej2aRbg"), -1, new Object[0])).intValue();
        }

        /* renamed from: u */
        public static int m8226u(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("009Och2dgBeg b bhcdOac"), -1, new Object[0])).intValue();
        }

        /* renamed from: v */
        public static String m8227v(Object obj) {
            return (String) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("012@chOdg:faOaa9cj=g]bhbgVcZch"), null, new Object[0]);
        }

        /* renamed from: w */
        public static String m8228w(Object obj) {
            return (String) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("012KchHdg,fa_caZcjPg3bhbg%cXch"), null, new Object[0]);
        }

        /* renamed from: x */
        public static long m8229x(Object obj) {
            return ((Long) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("006?ch>dg,ce aAbg"), -1L, new Object[0])).longValue();
        }

        /* renamed from: y */
        public static int m8230y(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3387n.m6897a("010OchPdgQcebh^bKbhcd]ac"), -1, new Object[0])).intValue();
        }
    }

    /* renamed from: a */
    public static boolean m8204a(Object obj, String str) {
        if (obj == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(obj.getClass().getName());
    }
}
