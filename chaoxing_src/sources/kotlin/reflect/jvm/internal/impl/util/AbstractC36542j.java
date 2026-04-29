package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.util.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36542j implements InterfaceC36538f {

    /* renamed from: a */
    @NotNull
    public final String f136185a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.j$a */
    public static final class a extends AbstractC36542j {

        /* renamed from: b */
        @NotNull
        public static final a f136186b = new a();

        public a() {
            super("must be a member function", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
        /* renamed from: b */
        public boolean mo149079b(@NotNull InterfaceC35962w functionDescriptor) {
            C35645f0.m144276p(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo145381d0() != null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.j$b */
    public static final class b extends AbstractC36542j {

        /* renamed from: b */
        @NotNull
        public static final b f136187b = new b();

        public b() {
            super("must be a member or an extension function", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
        /* renamed from: b */
        public boolean mo149079b(@NotNull InterfaceC35962w functionDescriptor) {
            C35645f0.m144276p(functionDescriptor, "functionDescriptor");
            return (functionDescriptor.mo145381d0() == null && functionDescriptor.mo145383g0() == null) ? false : true;
        }
    }

    public /* synthetic */ AbstractC36542j(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public AbstractC36542j(String str) {
        this.f136185a = str;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
    @NotNull
    public String getDescription() {
        return this.f136185a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
    @Nullable
    /* renamed from: a */
    public String mo149078a(@NotNull InterfaceC35962w interfaceC35962w) {
        return InterfaceC36538f.a.m149092a(this, interfaceC35962w);
    }
}
