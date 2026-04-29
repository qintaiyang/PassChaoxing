package cn.fly.commons.p045c;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2872o;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C2963DH;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: cn.fly.commons.c.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2816e {

    /* renamed from: a */
    private static AbstractC2819h f3175a;

    /* renamed from: cn.fly.commons.c.e$a */
    public enum a {
        UNSUPPORT(-1, C2872o.m3608a("009?dgUeNfidg;jj*dkdjEi")),
        HUA_WEI(0, C2872o.m3608a("006<fkekfdgfgiee"), C2872o.m3608a("021Fdjdkdlffdgdi4g9dcdlddUf!djfididk^e1dlWfCdfdgdi")),
        XIAOMI(1, C2872o.m3608a("006SggdiUd[dkdfdi"), C2872o.m3608a("023,djdkdldfdidgdidldgdidldd-fVdjfididk,e>dlNed7df'f")),
        VIVO(2, C2872o.m3608a("004^dddidddk"), C2872o.m3608a("018Zdjdkdldddidddkdldkfidldd_f>djfididk4e")),
        OPPO(3, C2872o.m3608a("004Udk2jj:dk"), C2872o.m3608a("024JdjdkdlffdgdiDg<dcdldd*fJdjfididkMe=dldkTjjDdkdjdkdf")),
        MOTO(4, C2872o.m3608a("008KdfdkQiQdkdjdkOgd")),
        LENOVO(5, C2872o.m3608a("006gfeNdkdddk")),
        ASUS(6, C2872o.m3608a("004d=fidgfi")),
        SAMSUNG(7, C2872o.m3608a("007Rfi?dAdffidgTeJej")),
        MEIZU(8, C2872o.m3608a("005XdfUfZdigddg")),
        ALPS(9, C2872o.m3608a("004dgj!fi")),
        NUBIA(10, C2872o.m3608a("005e'dgffdi^d")),
        ONEPLUS(11, C2872o.m3608a("007AdkVefjgHdgfi")),
        BLACKSHARK(12, C2872o.m3608a("010Fff6gdcEehfi4hd=djeh")),
        ZTE(13, C2872o.m3608a("003Tgd[if")),
        FERRMEOS(14, C2872o.m3608a("008YefdjXff7df2f>dkfi")),
        SSUI(15, C2872o.m3608a("0041fifidgdi")),
        HORNOR(16, "HONOR"),
        REALME(17, "REALME"),
        REDMI(18, "REDMI"),
        MEITU(19, "MEITU"),
        ZUK(20, "ZUK"),
        MBLU(21, "MBLU"),
        COOLPAD(22, "COOLPAD"),
        COOSEA(23, "COOSEA"),
        QIKU(24, "360OS", C2872o.m3608a("018)djdkdlffdgdi%g)dcdldgdidd=fHdjfididk:e")),
        IQOO(25, "iqoo");


        /* renamed from: B */
        private final int f3207B;

        /* renamed from: C */
        private String f3208C;

        /* renamed from: D */
        private String f3209D;

        a(int i9, String str) {
            this.f3207B = i9;
            this.f3208C = str;
        }

        a(int i9, String str, String str2) {
            this.f3207B = i9;
            this.f3208C = str;
            this.f3209D = str2;
        }
    }

    /* renamed from: a */
    public static synchronized void m3312a(Context context) {
        try {
            if (f3175a != null) {
                return;
            }
            a aVarM3311a = m3311a(context, Build.MANUFACTURER, Build.BRAND);
            if (aVarM3311a == a.UNSUPPORT) {
                return;
            }
            switch (AnonymousClass2.f3178a[aVarM3311a.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    f3175a = new C2828q(context);
                    break;
                case 5:
                case 6:
                    f3175a = new C2827p(context);
                    break;
                case 7:
                    f3175a = new C2818g(context);
                    break;
                case 8:
                    f3175a = new C2817f(context);
                    break;
                case 9:
                case 10:
                    f3175a = new C2824m(context);
                    break;
                case 11:
                    f3175a = new C2823l(context);
                    break;
                case 12:
                case 13:
                case 14:
                    f3175a = new C2821j(context);
                    break;
                case 15:
                    f3175a = new C2812a(context);
                    break;
                case 16:
                    f3175a = new C2826o(context);
                    break;
                case 17:
                case 18:
                case 19:
                    f3175a = new C2820i(context);
                    break;
                case 20:
                    f3175a = new C2822k(context);
                    break;
                case 21:
                case 22:
                case 23:
                    f3175a = new C2829r(context);
                    break;
                case 24:
                    f3175a = new C2813b(context);
                    break;
                case 25:
                    f3175a = new C2825n(context);
                    break;
                case 26:
                    f3175a = new C2814c(context);
                    break;
            }
        } finally {
        }
    }

    /* renamed from: b */
    public static String m3314b(Context context) {
        m3312a(context);
        AbstractC2819h abstractC2819h = f3175a;
        if (abstractC2819h == null) {
            return null;
        }
        if (abstractC2819h instanceof C2817f) {
            String strMo3327d = abstractC2819h.mo3327d();
            if (!TextUtils.isEmpty(strMo3327d) && !Pattern.compile("^[0fF\\-]+").matcher(strMo3327d).matches()) {
                return strMo3327d;
            }
            f3175a = new C2818g(context);
        } else if (abstractC2819h instanceof C2823l) {
            String strMo3327d2 = abstractC2819h.mo3327d();
            if (!TextUtils.isEmpty(strMo3327d2) && !Pattern.compile("^[0fF\\-]+").matcher(strMo3327d2).matches()) {
                return strMo3327d2;
            }
            f3175a = new C2824m(context);
        }
        return f3175a.mo3327d();
    }

    /* renamed from: c */
    private static boolean m3317c(Context context) {
        try {
            final Object[] objArr = new Object[1];
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            C2963DH.requester(context).getMpfo(C2872o.m3608a("027cOdkdfdl^c-dkdk:gjd(dcdldcSf1dddi5cfKdidcfidgYjjHdkdj7i"), 0).request(new C2963DH.DHResponder() { // from class: cn.fly.commons.c.e.1
                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                public void onResponse(C2963DH.DHResponse dHResponse) throws Throwable {
                    objArr[0] = dHResponse.getMpfo(new int[0]);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(3L, TimeUnit.SECONDS);
            return objArr[0] != null;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return false;
        }
    }

    /* renamed from: cn.fly.commons.c.e$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a */
        static final /* synthetic */ int[] f3178a;

        static {
            int[] iArr = new int[a.values().length];
            f3178a = iArr;
            try {
                iArr[a.XIAOMI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3178a[a.REDMI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3178a[a.MEITU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3178a[a.BLACKSHARK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3178a[a.IQOO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3178a[a.VIVO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3178a[a.HUA_WEI.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3178a[a.HORNOR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3178a[a.OPPO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3178a[a.REALME.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3178a[a.ONEPLUS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3178a[a.MOTO.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3178a[a.ZUK.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3178a[a.LENOVO.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3178a[a.ASUS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3178a[a.SAMSUNG.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3178a[a.MEIZU.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f3178a[a.MBLU.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f3178a[a.ALPS.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f3178a[a.NUBIA.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f3178a[a.ZTE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f3178a[a.FERRMEOS.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f3178a[a.SSUI.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f3178a[a.COOLPAD.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f3178a[a.QIKU.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f3178a[a.COOSEA.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
        }
    }

    /* renamed from: c */
    private static boolean m3316c() {
        return "PRIZE".equalsIgnoreCase(C2963DH.SyncMtd.getSystemProperties("ro.odm.manufacturer"));
    }

    /* renamed from: b */
    private static boolean m3315b() {
        String systemProperties = C2963DH.SyncMtd.getSystemProperties(C2872o.m3608a("015;djdkdlfifidgdidl_jLdjdkdcdgNci"));
        return (TextUtils.isEmpty(systemProperties) || systemProperties.equalsIgnoreCase(C2872o.m3608a("007Vdg1e'ehLeTdkfg.e"))) ? false : true;
    }

    /* renamed from: a */
    public static a m3311a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            for (a aVar : a.values()) {
                if (aVar.f3208C.equalsIgnoreCase(str) || aVar.f3208C.equalsIgnoreCase(str2) || !(TextUtils.isEmpty(aVar.f3209D) || TextUtils.isEmpty(C2963DH.SyncMtd.getSystemProperties(aVar.f3209D)))) {
                    return aVar;
                }
            }
        }
        if (!m3313a() && !m3315b()) {
            if (C2811c.m3253a() && m3317c(context)) {
                return a.COOLPAD;
            }
            if (m3316c()) {
                return a.COOSEA;
            }
            return a.UNSUPPORT;
        }
        return a.ZTE;
    }

    /* renamed from: a */
    private static boolean m3313a() {
        String systemProperties = C2963DH.SyncMtd.getSystemProperties(C2872o.m3608a("021?djdkdlffdgdi4g!dcdlefdj)ffCdfLf dl gd1ff=fg"));
        return !TextUtils.isEmpty(systemProperties) && systemProperties.equalsIgnoreCase(C2872o.m3608a("008Zgcgjgigihcgighel"));
    }
}
