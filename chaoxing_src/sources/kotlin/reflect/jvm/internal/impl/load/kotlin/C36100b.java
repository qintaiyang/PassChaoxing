package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.exifinterface.media.ExifInterface;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import k60.InterfaceC35272c;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.C35843d;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.load.java.components.C35984a;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36286j;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36277a;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36280d;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36282f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36285i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36288l;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36291o;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36292p;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36295s;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36297u;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36298v;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36299w;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36300x;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36339c;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import kotlin.text.C36680l0;
import m60.C37674e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36100b extends AbstractBinaryClassAnnotationAndConstantLoader<InterfaceC35842c, AbstractC36283g<?>> {

    /* renamed from: c */
    @NotNull
    public final InterfaceC35855d0 f134956c;

    /* renamed from: d */
    @NotNull
    public final NotFoundClasses f134957d;

    /* renamed from: e */
    @NotNull
    public final C36339c f134958e;

    /* renamed from: f */
    @NotNull
    public C37674e f134959f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.b$a */
    public abstract class a implements InterfaceC36116p.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.b$a$a, reason: collision with other inner class name */
        public static final class C42258a implements InterfaceC36116p.a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC36116p.a f134961a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC36116p.a f134962b;

            /* renamed from: c */
            public final /* synthetic */ a f134963c;

            /* renamed from: d */
            public final /* synthetic */ C36206f f134964d;

            /* renamed from: e */
            public final /* synthetic */ ArrayList<InterfaceC35842c> f134965e;

            public C42258a(InterfaceC36116p.a aVar, a aVar2, C36206f c36206f, ArrayList<InterfaceC35842c> arrayList) {
                this.f134962b = aVar;
                this.f134963c = aVar2;
                this.f134964d = c36206f;
                this.f134965e = arrayList;
                this.f134961a = aVar;
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
            /* renamed from: a */
            public void mo146554a() {
                this.f134962b.mo146554a();
                this.f134963c.mo146553h(this.f134964d, new C36277a((InterfaceC35842c) C35411r0.m143347m5(this.f134965e)));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
            /* renamed from: b */
            public void mo146547b(@Nullable C36206f c36206f, @NotNull C36202b enumClassId, @NotNull C36206f enumEntryName) {
                C35645f0.m144276p(enumClassId, "enumClassId");
                C35645f0.m144276p(enumEntryName, "enumEntryName");
                this.f134961a.mo146547b(c36206f, enumClassId, enumEntryName);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
            @Nullable
            /* renamed from: c */
            public InterfaceC36116p.a mo146548c(@Nullable C36206f c36206f, @NotNull C36202b classId) {
                C35645f0.m144276p(classId, "classId");
                return this.f134961a.mo146548c(c36206f, classId);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
            /* renamed from: d */
            public void mo146549d(@Nullable C36206f c36206f, @NotNull C36282f value) {
                C35645f0.m144276p(value, "value");
                this.f134961a.mo146549d(c36206f, value);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
            /* renamed from: e */
            public void mo146550e(@Nullable C36206f c36206f, @Nullable Object obj) {
                this.f134961a.mo146550e(c36206f, obj);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
            @Nullable
            /* renamed from: f */
            public InterfaceC36116p.b mo146551f(@Nullable C36206f c36206f) {
                return this.f134961a.mo146551f(c36206f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.b$a$b */
        public static final class b implements InterfaceC36116p.b {

            /* renamed from: a */
            @NotNull
            public final ArrayList<AbstractC36283g<?>> f134966a = new ArrayList<>();

            /* renamed from: b */
            public final /* synthetic */ C36100b f134967b;

            /* renamed from: c */
            public final /* synthetic */ C36206f f134968c;

            /* renamed from: d */
            public final /* synthetic */ a f134969d;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.b$a$b$a, reason: collision with other inner class name */
            public static final class C42259a implements InterfaceC36116p.a {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC36116p.a f134970a;

                /* renamed from: b */
                public final /* synthetic */ InterfaceC36116p.a f134971b;

                /* renamed from: c */
                public final /* synthetic */ b f134972c;

                /* renamed from: d */
                public final /* synthetic */ ArrayList<InterfaceC35842c> f134973d;

                public C42259a(InterfaceC36116p.a aVar, b bVar, ArrayList<InterfaceC35842c> arrayList) {
                    this.f134971b = aVar;
                    this.f134972c = bVar;
                    this.f134973d = arrayList;
                    this.f134970a = aVar;
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
                /* renamed from: a */
                public void mo146554a() {
                    this.f134971b.mo146554a();
                    this.f134972c.f134966a.add(new C36277a((InterfaceC35842c) C35411r0.m143347m5(this.f134973d)));
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
                /* renamed from: b */
                public void mo146547b(@Nullable C36206f c36206f, @NotNull C36202b enumClassId, @NotNull C36206f enumEntryName) {
                    C35645f0.m144276p(enumClassId, "enumClassId");
                    C35645f0.m144276p(enumEntryName, "enumEntryName");
                    this.f134970a.mo146547b(c36206f, enumClassId, enumEntryName);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
                @Nullable
                /* renamed from: c */
                public InterfaceC36116p.a mo146548c(@Nullable C36206f c36206f, @NotNull C36202b classId) {
                    C35645f0.m144276p(classId, "classId");
                    return this.f134970a.mo146548c(c36206f, classId);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
                /* renamed from: d */
                public void mo146549d(@Nullable C36206f c36206f, @NotNull C36282f value) {
                    C35645f0.m144276p(value, "value");
                    this.f134970a.mo146549d(c36206f, value);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
                /* renamed from: e */
                public void mo146550e(@Nullable C36206f c36206f, @Nullable Object obj) {
                    this.f134970a.mo146550e(c36206f, obj);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
                @Nullable
                /* renamed from: f */
                public InterfaceC36116p.b mo146551f(@Nullable C36206f c36206f) {
                    return this.f134970a.mo146551f(c36206f);
                }
            }

            public b(C36100b c36100b, C36206f c36206f, a aVar) {
                this.f134967b = c36100b;
                this.f134968c = c36206f;
                this.f134969d = aVar;
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.b
            /* renamed from: a */
            public void mo146556a() {
                this.f134969d.mo146552g(this.f134968c, this.f134966a);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.b
            /* renamed from: b */
            public void mo146557b(@Nullable Object obj) {
                this.f134966a.add(this.f134967b.m146541J(this.f134968c, obj));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.b
            @Nullable
            /* renamed from: c */
            public InterfaceC36116p.a mo146558c(@NotNull C36202b classId) {
                C35645f0.m144276p(classId, "classId");
                ArrayList arrayList = new ArrayList();
                C36100b c36100b = this.f134967b;
                InterfaceC35957t0 NO_SOURCE = InterfaceC35957t0.f134543a;
                C35645f0.m144275o(NO_SOURCE, "NO_SOURCE");
                InterfaceC36116p.a aVarMo146508w = c36100b.mo146508w(classId, NO_SOURCE, arrayList);
                C35645f0.m144273m(aVarMo146508w);
                return new C42259a(aVarMo146508w, this, arrayList);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.b
            /* renamed from: d */
            public void mo146559d(@NotNull C36202b enumClassId, @NotNull C36206f enumEntryName) {
                C35645f0.m144276p(enumClassId, "enumClassId");
                C35645f0.m144276p(enumEntryName, "enumEntryName");
                this.f134966a.add(new C36285i(enumClassId, enumEntryName));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.b
            /* renamed from: e */
            public void mo146560e(@NotNull C36282f value) {
                C35645f0.m144276p(value, "value");
                this.f134966a.add(new C36291o(value));
            }
        }

        /* renamed from: g */
        public abstract void mo146552g(@Nullable C36206f c36206f, @NotNull ArrayList<AbstractC36283g<?>> arrayList);

        /* renamed from: h */
        public abstract void mo146553h(@Nullable C36206f c36206f, @NotNull AbstractC36283g<?> abstractC36283g);

        public a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: b */
        public void mo146547b(@Nullable C36206f c36206f, @NotNull C36202b enumClassId, @NotNull C36206f enumEntryName) {
            C35645f0.m144276p(enumClassId, "enumClassId");
            C35645f0.m144276p(enumEntryName, "enumEntryName");
            mo146553h(c36206f, new C36285i(enumClassId, enumEntryName));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        @Nullable
        /* renamed from: c */
        public InterfaceC36116p.a mo146548c(@Nullable C36206f c36206f, @NotNull C36202b classId) {
            C35645f0.m144276p(classId, "classId");
            ArrayList arrayList = new ArrayList();
            C36100b c36100b = C36100b.this;
            InterfaceC35957t0 NO_SOURCE = InterfaceC35957t0.f134543a;
            C35645f0.m144275o(NO_SOURCE, "NO_SOURCE");
            InterfaceC36116p.a aVarMo146508w = c36100b.mo146508w(classId, NO_SOURCE, arrayList);
            C35645f0.m144273m(aVarMo146508w);
            return new C42258a(aVarMo146508w, this, c36206f, arrayList);
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: d */
        public void mo146549d(@Nullable C36206f c36206f, @NotNull C36282f value) {
            C35645f0.m144276p(value, "value");
            mo146553h(c36206f, new C36291o(value));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: e */
        public void mo146550e(@Nullable C36206f c36206f, @Nullable Object obj) {
            mo146553h(c36206f, C36100b.this.m146541J(c36206f, obj));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        @Nullable
        /* renamed from: f */
        public InterfaceC36116p.b mo146551f(@Nullable C36206f c36206f) {
            return new b(C36100b.this, c36206f, this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nBinaryClassAnnotationAndConstantLoaderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BinaryClassAnnotationAndConstantLoaderImpl.kt\norg/jetbrains/kotlin/load/kotlin/BinaryClassAnnotationAndConstantLoaderImpl$loadAnnotation$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,245:1\n800#2,11:246\n1620#2,3:257\n*S KotlinDebug\n*F\n+ 1 BinaryClassAnnotationAndConstantLoaderImpl.kt\norg/jetbrains/kotlin/load/kotlin/BinaryClassAnnotationAndConstantLoaderImpl$loadAnnotation$1\n*L\n93#1:246,11\n93#1:257,3\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.b$b */
    public static final class b extends a {

        /* renamed from: b */
        @NotNull
        public final HashMap<C36206f, AbstractC36283g<?>> f134974b;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC35854d f134976d;

        /* renamed from: e */
        public final /* synthetic */ C36202b f134977e;

        /* renamed from: f */
        public final /* synthetic */ List<InterfaceC35842c> f134978f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC35957t0 f134979g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC35854d interfaceC35854d, C36202b c36202b, List<InterfaceC35842c> list, InterfaceC35957t0 interfaceC35957t0) {
            super();
            this.f134976d = interfaceC35854d;
            this.f134977e = c36202b;
            this.f134978f = list;
            this.f134979g = interfaceC35957t0;
            this.f134974b = new HashMap<>();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: a */
        public void mo146554a() {
            if (C36100b.this.m146471D(this.f134977e, this.f134974b) || C36100b.this.m146507v(this.f134977e)) {
                return;
            }
            this.f134978f.add(new C35843d(this.f134976d.mo145407u(), this.f134974b, this.f134979g));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.C36100b.a
        /* renamed from: g */
        public void mo146552g(@Nullable C36206f c36206f, @NotNull ArrayList<AbstractC36283g<?>> elements) {
            C35645f0.m144276p(elements, "elements");
            if (c36206f == null) {
                return;
            }
            InterfaceC35850b1 interfaceC35850b1M145961b = C35984a.m145961b(c36206f, this.f134976d);
            if (interfaceC35850b1M145961b != null) {
                HashMap<C36206f, AbstractC36283g<?>> map = this.f134974b;
                ConstantValueFactory constantValueFactory = ConstantValueFactory.f135641a;
                List<? extends AbstractC36283g<?>> listM149114c = C36551a.m149114c(elements);
                AbstractC36466d0 type = interfaceC35850b1M145961b.getType();
                C35645f0.m144275o(type, "parameter.type");
                map.put(c36206f, constantValueFactory.m148023b(listM149114c, type));
                return;
            }
            if (C36100b.this.m146507v(this.f134977e) && C35645f0.m144267g(c36206f.m147338b(), "value")) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : elements) {
                    if (obj instanceof C36277a) {
                        arrayList.add(obj);
                    }
                }
                List<InterfaceC35842c> list = this.f134978f;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    list.add(((C36277a) it.next()).mo148049b());
                }
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.C36100b.a
        /* renamed from: h */
        public void mo146553h(@Nullable C36206f c36206f, @NotNull AbstractC36283g<?> value) {
            C35645f0.m144276p(value, "value");
            if (c36206f != null) {
                this.f134974b.put(c36206f, value);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36100b(@NotNull InterfaceC35855d0 module, @NotNull NotFoundClasses notFoundClasses, @NotNull InterfaceC36414m storageManager, @NotNull InterfaceC36114n kotlinClassFinder) {
        super(storageManager, kotlinClassFinder);
        C35645f0.m144276p(module, "module");
        C35645f0.m144276p(notFoundClasses, "notFoundClasses");
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(kotlinClassFinder, "kotlinClassFinder");
        this.f134956c = module;
        this.f134957d = notFoundClasses;
        this.f134958e = new C36339c(module, notFoundClasses);
        this.f134959f = C37674e.f138756i;
    }

    /* renamed from: J */
    public final AbstractC36283g<?> m146541J(C36206f c36206f, Object obj) {
        AbstractC36283g<?> abstractC36283gM148024c = ConstantValueFactory.f135641a.m148024c(obj, this.f134956c);
        if (abstractC36283gM148024c != null) {
            return abstractC36283gM148024c;
        }
        return AbstractC36286j.f135656b.m148053a("Unsupported annotation argument: " + c36206f);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader
    @Nullable
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public AbstractC36283g<?> mo146473F(@NotNull String desc, @NotNull Object initializer) {
        C35645f0.m144276p(desc, "desc");
        C35645f0.m144276p(initializer, "initializer");
        if (C36680l0.m150209n3("ZBCS", desc, false, 2, null)) {
            int iIntValue = ((Integer) initializer).intValue();
            int iHashCode = desc.hashCode();
            if (iHashCode == 66) {
                if (desc.equals(NBSSpanMetricUnit.Byte)) {
                    initializer = Byte.valueOf((byte) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 67) {
                if (desc.equals("C")) {
                    initializer = Character.valueOf((char) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 83) {
                if (desc.equals(ExifInterface.LATITUDE_SOUTH)) {
                    initializer = Short.valueOf((short) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 90 && desc.equals("Z")) {
                initializer = Boolean.valueOf(iIntValue != 0);
            }
            throw new AssertionError(desc);
        }
        return ConstantValueFactory.f135641a.m148024c(initializer, this.f134956c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader
    @NotNull
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public InterfaceC35842c mo146511z(@NotNull ProtoBuf.Annotation proto, @NotNull InterfaceC35272c nameResolver) {
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        return this.f134958e.m148356a(proto, nameResolver);
    }

    /* renamed from: M */
    public final InterfaceC35854d m146544M(C36202b c36202b) {
        return FindClassInModuleKt.m145354c(this.f134956c, c36202b, this.f134957d);
    }

    /* renamed from: N */
    public void m146545N(@NotNull C37674e c37674e) {
        C35645f0.m144276p(c37674e, "<set-?>");
        this.f134959f = c37674e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader
    @Nullable
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public AbstractC36283g<?> mo146475H(@NotNull AbstractC36283g<?> constant) {
        C35645f0.m144276p(constant, "constant");
        return constant instanceof C36280d ? new C36297u(((C36280d) constant).mo148049b().byteValue()) : constant instanceof C36295s ? new C36300x(((C36295s) constant).mo148049b().shortValue()) : constant instanceof C36288l ? new C36298v(((C36288l) constant).mo148049b().intValue()) : constant instanceof C36292p ? new C36299w(((C36292p) constant).mo148049b().longValue()) : constant;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader
    @NotNull
    /* renamed from: t */
    public C37674e mo146505t() {
        return this.f134959f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader
    @Nullable
    /* renamed from: w */
    public InterfaceC36116p.a mo146508w(@NotNull C36202b annotationClassId, @NotNull InterfaceC35957t0 source, @NotNull List<InterfaceC35842c> result) {
        C35645f0.m144276p(annotationClassId, "annotationClassId");
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(result, "result");
        return new b(m146544M(annotationClassId), annotationClassId, result, source);
    }
}
