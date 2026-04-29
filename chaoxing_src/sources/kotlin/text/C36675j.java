package kotlin.text;

import j50.InterfaceC35063f;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC36742u;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "2.2")
@InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
/* renamed from: kotlin.text.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36675j {

    /* renamed from: d */
    @NotNull
    public static final c f136463d = new c(null);

    /* renamed from: e */
    @NotNull
    public static final C36675j f136464e;

    /* renamed from: f */
    @NotNull
    public static final C36675j f136465f;

    /* renamed from: a */
    public final boolean f136466a;

    /* renamed from: b */
    @NotNull
    public final b f136467b;

    /* renamed from: c */
    @NotNull
    public final d f136468c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.text.j$a */
    public static final class a {

        /* renamed from: a */
        public boolean f136469a = C36675j.f136463d.m150053a().m150020e();

        /* renamed from: b */
        @Nullable
        public b.a f136470b;

        /* renamed from: c */
        @Nullable
        public d.a f136471c;

        @InterfaceC36762y0
        @NotNull
        /* renamed from: a */
        public final C36675j m150021a() {
            b bVarM150052a;
            d dVarM150075a;
            boolean z11 = this.f136469a;
            b.a aVar = this.f136470b;
            if (aVar == null || (bVarM150052a = aVar.m150039a()) == null) {
                bVarM150052a = b.f136472j.m150052a();
            }
            d.a aVar2 = this.f136471c;
            if (aVar2 == null || (dVarM150075a = aVar2.m150066a()) == null) {
                dVarM150075a = d.f136489h.m150075a();
            }
            return new C36675j(z11, bVarM150052a, dVarM150075a);
        }

        @InterfaceC35063f
        /* renamed from: b */
        public final void m150022b(InterfaceC39210l<? super b.a, C35487h2> builderAction) {
            C35645f0.m144276p(builderAction, "builderAction");
            builderAction.invoke(m150023c());
        }

        @NotNull
        /* renamed from: c */
        public final b.a m150023c() {
            if (this.f136470b == null) {
                this.f136470b = new b.a();
            }
            b.a aVar = this.f136470b;
            C35645f0.m144273m(aVar);
            return aVar;
        }

        @NotNull
        /* renamed from: d */
        public final d.a m150024d() {
            if (this.f136471c == null) {
                this.f136471c = new d.a();
            }
            d.a aVar = this.f136471c;
            C35645f0.m144273m(aVar);
            return aVar;
        }

        /* renamed from: e */
        public final boolean m150025e() {
            return this.f136469a;
        }

        @InterfaceC35063f
        /* renamed from: f */
        public final void m150026f(InterfaceC39210l<? super d.a, C35487h2> builderAction) {
            C35645f0.m144276p(builderAction, "builderAction");
            builderAction.invoke(m150024d());
        }

        /* renamed from: g */
        public final void m150027g(boolean z11) {
            this.f136469a = z11;
        }

        @InterfaceC36762y0
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.text.j$b */
    public static final class b {

        /* renamed from: j */
        @NotNull
        public static final C42269b f136472j = new C42269b(null);

        /* renamed from: k */
        @NotNull
        public static final b f136473k = new b(Integer.MAX_VALUE, Integer.MAX_VALUE, "  ", "", "", "");

        /* renamed from: a */
        public final int f136474a;

        /* renamed from: b */
        public final int f136475b;

        /* renamed from: c */
        @NotNull
        public final String f136476c;

        /* renamed from: d */
        @NotNull
        public final String f136477d;

        /* renamed from: e */
        @NotNull
        public final String f136478e;

        /* renamed from: f */
        @NotNull
        public final String f136479f;

        /* renamed from: g */
        public final boolean f136480g;

        /* renamed from: h */
        public final boolean f136481h;

        /* renamed from: i */
        public final boolean f136482i;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.text.j$b$a */
        public static final class a {

            /* renamed from: a */
            public int f136483a;

            /* renamed from: b */
            public int f136484b;

            /* renamed from: c */
            @NotNull
            public String f136485c;

            /* renamed from: d */
            @NotNull
            public String f136486d;

            /* renamed from: e */
            @NotNull
            public String f136487e;

            /* renamed from: f */
            @NotNull
            public String f136488f;

            @NotNull
            /* renamed from: a */
            public final b m150039a() {
                return new b(this.f136483a, this.f136484b, this.f136485c, this.f136486d, this.f136487e, this.f136488f);
            }

            @NotNull
            /* renamed from: b */
            public final String m150040b() {
                return this.f136487e;
            }

            @NotNull
            /* renamed from: c */
            public final String m150041c() {
                return this.f136486d;
            }

            @NotNull
            /* renamed from: d */
            public final String m150042d() {
                return this.f136488f;
            }

            /* renamed from: e */
            public final int m150043e() {
                return this.f136484b;
            }

            /* renamed from: f */
            public final int m150044f() {
                return this.f136483a;
            }

            @NotNull
            /* renamed from: g */
            public final String m150045g() {
                return this.f136485c;
            }

            /* renamed from: h */
            public final void m150046h(@NotNull String value) {
                C35645f0.m144276p(value, "value");
                if (!C36680l0.m150205m3(value, '\n', false, 2, null) && !C36680l0.m150205m3(value, '\r', false, 2, null)) {
                    this.f136487e = value;
                    return;
                }
                throw new IllegalArgumentException("LF and CR characters are prohibited in bytePrefix, but was " + value);
            }

            /* renamed from: i */
            public final void m150047i(@NotNull String value) {
                C35645f0.m144276p(value, "value");
                if (!C36680l0.m150205m3(value, '\n', false, 2, null) && !C36680l0.m150205m3(value, '\r', false, 2, null)) {
                    this.f136486d = value;
                    return;
                }
                throw new IllegalArgumentException("LF and CR characters are prohibited in byteSeparator, but was " + value);
            }

            /* renamed from: j */
            public final void m150048j(@NotNull String value) {
                C35645f0.m144276p(value, "value");
                if (!C36680l0.m150205m3(value, '\n', false, 2, null) && !C36680l0.m150205m3(value, '\r', false, 2, null)) {
                    this.f136488f = value;
                    return;
                }
                throw new IllegalArgumentException("LF and CR characters are prohibited in byteSuffix, but was " + value);
            }

            /* renamed from: k */
            public final void m150049k(int i11) {
                if (i11 > 0) {
                    this.f136484b = i11;
                    return;
                }
                throw new IllegalArgumentException("Non-positive values are prohibited for bytesPerGroup, but was " + i11);
            }

            /* renamed from: l */
            public final void m150050l(int i11) {
                if (i11 > 0) {
                    this.f136483a = i11;
                    return;
                }
                throw new IllegalArgumentException("Non-positive values are prohibited for bytesPerLine, but was " + i11);
            }

            /* renamed from: m */
            public final void m150051m(@NotNull String str) {
                C35645f0.m144276p(str, "<set-?>");
                this.f136485c = str;
            }

            public a() {
                C42269b c42269b = b.f136472j;
                this.f136483a = c42269b.m150052a().m150034g();
                this.f136484b = c42269b.m150052a().m150033f();
                this.f136485c = c42269b.m150052a().m150035h();
                this.f136486d = c42269b.m150052a().m150031d();
                this.f136487e = c42269b.m150052a().m150030c();
                this.f136488f = c42269b.m150052a().m150032e();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.text.j$b$b, reason: collision with other inner class name */
        public static final class C42269b {
            public /* synthetic */ C42269b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C42269b() {
            }

            @NotNull
            /* renamed from: a */
            public final b m150052a() {
                return b.f136473k;
            }
        }

        public b(int i11, int i12, @NotNull String groupSeparator, @NotNull String byteSeparator, @NotNull String bytePrefix, @NotNull String byteSuffix) {
            C35645f0.m144276p(groupSeparator, "groupSeparator");
            C35645f0.m144276p(byteSeparator, "byteSeparator");
            C35645f0.m144276p(bytePrefix, "bytePrefix");
            C35645f0.m144276p(byteSuffix, "byteSuffix");
            this.f136474a = i11;
            this.f136475b = i12;
            this.f136476c = groupSeparator;
            this.f136477d = byteSeparator;
            this.f136478e = bytePrefix;
            this.f136479f = byteSuffix;
            this.f136480g = i11 == Integer.MAX_VALUE && i12 == Integer.MAX_VALUE;
            this.f136481h = bytePrefix.length() == 0 && byteSuffix.length() == 0 && byteSeparator.length() <= 1;
            this.f136482i = C36677k.m150078c(groupSeparator) || C36677k.m150078c(byteSeparator) || C36677k.m150078c(bytePrefix) || C36677k.m150078c(byteSuffix);
        }

        @NotNull
        /* renamed from: b */
        public final StringBuilder m150029b(@NotNull StringBuilder sb2, @NotNull String indent) {
            C35645f0.m144276p(sb2, "sb");
            C35645f0.m144276p(indent, "indent");
            sb2.append(indent);
            sb2.append("bytesPerLine = ");
            sb2.append(this.f136474a);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("bytesPerGroup = ");
            sb2.append(this.f136475b);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("groupSeparator = \"");
            sb2.append(this.f136476c);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("byteSeparator = \"");
            sb2.append(this.f136477d);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("bytePrefix = \"");
            sb2.append(this.f136478e);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("byteSuffix = \"");
            sb2.append(this.f136479f);
            sb2.append("\"");
            return sb2;
        }

        @NotNull
        /* renamed from: c */
        public final String m150030c() {
            return this.f136478e;
        }

        @NotNull
        /* renamed from: d */
        public final String m150031d() {
            return this.f136477d;
        }

        @NotNull
        /* renamed from: e */
        public final String m150032e() {
            return this.f136479f;
        }

        /* renamed from: f */
        public final int m150033f() {
            return this.f136475b;
        }

        /* renamed from: g */
        public final int m150034g() {
            return this.f136474a;
        }

        @NotNull
        /* renamed from: h */
        public final String m150035h() {
            return this.f136476c;
        }

        /* renamed from: i */
        public final boolean m150036i() {
            return this.f136482i;
        }

        /* renamed from: j */
        public final boolean m150037j() {
            return this.f136480g;
        }

        /* renamed from: k */
        public final boolean m150038k() {
            return this.f136481h;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("BytesHexFormat(");
            sb2.append('\n');
            m150029b(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.text.j$c */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
        }

        @NotNull
        /* renamed from: a */
        public final C36675j m150053a() {
            return C36675j.f136464e;
        }

        @NotNull
        /* renamed from: b */
        public final C36675j m150054b() {
            return C36675j.f136465f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.text.j$d */
    public static final class d {

        /* renamed from: h */
        @NotNull
        public static final b f136489h = new b(null);

        /* renamed from: i */
        @NotNull
        public static final d f136490i = new d("", "", false, 1);

        /* renamed from: a */
        @NotNull
        public final String f136491a;

        /* renamed from: b */
        @NotNull
        public final String f136492b;

        /* renamed from: c */
        public final boolean f136493c;

        /* renamed from: d */
        public final int f136494d;

        /* renamed from: e */
        public final boolean f136495e;

        /* renamed from: f */
        public final boolean f136496f;

        /* renamed from: g */
        public final boolean f136497g;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nHexFormat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HexFormat.kt\nkotlin/text/HexFormat$NumberHexFormat$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,845:1\n1#2:846\n*E\n"})
        /* renamed from: kotlin.text.j$d$a */
        public static final class a {

            /* renamed from: a */
            @NotNull
            public String f136498a;

            /* renamed from: b */
            @NotNull
            public String f136499b;

            /* renamed from: c */
            public boolean f136500c;

            /* renamed from: d */
            public int f136501d;

            @NotNull
            /* renamed from: a */
            public final d m150066a() {
                return new d(this.f136498a, this.f136499b, this.f136500c, this.f136501d);
            }

            /* renamed from: b */
            public final int m150067b() {
                return this.f136501d;
            }

            @NotNull
            /* renamed from: d */
            public final String m150068d() {
                return this.f136498a;
            }

            /* renamed from: e */
            public final boolean m150069e() {
                return this.f136500c;
            }

            @NotNull
            /* renamed from: f */
            public final String m150070f() {
                return this.f136499b;
            }

            /* renamed from: g */
            public final void m150071g(int i11) {
                if (i11 > 0) {
                    this.f136501d = i11;
                    return;
                }
                throw new IllegalArgumentException(("Non-positive values are prohibited for minLength, but was " + i11).toString());
            }

            /* renamed from: h */
            public final void m150072h(@NotNull String value) {
                C35645f0.m144276p(value, "value");
                if (!C36680l0.m150205m3(value, '\n', false, 2, null) && !C36680l0.m150205m3(value, '\r', false, 2, null)) {
                    this.f136498a = value;
                    return;
                }
                throw new IllegalArgumentException("LF and CR characters are prohibited in prefix, but was " + value);
            }

            /* renamed from: i */
            public final void m150073i(boolean z11) {
                this.f136500c = z11;
            }

            /* renamed from: j */
            public final void m150074j(@NotNull String value) {
                C35645f0.m144276p(value, "value");
                if (!C36680l0.m150205m3(value, '\n', false, 2, null) && !C36680l0.m150205m3(value, '\r', false, 2, null)) {
                    this.f136499b = value;
                    return;
                }
                throw new IllegalArgumentException("LF and CR characters are prohibited in suffix, but was " + value);
            }

            public a() {
                b bVar = d.f136489h;
                this.f136498a = bVar.m150075a().m150060f();
                this.f136499b = bVar.m150075a().m150062h();
                this.f136500c = bVar.m150075a().m150061g();
                this.f136501d = bVar.m150075a().m150059d();
            }

            @InterfaceC35332b1(version = "2.0")
            /* renamed from: c */
            public static /* synthetic */ void m150065c() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.text.j$d$b */
        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public b() {
            }

            @NotNull
            /* renamed from: a */
            public final d m150075a() {
                return d.f136490i;
            }
        }

        public d(@NotNull String prefix, @NotNull String suffix, boolean z11, int i11) {
            C35645f0.m144276p(prefix, "prefix");
            C35645f0.m144276p(suffix, "suffix");
            this.f136491a = prefix;
            this.f136492b = suffix;
            this.f136493c = z11;
            this.f136494d = i11;
            boolean z12 = prefix.length() == 0 && suffix.length() == 0;
            this.f136495e = z12;
            this.f136496f = z12 && i11 == 1;
            this.f136497g = C36677k.m150078c(prefix) || C36677k.m150078c(suffix);
        }

        @NotNull
        /* renamed from: b */
        public final StringBuilder m150057b(@NotNull StringBuilder sb2, @NotNull String indent) {
            C35645f0.m144276p(sb2, "sb");
            C35645f0.m144276p(indent, "indent");
            sb2.append(indent);
            sb2.append("prefix = \"");
            sb2.append(this.f136491a);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("suffix = \"");
            sb2.append(this.f136492b);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("removeLeadingZeros = ");
            sb2.append(this.f136493c);
            sb2.append(',');
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("minLength = ");
            sb2.append(this.f136494d);
            return sb2;
        }

        /* renamed from: c */
        public final boolean m150058c() {
            return this.f136497g;
        }

        /* renamed from: d */
        public final int m150059d() {
            return this.f136494d;
        }

        @NotNull
        /* renamed from: f */
        public final String m150060f() {
            return this.f136491a;
        }

        /* renamed from: g */
        public final boolean m150061g() {
            return this.f136493c;
        }

        @NotNull
        /* renamed from: h */
        public final String m150062h() {
            return this.f136492b;
        }

        /* renamed from: i */
        public final boolean m150063i() {
            return this.f136495e;
        }

        /* renamed from: j */
        public final boolean m150064j() {
            return this.f136496f;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NumberHexFormat(");
            sb2.append('\n');
            m150057b(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }

        @InterfaceC35332b1(version = "2.0")
        /* renamed from: e */
        public static /* synthetic */ void m150056e() {
        }
    }

    static {
        b.C42269b c42269b = b.f136472j;
        b bVarM150052a = c42269b.m150052a();
        d.b bVar = d.f136489h;
        f136464e = new C36675j(false, bVarM150052a, bVar.m150075a());
        f136465f = new C36675j(true, c42269b.m150052a(), bVar.m150075a());
    }

    public C36675j(boolean z11, @NotNull b bytes, @NotNull d number) {
        C35645f0.m144276p(bytes, "bytes");
        C35645f0.m144276p(number, "number");
        this.f136466a = z11;
        this.f136467b = bytes;
        this.f136468c = number;
    }

    @NotNull
    /* renamed from: c */
    public final b m150018c() {
        return this.f136467b;
    }

    @NotNull
    /* renamed from: d */
    public final d m150019d() {
        return this.f136468c;
    }

    /* renamed from: e */
    public final boolean m150020e() {
        return this.f136466a;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HexFormat(");
        sb2.append('\n');
        sb2.append("    upperCase = ");
        sb2.append(this.f136466a);
        sb2.append(",");
        sb2.append('\n');
        sb2.append("    bytes = BytesHexFormat(");
        sb2.append('\n');
        this.f136467b.m150029b(sb2, "        ").append('\n');
        sb2.append("    ),");
        sb2.append('\n');
        sb2.append("    number = NumberHexFormat(");
        sb2.append('\n');
        this.f136468c.m150057b(sb2, "        ").append('\n');
        sb2.append("    )");
        sb2.append('\n');
        sb2.append(")");
        return sb2.toString();
    }
}
