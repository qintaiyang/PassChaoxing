package kotlin.enums;

import java.io.Serializable;
import java.lang.Enum;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class EnumEntriesSerializationProxy<E extends Enum<E>> implements Serializable {

    @NotNull
    private static final C35472a Companion = new C35472a(null);
    private static final long serialVersionUID = 0;

    /* renamed from: c */
    @NotNull
    private final Class<E> f133513c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.enums.EnumEntriesSerializationProxy$a */
    public static final class C35472a {
        public /* synthetic */ C35472a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35472a() {
        }
    }

    public EnumEntriesSerializationProxy(@NotNull E[] entries) {
        C35645f0.m144276p(entries, "entries");
        Class<E> cls = (Class<E>) entries.getClass().getComponentType();
        C35645f0.m144273m(cls);
        this.f133513c = cls;
    }

    private final Object readResolve() {
        E[] enumConstants = this.f133513c.getEnumConstants();
        C35645f0.m144275o(enumConstants, "getEnumConstants(...)");
        return C35475c.m143652c(enumConstants);
    }
}
