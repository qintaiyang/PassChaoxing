package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class ReturnsCheck implements InterfaceC36538f {

    /* renamed from: a */
    @NotNull
    public final String f136162a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<AbstractC35802g, AbstractC36466d0> f136163b;

    /* renamed from: c */
    @NotNull
    public final String f136164c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReturnsBoolean extends ReturnsCheck {

        /* renamed from: d */
        @NotNull
        public static final ReturnsBoolean f136165d = new ReturnsBoolean();

        public ReturnsBoolean() {
            super("Boolean", new InterfaceC39210l<AbstractC35802g, AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.util.ReturnsCheck.ReturnsBoolean.1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final AbstractC36466d0 invoke(@NotNull AbstractC35802g abstractC35802g) {
                    C35645f0.m144276p(abstractC35802g, "$this$null");
                    AbstractC36484j0 booleanType = abstractC35802g.m145229n();
                    C35645f0.m144275o(booleanType, "booleanType");
                    return booleanType;
                }
            }, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReturnsInt extends ReturnsCheck {

        /* renamed from: d */
        @NotNull
        public static final ReturnsInt f136166d = new ReturnsInt();

        public ReturnsInt() {
            super("Int", new InterfaceC39210l<AbstractC35802g, AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.util.ReturnsCheck.ReturnsInt.1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final AbstractC36466d0 invoke(@NotNull AbstractC35802g abstractC35802g) {
                    C35645f0.m144276p(abstractC35802g, "$this$null");
                    AbstractC36484j0 intType = abstractC35802g.m145200D();
                    C35645f0.m144275o(intType, "intType");
                    return intType;
                }
            }, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReturnsUnit extends ReturnsCheck {

        /* renamed from: d */
        @NotNull
        public static final ReturnsUnit f136167d = new ReturnsUnit();

        public ReturnsUnit() {
            super("Unit", new InterfaceC39210l<AbstractC35802g, AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.util.ReturnsCheck.ReturnsUnit.1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final AbstractC36466d0 invoke(@NotNull AbstractC35802g abstractC35802g) {
                    C35645f0.m144276p(abstractC35802g, "$this$null");
                    AbstractC36484j0 unitType = abstractC35802g.m145220Z();
                    C35645f0.m144275o(unitType, "unitType");
                    return unitType;
                }
            }, null);
        }
    }

    public /* synthetic */ ReturnsCheck(String str, InterfaceC39210l interfaceC39210l, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, interfaceC39210l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReturnsCheck(String str, InterfaceC39210l<? super AbstractC35802g, ? extends AbstractC36466d0> interfaceC39210l) {
        this.f136162a = str;
        this.f136163b = interfaceC39210l;
        this.f136164c = "must return " + str;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
    /* renamed from: b */
    public boolean mo149079b(@NotNull InterfaceC35962w functionDescriptor) {
        C35645f0.m144276p(functionDescriptor, "functionDescriptor");
        return C35645f0.m144267g(functionDescriptor.getReturnType(), this.f136163b.invoke(DescriptorUtilsKt.m148117j(functionDescriptor)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
    @NotNull
    public String getDescription() {
        return this.f136164c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
    @Nullable
    /* renamed from: a */
    public String mo149078a(@NotNull InterfaceC35962w interfaceC35962w) {
        return InterfaceC36538f.a.m149092a(this, interfaceC35962w);
    }
}
