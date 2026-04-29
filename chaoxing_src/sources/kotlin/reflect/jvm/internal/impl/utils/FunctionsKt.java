package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FunctionsKt {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC39210l<Object, Object> f136249a = new InterfaceC39210l<Object, Object>() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$IDENTITY$1
        @Override // q50.InterfaceC39210l
        @Nullable
        public final Object invoke(@Nullable Object obj) {
            return obj;
        }
    };

    /* renamed from: b */
    @NotNull
    public static final InterfaceC39210l<Object, Boolean> f136250b = new InterfaceC39210l<Object, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$ALWAYS_TRUE$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39210l
        @NotNull
        public final Boolean invoke(@Nullable Object obj) {
            return Boolean.TRUE;
        }
    };

    /* renamed from: c */
    @NotNull
    public static final InterfaceC39210l<Object, Object> f136251c = new InterfaceC39210l() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$ALWAYS_NULL$1
        @Override // q50.InterfaceC39210l
        @Nullable
        public final Void invoke(@Nullable Object obj) {
            return null;
        }
    };

    /* renamed from: d */
    @NotNull
    public static final InterfaceC39210l<Object, C35487h2> f136252d = new InterfaceC39210l<Object, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$DO_NOTHING$1
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@Nullable Object obj) {
        }

        @Override // q50.InterfaceC39210l
        public /* bridge */ /* synthetic */ C35487h2 invoke(Object obj) {
            invoke2(obj);
            return C35487h2.f133515a;
        }
    };

    /* renamed from: e */
    @NotNull
    public static final InterfaceC39214p<Object, Object, C35487h2> f136253e = new InterfaceC39214p<Object, Object, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$DO_NOTHING_2$1
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@Nullable Object obj, @Nullable Object obj2) {
        }

        @Override // q50.InterfaceC39214p
        public /* bridge */ /* synthetic */ C35487h2 invoke(Object obj, Object obj2) {
            invoke2(obj, obj2);
            return C35487h2.f133515a;
        }
    };

    /* renamed from: f */
    @NotNull
    public static final InterfaceC39215q<Object, Object, Object, C35487h2> f136254f = new InterfaceC39215q<Object, Object, Object, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$DO_NOTHING_3$1
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3) {
        }

        @Override // q50.InterfaceC39215q
        public /* bridge */ /* synthetic */ C35487h2 invoke(Object obj, Object obj2, Object obj3) {
            invoke2(obj, obj2, obj3);
            return C35487h2.f133515a;
        }
    };

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC39210l<T, Boolean> m149102a() {
        return (InterfaceC39210l<T, Boolean>) f136250b;
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC39215q<Object, Object, Object, C35487h2> m149103b() {
        return f136254f;
    }
}
