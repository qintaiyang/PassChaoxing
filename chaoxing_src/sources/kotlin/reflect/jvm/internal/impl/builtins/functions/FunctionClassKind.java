package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'KFunction' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FunctionClassKind {
    private static final /* synthetic */ FunctionClassKind[] $VALUES;

    @NotNull
    public static final C35800a Companion;
    public static final FunctionClassKind KFunction;
    public static final FunctionClassKind KSuspendFunction;

    @NotNull
    private final String classNamePrefix;
    private final boolean isReflectType;
    private final boolean isSuspendType;

    @NotNull
    private final C36203c packageFqName;
    public static final FunctionClassKind Function = new FunctionClassKind("Function", 0, C35803h.f134011v, "Function", false, false);
    public static final FunctionClassKind SuspendFunction = new FunctionClassKind("SuspendFunction", 1, C35803h.f134003n, "SuspendFunction", true, false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFunctionClassKind.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionClassKind.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassKind$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,59:1\n1282#2,2:60\n*S KotlinDebug\n*F\n+ 1 FunctionClassKind.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassKind$Companion\n*L\n27#1:60,2\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind$a */
    public static final class C35800a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind$a$a */
        public static final class a {

            /* renamed from: a */
            @NotNull
            public final FunctionClassKind f133967a;

            /* renamed from: b */
            public final int f133968b;

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f133967a == aVar.f133967a && this.f133968b == aVar.f133968b;
            }

            public a(@NotNull FunctionClassKind kind, int i11) {
                C35645f0.m144276p(kind, "kind");
                this.f133967a = kind;
                this.f133968b = i11;
            }

            @NotNull
            /* renamed from: a */
            public final FunctionClassKind m145156a() {
                return this.f133967a;
            }

            /* renamed from: b */
            public final int m145157b() {
                return this.f133968b;
            }

            @NotNull
            /* renamed from: c */
            public final FunctionClassKind m145158c() {
                return this.f133967a;
            }

            public int hashCode() {
                return (this.f133967a.hashCode() * 31) + this.f133968b;
            }

            @NotNull
            public String toString() {
                return "KindWithArity(kind=" + this.f133967a + ", arity=" + this.f133968b + ')';
            }
        }

        public /* synthetic */ C35800a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35800a() {
        }

        @Nullable
        /* renamed from: a */
        public final FunctionClassKind m145152a(@NotNull C36203c packageFqName, @NotNull String className) {
            C35645f0.m144276p(packageFqName, "packageFqName");
            C35645f0.m144276p(className, "className");
            for (FunctionClassKind functionClassKind : FunctionClassKind.values()) {
                if (C35645f0.m144267g(functionClassKind.getPackageFqName(), packageFqName) && C36670g0.m149884J2(className, functionClassKind.getClassNamePrefix(), false, 2, null)) {
                    return functionClassKind;
                }
            }
            return null;
        }

        @InterfaceC38930o
        @Nullable
        /* renamed from: b */
        public final FunctionClassKind m145153b(@NotNull String className, @NotNull C36203c packageFqName) {
            C35645f0.m144276p(className, "className");
            C35645f0.m144276p(packageFqName, "packageFqName");
            a aVarM145154c = m145154c(className, packageFqName);
            if (aVarM145154c != null) {
                return aVarM145154c.m145158c();
            }
            return null;
        }

        @Nullable
        /* renamed from: c */
        public final a m145154c(@NotNull String className, @NotNull C36203c packageFqName) {
            C35645f0.m144276p(className, "className");
            C35645f0.m144276p(packageFqName, "packageFqName");
            FunctionClassKind functionClassKindM145152a = m145152a(packageFqName, className);
            if (functionClassKindM145152a == null) {
                return null;
            }
            String strSubstring = className.substring(functionClassKindM145152a.getClassNamePrefix().length());
            C35645f0.m144275o(strSubstring, "this as java.lang.String).substring(startIndex)");
            Integer numM145155d = m145155d(strSubstring);
            if (numM145155d != null) {
                return new a(functionClassKindM145152a, numM145155d.intValue());
            }
            return null;
        }

        /* renamed from: d */
        public final Integer m145155d(String str) {
            if (str.length() == 0) {
                return null;
            }
            int length = str.length();
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                int iCharAt = str.charAt(i12) - '0';
                if (iCharAt < 0 || iCharAt >= 10) {
                    return null;
                }
                i11 = (i11 * 10) + iCharAt;
            }
            return Integer.valueOf(i11);
        }
    }

    private static final /* synthetic */ FunctionClassKind[] $values() {
        return new FunctionClassKind[]{Function, SuspendFunction, KFunction, KSuspendFunction};
    }

    static {
        C36203c c36203c = C35803h.f134008s;
        KFunction = new FunctionClassKind("KFunction", 2, c36203c, "KFunction", false, true);
        KSuspendFunction = new FunctionClassKind("KSuspendFunction", 3, c36203c, "KSuspendFunction", true, true);
        $VALUES = $values();
        Companion = new C35800a(null);
    }

    public static FunctionClassKind valueOf(String str) {
        return (FunctionClassKind) Enum.valueOf(FunctionClassKind.class, str);
    }

    public static FunctionClassKind[] values() {
        return (FunctionClassKind[]) $VALUES.clone();
    }

    @NotNull
    public final String getClassNamePrefix() {
        return this.classNamePrefix;
    }

    @NotNull
    public final C36203c getPackageFqName() {
        return this.packageFqName;
    }

    @NotNull
    public final C36206f numberedClassName(int i11) {
        C36206f c36206fM147335h = C36206f.m147335h(this.classNamePrefix + i11);
        C35645f0.m144275o(c36206fM147335h, "identifier(\"$classNamePrefix$arity\")");
        return c36206fM147335h;
    }

    private FunctionClassKind(String str, int i11, C36203c c36203c, String str2, boolean z11, boolean z12) {
        this.packageFqName = c36203c;
        this.classNamePrefix = str2;
        this.isSuspendType = z11;
        this.isReflectType = z12;
    }
}
