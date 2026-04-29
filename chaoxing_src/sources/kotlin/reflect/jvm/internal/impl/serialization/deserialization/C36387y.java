package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.C35275f;
import k60.C35276g;
import k60.InterfaceC35272c;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35969z0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35858e0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35964x;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import v60.InterfaceC40671i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nValueClassUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassUtil.kt\norg/jetbrains/kotlin/serialization/deserialization/ValueClassUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1549#2:47\n1620#2,3:48\n1549#2:51\n1620#2,3:52\n1549#2:55\n1620#2,3:56\n*S KotlinDebug\n*F\n+ 1 ValueClassUtil.kt\norg/jetbrains/kotlin/serialization/deserialization/ValueClassUtilKt\n*L\n25#1:47\n25#1:48,3\n29#1:51\n29#1:52,3\n32#1:55\n32#1:56,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36387y {
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: a */
    public static final <T extends InterfaceC40671i> AbstractC35969z0<T> m148546a(@NotNull ProtoBuf.Class r52, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable, @NotNull InterfaceC39210l<? super ProtoBuf.Type, ? extends T> typeDeserializer, @NotNull InterfaceC39210l<? super C36206f, ? extends T> typeOfPublicProperty) {
        T tInvoke;
        List<ProtoBuf.Type> multiFieldValueClassUnderlyingTypeList;
        C35645f0.m144276p(r52, "<this>");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(typeTable, "typeTable");
        C35645f0.m144276p(typeDeserializer, "typeDeserializer");
        C35645f0.m144276p(typeOfPublicProperty, "typeOfPublicProperty");
        if (r52.getMultiFieldValueClassUnderlyingNameCount() <= 0) {
            if (!r52.hasInlineClassUnderlyingPropertyName()) {
                return null;
            }
            C36206f c36206fM148528b = C36380r.m148528b(nameResolver, r52.getInlineClassUnderlyingPropertyName());
            ProtoBuf.Type typeM140407i = C35275f.m140407i(r52, typeTable);
            if ((typeM140407i != null && (tInvoke = typeDeserializer.invoke(typeM140407i)) != null) || (tInvoke = typeOfPublicProperty.invoke(c36206fM148528b)) != null) {
                return new C35964x(c36206fM148528b, tInvoke);
            }
            throw new IllegalStateException(("cannot determine underlying type for value class " + C36380r.m148528b(nameResolver, r52.getFqName()) + " with property " + c36206fM148528b).toString());
        }
        List<Integer> multiFieldValueClassUnderlyingNameList = r52.getMultiFieldValueClassUnderlyingNameList();
        C35645f0.m144275o(multiFieldValueClassUnderlyingNameList, "multiFieldValueClassUnderlyingNameList");
        List<Integer> list = multiFieldValueClassUnderlyingNameList;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        for (Integer it : list) {
            C35645f0.m144275o(it, "it");
            arrayList.add(C36380r.m148528b(nameResolver, it.intValue()));
        }
        Pair pairM144207a = C35632j1.m144207a(Integer.valueOf(r52.getMultiFieldValueClassUnderlyingTypeIdCount()), Integer.valueOf(r52.getMultiFieldValueClassUnderlyingTypeCount()));
        if (C35645f0.m144267g(pairM144207a, C35632j1.m144207a(Integer.valueOf(arrayList.size()), 0))) {
            List<Integer> multiFieldValueClassUnderlyingTypeIdList = r52.getMultiFieldValueClassUnderlyingTypeIdList();
            C35645f0.m144275o(multiFieldValueClassUnderlyingTypeIdList, "multiFieldValueClassUnderlyingTypeIdList");
            List<Integer> list2 = multiFieldValueClassUnderlyingTypeIdList;
            multiFieldValueClassUnderlyingTypeList = new ArrayList<>(C35384i0.m142570d0(list2, 10));
            for (Integer it2 : list2) {
                C35645f0.m144275o(it2, "it");
                multiFieldValueClassUnderlyingTypeList.add(typeTable.m140419a(it2.intValue()));
            }
        } else {
            if (!C35645f0.m144267g(pairM144207a, C35632j1.m144207a(0, Integer.valueOf(arrayList.size())))) {
                throw new IllegalStateException(("class " + C36380r.m148528b(nameResolver, r52.getFqName()) + " has illegal multi-field value class representation").toString());
            }
            multiFieldValueClassUnderlyingTypeList = r52.getMultiFieldValueClassUnderlyingTypeList();
        }
        C35645f0.m144275o(multiFieldValueClassUnderlyingTypeList, "when (typeIdCount to typ…epresentation\")\n        }");
        List<ProtoBuf.Type> list3 = multiFieldValueClassUnderlyingTypeList;
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list3, 10));
        Iterator<T> it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList2.add(typeDeserializer.invoke(it3.next()));
        }
        return new C35858e0(C35411r0.m143358o6(arrayList, arrayList2));
    }
}
