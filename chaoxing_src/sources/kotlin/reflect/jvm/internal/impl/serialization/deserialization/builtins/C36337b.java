package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import j60.C35079a;
import j60.C35081c;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.InterfaceC35794a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36337b extends DeserializedPackageFragmentImpl implements InterfaceC35794a {

    /* renamed from: o */
    @NotNull
    public static final a f135773o = new a(null);

    /* renamed from: n */
    public final boolean f135774n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C36337b m148354a(@NotNull C36203c fqName, @NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35855d0 module, @NotNull InputStream inputStream, boolean z11) {
            C35645f0.m144276p(fqName, "fqName");
            C35645f0.m144276p(storageManager, "storageManager");
            C35645f0.m144276p(module, "module");
            C35645f0.m144276p(inputStream, "inputStream");
            Pair<ProtoBuf.PackageFragment, C35079a> pairM139145a = C35081c.m139145a(inputStream);
            ProtoBuf.PackageFragment packageFragmentComponent1 = pairM139145a.component1();
            C35079a c35079aComponent2 = pairM139145a.component2();
            if (packageFragmentComponent1 != null) {
                return new C36337b(fqName, storageManager, module, packageFragmentComponent1, c35079aComponent2, z11, null);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + C35079a.f132565h + ", actual " + c35079aComponent2 + ". Please update Kotlin");
        }
    }

    public /* synthetic */ C36337b(C36203c c36203c, InterfaceC36414m interfaceC36414m, InterfaceC35855d0 interfaceC35855d0, ProtoBuf.PackageFragment packageFragment, C35079a c35079a, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36203c, interfaceC36414m, interfaceC35855d0, packageFragment, c35079a, z11);
    }

    public C36337b(C36203c c36203c, InterfaceC36414m interfaceC36414m, InterfaceC35855d0 interfaceC35855d0, ProtoBuf.PackageFragment packageFragment, C35079a c35079a, boolean z11) {
        super(c36203c, interfaceC36414m, interfaceC35855d0, packageFragment, c35079a, null);
        this.f135774n = z11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35905w, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35890i
    @NotNull
    public String toString() {
        return "builtins package fragment for " + mo145436d() + " from " + DescriptorUtilsKt.m148123p(this);
    }
}
