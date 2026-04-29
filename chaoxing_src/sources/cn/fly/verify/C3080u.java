package cn.fly.verify;

import android.os.SystemClock;
import cn.fly.verify.common.exception.VerifyException;
import java.util.UUID;

/* renamed from: cn.fly.verify.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3080u {

    /* renamed from: a */
    private long f5029a = 0;

    /* renamed from: b */
    private long f5030b;

    /* renamed from: c */
    private EnumC3065g f5031c;

    /* renamed from: d */
    private String f5032d;

    /* renamed from: e */
    private String f5033e;

    /* renamed from: f */
    private Integer f5034f;

    /* renamed from: g */
    private Integer f5035g;

    /* renamed from: h */
    private Integer f5036h;

    /* renamed from: i */
    private Integer f5037i;

    /* renamed from: d */
    private EnumC3072m m5705d(String str) {
        if ("CMCC".equals(str)) {
            return "preVerify".equals(m5706f()) ? EnumC3072m.C_ONE_KEY_OBTAIN_CM_OPERATOR_ACCESS_CODE_ERR : EnumC3072m.C_ONE_KEY_OBTAIN_CM_OPERATOR_ACCESS_TOKEN_ERR;
        }
        if ("CTCC".equals(str)) {
            return "preVerify".equals(m5706f()) ? EnumC3072m.C_ONE_KEY_OBTAIN_CT_OPERATOR_ACCESS_CODE_ERR : EnumC3072m.C_ONE_KEY_OBTAIN_CT_OPERATOR_ACCESS_TOKEN_ERR;
        }
        if ("CUCC".equals(str)) {
            return "preVerify".equals(m5706f()) ? EnumC3072m.C_ONE_KEY_OBTAIN_CU_OPERATOR_ACCESS_CODE_ERR : EnumC3072m.C_ONE_KEY_OBTAIN_CU_OPERATOR_ACCESS_TOKEN_ERR;
        }
        return null;
    }

    /* renamed from: a */
    public EnumC3065g m5707a() {
        return this.f5031c;
    }

    /* renamed from: b */
    public C3079t m5720b(String str) {
        long j9;
        long j10 = this.f5029a;
        long j11 = 0;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (j10 == 0) {
            this.f5029a = jUptimeMillis;
            this.f5030b = jUptimeMillis;
            j9 = 0;
        } else {
            long j12 = jUptimeMillis - this.f5029a;
            long j13 = jUptimeMillis - this.f5030b;
            this.f5030b = jUptimeMillis;
            j9 = j12;
            j11 = j13;
        }
        C3079t c3079t = new C3079t(this.f5031c, str);
        c3079t.m5667a(this.f5032d);
        c3079t.m5678c(j11);
        c3079t.m5672b(j9);
        c3079t.m5665a(System.currentTimeMillis());
        c3079t.m5687f(this.f5033e);
        Integer num = this.f5034f;
        if (num != null) {
            c3079t.m5666a(num);
        }
        Integer num2 = this.f5035g;
        if (num2 != null) {
            c3079t.m5673b(num2);
        }
        Integer num3 = this.f5036h;
        if (num3 != null) {
            c3079t.m5677c(num3.intValue());
        }
        Integer num4 = this.f5037i;
        if (num4 != null) {
            c3079t.m5679c(num4);
        }
        return c3079t;
    }

    /* renamed from: c */
    public String m5724c() {
        return this.f5033e;
    }

    /* renamed from: cn.fly.verify.u$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f5038a;

        static {
            int[] iArr = new int[EnumC3065g.values().length];
            f5038a = iArr;
            try {
                iArr[EnumC3065g.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5038a[EnumC3065g.PREVERIFY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5038a[EnumC3065g.AUTHPAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5038a[EnumC3065g.VERIFY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: f */
    private String m5706f() {
        int i9 = AnonymousClass1.f5038a[this.f5031c.ordinal()];
        if (i9 == 1) {
            return "init";
        }
        if (i9 == 2) {
            return "preVerify";
        }
        if (i9 == 3) {
            return "authPageOpend";
        }
        if (i9 != 4) {
            return null;
        }
        return "verify";
    }

    /* renamed from: a */
    public EnumC3072m m5708a(String str, String str2, VerifyException verifyException) {
        m5714a(m5710a(str, str2, verifyException.getCode(), verifyException.getMessage()));
        m5722b();
        return m5705d(str);
    }

    /* renamed from: b */
    public C3079t m5721b(String str, String str2) {
        C3079t c3079tM5720b = m5720b(m5706f());
        c3079tM5720b.m5683d(str2);
        c3079tM5720b.m5685e(str);
        c3079tM5720b.m5664a(200);
        c3079tM5720b.m5674b("success");
        return c3079tM5720b;
    }

    /* renamed from: c */
    public void m5725c(String str) {
        this.f5033e = str;
    }

    /* renamed from: d */
    public Integer m5726d() {
        return this.f5034f;
    }

    /* renamed from: e */
    public String m5727e() {
        return this.f5032d;
    }

    public C3080u(EnumC3065g enumC3065g) {
        this.f5031c = enumC3065g;
        String string = UUID.randomUUID().toString();
        this.f5032d = string;
        if (enumC3065g == EnumC3065g.INIT) {
            C3063e.m5535c(string);
        } else if (enumC3065g == EnumC3065g.PREVERIFY) {
            C3063e.m5538d(string);
        } else if (enumC3065g == EnumC3065g.VERIFY) {
            C3063e.m5540e(string);
        }
    }

    /* renamed from: a */
    public C3079t m5709a(String str, int i9, String str2, int i10, String str3) {
        C3079t c3079tM5720b = m5720b(str);
        c3079tM5720b.m5675b(true);
        c3079tM5720b.m5664a(i9);
        c3079tM5720b.m5674b(str2);
        c3079tM5720b.m5671b(i10);
        c3079tM5720b.m5680c(str3);
        return c3079tM5720b;
    }

    /* renamed from: b */
    public void m5722b() {
        C3078s.m5654a(this);
    }

    /* renamed from: a */
    public C3079t m5710a(String str, String str2, int i9, String str3) {
        C3079t c3079tM5720b = m5720b(m5706f());
        c3079tM5720b.m5683d(str2);
        c3079tM5720b.m5685e(str);
        c3079tM5720b.m5675b(true);
        EnumC3072m enumC3072mM5705d = m5705d(str);
        if (enumC3072mM5705d != null) {
            c3079tM5720b.m5664a(enumC3072mM5705d.m5629a());
            c3079tM5720b.m5674b(enumC3072mM5705d.m5630b());
        }
        c3079tM5720b.m5671b(i9);
        c3079tM5720b.m5680c(str3);
        return c3079tM5720b;
    }

    /* renamed from: b */
    public void m5723b(int i9) {
        this.f5036h = Integer.valueOf(i9);
    }

    /* renamed from: b */
    private void m5704b(C3079t c3079t) {
        C3078s.m5653a(c3079t);
    }

    /* renamed from: a */
    public void m5711a(int i9) {
        this.f5034f = Integer.valueOf(i9);
    }

    /* renamed from: a */
    public void m5712a(VerifyException verifyException, VerifyException verifyException2) {
        m5714a(m5709a(m5706f(), verifyException.getCode(), verifyException.getMessage(), verifyException2.getCode(), verifyException2.getMessage()));
        m5722b();
    }

    @Deprecated
    /* renamed from: a */
    public void m5713a(VerifyException verifyException, VerifyException verifyException2, String str) {
        C3079t c3079tM5709a = m5709a(m5706f(), verifyException.getCode(), verifyException.getMessage(), verifyException2.getCode(), verifyException2.getMessage());
        c3079tM5709a.m5685e(str);
        m5714a(c3079tM5709a);
        m5722b();
    }

    /* renamed from: a */
    public void m5714a(C3079t c3079t) {
        if (c3079t != null) {
            m5704b(c3079t);
        }
    }

    /* renamed from: a */
    public void m5715a(Integer num) {
        this.f5035g = num;
    }

    /* renamed from: a */
    public void m5716a(String str) {
        C3079t c3079tM5720b = m5720b(m5706f());
        c3079tM5720b.m5664a(200);
        c3079tM5720b.m5674b(str);
        m5714a(c3079tM5720b);
        m5722b();
    }

    /* renamed from: a */
    public void m5717a(String str, String str2) {
        m5714a(m5721b(str, str2));
        m5722b();
    }

    /* renamed from: a */
    public void m5718a(String str, String str2, String str3) {
        C3079t c3079tM5720b = m5720b(str3);
        c3079tM5720b.m5664a(200);
        c3079tM5720b.m5674b("success");
        c3079tM5720b.m5685e(str);
        c3079tM5720b.m5683d(str2);
        m5714a(c3079tM5720b);
    }

    /* renamed from: a */
    public void m5719a(String str, String str2, String str3, String str4) {
        C3079t c3079tM5720b = m5720b(str3);
        c3079tM5720b.m5664a(200);
        c3079tM5720b.m5674b("success");
        c3079tM5720b.m5685e(str);
        c3079tM5720b.m5683d(str2);
        c3079tM5720b.m5674b(str4);
        m5714a(c3079tM5720b);
    }
}
