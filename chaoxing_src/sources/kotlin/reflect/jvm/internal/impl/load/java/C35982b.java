package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35396m0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36278b;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36285i;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAnnotationTypeQualifierResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AnnotationTypeQualifierResolver\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,54:1\n76#2:55\n96#2,5:56\n1360#3:61\n1446#3,5:62\n*S KotlinDebug\n*F\n+ 1 AnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AnnotationTypeQualifierResolver\n*L\n40#1:55\n40#1:56,5\n49#1:61\n49#1:62,5\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35982b extends AbstractAnnotationTypeQualifierResolver<InterfaceC35842c> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35982b(@NotNull JavaTypeEnhancementState javaTypeEnhancementState) {
        super(javaTypeEnhancementState);
        C35645f0.m144276p(javaTypeEnhancementState, "javaTypeEnhancementState");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver
    @NotNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public Iterable<String> mo145864b(@NotNull InterfaceC35842c interfaceC35842c, boolean z11) {
        C35645f0.m144276p(interfaceC35842c, "<this>");
        Map<C36206f, AbstractC36283g<?>> mapMo145388a = interfaceC35842c.mo145388a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<C36206f, AbstractC36283g<?>> entry : mapMo145388a.entrySet()) {
            C35396m0.m142729s0(arrayList, (!z11 || C35645f0.m144267g(entry.getKey(), C36042t.f134846c)) ? m145949y(entry.getValue()) : C35381h0.m142535J());
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver
    @Nullable
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public C36203c mo145871i(@NotNull InterfaceC35842c interfaceC35842c) {
        C35645f0.m144276p(interfaceC35842c, "<this>");
        return interfaceC35842c.mo145389d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver
    @NotNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public Object mo145872j(@NotNull InterfaceC35842c interfaceC35842c) {
        C35645f0.m144276p(interfaceC35842c, "<this>");
        InterfaceC35854d interfaceC35854dM148116i = DescriptorUtilsKt.m148116i(interfaceC35842c);
        C35645f0.m144273m(interfaceC35854dM148116i);
        return interfaceC35854dM148116i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver
    @NotNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public Iterable<InterfaceC35842c> mo145873k(@NotNull InterfaceC35842c interfaceC35842c) {
        InterfaceC35844e annotations;
        C35645f0.m144276p(interfaceC35842c, "<this>");
        InterfaceC35854d interfaceC35854dM148116i = DescriptorUtilsKt.m148116i(interfaceC35842c);
        return (interfaceC35854dM148116i == null || (annotations = interfaceC35854dM148116i.getAnnotations()) == null) ? C35381h0.m142535J() : annotations;
    }

    /* renamed from: y */
    public final List<String> m145949y(AbstractC36283g<?> abstractC36283g) {
        if (!(abstractC36283g instanceof C36278b)) {
            return abstractC36283g instanceof C36285i ? C35378g0.m142517l(((C36285i) abstractC36283g).m148051c().m147340d()) : C35381h0.m142535J();
        }
        List<? extends AbstractC36283g<?>> listMo148049b = ((C36278b) abstractC36283g).mo148049b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo148049b.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(arrayList, m145949y((AbstractC36283g) it.next()));
        }
        return arrayList;
    }
}
