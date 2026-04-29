package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35816a extends GivenFunctionsMemberScope {

    /* renamed from: e */
    @NotNull
    public static final a f134139e = new a(null);

    /* renamed from: f */
    @NotNull
    public static final C36206f f134140f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C36206f m145304a() {
            return C35816a.f134140f;
        }
    }

    static {
        C36206f c36206fM147335h = C36206f.m147335h("clone");
        C35645f0.m144275o(c36206fM147335h, "identifier(\"clone\")");
        f134140f = c36206fM147335h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35816a(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35854d containingClass) {
        super(storageManager, containingClass);
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(containingClass, "containingClass");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
    @NotNull
    /* renamed from: j */
    public List<InterfaceC35962w> mo492j() {
        C35881d0 c35881d0M145529h1 = C35881d0.m145529h1(m148243m(), InterfaceC35844e.f134204w0.m145396b(), f134140f, CallableMemberDescriptor.Kind.DECLARATION, InterfaceC35957t0.f134543a);
        c35881d0M145529h1.mo145531N0(null, m148243m().mo145418W(), C35381h0.m142535J(), C35381h0.m142535J(), C35381h0.m142535J(), DescriptorUtilsKt.m148117j(m148243m()).m145224i(), Modality.OPEN, C35925r.f134477c);
        return C35378g0.m142517l(c35881d0M145529h1);
    }
}
