package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35960v;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.C35841b;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35896n extends C35841b implements InterfaceC35960v {

    /* renamed from: b */
    @NotNull
    public final InterfaceC35920o0 f134344b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35896n(@NotNull InterfaceC35844e annotations, @NotNull InterfaceC35920o0 correspondingProperty) {
        super(annotations);
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(correspondingProperty, "correspondingProperty");
        this.f134344b = correspondingProperty;
    }
}
