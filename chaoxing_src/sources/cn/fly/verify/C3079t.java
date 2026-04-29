package cn.fly.verify;

/* renamed from: cn.fly.verify.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3079t {

    /* renamed from: a */
    private String f5005a;

    /* renamed from: b */
    private String f5006b;

    /* renamed from: c */
    private int f5007c;

    /* renamed from: d */
    private String f5008d;

    /* renamed from: e */
    private int f5009e;

    /* renamed from: f */
    private String f5010f;

    /* renamed from: g */
    private long f5011g;

    /* renamed from: h */
    private long f5012h;

    /* renamed from: i */
    private long f5013i;

    /* renamed from: j */
    private boolean f5014j;

    /* renamed from: k */
    private boolean f5015k;

    /* renamed from: l */
    private String f5016l;

    /* renamed from: m */
    private boolean f5017m;

    /* renamed from: o */
    private String f5019o;

    /* renamed from: p */
    private String f5020p;

    /* renamed from: q */
    private boolean f5021q;

    /* renamed from: s */
    private String f5023s;

    /* renamed from: t */
    private Integer f5024t;

    /* renamed from: u */
    private Integer f5025u;

    /* renamed from: v */
    private Integer f5026v;

    /* renamed from: w */
    private Integer f5027w;

    /* renamed from: r */
    private boolean f5022r = false;

    /* renamed from: n */
    private final long f5018n = System.currentTimeMillis();

    /* renamed from: a */
    public void m5664a(int i9) {
        this.f5007c = i9;
    }

    /* renamed from: b */
    public String m5670b() {
        return this.f5020p;
    }

    /* renamed from: c */
    public String m5676c() {
        return this.f5005a;
    }

    /* renamed from: d */
    public String m5682d() {
        return this.f5006b;
    }

    /* renamed from: e */
    public int m5684e() {
        return this.f5007c;
    }

    /* renamed from: f */
    public String m5686f() {
        return this.f5008d;
    }

    /* renamed from: cn.fly.verify.t$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f5028a;

        static {
            int[] iArr = new int[EnumC3065g.values().length];
            f5028a = iArr;
            try {
                iArr[EnumC3065g.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5028a[EnumC3065g.PREVERIFY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5028a[EnumC3065g.AUTHPAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5028a[EnumC3065g.VERIFY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public void m5665a(long j9) {
        this.f5011g = j9;
    }

    /* renamed from: b */
    public void m5671b(int i9) {
        this.f5009e = i9;
    }

    /* renamed from: c */
    public void m5677c(int i9) {
        this.f5025u = Integer.valueOf(i9);
    }

    /* renamed from: d */
    public void m5683d(String str) {
        this.f5016l = str;
    }

    /* renamed from: e */
    public void m5685e(String str) {
        this.f5019o = str;
    }

    /* renamed from: f */
    public void m5687f(String str) {
        this.f5023s = str;
    }

    /* renamed from: g */
    public int m5688g() {
        return this.f5009e;
    }

    /* renamed from: h */
    public String m5689h() {
        return this.f5010f;
    }

    /* renamed from: i */
    public long m5690i() {
        return this.f5011g;
    }

    /* renamed from: j */
    public long m5691j() {
        return this.f5012h;
    }

    /* renamed from: k */
    public long m5692k() {
        return this.f5013i;
    }

    /* renamed from: l */
    public boolean m5693l() {
        return this.f5014j;
    }

    /* renamed from: m */
    public boolean m5694m() {
        return this.f5015k;
    }

    /* renamed from: n */
    public String m5695n() {
        return this.f5016l;
    }

    /* renamed from: o */
    public boolean m5696o() {
        return this.f5017m;
    }

    /* renamed from: p */
    public boolean m5697p() {
        return this.f5021q;
    }

    /* renamed from: q */
    public String m5698q() {
        return this.f5019o;
    }

    /* renamed from: r */
    public String m5699r() {
        return this.f5023s;
    }

    /* renamed from: s */
    public Integer m5700s() {
        return this.f5024t;
    }

    /* renamed from: t */
    public Integer m5701t() {
        return this.f5025u;
    }

    /* renamed from: u */
    public Integer m5702u() {
        return this.f5026v;
    }

    /* renamed from: v */
    public Integer m5703v() {
        return this.f5027w;
    }

    public C3079t(EnumC3065g enumC3065g, String str) {
        String str2;
        int i9 = AnonymousClass1.f5028a[enumC3065g.ordinal()];
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 == 4) {
                        str2 = "verify";
                    }
                    this.f5006b = str;
                }
                str2 = "authPageOpend";
            } else {
                str2 = "preVerify";
            }
        } else {
            str2 = "init";
        }
        this.f5005a = str2;
        this.f5006b = str;
    }

    /* renamed from: a */
    public void m5666a(Integer num) {
        this.f5024t = num;
    }

    /* renamed from: b */
    public void m5672b(long j9) {
        this.f5012h = j9;
    }

    /* renamed from: c */
    public void m5678c(long j9) {
        this.f5013i = j9;
    }

    /* renamed from: a */
    public void m5667a(String str) {
        this.f5020p = str;
    }

    /* renamed from: b */
    public void m5673b(Integer num) {
        this.f5026v = num;
    }

    /* renamed from: c */
    public void m5679c(Integer num) {
        this.f5027w = num;
    }

    /* renamed from: a */
    public void m5668a(boolean z9) {
        this.f5022r = z9;
    }

    /* renamed from: b */
    public void m5674b(String str) {
        this.f5008d = str;
    }

    /* renamed from: c */
    public void m5680c(String str) {
        this.f5010f = str;
    }

    /* renamed from: a */
    public boolean m5669a() {
        return this.f5022r;
    }

    /* renamed from: b */
    public void m5675b(boolean z9) {
        this.f5017m = z9;
    }

    /* renamed from: c */
    public void m5681c(boolean z9) {
        this.f5021q = z9;
    }
}
