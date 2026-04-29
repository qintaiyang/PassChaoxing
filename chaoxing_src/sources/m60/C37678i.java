package m60;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.C35271b;
import k60.C35274e;
import k60.C35275f;
import k60.C35276g;
import k60.InterfaceC35272c;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.C36228f;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import m60.AbstractC37673d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJvmProtoBufUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmProtoBufUtil.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmProtoBufUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1549#2:142\n1620#2,3:143\n1549#2:146\n1620#2,3:147\n1549#2:150\n1620#2,3:151\n1#3:154\n*S KotlinDebug\n*F\n+ 1 JvmProtoBufUtil.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmProtoBufUtil\n*L\n79#1:142\n79#1:143,3\n81#1:146\n81#1:147,3\n103#1:150\n103#1:151,3\n*E\n"})
/* renamed from: m60.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37678i {

    /* renamed from: a */
    @NotNull
    public static final C37678i f138769a = new C37678i();

    /* renamed from: b */
    @NotNull
    public static final C36228f f138770b;

    static {
        C36228f c36228fM147573d = C36228f.m147573d();
        JvmProtoBuf.m147220a(c36228fM147573d);
        C35645f0.m144275o(c36228fM147573d, "newInstance().apply(JvmP…f::registerAllExtensions)");
        f138770b = c36228fM147573d;
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC37673d.a m154774d(C37678i c37678i, ProtoBuf.Property property, InterfaceC35272c interfaceC35272c, C35276g c35276g, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z11 = true;
        }
        return c37678i.m154783c(property, interfaceC35272c, c35276g, z11);
    }

    @InterfaceC38930o
    /* renamed from: f */
    public static final boolean m154775f(@NotNull ProtoBuf.Property proto) {
        C35645f0.m144276p(proto, "proto");
        C35271b.b bVarM154761a = C37672c.f138747a.m154761a();
        Object extension = proto.getExtension(JvmProtoBuf.f135248e);
        C35645f0.m144275o(extension, "proto.getExtension(JvmProtoBuf.flags)");
        Boolean boolMo140383d = bVarM154761a.mo140383d(((Number) extension).intValue());
        C35645f0.m144275o(boolMo140383d, "JvmFlags.IS_MOVED_FROM_I…nsion(JvmProtoBuf.flags))");
        return boolMo140383d.booleanValue();
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: h */
    public static final Pair<C37675f, ProtoBuf.Class> m154776h(@NotNull byte[] bytes, @NotNull String[] strings) {
        C35645f0.m144276p(bytes, "bytes");
        C35645f0.m144276p(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Pair<>(f138769a.m154786k(byteArrayInputStream, strings), ProtoBuf.Class.parseFrom(byteArrayInputStream, f138770b));
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: i */
    public static final Pair<C37675f, ProtoBuf.Class> m154777i(@NotNull String[] data, @NotNull String[] strings) {
        C35645f0.m144276p(data, "data");
        C35645f0.m144276p(strings, "strings");
        byte[] bArrM154757e = C37670a.m154757e(data);
        C35645f0.m144275o(bArrM154757e, "decodeBytes(data)");
        return m154776h(bArrM154757e, strings);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: j */
    public static final Pair<C37675f, ProtoBuf.Function> m154778j(@NotNull String[] data, @NotNull String[] strings) {
        C35645f0.m144276p(data, "data");
        C35645f0.m144276p(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(C37670a.m154757e(data));
        return new Pair<>(f138769a.m154786k(byteArrayInputStream, strings), ProtoBuf.Function.parseFrom(byteArrayInputStream, f138770b));
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: l */
    public static final Pair<C37675f, ProtoBuf.Package> m154779l(@NotNull byte[] bytes, @NotNull String[] strings) {
        C35645f0.m144276p(bytes, "bytes");
        C35645f0.m144276p(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Pair<>(f138769a.m154786k(byteArrayInputStream, strings), ProtoBuf.Package.parseFrom(byteArrayInputStream, f138770b));
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: m */
    public static final Pair<C37675f, ProtoBuf.Package> m154780m(@NotNull String[] data, @NotNull String[] strings) {
        C35645f0.m144276p(data, "data");
        C35645f0.m144276p(strings, "strings");
        byte[] bArrM154757e = C37670a.m154757e(data);
        C35645f0.m144275o(bArrM154757e, "decodeBytes(data)");
        return m154779l(bArrM154757e, strings);
    }

    @NotNull
    /* renamed from: a */
    public final C36228f m154781a() {
        return f138770b;
    }

    @Nullable
    /* renamed from: b */
    public final AbstractC37673d.b m154782b(@NotNull ProtoBuf.Constructor proto, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable) {
        String strM143370r3;
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(typeTable, "typeTable");
        GeneratedMessageLite.C36217f<ProtoBuf.Constructor, JvmProtoBuf.JvmMethodSignature> constructorSignature = JvmProtoBuf.f135244a;
        C35645f0.m144275o(constructorSignature, "constructorSignature");
        JvmProtoBuf.JvmMethodSignature jvmMethodSignature = (JvmProtoBuf.JvmMethodSignature) C35274e.m140397a(proto, constructorSignature);
        String string = (jvmMethodSignature == null || !jvmMethodSignature.hasName()) ? "<init>" : nameResolver.getString(jvmMethodSignature.getName());
        if (jvmMethodSignature == null || !jvmMethodSignature.hasDesc()) {
            List<ProtoBuf.ValueParameter> valueParameterList = proto.getValueParameterList();
            C35645f0.m144275o(valueParameterList, "proto.valueParameterList");
            List<ProtoBuf.ValueParameter> list = valueParameterList;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
            for (ProtoBuf.ValueParameter it : list) {
                C37678i c37678i = f138769a;
                C35645f0.m144275o(it, "it");
                String strM154785g = c37678i.m154785g(C35275f.m140415q(it, typeTable), nameResolver);
                if (strM154785g == null) {
                    return null;
                }
                arrayList.add(strM154785g);
            }
            strM143370r3 = C35411r0.m143370r3(arrayList, "", "(", ")V", 0, null, null, 56, null);
        } else {
            strM143370r3 = nameResolver.getString(jvmMethodSignature.getDesc());
        }
        return new AbstractC37673d.b(string, strM143370r3);
    }

    @Nullable
    /* renamed from: c */
    public final AbstractC37673d.a m154783c(@NotNull ProtoBuf.Property proto, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable, boolean z11) {
        String strM154785g;
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(typeTable, "typeTable");
        GeneratedMessageLite.C36217f<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.f135247d;
        C35645f0.m144275o(propertySignature, "propertySignature");
        JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) C35274e.m140397a(proto, propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        JvmProtoBuf.JvmFieldSignature field = jvmPropertySignature.hasField() ? jvmPropertySignature.getField() : null;
        if (field == null && z11) {
            return null;
        }
        int name = (field == null || !field.hasName()) ? proto.getName() : field.getName();
        if (field == null || !field.hasDesc()) {
            strM154785g = m154785g(C35275f.m140412n(proto, typeTable), nameResolver);
            if (strM154785g == null) {
                return null;
            }
        } else {
            strM154785g = nameResolver.getString(field.getDesc());
        }
        return new AbstractC37673d.a(nameResolver.getString(name), strM154785g);
    }

    @Nullable
    /* renamed from: e */
    public final AbstractC37673d.b m154784e(@NotNull ProtoBuf.Function proto, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable) {
        String string;
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(typeTable, "typeTable");
        GeneratedMessageLite.C36217f<ProtoBuf.Function, JvmProtoBuf.JvmMethodSignature> methodSignature = JvmProtoBuf.f135245b;
        C35645f0.m144275o(methodSignature, "methodSignature");
        JvmProtoBuf.JvmMethodSignature jvmMethodSignature = (JvmProtoBuf.JvmMethodSignature) C35274e.m140397a(proto, methodSignature);
        int name = (jvmMethodSignature == null || !jvmMethodSignature.hasName()) ? proto.getName() : jvmMethodSignature.getName();
        if (jvmMethodSignature == null || !jvmMethodSignature.hasDesc()) {
            List listM142543R = C35381h0.m142543R(C35275f.m140409k(proto, typeTable));
            List<ProtoBuf.ValueParameter> valueParameterList = proto.getValueParameterList();
            C35645f0.m144275o(valueParameterList, "proto.valueParameterList");
            List<ProtoBuf.ValueParameter> list = valueParameterList;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
            for (ProtoBuf.ValueParameter it : list) {
                C35645f0.m144275o(it, "it");
                arrayList.add(C35275f.m140415q(it, typeTable));
            }
            List listM143197I4 = C35411r0.m143197I4(listM142543R, arrayList);
            ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(listM143197I4, 10));
            Iterator it2 = listM143197I4.iterator();
            while (it2.hasNext()) {
                String strM154785g = f138769a.m154785g((ProtoBuf.Type) it2.next(), nameResolver);
                if (strM154785g == null) {
                    return null;
                }
                arrayList2.add(strM154785g);
            }
            String strM154785g2 = m154785g(C35275f.m140411m(proto, typeTable), nameResolver);
            if (strM154785g2 == null) {
                return null;
            }
            string = C35411r0.m143370r3(arrayList2, "", "(", ")", 0, null, null, 56, null) + strM154785g2;
        } else {
            string = nameResolver.getString(jvmMethodSignature.getDesc());
        }
        return new AbstractC37673d.b(nameResolver.getString(name), string);
    }

    /* renamed from: k */
    public final C37675f m154786k(InputStream inputStream, String[] strArr) throws IOException {
        JvmProtoBuf.StringTableTypes delimitedFrom = JvmProtoBuf.StringTableTypes.parseDelimitedFrom(inputStream, f138770b);
        C35645f0.m144275o(delimitedFrom, "parseDelimitedFrom(this, EXTENSION_REGISTRY)");
        return new C37675f(delimitedFrom, strArr);
    }

    /* renamed from: g */
    public final String m154785g(ProtoBuf.Type type, InterfaceC35272c interfaceC35272c) {
        if (type.hasClassName()) {
            return C37671b.m154760b(interfaceC35272c.mo140394a(type.getClassName()));
        }
        return null;
    }
}
