package k60;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nprotoTypeTableUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 protoTypeTableUtil.kt\norg/jetbrains/kotlin/metadata/deserialization/ProtoTypeTableUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1#2:126\n1549#3:127\n1620#3,3:128\n1549#3:131\n1620#3,3:132\n1549#3:135\n1620#3,3:136\n1549#3:139\n1620#3,3:140\n1549#3:143\n1620#3,3:144\n*S KotlinDebug\n*F\n+ 1 protoTypeTableUtil.kt\norg/jetbrains/kotlin/metadata/deserialization/ProtoTypeTableUtilKt\n*L\n24#1:127\n24#1:128,3\n45#1:131\n45#1:132,3\n118#1:135\n118#1:136,3\n121#1:139\n121#1:140,3\n124#1:143\n124#1:144,3\n*E\n"})
/* renamed from: k60.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35275f {
    @Nullable
    /* renamed from: a */
    public static final ProtoBuf.Type m140399a(@NotNull ProtoBuf.Type type, @NotNull C35276g typeTable) {
        C35645f0.m144276p(type, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        if (type.hasAbbreviatedType()) {
            return type.getAbbreviatedType();
        }
        if (type.hasAbbreviatedTypeId()) {
            return typeTable.m140419a(type.getAbbreviatedTypeId());
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final List<ProtoBuf.Type> m140400b(@NotNull ProtoBuf.Class r32, @NotNull C35276g typeTable) {
        C35645f0.m144276p(r32, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        List<ProtoBuf.Type> contextReceiverTypeList = r32.getContextReceiverTypeList();
        if (contextReceiverTypeList.isEmpty()) {
            contextReceiverTypeList = null;
        }
        if (contextReceiverTypeList == null) {
            List<Integer> contextReceiverTypeIdList = r32.getContextReceiverTypeIdList();
            C35645f0.m144275o(contextReceiverTypeIdList, "contextReceiverTypeIdList");
            List<Integer> list = contextReceiverTypeIdList;
            contextReceiverTypeList = new ArrayList<>(C35384i0.m142570d0(list, 10));
            for (Integer it : list) {
                C35645f0.m144275o(it, "it");
                contextReceiverTypeList.add(typeTable.m140419a(it.intValue()));
            }
        }
        return contextReceiverTypeList;
    }

    @NotNull
    /* renamed from: c */
    public static final List<ProtoBuf.Type> m140401c(@NotNull ProtoBuf.Function function, @NotNull C35276g typeTable) {
        C35645f0.m144276p(function, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        List<ProtoBuf.Type> contextReceiverTypeList = function.getContextReceiverTypeList();
        if (contextReceiverTypeList.isEmpty()) {
            contextReceiverTypeList = null;
        }
        if (contextReceiverTypeList == null) {
            List<Integer> contextReceiverTypeIdList = function.getContextReceiverTypeIdList();
            C35645f0.m144275o(contextReceiverTypeIdList, "contextReceiverTypeIdList");
            List<Integer> list = contextReceiverTypeIdList;
            contextReceiverTypeList = new ArrayList<>(C35384i0.m142570d0(list, 10));
            for (Integer it : list) {
                C35645f0.m144275o(it, "it");
                contextReceiverTypeList.add(typeTable.m140419a(it.intValue()));
            }
        }
        return contextReceiverTypeList;
    }

    @NotNull
    /* renamed from: d */
    public static final List<ProtoBuf.Type> m140402d(@NotNull ProtoBuf.Property property, @NotNull C35276g typeTable) {
        C35645f0.m144276p(property, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        List<ProtoBuf.Type> contextReceiverTypeList = property.getContextReceiverTypeList();
        if (contextReceiverTypeList.isEmpty()) {
            contextReceiverTypeList = null;
        }
        if (contextReceiverTypeList == null) {
            List<Integer> contextReceiverTypeIdList = property.getContextReceiverTypeIdList();
            C35645f0.m144275o(contextReceiverTypeIdList, "contextReceiverTypeIdList");
            List<Integer> list = contextReceiverTypeIdList;
            contextReceiverTypeList = new ArrayList<>(C35384i0.m142570d0(list, 10));
            for (Integer it : list) {
                C35645f0.m144275o(it, "it");
                contextReceiverTypeList.add(typeTable.m140419a(it.intValue()));
            }
        }
        return contextReceiverTypeList;
    }

    @NotNull
    /* renamed from: e */
    public static final ProtoBuf.Type m140403e(@NotNull ProtoBuf.TypeAlias typeAlias, @NotNull C35276g typeTable) {
        C35645f0.m144276p(typeAlias, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        if (typeAlias.hasExpandedType()) {
            ProtoBuf.Type expandedType = typeAlias.getExpandedType();
            C35645f0.m144275o(expandedType, "expandedType");
            return expandedType;
        }
        if (typeAlias.hasExpandedTypeId()) {
            return typeTable.m140419a(typeAlias.getExpandedTypeId());
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
    }

    @Nullable
    /* renamed from: f */
    public static final ProtoBuf.Type m140404f(@NotNull ProtoBuf.Type type, @NotNull C35276g typeTable) {
        C35645f0.m144276p(type, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        if (type.hasFlexibleUpperBound()) {
            return type.getFlexibleUpperBound();
        }
        if (type.hasFlexibleUpperBoundId()) {
            return typeTable.m140419a(type.getFlexibleUpperBoundId());
        }
        return null;
    }

    /* renamed from: g */
    public static final boolean m140405g(@NotNull ProtoBuf.Function function) {
        C35645f0.m144276p(function, "<this>");
        return function.hasReceiverType() || function.hasReceiverTypeId();
    }

    /* renamed from: h */
    public static final boolean m140406h(@NotNull ProtoBuf.Property property) {
        C35645f0.m144276p(property, "<this>");
        return property.hasReceiverType() || property.hasReceiverTypeId();
    }

    @Nullable
    /* renamed from: i */
    public static final ProtoBuf.Type m140407i(@NotNull ProtoBuf.Class r12, @NotNull C35276g typeTable) {
        C35645f0.m144276p(r12, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        if (r12.hasInlineClassUnderlyingType()) {
            return r12.getInlineClassUnderlyingType();
        }
        if (r12.hasInlineClassUnderlyingTypeId()) {
            return typeTable.m140419a(r12.getInlineClassUnderlyingTypeId());
        }
        return null;
    }

    @Nullable
    /* renamed from: j */
    public static final ProtoBuf.Type m140408j(@NotNull ProtoBuf.Type type, @NotNull C35276g typeTable) {
        C35645f0.m144276p(type, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        if (type.hasOuterType()) {
            return type.getOuterType();
        }
        if (type.hasOuterTypeId()) {
            return typeTable.m140419a(type.getOuterTypeId());
        }
        return null;
    }

    @Nullable
    /* renamed from: k */
    public static final ProtoBuf.Type m140409k(@NotNull ProtoBuf.Function function, @NotNull C35276g typeTable) {
        C35645f0.m144276p(function, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        if (function.hasReceiverType()) {
            return function.getReceiverType();
        }
        if (function.hasReceiverTypeId()) {
            return typeTable.m140419a(function.getReceiverTypeId());
        }
        return null;
    }

    @Nullable
    /* renamed from: l */
    public static final ProtoBuf.Type m140410l(@NotNull ProtoBuf.Property property, @NotNull C35276g typeTable) {
        C35645f0.m144276p(property, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        if (property.hasReceiverType()) {
            return property.getReceiverType();
        }
        if (property.hasReceiverTypeId()) {
            return typeTable.m140419a(property.getReceiverTypeId());
        }
        return null;
    }

    @NotNull
    /* renamed from: m */
    public static final ProtoBuf.Type m140411m(@NotNull ProtoBuf.Function function, @NotNull C35276g typeTable) {
        C35645f0.m144276p(function, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        if (function.hasReturnType()) {
            ProtoBuf.Type returnType = function.getReturnType();
            C35645f0.m144275o(returnType, "returnType");
            return returnType;
        }
        if (function.hasReturnTypeId()) {
            return typeTable.m140419a(function.getReturnTypeId());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    @NotNull
    /* renamed from: n */
    public static final ProtoBuf.Type m140412n(@NotNull ProtoBuf.Property property, @NotNull C35276g typeTable) {
        C35645f0.m144276p(property, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        if (property.hasReturnType()) {
            ProtoBuf.Type returnType = property.getReturnType();
            C35645f0.m144275o(returnType, "returnType");
            return returnType;
        }
        if (property.hasReturnTypeId()) {
            return typeTable.m140419a(property.getReturnTypeId());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    @NotNull
    /* renamed from: o */
    public static final List<ProtoBuf.Type> m140413o(@NotNull ProtoBuf.Class r32, @NotNull C35276g typeTable) {
        C35645f0.m144276p(r32, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        List<ProtoBuf.Type> supertypeList = r32.getSupertypeList();
        if (supertypeList.isEmpty()) {
            supertypeList = null;
        }
        if (supertypeList == null) {
            List<Integer> supertypeIdList = r32.getSupertypeIdList();
            C35645f0.m144275o(supertypeIdList, "supertypeIdList");
            List<Integer> list = supertypeIdList;
            supertypeList = new ArrayList<>(C35384i0.m142570d0(list, 10));
            for (Integer it : list) {
                C35645f0.m144275o(it, "it");
                supertypeList.add(typeTable.m140419a(it.intValue()));
            }
        }
        return supertypeList;
    }

    @Nullable
    /* renamed from: p */
    public static final ProtoBuf.Type m140414p(@NotNull ProtoBuf.Type.Argument argument, @NotNull C35276g typeTable) {
        C35645f0.m144276p(argument, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        if (argument.hasType()) {
            return argument.getType();
        }
        if (argument.hasTypeId()) {
            return typeTable.m140419a(argument.getTypeId());
        }
        return null;
    }

    @NotNull
    /* renamed from: q */
    public static final ProtoBuf.Type m140415q(@NotNull ProtoBuf.ValueParameter valueParameter, @NotNull C35276g typeTable) {
        C35645f0.m144276p(valueParameter, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        if (valueParameter.hasType()) {
            ProtoBuf.Type type = valueParameter.getType();
            C35645f0.m144275o(type, "type");
            return type;
        }
        if (valueParameter.hasTypeId()) {
            return typeTable.m140419a(valueParameter.getTypeId());
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }

    @NotNull
    /* renamed from: r */
    public static final ProtoBuf.Type m140416r(@NotNull ProtoBuf.TypeAlias typeAlias, @NotNull C35276g typeTable) {
        C35645f0.m144276p(typeAlias, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        if (typeAlias.hasUnderlyingType()) {
            ProtoBuf.Type underlyingType = typeAlias.getUnderlyingType();
            C35645f0.m144275o(underlyingType, "underlyingType");
            return underlyingType;
        }
        if (typeAlias.hasUnderlyingTypeId()) {
            return typeTable.m140419a(typeAlias.getUnderlyingTypeId());
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
    }

    @NotNull
    /* renamed from: s */
    public static final List<ProtoBuf.Type> m140417s(@NotNull ProtoBuf.TypeParameter typeParameter, @NotNull C35276g typeTable) {
        C35645f0.m144276p(typeParameter, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        List<ProtoBuf.Type> upperBoundList = typeParameter.getUpperBoundList();
        if (upperBoundList.isEmpty()) {
            upperBoundList = null;
        }
        if (upperBoundList == null) {
            List<Integer> upperBoundIdList = typeParameter.getUpperBoundIdList();
            C35645f0.m144275o(upperBoundIdList, "upperBoundIdList");
            List<Integer> list = upperBoundIdList;
            upperBoundList = new ArrayList<>(C35384i0.m142570d0(list, 10));
            for (Integer it : list) {
                C35645f0.m144275o(it, "it");
                upperBoundList.add(typeTable.m140419a(it.intValue()));
            }
        }
        return upperBoundList;
    }

    @Nullable
    /* renamed from: t */
    public static final ProtoBuf.Type m140418t(@NotNull ProtoBuf.ValueParameter valueParameter, @NotNull C35276g typeTable) {
        C35645f0.m144276p(valueParameter, "<this>");
        C35645f0.m144276p(typeTable, "typeTable");
        if (valueParameter.hasVarargElementType()) {
            return valueParameter.getVarargElementType();
        }
        if (valueParameter.hasVarargElementTypeId()) {
            return typeTable.m140419a(valueParameter.getVarargElementTypeId());
        }
        return null;
    }
}
