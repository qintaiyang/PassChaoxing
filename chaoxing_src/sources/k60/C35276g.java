package k60;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypeTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeTable.kt\norg/jetbrains/kotlin/metadata/deserialization/TypeTable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1559#2:37\n1590#2,4:38\n*S KotlinDebug\n*F\n+ 1 TypeTable.kt\norg/jetbrains/kotlin/metadata/deserialization/TypeTable\n*L\n26#1:37\n26#1:38,4\n*E\n"})
/* renamed from: k60.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35276g {

    /* renamed from: a */
    @NotNull
    public final List<ProtoBuf.Type> f133251a;

    public C35276g(@NotNull ProtoBuf.TypeTable typeTable) {
        C35645f0.m144276p(typeTable, "typeTable");
        List<ProtoBuf.Type> typeList = typeTable.getTypeList();
        if (typeTable.hasFirstNullable()) {
            int firstNullable = typeTable.getFirstNullable();
            List<ProtoBuf.Type> typeList2 = typeTable.getTypeList();
            C35645f0.m144275o(typeList2, "typeTable.typeList");
            List<ProtoBuf.Type> list = typeList2;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
            int i11 = 0;
            for (Object obj : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    C35381h0.m142553b0();
                }
                ProtoBuf.Type typeBuild = (ProtoBuf.Type) obj;
                if (i11 >= firstNullable) {
                    typeBuild = typeBuild.toBuilder().m147094Q(true).build();
                }
                arrayList.add(typeBuild);
                i11 = i12;
            }
            typeList = arrayList;
        }
        C35645f0.m144275o(typeList, "run {\n        val origin… else originalTypes\n    }");
        this.f133251a = typeList;
    }

    @NotNull
    /* renamed from: a */
    public final ProtoBuf.Type m140419a(int i11) {
        return this.f133251a.get(i11);
    }
}
