package kotlin.random;

import java.io.Serializable;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
final class PlatformRandom extends AbstractC35715a implements Serializable {

    @NotNull
    private static final C35713a Companion = new C35713a(null);
    private static final long serialVersionUID = 0;

    @NotNull
    private final java.util.Random impl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.random.PlatformRandom$a */
    public static final class C35713a {
        public /* synthetic */ C35713a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35713a() {
        }
    }

    public PlatformRandom(@NotNull java.util.Random impl) {
        C35645f0.m144276p(impl, "impl");
        this.impl = impl;
    }

    @Override // kotlin.random.AbstractC35715a
    @NotNull
    public java.util.Random getImpl() {
        return this.impl;
    }
}
