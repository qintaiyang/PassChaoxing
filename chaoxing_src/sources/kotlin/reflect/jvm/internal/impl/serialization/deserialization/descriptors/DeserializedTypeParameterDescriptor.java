package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.C35275f;
import kotlin.collections.C35378g0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35963w0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35876b;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36372j;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36380r;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36383u;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDeserializedTypeParameterDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedTypeParameterDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1549#2:59\n1620#2,3:60\n*S KotlinDebug\n*F\n+ 1 DeserializedTypeParameterDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor\n*L\n51#1:59\n51#1:60,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DeserializedTypeParameterDescriptor extends AbstractC35876b {

    /* renamed from: k */
    @NotNull
    public final C36372j f135839k;

    /* renamed from: l */
    @NotNull
    public final ProtoBuf.TypeParameter f135840l;

    /* renamed from: m */
    @NotNull
    public final C36357b f135841m;

    /* JADX WARN: Illegal instructions before constructor call */
    public DeserializedTypeParameterDescriptor(@NotNull C36372j c11, @NotNull ProtoBuf.TypeParameter proto, int i11) {
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(proto, "proto");
        InterfaceC36414m interfaceC36414mM148520h = c11.m148520h();
        InterfaceC35911k interfaceC35911kM148517e = c11.m148517e();
        InterfaceC35844e interfaceC35844eM145396b = InterfaceC35844e.f134204w0.m145396b();
        C36206f c36206fM148528b = C36380r.m148528b(c11.m148519g(), proto.getName());
        C36383u c36383u = C36383u.f135935a;
        ProtoBuf.TypeParameter.Variance variance = proto.getVariance();
        C35645f0.m144275o(variance, "proto.variance");
        super(interfaceC36414mM148520h, interfaceC35911kM148517e, interfaceC35844eM145396b, c36206fM148528b, c36383u.m148542d(variance), proto.getReified(), i11, InterfaceC35957t0.f134543a, InterfaceC35963w0.a.f134545a);
        this.f135839k = c11;
        this.f135840l = proto;
        this.f135841m = new C36357b(c11.m148520h(), new InterfaceC39199a<List<? extends InterfaceC35842c>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeParameterDescriptor$annotations$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends InterfaceC35842c> invoke() {
                return C35411r0.m143288a6(this.this$0.f135839k.m148515c().m148487d().mo146497i(this.this$0.m148459K0(), this.this$0.f135839k.m148519g()));
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35880d
    @NotNull
    /* renamed from: H0 */
    public List<AbstractC36466d0> mo145520H0() {
        List<ProtoBuf.Type> listM140417s = C35275f.m140417s(this.f135840l, this.f135839k.m148522j());
        if (listM140417s.isEmpty()) {
            return C35378g0.m142517l(DescriptorUtilsKt.m148117j(this).m145240y());
        }
        List<ProtoBuf.Type> list = listM140417s;
        TypeDeserializer typeDeserializerM148521i = this.f135839k.m148521i();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(typeDeserializerM148521i.m148344q((ProtoBuf.Type) it.next()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.C35841b, kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a
    @NotNull
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public C36357b getAnnotations() {
        return this.f135841m;
    }

    @NotNull
    /* renamed from: K0 */
    public final ProtoBuf.TypeParameter m148459K0() {
        return this.f135840l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35880d
    @NotNull
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public Void mo145519G0(@NotNull AbstractC36466d0 type) {
        C35645f0.m144276p(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
}
