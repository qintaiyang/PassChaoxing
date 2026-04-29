package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import j60.C35080b;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.protobuf.C36228f;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import s60.C40018a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBuiltInSerializerProtocol.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInSerializerProtocol.kt\norg/jetbrains/kotlin/serialization/deserialization/builtins/BuiltInSerializerProtocol\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36336a extends C40018a {

    /* renamed from: r */
    @NotNull
    public static final C36336a f135772r = new C36336a();

    @NotNull
    /* renamed from: q */
    public final String m148351q(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        return m148353s(fqName) + ".kotlin_builtins";
    }

    @NotNull
    /* renamed from: r */
    public final String m148352r(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        StringBuilder sb2 = new StringBuilder();
        String strM147303b = fqName.m147303b();
        C35645f0.m144275o(strM147303b, "fqName.asString()");
        sb2.append(C36670g0.m149946y2(strM147303b, '.', '/', false, 4, null));
        sb2.append('/');
        sb2.append(m148351q(fqName));
        return sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C36336a() {
        C36228f c36228fM147573d = C36228f.m147573d();
        C35080b.m139144a(c36228fM147573d);
        C35645f0.m144275o(c36228fM147573d, "newInstance().apply(Buil…f::registerAllExtensions)");
        GeneratedMessageLite.C36217f<ProtoBuf.Package, Integer> packageFqName = C35080b.f132567a;
        C35645f0.m144275o(packageFqName, "packageFqName");
        GeneratedMessageLite.C36217f<ProtoBuf.Constructor, List<ProtoBuf.Annotation>> constructorAnnotation = C35080b.f132569c;
        C35645f0.m144275o(constructorAnnotation, "constructorAnnotation");
        GeneratedMessageLite.C36217f<ProtoBuf.Class, List<ProtoBuf.Annotation>> classAnnotation = C35080b.f132568b;
        C35645f0.m144275o(classAnnotation, "classAnnotation");
        GeneratedMessageLite.C36217f<ProtoBuf.Function, List<ProtoBuf.Annotation>> functionAnnotation = C35080b.f132570d;
        C35645f0.m144275o(functionAnnotation, "functionAnnotation");
        GeneratedMessageLite.C36217f<ProtoBuf.Property, List<ProtoBuf.Annotation>> propertyAnnotation = C35080b.f132571e;
        C35645f0.m144275o(propertyAnnotation, "propertyAnnotation");
        GeneratedMessageLite.C36217f<ProtoBuf.Property, List<ProtoBuf.Annotation>> propertyGetterAnnotation = C35080b.f132572f;
        C35645f0.m144275o(propertyGetterAnnotation, "propertyGetterAnnotation");
        GeneratedMessageLite.C36217f<ProtoBuf.Property, List<ProtoBuf.Annotation>> propertySetterAnnotation = C35080b.f132573g;
        C35645f0.m144275o(propertySetterAnnotation, "propertySetterAnnotation");
        GeneratedMessageLite.C36217f<ProtoBuf.EnumEntry, List<ProtoBuf.Annotation>> enumEntryAnnotation = C35080b.f132575i;
        C35645f0.m144275o(enumEntryAnnotation, "enumEntryAnnotation");
        GeneratedMessageLite.C36217f<ProtoBuf.Property, ProtoBuf.Annotation.Argument.Value> compileTimeValue = C35080b.f132574h;
        C35645f0.m144275o(compileTimeValue, "compileTimeValue");
        GeneratedMessageLite.C36217f<ProtoBuf.ValueParameter, List<ProtoBuf.Annotation>> parameterAnnotation = C35080b.f132576j;
        C35645f0.m144275o(parameterAnnotation, "parameterAnnotation");
        GeneratedMessageLite.C36217f<ProtoBuf.Type, List<ProtoBuf.Annotation>> typeAnnotation = C35080b.f132577k;
        C35645f0.m144275o(typeAnnotation, "typeAnnotation");
        GeneratedMessageLite.C36217f<ProtoBuf.TypeParameter, List<ProtoBuf.Annotation>> typeParameterAnnotation = C35080b.f132578l;
        C35645f0.m144275o(typeParameterAnnotation, "typeParameterAnnotation");
        super(c36228fM147573d, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, null, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, null, null, null, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    /* renamed from: s */
    public final String m148353s(C36203c c36203c) {
        if (c36203c.m147305d()) {
            return "default-package";
        }
        String strM147338b = c36203c.m147308g().m147338b();
        C35645f0.m144275o(strM147338b, "fqName.shortName().asString()");
        return strM147338b;
    }
}
