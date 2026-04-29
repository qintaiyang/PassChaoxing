package a60;

import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a60.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C0102b extends GivenFunctionsMemberScope {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a60.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f336a;

        static {
            int[] iArr = new int[FunctionClassKind.values().length];
            try {
                iArr[FunctionClassKind.Function.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FunctionClassKind.SuspendFunction.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f336a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0102b(@NotNull InterfaceC36414m storageManager, @NotNull C0101a containingClass) {
        super(storageManager, containingClass);
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(containingClass, "containingClass");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
    @NotNull
    /* renamed from: j */
    public List<InterfaceC35962w> mo492j() {
        InterfaceC35854d interfaceC35854dM148243m = m148243m();
        C35645f0.m144274n(interfaceC35854dM148243m, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        int i11 = a.f336a[((C0101a) interfaceC35854dM148243m).m463Q0().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                return C35381h0.m142535J();
            }
            return C35378g0.m142517l(C0103c.f337E.m497a((C0101a) m148243m(), true));
        }
        return C35378g0.m142517l(C0103c.f337E.m497a((C0101a) m148243m(), false));
    }
}
