package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import k60.C35276g;
import kotlin.Pair;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36369g {

    /* renamed from: a */
    @NotNull
    public static final a f135877a = a.f135878a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.g$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f135878a = new a();

        /* renamed from: b */
        @NotNull
        public static final InterfaceC36369g f135879b = new C42266a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.g$a$a, reason: collision with other inner class name */
        public static final class C42266a implements InterfaceC36369g {
            @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36369g
            @Nullable
            /* renamed from: a */
            public Pair mo148482a(@NotNull ProtoBuf.Function proto, @NotNull InterfaceC35962w ownerFunction, @NotNull C35276g typeTable, @NotNull TypeDeserializer typeDeserializer) {
                C35645f0.m144276p(proto, "proto");
                C35645f0.m144276p(ownerFunction, "ownerFunction");
                C35645f0.m144276p(typeTable, "typeTable");
                C35645f0.m144276p(typeDeserializer, "typeDeserializer");
                return null;
            }
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC36369g m148483a() {
            return f135879b;
        }
    }

    @Nullable
    /* renamed from: a */
    Pair<InterfaceC35834a.a<?>, Object> mo148482a(@NotNull ProtoBuf.Function function, @NotNull InterfaceC35962w interfaceC35962w, @NotNull C35276g c35276g, @NotNull TypeDeserializer typeDeserializer);
}
