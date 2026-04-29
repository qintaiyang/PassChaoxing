package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import k60.InterfaceC35272c;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractC36382t;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36340d<A> {
    @NotNull
    /* renamed from: a */
    List<A> mo146491a(@NotNull AbstractC36382t abstractC36382t, @NotNull InterfaceC36236n interfaceC36236n, @NotNull AnnotatedCallableKind annotatedCallableKind, int i11, @NotNull ProtoBuf.ValueParameter valueParameter);

    @NotNull
    /* renamed from: b */
    List<A> mo146492b(@NotNull AbstractC36382t.a aVar);

    @NotNull
    /* renamed from: c */
    List<A> mo146493c(@NotNull AbstractC36382t abstractC36382t, @NotNull ProtoBuf.EnumEntry enumEntry);

    @NotNull
    /* renamed from: e */
    List<A> mo146494e(@NotNull AbstractC36382t abstractC36382t, @NotNull ProtoBuf.Property property);

    @NotNull
    /* renamed from: f */
    List<A> mo146495f(@NotNull AbstractC36382t abstractC36382t, @NotNull InterfaceC36236n interfaceC36236n, @NotNull AnnotatedCallableKind annotatedCallableKind);

    @NotNull
    /* renamed from: g */
    List<A> mo146496g(@NotNull AbstractC36382t abstractC36382t, @NotNull InterfaceC36236n interfaceC36236n, @NotNull AnnotatedCallableKind annotatedCallableKind);

    @NotNull
    /* renamed from: i */
    List<A> mo146497i(@NotNull ProtoBuf.TypeParameter typeParameter, @NotNull InterfaceC35272c interfaceC35272c);

    @NotNull
    /* renamed from: j */
    List<A> mo146498j(@NotNull AbstractC36382t abstractC36382t, @NotNull ProtoBuf.Property property);

    @NotNull
    /* renamed from: k */
    List<A> mo146499k(@NotNull ProtoBuf.Type type, @NotNull InterfaceC35272c interfaceC35272c);
}
