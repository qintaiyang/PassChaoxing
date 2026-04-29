package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35905w;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36374l extends AbstractC35905w {

    /* renamed from: g */
    @NotNull
    public final InterfaceC36414m f135912g;

    @NotNull
    /* renamed from: F0 */
    public abstract InterfaceC36368f mo148309F0();

    /* renamed from: H0 */
    public abstract void mo148310H0(@NotNull C36370h c36370h);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC36374l(@NotNull C36203c fqName, @NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35855d0 module) {
        super(module, fqName);
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(module, "module");
        this.f135912g = storageManager;
    }

    /* renamed from: G0 */
    public boolean m148524G0(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        MemberScope memberScopeMo145299t = mo145299t();
        return (memberScopeMo145299t instanceof DeserializedMemberScope) && ((DeserializedMemberScope) memberScopeMo145299t).m148410r().contains(name);
    }
}
