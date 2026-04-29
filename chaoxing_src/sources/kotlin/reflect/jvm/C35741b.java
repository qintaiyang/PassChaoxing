package kotlin.reflect.jvm;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.InterfaceC35739j;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.C36569v;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.calls.InterfaceC35778c;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "KCallablesJvm")
/* renamed from: kotlin.reflect.jvm.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35741b {
    /* renamed from: a */
    public static final boolean m144903a(@NotNull InterfaceC35724c<?> interfaceC35724c) {
        InterfaceC35778c<?> interfaceC35778cMo144937I;
        C35645f0.m144276p(interfaceC35724c, "<this>");
        if (interfaceC35724c instanceof InterfaceC35739j) {
            InterfaceC36574n interfaceC36574n = (InterfaceC36574n) interfaceC35724c;
            Field fieldM144911c = C35744e.m144911c(interfaceC36574n);
            if (fieldM144911c != null ? fieldM144911c.isAccessible() : true) {
                Method methodM144912d = C35744e.m144912d(interfaceC36574n);
                if (methodM144912d != null ? methodM144912d.isAccessible() : true) {
                    Method methodM144914f = C35744e.m144914f((InterfaceC35739j) interfaceC35724c);
                    if (methodM144914f != null ? methodM144914f.isAccessible() : true) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (interfaceC35724c instanceof InterfaceC36574n) {
            InterfaceC36574n interfaceC36574n2 = (InterfaceC36574n) interfaceC35724c;
            Field fieldM144911c2 = C35744e.m144911c(interfaceC36574n2);
            if (fieldM144911c2 != null ? fieldM144911c2.isAccessible() : true) {
                Method methodM144912d2 = C35744e.m144912d(interfaceC36574n2);
                if (methodM144912d2 != null ? methodM144912d2.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (interfaceC35724c instanceof InterfaceC36574n.c) {
            Field fieldM144911c3 = C35744e.m144911c(((InterfaceC36574n.c) interfaceC35724c).mo145018g());
            if (fieldM144911c3 != null ? fieldM144911c3.isAccessible() : true) {
                Method methodM144913e = C35744e.m144913e((InterfaceC35738i) interfaceC35724c);
                if (methodM144913e != null ? methodM144913e.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (interfaceC35724c instanceof InterfaceC35739j.a) {
            Field fieldM144911c4 = C35744e.m144911c(((InterfaceC35739j.a) interfaceC35724c).mo145018g());
            if (fieldM144911c4 != null ? fieldM144911c4.isAccessible() : true) {
                Method methodM144913e2 = C35744e.m144913e((InterfaceC35738i) interfaceC35724c);
                if (methodM144913e2 != null ? methodM144913e2.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (!(interfaceC35724c instanceof InterfaceC35738i)) {
            throw new UnsupportedOperationException("Unknown callable: " + interfaceC35724c + " (" + interfaceC35724c.getClass() + ')');
        }
        InterfaceC35738i interfaceC35738i = (InterfaceC35738i) interfaceC35724c;
        Method methodM144913e3 = C35744e.m144913e(interfaceC35738i);
        if (methodM144913e3 != null ? methodM144913e3.isAccessible() : true) {
            KCallableImpl<?> kCallableImplM149215b = C36569v.m149215b(interfaceC35724c);
            Object objMo145075b = (kCallableImplM149215b == null || (interfaceC35778cMo144937I = kCallableImplM149215b.mo144937I()) == null) ? null : interfaceC35778cMo144937I.mo145075b();
            AccessibleObject accessibleObject = objMo145075b instanceof AccessibleObject ? (AccessibleObject) objMo145075b : null;
            if (accessibleObject != null ? accessibleObject.isAccessible() : true) {
                Constructor constructorM144909a = C35744e.m144909a(interfaceC35738i);
                if (constructorM144909a != null ? constructorM144909a.isAccessible() : true) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static final void m144904b(@NotNull InterfaceC35724c<?> interfaceC35724c, boolean z11) throws SecurityException {
        InterfaceC35778c<?> interfaceC35778cMo144937I;
        C35645f0.m144276p(interfaceC35724c, "<this>");
        if (interfaceC35724c instanceof InterfaceC35739j) {
            InterfaceC36574n interfaceC36574n = (InterfaceC36574n) interfaceC35724c;
            Field fieldM144911c = C35744e.m144911c(interfaceC36574n);
            if (fieldM144911c != null) {
                fieldM144911c.setAccessible(z11);
            }
            Method methodM144912d = C35744e.m144912d(interfaceC36574n);
            if (methodM144912d != null) {
                methodM144912d.setAccessible(z11);
            }
            Method methodM144914f = C35744e.m144914f((InterfaceC35739j) interfaceC35724c);
            if (methodM144914f == null) {
                return;
            }
            methodM144914f.setAccessible(z11);
            return;
        }
        if (interfaceC35724c instanceof InterfaceC36574n) {
            InterfaceC36574n interfaceC36574n2 = (InterfaceC36574n) interfaceC35724c;
            Field fieldM144911c2 = C35744e.m144911c(interfaceC36574n2);
            if (fieldM144911c2 != null) {
                fieldM144911c2.setAccessible(z11);
            }
            Method methodM144912d2 = C35744e.m144912d(interfaceC36574n2);
            if (methodM144912d2 == null) {
                return;
            }
            methodM144912d2.setAccessible(z11);
            return;
        }
        if (interfaceC35724c instanceof InterfaceC36574n.c) {
            Field fieldM144911c3 = C35744e.m144911c(((InterfaceC36574n.c) interfaceC35724c).mo145018g());
            if (fieldM144911c3 != null) {
                fieldM144911c3.setAccessible(z11);
            }
            Method methodM144913e = C35744e.m144913e((InterfaceC35738i) interfaceC35724c);
            if (methodM144913e == null) {
                return;
            }
            methodM144913e.setAccessible(z11);
            return;
        }
        if (interfaceC35724c instanceof InterfaceC35739j.a) {
            Field fieldM144911c4 = C35744e.m144911c(((InterfaceC35739j.a) interfaceC35724c).mo145018g());
            if (fieldM144911c4 != null) {
                fieldM144911c4.setAccessible(z11);
            }
            Method methodM144913e2 = C35744e.m144913e((InterfaceC35738i) interfaceC35724c);
            if (methodM144913e2 == null) {
                return;
            }
            methodM144913e2.setAccessible(z11);
            return;
        }
        if (!(interfaceC35724c instanceof InterfaceC35738i)) {
            throw new UnsupportedOperationException("Unknown callable: " + interfaceC35724c + " (" + interfaceC35724c.getClass() + ')');
        }
        InterfaceC35738i interfaceC35738i = (InterfaceC35738i) interfaceC35724c;
        Method methodM144913e3 = C35744e.m144913e(interfaceC35738i);
        if (methodM144913e3 != null) {
            methodM144913e3.setAccessible(z11);
        }
        KCallableImpl<?> kCallableImplM149215b = C36569v.m149215b(interfaceC35724c);
        Object objMo145075b = (kCallableImplM149215b == null || (interfaceC35778cMo144937I = kCallableImplM149215b.mo144937I()) == null) ? null : interfaceC35778cMo144937I.mo145075b();
        AccessibleObject accessibleObject = objMo145075b instanceof AccessibleObject ? (AccessibleObject) objMo145075b : null;
        if (accessibleObject != null) {
            accessibleObject.setAccessible(true);
        }
        Constructor constructorM144909a = C35744e.m144909a(interfaceC35738i);
        if (constructorM144909a == null) {
            return;
        }
        constructorM144909a.setAccessible(z11);
    }
}
