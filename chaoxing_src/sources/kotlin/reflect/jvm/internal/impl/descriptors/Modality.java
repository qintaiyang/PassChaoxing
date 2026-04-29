package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public enum Modality {
    FINAL,
    SEALED,
    OPEN,
    ABSTRACT;


    @NotNull
    public static final C35827a Companion = new C35827a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.Modality$a */
    public static final class C35827a {
        public /* synthetic */ C35827a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35827a() {
        }

        @NotNull
        /* renamed from: a */
        public final Modality m145356a(boolean z11, boolean z12, boolean z13) {
            return z11 ? Modality.SEALED : z12 ? Modality.ABSTRACT : z13 ? Modality.OPEN : Modality.FINAL;
        }
    }
}
