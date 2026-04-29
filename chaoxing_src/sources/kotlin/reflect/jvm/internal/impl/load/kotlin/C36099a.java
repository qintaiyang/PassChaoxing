package kotlin.reflect.jvm.internal.impl.load.kotlin;

import k60.C35274e;
import k60.C35276g;
import k60.InterfaceC35272c;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36119s;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import m60.AbstractC37673d;
import m60.C37678i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36099a {
    @Nullable
    /* renamed from: a */
    public static final C36119s m146538a(@NotNull ProtoBuf.Property proto, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable, boolean z11, boolean z12, boolean z13) {
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(typeTable, "typeTable");
        GeneratedMessageLite.C36217f<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.f135247d;
        C35645f0.m144275o(propertySignature, "propertySignature");
        JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) C35274e.m140397a(proto, propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        if (z11) {
            AbstractC37673d.a aVarM154783c = C37678i.f138769a.m154783c(proto, nameResolver, typeTable, z13);
            if (aVarM154783c == null) {
                return null;
            }
            return C36119s.f135049b.m146665b(aVarM154783c);
        }
        if (!z12 || !jvmPropertySignature.hasSyntheticMethod()) {
            return null;
        }
        C36119s.a aVar = C36119s.f135049b;
        JvmProtoBuf.JvmMethodSignature syntheticMethod = jvmPropertySignature.getSyntheticMethod();
        C35645f0.m144275o(syntheticMethod, "signature.syntheticMethod");
        return aVar.m146666c(nameResolver, syntheticMethod);
    }

    /* renamed from: b */
    public static /* synthetic */ C36119s m146539b(ProtoBuf.Property property, InterfaceC35272c interfaceC35272c, C35276g c35276g, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        if ((i11 & 16) != 0) {
            z12 = false;
        }
        if ((i11 & 32) != 0) {
            z13 = true;
        }
        return m146538a(property, interfaceC35272c, c35276g, z11, z12, z13);
    }
}
