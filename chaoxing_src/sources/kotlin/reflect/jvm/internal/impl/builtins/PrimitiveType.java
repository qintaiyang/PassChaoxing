package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Set;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;
import q50.InterfaceC39199a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType, still in use, count: 1, list:
  (r0v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType) from 0x0080: FILLED_NEW_ARRAY 
  (r0v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r1v2 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r2v3 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r5v2 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r7v2 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r9v2 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r11v2 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
 A[WRAPPED] (LINE:114) elemType: kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class PrimitiveType {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");


    @InterfaceC38922g
    @NotNull
    public static final Set<PrimitiveType> NUMBER_TYPES = C35424v1.m143446u(new PrimitiveType("Char"), new PrimitiveType("Byte"), new PrimitiveType("Short"), new PrimitiveType("Int"), new PrimitiveType("Float"), new PrimitiveType("Long"), new PrimitiveType("Double"));

    @NotNull
    private final InterfaceC35477f0 arrayTypeFqName$delegate;

    @NotNull
    private final C36206f arrayTypeName;

    @NotNull
    private final InterfaceC35477f0 typeFqName$delegate;

    @NotNull
    private final C36206f typeName;

    @NotNull
    public static final C35791a Companion = new C35791a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType$a */
    public static final class C35791a {
        public /* synthetic */ C35791a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35791a() {
        }
    }

    static {
    }

    public static PrimitiveType valueOf(String str) {
        return (PrimitiveType) Enum.valueOf(PrimitiveType.class, str);
    }

    public static PrimitiveType[] values() {
        return (PrimitiveType[]) $VALUES.clone();
    }

    @NotNull
    public final C36203c getArrayTypeFqName() {
        return (C36203c) this.arrayTypeFqName$delegate.getValue();
    }

    @NotNull
    public final C36206f getArrayTypeName() {
        return this.arrayTypeName;
    }

    @NotNull
    public final C36203c getTypeFqName() {
        return (C36203c) this.typeFqName$delegate.getValue();
    }

    @NotNull
    public final C36206f getTypeName() {
        return this.typeName;
    }

    private PrimitiveType(String str) {
        C36206f c36206fM147335h = C36206f.m147335h(str);
        C35645f0.m144275o(c36206fM147335h, "identifier(typeName)");
        this.typeName = c36206fM147335h;
        C36206f c36206fM147335h2 = C36206f.m147335h(str + "Array");
        C35645f0.m144275o(c36206fM147335h2, "identifier(\"${typeName}Array\")");
        this.arrayTypeName = c36206fM147335h2;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.typeFqName$delegate = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<C36203c>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType$typeFqName$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final C36203c invoke() {
                C36203c c36203cM147304c = C35803h.f134011v.m147304c(this.this$0.getTypeName());
                C35645f0.m144275o(c36203cM147304c, "BUILT_INS_PACKAGE_FQ_NAME.child(this.typeName)");
                return c36203cM147304c;
            }
        });
        this.arrayTypeFqName$delegate = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<C36203c>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType$arrayTypeFqName$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final C36203c invoke() {
                C36203c c36203cM147304c = C35803h.f134011v.m147304c(this.this$0.getArrayTypeName());
                C35645f0.m144275o(c36203cM147304c, "BUILT_INS_PACKAGE_FQ_NAME.child(arrayTypeName)");
                return c36203cM147304c;
            }
        });
    }
}
