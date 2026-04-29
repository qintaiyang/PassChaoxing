package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36539g {

    /* renamed from: a */
    public final boolean f136178a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.g$a */
    public static final class a extends AbstractC36539g {

        /* renamed from: b */
        @NotNull
        public static final a f136179b = new a();

        public a() {
            super(false, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.g$b */
    public static final class b extends AbstractC36539g {

        /* renamed from: b */
        @NotNull
        public final String f136180b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String error) {
            super(false, null);
            C35645f0.m144276p(error, "error");
            this.f136180b = error;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.g$c */
    public static final class c extends AbstractC36539g {

        /* renamed from: b */
        @NotNull
        public static final c f136181b = new c();

        public c() {
            super(true, null);
        }
    }

    public /* synthetic */ AbstractC36539g(boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11);
    }

    public AbstractC36539g(boolean z11) {
        this.f136178a = z11;
    }

    /* renamed from: a */
    public final boolean m149093a() {
        return this.f136178a;
    }
}
