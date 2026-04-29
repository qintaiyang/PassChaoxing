package cn.fly.verify;

/* renamed from: cn.fly.verify.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3595t {

    /* renamed from: a */
    private String f6712a;

    /* renamed from: b */
    private String f6713b;

    /* renamed from: c */
    private int f6714c;

    /* renamed from: d */
    private String f6715d;

    /* renamed from: e */
    private int f6716e;

    /* renamed from: f */
    private String f6717f;

    /* renamed from: g */
    private long f6718g;

    /* renamed from: h */
    private long f6719h;

    /* renamed from: i */
    private long f6720i;

    /* renamed from: j */
    private boolean f6721j;

    /* renamed from: k */
    private boolean f6722k;

    /* renamed from: l */
    private String f6723l;

    /* renamed from: m */
    private boolean f6724m;

    /* renamed from: o */
    private String f6726o;

    /* renamed from: p */
    private String f6727p;

    /* renamed from: q */
    private boolean f6728q;

    /* renamed from: s */
    private String f6730s;

    /* renamed from: t */
    private Integer f6731t;

    /* renamed from: u */
    private Integer f6732u;

    /* renamed from: v */
    private Integer f6733v;

    /* renamed from: w */
    private Integer f6734w;

    /* renamed from: r */
    private boolean f6729r = false;

    /* renamed from: n */
    private final long f6725n = System.currentTimeMillis();

    /* renamed from: a */
    public void m8955a(int i11) {
        this.f6714c = i11;
    }

    /* renamed from: b */
    public String m8961b() {
        return this.f6727p;
    }

    /* renamed from: c */
    public String m8967c() {
        return this.f6712a;
    }

    /* renamed from: d */
    public String m8973d() {
        return this.f6713b;
    }

    /* renamed from: e */
    public int m8975e() {
        return this.f6714c;
    }

    /* renamed from: f */
    public String m8977f() {
        return this.f6715d;
    }

    /* renamed from: cn.fly.verify.t$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f6735a;

        static {
            int[] iArr = new int[EnumC3581g.values().length];
            f6735a = iArr;
            try {
                iArr[EnumC3581g.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6735a[EnumC3581g.PREVERIFY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6735a[EnumC3581g.AUTHPAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6735a[EnumC3581g.VERIFY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public void m8956a(long j11) {
        this.f6718g = j11;
    }

    /* renamed from: b */
    public void m8962b(int i11) {
        this.f6716e = i11;
    }

    /* renamed from: c */
    public void m8968c(int i11) {
        this.f6732u = Integer.valueOf(i11);
    }

    /* renamed from: d */
    public void m8974d(String str) {
        this.f6723l = str;
    }

    /* renamed from: e */
    public void m8976e(String str) {
        this.f6726o = str;
    }

    /* renamed from: f */
    public void m8978f(String str) {
        this.f6730s = str;
    }

    /* renamed from: g */
    public int m8979g() {
        return this.f6716e;
    }

    /* renamed from: h */
    public String m8980h() {
        return this.f6717f;
    }

    /* renamed from: i */
    public long m8981i() {
        return this.f6718g;
    }

    /* renamed from: j */
    public long m8982j() {
        return this.f6719h;
    }

    /* renamed from: k */
    public long m8983k() {
        return this.f6720i;
    }

    /* renamed from: l */
    public boolean m8984l() {
        return this.f6721j;
    }

    /* renamed from: m */
    public boolean m8985m() {
        return this.f6722k;
    }

    /* renamed from: n */
    public String m8986n() {
        return this.f6723l;
    }

    /* renamed from: o */
    public boolean m8987o() {
        return this.f6724m;
    }

    /* renamed from: p */
    public boolean m8988p() {
        return this.f6728q;
    }

    /* renamed from: q */
    public String m8989q() {
        return this.f6726o;
    }

    /* renamed from: r */
    public String m8990r() {
        return this.f6730s;
    }

    /* renamed from: s */
    public Integer m8991s() {
        return this.f6731t;
    }

    /* renamed from: t */
    public Integer m8992t() {
        return this.f6732u;
    }

    /* renamed from: u */
    public Integer m8993u() {
        return this.f6733v;
    }

    /* renamed from: v */
    public Integer m8994v() {
        return this.f6734w;
    }

    public C3595t(EnumC3581g enumC3581g, String str) {
        String str2;
        int i11 = AnonymousClass1.f6735a[enumC3581g.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 4) {
                        str2 = "verify";
                    }
                    this.f6713b = str;
                }
                str2 = "authPageOpend";
            } else {
                str2 = "preVerify";
            }
        } else {
            str2 = "init";
        }
        this.f6712a = str2;
        this.f6713b = str;
    }

    /* renamed from: a */
    public void m8957a(Integer num) {
        this.f6731t = num;
    }

    /* renamed from: b */
    public void m8963b(long j11) {
        this.f6719h = j11;
    }

    /* renamed from: c */
    public void m8969c(long j11) {
        this.f6720i = j11;
    }

    /* renamed from: a */
    public void m8958a(String str) {
        this.f6727p = str;
    }

    /* renamed from: b */
    public void m8964b(Integer num) {
        this.f6733v = num;
    }

    /* renamed from: c */
    public void m8970c(Integer num) {
        this.f6734w = num;
    }

    /* renamed from: a */
    public void m8959a(boolean z11) {
        this.f6729r = z11;
    }

    /* renamed from: b */
    public void m8965b(String str) {
        this.f6715d = str;
    }

    /* renamed from: c */
    public void m8971c(String str) {
        this.f6717f = str;
    }

    /* renamed from: a */
    public boolean m8960a() {
        return this.f6729r;
    }

    /* renamed from: b */
    public void m8966b(boolean z11) {
        this.f6724m = z11;
    }

    /* renamed from: c */
    public void m8972c(boolean z11) {
        this.f6728q = z11;
    }
}
