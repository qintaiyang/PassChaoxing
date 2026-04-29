package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import k60.AbstractC35270a;
import k60.C35273d;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36362g;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36360e;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class DeserializedPackageFragmentImpl extends AbstractC36374l {

    /* renamed from: h */
    @NotNull
    public final AbstractC35270a f135752h;

    /* renamed from: i */
    @Nullable
    public final InterfaceC36360e f135753i;

    /* renamed from: j */
    @NotNull
    public final C35273d f135754j;

    /* renamed from: k */
    @NotNull
    public final C36381s f135755k;

    /* renamed from: l */
    @Nullable
    public ProtoBuf.PackageFragment f135756l;

    /* renamed from: m */
    public MemberScope f135757m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedPackageFragmentImpl(@NotNull C36203c fqName, @NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35855d0 module, @NotNull ProtoBuf.PackageFragment proto, @NotNull AbstractC35270a metadataVersion, @Nullable InterfaceC36360e interfaceC36360e) {
        super(fqName, storageManager, module);
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(module, "module");
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(metadataVersion, "metadataVersion");
        this.f135752h = metadataVersion;
        this.f135753i = interfaceC36360e;
        ProtoBuf.StringTable strings = proto.getStrings();
        C35645f0.m144275o(strings, "proto.strings");
        ProtoBuf.QualifiedNameTable qualifiedNames = proto.getQualifiedNames();
        C35645f0.m144275o(qualifiedNames, "proto.qualifiedNames");
        C35273d c35273d = new C35273d(strings, qualifiedNames);
        this.f135754j = c35273d;
        this.f135755k = new C36381s(proto, c35273d, metadataVersion, new InterfaceC39210l<C36202b, InterfaceC35957t0>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl$classDataFinder$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final InterfaceC35957t0 invoke(@NotNull C36202b it) {
                C35645f0.m144276p(it, "it");
                InterfaceC36360e interfaceC36360e2 = this.this$0.f135753i;
                if (interfaceC36360e2 != null) {
                    return interfaceC36360e2;
                }
                InterfaceC35957t0 NO_SOURCE = InterfaceC35957t0.f134543a;
                C35645f0.m144275o(NO_SOURCE, "NO_SOURCE");
                return NO_SOURCE;
            }
        });
        this.f135756l = proto;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractC36374l
    /* renamed from: H0 */
    public void mo148310H0(@NotNull C36370h components) {
        C35645f0.m144276p(components, "components");
        ProtoBuf.PackageFragment packageFragment = this.f135756l;
        if (packageFragment == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f135756l = null;
        ProtoBuf.Package r42 = packageFragment.getPackage();
        C35645f0.m144275o(r42, "proto.`package`");
        this.f135757m = new C36362g(this, r42, this.f135754j, this.f135752h, this.f135753i, components, "scope of " + this, new InterfaceC39199a<Collection<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl$initialize$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Collection<? extends C36206f> invoke() {
                Collection<C36202b> collectionM148529b = this.this$0.mo148309F0().m148529b();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionM148529b) {
                    C36202b c36202b = (C36202b) obj;
                    if (!c36202b.m147300l() && !ClassDeserializer.f135746c.m148307a().contains(c36202b)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C36202b) it.next()).m147298j());
                }
                return arrayList2;
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractC36374l
    @NotNull
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public C36381s mo148309F0() {
        return this.f135755k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0
    @NotNull
    /* renamed from: t */
    public MemberScope mo145299t() {
        MemberScope memberScope = this.f135757m;
        if (memberScope != null) {
            return memberScope;
        }
        C35645f0.m144260S("_memberScope");
        return null;
    }
}
