package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.AbstractC36558k;
import kotlin.reflect.jvm.internal.JvmFunctionSignature;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.calls.AbstractC35779d;
import kotlin.reflect.jvm.internal.calls.AbstractC35783h;
import kotlin.reflect.jvm.internal.calls.C35782g;
import kotlin.reflect.jvm.internal.calls.C35784i;
import kotlin.reflect.jvm.internal.calls.InterfaceC35778c;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.C36306e;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36363h;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import m60.C37678i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKPropertyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPropertyImpl.kt\nkotlin/reflect/jvm/internal/KPropertyImplKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n1#2:334\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36561n {
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC35778c<?> m149183b(KPropertyImpl.AbstractC35765a<?, ?> abstractC35765a, boolean z11) throws NoSuchMethodException, SecurityException {
        JvmFunctionSignature.C35748c c35748cM149181c;
        Method methodM149173c;
        InterfaceC35778c aVar;
        JvmProtoBuf.JvmMethodSignature setter;
        Method methodM144985G;
        Method methodM145103f;
        if (KDeclarationContainerImpl.f133832a.m145000a().matches(abstractC35765a.mo145018g().m145048T())) {
            return C35784i.f133940a;
        }
        AbstractC36558k abstractC36558kM149207f = C36566s.f136292a.m149207f(abstractC35765a.mo145018g().mo145049M());
        if (abstractC36558kM149207f instanceof AbstractC36558k.c) {
            AbstractC36558k.c cVar = (AbstractC36558k.c) abstractC36558kM149207f;
            JvmProtoBuf.JvmPropertySignature jvmPropertySignatureM149178f = cVar.m149178f();
            if (z11) {
                setter = jvmPropertySignatureM149178f.hasGetter() ? jvmPropertySignatureM149178f.getGetter() : null;
                methodM144985G = setter == null ? abstractC35765a.mo145018g().mo144936H().m144985G(cVar.m149176d().getString(setter.getName()), cVar.m149176d().getString(setter.getDesc())) : null;
                if (methodM144985G == null) {
                    aVar = !Modifier.isStatic(methodM144985G.getModifiers()) ? abstractC35765a.mo144940L() ? new AbstractC35779d.h.a(methodM144985G, m149187f(abstractC35765a)) : new AbstractC35779d.h.d(methodM144985G) : m149185d(abstractC35765a) ? abstractC35765a.mo144940L() ? new AbstractC35779d.h.b(methodM144985G) : new AbstractC35779d.h.e(methodM144985G) : abstractC35765a.mo144940L() ? new AbstractC35779d.h.c(methodM144985G, m149187f(abstractC35765a)) : new AbstractC35779d.h.f(methodM144985G);
                } else if (C36306e.m148138e(abstractC35765a.mo145018g().mo145049M()) && C35645f0.m144267g(abstractC35765a.mo145018g().mo145049M().getVisibility(), C35925r.f134478d)) {
                    Class<?> clsM145105h = C35782g.m145105h(abstractC35765a.mo145018g().mo145049M().mo468b());
                    if (clsM145105h == null || (methodM145103f = C35782g.m145103f(clsM145105h, abstractC35765a.mo145018g().mo145049M())) == null) {
                        throw new KotlinReflectionInternalError("Underlying property of inline class " + abstractC35765a.mo145018g() + " should have a field");
                    }
                    aVar = abstractC35765a.mo144940L() ? new AbstractC35783h.a(methodM145103f, m149187f(abstractC35765a)) : new AbstractC35783h.b(methodM145103f);
                } else {
                    Field fieldM145047S = abstractC35765a.mo145018g().m145047S();
                    if (fieldM145047S == null) {
                        throw new KotlinReflectionInternalError("No accessors or field is found for property " + abstractC35765a.mo145018g());
                    }
                    aVar = m149184c(abstractC35765a, z11, fieldM145047S);
                }
            } else {
                if (jvmPropertySignatureM149178f.hasSetter()) {
                    setter = jvmPropertySignatureM149178f.getSetter();
                }
                if (setter == null) {
                }
                if (methodM144985G == null) {
                }
            }
        } else if (abstractC36558kM149207f instanceof AbstractC36558k.a) {
            aVar = m149184c(abstractC35765a, z11, ((AbstractC36558k.a) abstractC36558kM149207f).m149171b());
        } else {
            if (!(abstractC36558kM149207f instanceof AbstractC36558k.b)) {
                if (!(abstractC36558kM149207f instanceof AbstractC36558k.d)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (z11) {
                    c35748cM149181c = ((AbstractC36558k.d) abstractC36558kM149207f).m149180b();
                } else {
                    c35748cM149181c = ((AbstractC36558k.d) abstractC36558kM149207f).m149181c();
                    if (c35748cM149181c == null) {
                        throw new KotlinReflectionInternalError("No setter found for property " + abstractC35765a.mo145018g());
                    }
                }
                Method methodM144985G2 = abstractC35765a.mo145018g().mo144936H().m144985G(c35748cM149181c.m144931c(), c35748cM149181c.m144930b());
                if (methodM144985G2 != null) {
                    Modifier.isStatic(methodM144985G2.getModifiers());
                    return abstractC35765a.mo144940L() ? new AbstractC35779d.h.a(methodM144985G2, m149187f(abstractC35765a)) : new AbstractC35779d.h.d(methodM144985G2);
                }
                throw new KotlinReflectionInternalError("No accessor found for property " + abstractC35765a.mo145018g());
            }
            if (z11) {
                methodM149173c = ((AbstractC36558k.b) abstractC36558kM149207f).m149172b();
            } else {
                AbstractC36558k.b bVar = (AbstractC36558k.b) abstractC36558kM149207f;
                methodM149173c = bVar.m149173c();
                if (methodM149173c == null) {
                    throw new KotlinReflectionInternalError("No source found for setter of Java method property: " + bVar.m149172b());
                }
            }
            aVar = abstractC35765a.mo144940L() ? new AbstractC35779d.h.a(methodM149173c, m149187f(abstractC35765a)) : new AbstractC35779d.h.d(methodM149173c);
        }
        return C35782g.m145100c(aVar, abstractC35765a.mo145049M(), false, 2, null);
    }

    @Nullable
    /* renamed from: f */
    public static final Object m149187f(@NotNull KPropertyImpl.AbstractC35765a<?, ?> abstractC35765a) {
        C35645f0.m144276p(abstractC35765a, "<this>");
        return abstractC35765a.mo145018g().m145044O();
    }

    /* renamed from: c */
    public static final AbstractC35779d<Field> m149184c(KPropertyImpl.AbstractC35765a<?, ?> abstractC35765a, boolean z11, Field field) {
        if (!m149188g(abstractC35765a.mo145018g().mo145049M()) && Modifier.isStatic(field.getModifiers())) {
            if (m149185d(abstractC35765a)) {
                if (z11) {
                    if (abstractC35765a.mo144940L()) {
                        return new AbstractC35779d.f.b(field);
                    }
                    return new AbstractC35779d.f.d(field);
                }
                if (abstractC35765a.mo144940L()) {
                    return new AbstractC35779d.g.b(field, m149186e(abstractC35765a));
                }
                return new AbstractC35779d.g.d(field, m149186e(abstractC35765a));
            }
            if (z11) {
                return new AbstractC35779d.f.e(field);
            }
            return new AbstractC35779d.g.e(field, m149186e(abstractC35765a));
        }
        if (z11) {
            if (abstractC35765a.mo144940L()) {
                return new AbstractC35779d.f.a(field, m149187f(abstractC35765a));
            }
            return new AbstractC35779d.f.c(field);
        }
        if (abstractC35765a.mo144940L()) {
            return new AbstractC35779d.g.a(field, m149186e(abstractC35765a), m149187f(abstractC35765a));
        }
        return new AbstractC35779d.g.c(field, m149186e(abstractC35765a));
    }

    /* renamed from: d */
    public static final boolean m149185d(KPropertyImpl.AbstractC35765a<?, ?> abstractC35765a) {
        return abstractC35765a.mo145018g().mo145049M().getAnnotations().mo145391f0(C36569v.m149223j());
    }

    /* renamed from: e */
    public static final boolean m149186e(KPropertyImpl.AbstractC35765a<?, ?> abstractC35765a) {
        return !C36482i1.m148927l(abstractC35765a.mo145018g().mo145049M().getType());
    }

    /* renamed from: g */
    public static final boolean m149188g(InterfaceC35920o0 interfaceC35920o0) {
        InterfaceC35911k containingDeclaration = interfaceC35920o0.mo468b();
        C35645f0.m144275o(containingDeclaration, "containingDeclaration");
        if (!C36302d.m148105x(containingDeclaration)) {
            return false;
        }
        InterfaceC35911k interfaceC35911kMo468b = containingDeclaration.mo468b();
        if (!C36302d.m148071C(interfaceC35911kMo468b) && !C36302d.m148101t(interfaceC35911kMo468b)) {
            return true;
        }
        if (!(interfaceC35920o0 instanceof C36363h) || !C37678i.m154775f(((C36363h) interfaceC35920o0).mo148463M())) {
            return false;
        }
        return true;
    }
}
