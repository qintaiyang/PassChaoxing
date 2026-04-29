package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import b60.InterfaceC2887c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35817b extends AbstractC35802g {

    /* renamed from: i */
    @NotNull
    public static final a f134141i = new a(null);

    /* renamed from: j */
    @NotNull
    public static final AbstractC35802g f134142j = new C35817b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC35802g m145307a() {
            return C35817b.f134142j;
        }
    }

    public C35817b() {
        super(new LockBasedStorageManager("FallbackBuiltIns"));
        m145221f(true);
    }

    @Override // kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g
    @NotNull
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public InterfaceC2887c.a mo145210M() {
        return InterfaceC2887c.a.f2884a;
    }
}
