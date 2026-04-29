package h60;

import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h60.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C33577p {
    /* renamed from: c */
    public static final boolean m135878c(@NotNull InterfaceC33578q interfaceC33578q) {
        C35645f0.m144276p(interfaceC33578q, "<this>");
        return interfaceC33578q.mo135879C().mo135855L() && (interfaceC33578q instanceof InterfaceC33579r) && m135877b((InterfaceC33579r) interfaceC33578q);
    }

    /* renamed from: a */
    public static final boolean m135876a(InterfaceC33579r interfaceC33579r) {
        InterfaceC33585x type;
        C36203c c36203cMo135856d;
        InterfaceC33561b0 interfaceC33561b0 = (InterfaceC33561b0) C35411r0.m143362p5(interfaceC33579r.mo135881g());
        InterfaceC33571j interfaceC33571j = null;
        if (interfaceC33561b0 != null) {
            type = interfaceC33561b0.getType();
        } else {
            type = null;
        }
        if (type instanceof InterfaceC33571j) {
            interfaceC33571j = (InterfaceC33571j) type;
        }
        if (interfaceC33571j == null) {
            return false;
        }
        InterfaceC33570i interfaceC33570iMo135867n = interfaceC33571j.mo135867n();
        if (!(interfaceC33570iMo135867n instanceof InterfaceC33568g) || (c36203cMo135856d = ((InterfaceC33568g) interfaceC33570iMo135867n).mo135856d()) == null || !C35645f0.m144267g(c36203cMo135856d.m147303b(), "java.lang.Object")) {
            return false;
        }
        return true;
    }

    /* renamed from: b */
    public static final boolean m135877b(InterfaceC33579r interfaceC33579r) {
        String strM147338b = interfaceC33579r.getName().m147338b();
        int iHashCode = strM147338b.hashCode();
        if (iHashCode != -1776922004) {
            if (iHashCode != -1295482945) {
                if (iHashCode != 147696667 || !strM147338b.equals("hashCode")) {
                    return false;
                }
            } else {
                if (strM147338b.equals("equals")) {
                    return m135876a(interfaceC33579r);
                }
                return false;
            }
        } else if (!strM147338b.equals("toString")) {
            return false;
        }
        return interfaceC33579r.mo135881g().isEmpty();
    }
}
