package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Arrays;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36281e extends AbstractC36289m<Character> {
    /* renamed from: c */
    public final String m148042c(char c11) {
        return c11 == '\b' ? "\\b" : c11 == '\t' ? "\\t" : c11 == '\n' ? "\\n" : c11 == '\f' ? "\\f" : c11 == '\r' ? "\\r" : m148044e(c11) ? String.valueOf(c11) : "?";
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractC36484j0 mo148039a(@NotNull InterfaceC35855d0 module) {
        C35645f0.m144276p(module, "module");
        AbstractC36484j0 abstractC36484j0M145236u = module.mo145426s().m145236u();
        C35645f0.m144275o(abstractC36484j0M145236u, "module.builtIns.charType");
        return abstractC36484j0M145236u;
    }

    public C36281e(char c11) {
        super(Character.valueOf(c11));
    }

    /* renamed from: e */
    public final boolean m148044e(char c11) {
        byte type = (byte) Character.getType(c11);
        if (type != 0 && type != 13 && type != 14 && type != 15 && type != 16 && type != 18 && type != 19) {
            return true;
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    public String toString() {
        String str = String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{Integer.valueOf(mo148049b().charValue()), m148042c(mo148049b().charValue())}, 2));
        C35645f0.m144275o(str, "format(this, *args)");
        return str;
    }
}
