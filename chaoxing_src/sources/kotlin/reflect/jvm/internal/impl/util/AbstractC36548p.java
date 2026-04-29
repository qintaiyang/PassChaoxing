package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.util.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36548p implements InterfaceC36538f {

    /* renamed from: a */
    @NotNull
    public final String f136244a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.p$a */
    public static final class a extends AbstractC36548p {

        /* renamed from: b */
        public final int f136245b;

        public a(int i11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("must have at least ");
            sb2.append(i11);
            sb2.append(" value parameter");
            sb2.append(i11 > 1 ? "s" : "");
            super(sb2.toString(), null);
            this.f136245b = i11;
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
        /* renamed from: b */
        public boolean mo149079b(@NotNull InterfaceC35962w functionDescriptor) {
            C35645f0.m144276p(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo145382g().size() >= this.f136245b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.p$b */
    public static final class b extends AbstractC36548p {

        /* renamed from: b */
        public final int f136246b;

        public b(int i11) {
            super("must have exactly " + i11 + " value parameters", null);
            this.f136246b = i11;
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
        /* renamed from: b */
        public boolean mo149079b(@NotNull InterfaceC35962w functionDescriptor) {
            C35645f0.m144276p(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo145382g().size() == this.f136246b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.p$c */
    public static final class c extends AbstractC36548p {

        /* renamed from: b */
        @NotNull
        public static final c f136247b = new c();

        public c() {
            super("must have no value parameters", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
        /* renamed from: b */
        public boolean mo149079b(@NotNull InterfaceC35962w functionDescriptor) {
            C35645f0.m144276p(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo145382g().isEmpty();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.p$d */
    public static final class d extends AbstractC36548p {

        /* renamed from: b */
        @NotNull
        public static final d f136248b = new d();

        public d() {
            super("must have a single value parameter", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
        /* renamed from: b */
        public boolean mo149079b(@NotNull InterfaceC35962w functionDescriptor) {
            C35645f0.m144276p(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo145382g().size() == 1;
        }
    }

    public /* synthetic */ AbstractC36548p(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public AbstractC36548p(String str) {
        this.f136244a = str;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
    @NotNull
    public String getDescription() {
        return this.f136244a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
    @Nullable
    /* renamed from: a */
    public String mo149078a(@NotNull InterfaceC35962w interfaceC35962w) {
        return InterfaceC36538f.a.m149092a(this, interfaceC35962w);
    }
}
