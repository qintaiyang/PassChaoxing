package kotlin.reflect.jvm.internal.impl.load.java.components;

import h60.InterfaceC33558a;
import h60.InterfaceC33564d;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.load.java.C36042t;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.components.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35985b {

    /* renamed from: a */
    @NotNull
    public static final C35985b f134618a = new C35985b();

    /* renamed from: b */
    @NotNull
    public static final C36206f f134619b;

    /* renamed from: c */
    @NotNull
    public static final C36206f f134620c;

    /* renamed from: d */
    @NotNull
    public static final C36206f f134621d;

    /* renamed from: e */
    @NotNull
    public static final Map<C36203c, C36203c> f134622e;

    static {
        C36206f c36206fM147335h = C36206f.m147335h("message");
        C35645f0.m144275o(c36206fM147335h, "identifier(\"message\")");
        f134619b = c36206fM147335h;
        C36206f c36206fM147335h2 = C36206f.m147335h("allowedTargets");
        C35645f0.m144275o(c36206fM147335h2, "identifier(\"allowedTargets\")");
        f134620c = c36206fM147335h2;
        C36206f c36206fM147335h3 = C36206f.m147335h("value");
        C35645f0.m144275o(c36206fM147335h3, "identifier(\"value\")");
        f134621d = c36206fM147335h3;
        f134622e = C35391k1.m142631W(C35632j1.m144207a(C35803h.a.f134030H, C36042t.f134847d), C35632j1.m144207a(C35803h.a.f134038L, C36042t.f134849f), C35632j1.m144207a(C35803h.a.f134042P, C36042t.f134852i));
    }

    /* renamed from: f */
    public static /* synthetic */ InterfaceC35842c m145969f(C35985b c35985b, InterfaceC33558a interfaceC33558a, C36010d c36010d, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return c35985b.m145974e(interfaceC33558a, c36010d, z11);
    }

    @Nullable
    /* renamed from: a */
    public final InterfaceC35842c m145970a(@NotNull C36203c kotlinName, @NotNull InterfaceC33564d annotationOwner, @NotNull C36010d c11) {
        InterfaceC33558a interfaceC33558aMo135846b;
        C35645f0.m144276p(kotlinName, "kotlinName");
        C35645f0.m144276p(annotationOwner, "annotationOwner");
        C35645f0.m144276p(c11, "c");
        if (C35645f0.m144267g(kotlinName, C35803h.a.f134101y)) {
            C36203c DEPRECATED_ANNOTATION = C36042t.f134851h;
            C35645f0.m144275o(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            InterfaceC33558a interfaceC33558aMo135846b2 = annotationOwner.mo135846b(DEPRECATED_ANNOTATION);
            if (interfaceC33558aMo135846b2 != null || annotationOwner.mo135847v()) {
                return new JavaDeprecatedAnnotationDescriptor(interfaceC33558aMo135846b2, c11);
            }
        }
        C36203c c36203c = f134622e.get(kotlinName);
        if (c36203c == null || (interfaceC33558aMo135846b = annotationOwner.mo135846b(c36203c)) == null) {
            return null;
        }
        return m145969f(f134618a, interfaceC33558aMo135846b, c11, false, 4, null);
    }

    @NotNull
    /* renamed from: b */
    public final C36206f m145971b() {
        return f134619b;
    }

    @NotNull
    /* renamed from: c */
    public final C36206f m145972c() {
        return f134621d;
    }

    @NotNull
    /* renamed from: d */
    public final C36206f m145973d() {
        return f134620c;
    }

    @Nullable
    /* renamed from: e */
    public final InterfaceC35842c m145974e(@NotNull InterfaceC33558a annotation, @NotNull C36010d c11, boolean z11) {
        C35645f0.m144276p(annotation, "annotation");
        C35645f0.m144276p(c11, "c");
        C36202b c36202bMo135838c = annotation.mo135838c();
        if (C35645f0.m144267g(c36202bMo135838c, C36202b.m147291m(C36042t.f134847d))) {
            return new JavaTargetAnnotationDescriptor(annotation, c11);
        }
        if (C35645f0.m144267g(c36202bMo135838c, C36202b.m147291m(C36042t.f134849f))) {
            return new JavaRetentionAnnotationDescriptor(annotation, c11);
        }
        if (C35645f0.m144267g(c36202bMo135838c, C36202b.m147291m(C36042t.f134852i))) {
            return new JavaAnnotationDescriptor(c11, annotation, C35803h.a.f134042P);
        }
        if (C35645f0.m144267g(c36202bMo135838c, C36202b.m147291m(C36042t.f134851h))) {
            return null;
        }
        return new LazyJavaAnnotationDescriptor(c11, annotation, z11);
    }
}
