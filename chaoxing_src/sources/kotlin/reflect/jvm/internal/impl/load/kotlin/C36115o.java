package kotlin.reflect.jvm.internal.impl.load.kotlin;

import h60.InterfaceC33568g;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36114n;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import m60.C37674e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36115o {
    @Nullable
    /* renamed from: a */
    public static final InterfaceC36116p m146660a(@NotNull InterfaceC36114n interfaceC36114n, @NotNull InterfaceC33568g javaClass, @NotNull C37674e jvmMetadataVersion) {
        C35645f0.m144276p(interfaceC36114n, "<this>");
        C35645f0.m144276p(javaClass, "javaClass");
        C35645f0.m144276p(jvmMetadataVersion, "jvmMetadataVersion");
        InterfaceC36114n.a aVarMo132038a = interfaceC36114n.mo132038a(javaClass, jvmMetadataVersion);
        if (aVarMo132038a != null) {
            return aVarMo132038a.m146657a();
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public static final InterfaceC36116p m146661b(@NotNull InterfaceC36114n interfaceC36114n, @NotNull C36202b classId, @NotNull C37674e jvmMetadataVersion) {
        C35645f0.m144276p(interfaceC36114n, "<this>");
        C35645f0.m144276p(classId, "classId");
        C35645f0.m144276p(jvmMetadataVersion, "jvmMetadataVersion");
        InterfaceC36114n.a aVarMo132040c = interfaceC36114n.mo132040c(classId, jvmMetadataVersion);
        if (aVarMo132040c != null) {
            return aVarMo132040c.m146657a();
        }
        return null;
    }
}
