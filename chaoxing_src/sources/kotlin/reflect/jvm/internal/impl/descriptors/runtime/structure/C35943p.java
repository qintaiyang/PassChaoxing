package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33575n;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35951x;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35943p extends AbstractC35945r implements InterfaceC33575n {

    /* renamed from: a */
    @NotNull
    public final Field f134528a;

    @Override // h60.InterfaceC33575n
    /* renamed from: B */
    public boolean mo135874B() {
        return false;
    }

    public C35943p(@NotNull Field member) {
        C35645f0.m144276p(member, "member");
        this.f134528a = member;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35945r
    @NotNull
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public Field mo145838P() {
        return this.f134528a;
    }

    @Override // h60.InterfaceC33575n
    @NotNull
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public AbstractC35951x getType() {
        AbstractC35951x.a aVar = AbstractC35951x.f134536a;
        Type genericType = mo145838P().getGenericType();
        C35645f0.m144275o(genericType, "member.genericType");
        return aVar.m145847a(genericType);
    }

    @Override // h60.InterfaceC33575n
    /* renamed from: K */
    public boolean mo135875K() {
        return mo145838P().isEnumConstant();
    }
}
