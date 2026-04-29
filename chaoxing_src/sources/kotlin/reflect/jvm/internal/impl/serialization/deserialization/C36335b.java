package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.C35274e;
import k60.InterfaceC35272c;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractC36382t;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s60.C40018a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAnnotationAndConstantLoaderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationAndConstantLoaderImpl.kt\norg/jetbrains/kotlin/serialization/deserialization/AnnotationAndConstantLoaderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1549#2:140\n1620#2,3:141\n1549#2:144\n1620#2,3:145\n1549#2:149\n1620#2,3:150\n1549#2:153\n1620#2,3:154\n1549#2:157\n1620#2,3:158\n1549#2:161\n1620#2,3:162\n1549#2:165\n1620#2,3:166\n1549#2:169\n1620#2,3:170\n1549#2:173\n1620#2,3:174\n1#3:148\n*S KotlinDebug\n*F\n+ 1 AnnotationAndConstantLoaderImpl.kt\norg/jetbrains/kotlin/serialization/deserialization/AnnotationAndConstantLoaderImpl\n*L\n39#1:140\n39#1:141,3\n58#1:144\n58#1:145,3\n65#1:149\n65#1:150,3\n72#1:153\n72#1:154,3\n79#1:157\n79#1:158,3\n92#1:161\n92#1:162,3\n112#1:165\n112#1:166,3\n118#1:169\n118#1:170,3\n122#1:173\n122#1:174,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36335b implements InterfaceC36334a<InterfaceC35842c, AbstractC36283g<?>> {

    /* renamed from: a */
    @NotNull
    public final C40018a f135768a;

    /* renamed from: b */
    @NotNull
    public final C36339c f135769b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135770a;

        static {
            int[] iArr = new int[AnnotatedCallableKind.values().length];
            try {
                iArr[AnnotatedCallableKind.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f135770a = iArr;
        }
    }

    public C36335b(@NotNull InterfaceC35855d0 module, @NotNull NotFoundClasses notFoundClasses, @NotNull C40018a protocol) {
        C35645f0.m144276p(module, "module");
        C35645f0.m144276p(notFoundClasses, "notFoundClasses");
        C35645f0.m144276p(protocol, "protocol");
        this.f135768a = protocol;
        this.f135769b = new C36339c(module, notFoundClasses);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: a */
    public List<InterfaceC35842c> mo146491a(@NotNull AbstractC36382t container, @NotNull InterfaceC36236n callableProto, @NotNull AnnotatedCallableKind kind, int i11, @NotNull ProtoBuf.ValueParameter proto) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(callableProto, "callableProto");
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(proto, "proto");
        List listM142535J = (List) proto.getExtension(this.f135768a.m162694h());
        if (listM142535J == null) {
            listM142535J = C35381h0.m142535J();
        }
        List list = listM142535J;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f135769b.m148356a((ProtoBuf.Annotation) it.next(), container.m148531b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: b */
    public List<InterfaceC35842c> mo146492b(@NotNull AbstractC36382t.a container) {
        C35645f0.m144276p(container, "container");
        List listM142535J = (List) container.m148535f().getExtension(this.f135768a.m162687a());
        if (listM142535J == null) {
            listM142535J = C35381h0.m142535J();
        }
        List list = listM142535J;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f135769b.m148356a((ProtoBuf.Annotation) it.next(), container.m148531b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: c */
    public List<InterfaceC35842c> mo146493c(@NotNull AbstractC36382t container, @NotNull ProtoBuf.EnumEntry proto) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        List listM142535J = (List) proto.getExtension(this.f135768a.m162690d());
        if (listM142535J == null) {
            listM142535J = C35381h0.m142535J();
        }
        List list = listM142535J;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f135769b.m148356a((ProtoBuf.Annotation) it.next(), container.m148531b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: e */
    public List<InterfaceC35842c> mo146494e(@NotNull AbstractC36382t container, @NotNull ProtoBuf.Property proto) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        GeneratedMessageLite.C36217f<ProtoBuf.Property, List<ProtoBuf.Annotation>> c36217fM162696j = this.f135768a.m162696j();
        List listM142535J = c36217fM162696j != null ? (List) proto.getExtension(c36217fM162696j) : null;
        if (listM142535J == null) {
            listM142535J = C35381h0.m142535J();
        }
        List list = listM142535J;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f135769b.m148356a((ProtoBuf.Annotation) it.next(), container.m148531b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: f */
    public List<InterfaceC35842c> mo146495f(@NotNull AbstractC36382t container, @NotNull InterfaceC36236n proto, @NotNull AnnotatedCallableKind kind) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(kind, "kind");
        List listM142535J = null;
        if (proto instanceof ProtoBuf.Function) {
            GeneratedMessageLite.C36217f<ProtoBuf.Function, List<ProtoBuf.Annotation>> c36217fM162693g = this.f135768a.m162693g();
            if (c36217fM162693g != null) {
                listM142535J = (List) ((ProtoBuf.Function) proto).getExtension(c36217fM162693g);
            }
        } else {
            if (!(proto instanceof ProtoBuf.Property)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i11 = a.f135770a[kind.ordinal()];
            if (i11 != 1 && i11 != 2 && i11 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            GeneratedMessageLite.C36217f<ProtoBuf.Property, List<ProtoBuf.Annotation>> c36217fM162698l = this.f135768a.m162698l();
            if (c36217fM162698l != null) {
                listM142535J = (List) ((ProtoBuf.Property) proto).getExtension(c36217fM162698l);
            }
        }
        if (listM142535J == null) {
            listM142535J = C35381h0.m142535J();
        }
        List list = listM142535J;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f135769b.m148356a((ProtoBuf.Annotation) it.next(), container.m148531b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: g */
    public List<InterfaceC35842c> mo146496g(@NotNull AbstractC36382t container, @NotNull InterfaceC36236n proto, @NotNull AnnotatedCallableKind kind) {
        List listM142535J;
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(kind, "kind");
        if (proto instanceof ProtoBuf.Constructor) {
            listM142535J = (List) ((ProtoBuf.Constructor) proto).getExtension(this.f135768a.m162689c());
        } else if (proto instanceof ProtoBuf.Function) {
            listM142535J = (List) ((ProtoBuf.Function) proto).getExtension(this.f135768a.m162692f());
        } else {
            if (!(proto instanceof ProtoBuf.Property)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i11 = a.f135770a[kind.ordinal()];
            if (i11 == 1) {
                listM142535J = (List) ((ProtoBuf.Property) proto).getExtension(this.f135768a.m162695i());
            } else if (i11 == 2) {
                listM142535J = (List) ((ProtoBuf.Property) proto).getExtension(this.f135768a.m162699m());
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                listM142535J = (List) ((ProtoBuf.Property) proto).getExtension(this.f135768a.m162700n());
            }
        }
        if (listM142535J == null) {
            listM142535J = C35381h0.m142535J();
        }
        List list = listM142535J;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f135769b.m148356a((ProtoBuf.Annotation) it.next(), container.m148531b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: i */
    public List<InterfaceC35842c> mo146497i(@NotNull ProtoBuf.TypeParameter proto, @NotNull InterfaceC35272c nameResolver) {
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        List listM142535J = (List) proto.getExtension(this.f135768a.m162702p());
        if (listM142535J == null) {
            listM142535J = C35381h0.m142535J();
        }
        List list = listM142535J;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f135769b.m148356a((ProtoBuf.Annotation) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: j */
    public List<InterfaceC35842c> mo146498j(@NotNull AbstractC36382t container, @NotNull ProtoBuf.Property proto) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        GeneratedMessageLite.C36217f<ProtoBuf.Property, List<ProtoBuf.Annotation>> c36217fM162697k = this.f135768a.m162697k();
        List listM142535J = c36217fM162697k != null ? (List) proto.getExtension(c36217fM162697k) : null;
        if (listM142535J == null) {
            listM142535J = C35381h0.m142535J();
        }
        List list = listM142535J;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f135769b.m148356a((ProtoBuf.Annotation) it.next(), container.m148531b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36340d
    @NotNull
    /* renamed from: k */
    public List<InterfaceC35842c> mo146499k(@NotNull ProtoBuf.Type proto, @NotNull InterfaceC35272c nameResolver) {
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        List listM142535J = (List) proto.getExtension(this.f135768a.m162701o());
        if (listM142535J == null) {
            listM142535J = C35381h0.m142535J();
        }
        List list = listM142535J;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f135769b.m148356a((ProtoBuf.Annotation) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36334a
    @Nullable
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public AbstractC36283g<?> mo146477h(@NotNull AbstractC36382t container, @NotNull ProtoBuf.Property proto, @NotNull AbstractC36466d0 expectedType) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(expectedType, "expectedType");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36334a
    @Nullable
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC36283g<?> mo146476d(@NotNull AbstractC36382t container, @NotNull ProtoBuf.Property proto, @NotNull AbstractC36466d0 expectedType) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(expectedType, "expectedType");
        ProtoBuf.Annotation.Argument.Value value = (ProtoBuf.Annotation.Argument.Value) C35274e.m140397a(proto, this.f135768a.m162688b());
        if (value == null) {
            return null;
        }
        return this.f135769b.m148361f(expectedType, value, container.m148531b());
    }
}
