package cn.fly.verify;

import android.os.SystemClock;
import cn.fly.verify.common.exception.VerifyException;
import java.util.UUID;

/* renamed from: cn.fly.verify.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3596u {

    /* renamed from: a */
    private long f6736a = 0;

    /* renamed from: b */
    private long f6737b;

    /* renamed from: c */
    private EnumC3581g f6738c;

    /* renamed from: d */
    private String f6739d;

    /* renamed from: e */
    private String f6740e;

    /* renamed from: f */
    private Integer f6741f;

    /* renamed from: g */
    private Integer f6742g;

    /* renamed from: h */
    private Integer f6743h;

    /* renamed from: i */
    private Integer f6744i;

    /* renamed from: d */
    private EnumC3588m m8996d(String str) {
        if ("CMCC".equals(str)) {
            return "preVerify".equals(m8997f()) ? EnumC3588m.C_ONE_KEY_OBTAIN_CM_OPERATOR_ACCESS_CODE_ERR : EnumC3588m.C_ONE_KEY_OBTAIN_CM_OPERATOR_ACCESS_TOKEN_ERR;
        }
        if ("CTCC".equals(str)) {
            return "preVerify".equals(m8997f()) ? EnumC3588m.C_ONE_KEY_OBTAIN_CT_OPERATOR_ACCESS_CODE_ERR : EnumC3588m.C_ONE_KEY_OBTAIN_CT_OPERATOR_ACCESS_TOKEN_ERR;
        }
        if ("CUCC".equals(str)) {
            return "preVerify".equals(m8997f()) ? EnumC3588m.C_ONE_KEY_OBTAIN_CU_OPERATOR_ACCESS_CODE_ERR : EnumC3588m.C_ONE_KEY_OBTAIN_CU_OPERATOR_ACCESS_TOKEN_ERR;
        }
        return null;
    }

    /* renamed from: a */
    public EnumC3581g m8998a() {
        return this.f6738c;
    }

    /* renamed from: b */
    public C3595t m9011b(String str) {
        long j11;
        long j12 = this.f6736a;
        long j13 = 0;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (j12 == 0) {
            this.f6736a = jUptimeMillis;
            this.f6737b = jUptimeMillis;
            j11 = 0;
        } else {
            long j14 = jUptimeMillis - this.f6736a;
            long j15 = jUptimeMillis - this.f6737b;
            this.f6737b = jUptimeMillis;
            j11 = j14;
            j13 = j15;
        }
        C3595t c3595t = new C3595t(this.f6738c, str);
        c3595t.m8958a(this.f6739d);
        c3595t.m8969c(j13);
        c3595t.m8963b(j11);
        c3595t.m8956a(System.currentTimeMillis());
        c3595t.m8978f(this.f6740e);
        Integer num = this.f6741f;
        if (num != null) {
            c3595t.m8957a(num);
        }
        Integer num2 = this.f6742g;
        if (num2 != null) {
            c3595t.m8964b(num2);
        }
        Integer num3 = this.f6743h;
        if (num3 != null) {
            c3595t.m8968c(num3.intValue());
        }
        Integer num4 = this.f6744i;
        if (num4 != null) {
            c3595t.m8970c(num4);
        }
        return c3595t;
    }

    /* renamed from: c */
    public String m9015c() {
        return this.f6740e;
    }

    /* renamed from: cn.fly.verify.u$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f6745a;

        static {
            int[] iArr = new int[EnumC3581g.values().length];
            f6745a = iArr;
            try {
                iArr[EnumC3581g.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6745a[EnumC3581g.PREVERIFY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6745a[EnumC3581g.AUTHPAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6745a[EnumC3581g.VERIFY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: f */
    private String m8997f() {
        int i11 = AnonymousClass1.f6745a[this.f6738c.ordinal()];
        if (i11 == 1) {
            return "init";
        }
        if (i11 == 2) {
            return "preVerify";
        }
        if (i11 == 3) {
            return "authPageOpend";
        }
        if (i11 != 4) {
            return null;
        }
        return "verify";
    }

    /* renamed from: a */
    public EnumC3588m m8999a(String str, String str2, VerifyException verifyException) {
        m9005a(m9001a(str, str2, verifyException.getCode(), verifyException.getMessage()));
        m9013b();
        return m8996d(str);
    }

    /* renamed from: b */
    public C3595t m9012b(String str, String str2) {
        C3595t c3595tM9011b = m9011b(m8997f());
        c3595tM9011b.m8974d(str2);
        c3595tM9011b.m8976e(str);
        c3595tM9011b.m8955a(200);
        c3595tM9011b.m8965b("success");
        return c3595tM9011b;
    }

    /* renamed from: c */
    public void m9016c(String str) {
        this.f6740e = str;
    }

    /* renamed from: d */
    public Integer m9017d() {
        return this.f6741f;
    }

    /* renamed from: e */
    public String m9018e() {
        return this.f6739d;
    }

    public C3596u(EnumC3581g enumC3581g) {
        this.f6738c = enumC3581g;
        String string = UUID.randomUUID().toString();
        this.f6739d = string;
        if (enumC3581g == EnumC3581g.INIT) {
            C3579e.m8826c(string);
        } else if (enumC3581g == EnumC3581g.PREVERIFY) {
            C3579e.m8829d(string);
        } else if (enumC3581g == EnumC3581g.VERIFY) {
            C3579e.m8831e(string);
        }
    }

    /* renamed from: a */
    public C3595t m9000a(String str, int i11, String str2, int i12, String str3) {
        C3595t c3595tM9011b = m9011b(str);
        c3595tM9011b.m8966b(true);
        c3595tM9011b.m8955a(i11);
        c3595tM9011b.m8965b(str2);
        c3595tM9011b.m8962b(i12);
        c3595tM9011b.m8971c(str3);
        return c3595tM9011b;
    }

    /* renamed from: b */
    public void m9013b() {
        C3594s.m8945a(this);
    }

    /* renamed from: a */
    public C3595t m9001a(String str, String str2, int i11, String str3) {
        C3595t c3595tM9011b = m9011b(m8997f());
        c3595tM9011b.m8974d(str2);
        c3595tM9011b.m8976e(str);
        c3595tM9011b.m8966b(true);
        EnumC3588m enumC3588mM8996d = m8996d(str);
        if (enumC3588mM8996d != null) {
            c3595tM9011b.m8955a(enumC3588mM8996d.m8920a());
            c3595tM9011b.m8965b(enumC3588mM8996d.m8921b());
        }
        c3595tM9011b.m8962b(i11);
        c3595tM9011b.m8971c(str3);
        return c3595tM9011b;
    }

    /* renamed from: b */
    public void m9014b(int i11) {
        this.f6743h = Integer.valueOf(i11);
    }

    /* renamed from: b */
    private void m8995b(C3595t c3595t) {
        C3594s.m8944a(c3595t);
    }

    /* renamed from: a */
    public void m9002a(int i11) {
        this.f6741f = Integer.valueOf(i11);
    }

    /* renamed from: a */
    public void m9003a(VerifyException verifyException, VerifyException verifyException2) {
        m9005a(m9000a(m8997f(), verifyException.getCode(), verifyException.getMessage(), verifyException2.getCode(), verifyException2.getMessage()));
        m9013b();
    }

    @Deprecated
    /* renamed from: a */
    public void m9004a(VerifyException verifyException, VerifyException verifyException2, String str) {
        C3595t c3595tM9000a = m9000a(m8997f(), verifyException.getCode(), verifyException.getMessage(), verifyException2.getCode(), verifyException2.getMessage());
        c3595tM9000a.m8976e(str);
        m9005a(c3595tM9000a);
        m9013b();
    }

    /* renamed from: a */
    public void m9005a(C3595t c3595t) {
        if (c3595t != null) {
            m8995b(c3595t);
        }
    }

    /* renamed from: a */
    public void m9006a(Integer num) {
        this.f6742g = num;
    }

    /* renamed from: a */
    public void m9007a(String str) {
        C3595t c3595tM9011b = m9011b(m8997f());
        c3595tM9011b.m8955a(200);
        c3595tM9011b.m8965b(str);
        m9005a(c3595tM9011b);
        m9013b();
    }

    /* renamed from: a */
    public void m9008a(String str, String str2) {
        m9005a(m9012b(str, str2));
        m9013b();
    }

    /* renamed from: a */
    public void m9009a(String str, String str2, String str3) {
        C3595t c3595tM9011b = m9011b(str3);
        c3595tM9011b.m8955a(200);
        c3595tM9011b.m8965b("success");
        c3595tM9011b.m8976e(str);
        c3595tM9011b.m8974d(str2);
        m9005a(c3595tM9011b);
    }

    /* renamed from: a */
    public void m9010a(String str, String str2, String str3, String str4) {
        C3595t c3595tM9011b = m9011b(str3);
        c3595tM9011b.m8955a(200);
        c3595tM9011b.m8965b("success");
        c3595tM9011b.m8976e(str);
        c3595tM9011b.m8974d(str2);
        c3595tM9011b.m8965b(str4);
        m9005a(c3595tM9011b);
    }
}
