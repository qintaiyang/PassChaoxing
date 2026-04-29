package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38926k;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LazyScopeAdapter extends AbstractC36319a {

    /* renamed from: b */
    @NotNull
    public final InterfaceC36409h<MemberScope> f135689b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38926k
    public LazyScopeAdapter(@NotNull InterfaceC39199a<? extends MemberScope> getScope) {
        this(null, getScope, 1, 0 == true ? 1 : 0);
        C35645f0.m144276p(getScope, "getScope");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LazyScopeAdapter(InterfaceC36414m NO_LOCKS, InterfaceC39199a interfaceC39199a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 1) != 0) {
            NO_LOCKS = LockBasedStorageManager.f135951e;
            C35645f0.m144275o(NO_LOCKS, "NO_LOCKS");
        }
        this(NO_LOCKS, interfaceC39199a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36319a
    @NotNull
    /* renamed from: j */
    public MemberScope mo148244j() {
        return this.f135689b.invoke();
    }

    @InterfaceC38926k
    public LazyScopeAdapter(@NotNull InterfaceC36414m storageManager, @NotNull final InterfaceC39199a<? extends MemberScope> getScope) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(getScope, "getScope");
        this.f135689b = storageManager.mo148555d(new InterfaceC39199a<MemberScope>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter$lazyScope$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final MemberScope invoke() {
                MemberScope memberScopeInvoke = getScope.invoke();
                return memberScopeInvoke instanceof AbstractC36319a ? ((AbstractC36319a) memberScopeInvoke).m148260i() : memberScopeInvoke;
            }
        });
    }
}
