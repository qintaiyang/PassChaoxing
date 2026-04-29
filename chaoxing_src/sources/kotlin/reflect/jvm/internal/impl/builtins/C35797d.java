package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35797d extends AbstractC35802g {

    /* renamed from: i */
    @NotNull
    public static final a f133965i;

    /* renamed from: j */
    @NotNull
    public static final C35797d f133966j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C35797d m145131a() {
            return C35797d.f133966j;
        }
    }

    public C35797d() {
        this(false, 1, null);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        f133965i = new a(defaultConstructorMarker);
        f133966j = new C35797d(false, 1, defaultConstructorMarker);
    }

    public C35797d(boolean z11) {
        super(new LockBasedStorageManager("DefaultBuiltIns"));
        if (z11) {
            m145221f(false);
        }
    }

    public /* synthetic */ C35797d(boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? true : z11);
    }
}
