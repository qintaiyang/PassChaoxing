package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import b60.InterfaceC2885a;
import b60.InterfaceC2887c;
import f60.InterfaceC32982c;
import java.io.InputStream;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.functions.C35801a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36114n;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractC36374l;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractDeserializedPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36335b;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36370h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36373k;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36369g;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36371i;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36376n;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36379q;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.C36336a;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.C36337b;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36452j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q60.InterfaceC39225a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35822g extends AbstractDeserializedPackageFragmentProvider {

    /* renamed from: f */
    @NotNull
    public static final a f134166f = new a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35822g(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC36114n finder, @NotNull InterfaceC35855d0 moduleDescriptor, @NotNull NotFoundClasses notFoundClasses, @NotNull InterfaceC2885a additionalClassPartsProvider, @NotNull InterfaceC2887c platformDependentDeclarationFilter, @NotNull InterfaceC36371i deserializationConfiguration, @NotNull InterfaceC36452j kotlinTypeChecker, @NotNull InterfaceC39225a samConversionResolver) {
        super(storageManager, finder, moduleDescriptor);
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(finder, "finder");
        C35645f0.m144276p(moduleDescriptor, "moduleDescriptor");
        C35645f0.m144276p(notFoundClasses, "notFoundClasses");
        C35645f0.m144276p(additionalClassPartsProvider, "additionalClassPartsProvider");
        C35645f0.m144276p(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        C35645f0.m144276p(deserializationConfiguration, "deserializationConfiguration");
        C35645f0.m144276p(kotlinTypeChecker, "kotlinTypeChecker");
        C35645f0.m144276p(samConversionResolver, "samConversionResolver");
        C36373k c36373k = new C36373k(this);
        C36336a c36336a = C36336a.f135772r;
        C36335b c36335b = new C36335b(moduleDescriptor, notFoundClasses, c36336a);
        InterfaceC36379q.a aVar = InterfaceC36379q.a.f135921a;
        InterfaceC36375m DO_NOTHING = InterfaceC36375m.f135913a;
        C35645f0.m144275o(DO_NOTHING, "DO_NOTHING");
        m148299i(new C36370h(storageManager, moduleDescriptor, deserializationConfiguration, c36373k, c36335b, this, aVar, DO_NOTHING, InterfaceC32982c.a.f127085a, InterfaceC36376n.a.f135914a, C35381h0.m142542Q(new C35801a(storageManager, moduleDescriptor), new JvmBuiltInClassDescriptorFactory(storageManager, moduleDescriptor, null, 4, null)), notFoundClasses, InterfaceC36369g.f135877a.m148483a(), additionalClassPartsProvider, platformDependentDeclarationFilter, c36336a.m162691e(), kotlinTypeChecker, samConversionResolver, null, null, 786432, null));
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractDeserializedPackageFragmentProvider
    @Nullable
    /* renamed from: d */
    public AbstractC36374l mo145335d(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        InputStream inputStreamMo132039b = m148296f().mo132039b(fqName);
        if (inputStreamMo132039b != null) {
            return C36337b.f135773o.m148354a(fqName, m148298h(), m148297g(), inputStreamMo132039b, false);
        }
        return null;
    }
}
