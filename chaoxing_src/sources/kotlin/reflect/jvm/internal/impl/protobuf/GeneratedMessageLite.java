package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a;
import kotlin.reflect.jvm.internal.impl.protobuf.C36229g;
import kotlin.reflect.jvm.internal.impl.protobuf.C36230h;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class GeneratedMessageLite extends AbstractC36223a implements Serializable {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType>> extends GeneratedMessageLite implements InterfaceC36215d<MessageType> {
        private final C36229g<C36216e> extensions;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage$a */
        public class C36211a {

            /* renamed from: a */
            public final Iterator<Map.Entry<C36216e, Object>> f135412a;

            /* renamed from: b */
            public Map.Entry<C36216e, Object> f135413b;

            /* renamed from: c */
            public final boolean f135414c;

            public /* synthetic */ C36211a(ExtendableMessage extendableMessage, boolean z11, C36212a c36212a) {
                this(z11);
            }

            public C36211a(boolean z11) {
                Iterator<Map.Entry<C36216e, Object>> itM147597p = ExtendableMessage.this.extensions.m147597p();
                this.f135412a = itM147597p;
                if (itM147597p.hasNext()) {
                    this.f135413b = itM147597p.next();
                }
                this.f135414c = z11;
            }

            /* renamed from: a */
            public void m147458a(int i11, CodedOutputStream codedOutputStream) throws IOException {
                while (true) {
                    Map.Entry<C36216e, Object> entry = this.f135413b;
                    if (entry == null || entry.getKey().getNumber() >= i11) {
                        return;
                    }
                    C36216e key = this.f135413b.getKey();
                    if (this.f135414c && key.mo147467E() == WireFormat.JavaType.MESSAGE && !key.mo147469K()) {
                        codedOutputStream.m147437f0(key.getNumber(), (InterfaceC36236n) this.f135413b.getValue());
                    } else {
                        C36229g.m147586z(key, this.f135413b.getValue(), codedOutputStream);
                    }
                    if (this.f135412a.hasNext()) {
                        this.f135413b = this.f135412a.next();
                    } else {
                        this.f135413b = null;
                    }
                }
            }
        }

        public ExtendableMessage() {
            this.extensions = C36229g.m147581t();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <Type> Type getExtension(C36217f<MessageType, Type> c36217f) {
            verifyExtensionContainingType(c36217f);
            Object objM147590h = this.extensions.m147590h(c36217f.f135428d);
            return objM147590h == null ? c36217f.f135426b : (Type) c36217f.m147473a(objM147590h);
        }

        public boolean extensionsAreInitialized() {
            return this.extensions.m147595n();
        }

        public int extensionsSerializedSize() {
            return this.extensions.m147593k();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public void makeExtensionsImmutable() {
            this.extensions.m147598q();
        }

        public ExtendableMessage<MessageType>.C36211a newExtensionWriter() {
            return new C36211a(this, false, null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public boolean parseUnknownField(C36227e c36227e, CodedOutputStream codedOutputStream, C36228f c36228f, int i11) throws IOException {
            return GeneratedMessageLite.parseUnknownField(this.extensions, getDefaultInstanceForType(), c36227e, codedOutputStream, c36228f, i11);
        }

        public ExtendableMessage(AbstractC36214c<MessageType, ?> abstractC36214c) {
            this.extensions = abstractC36214c.m147462l();
        }

        private void verifyExtensionContainingType(C36217f<MessageType, ?> c36217f) {
            if (c36217f.m147474b() == getDefaultInstanceForType()) {
            } else {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public final <Type> int getExtensionCount(C36217f<MessageType, List<Type>> c36217f) {
            verifyExtensionContainingType(c36217f);
            return this.extensions.m147592j(c36217f.f135428d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <Type> boolean hasExtension(C36217f<MessageType, Type> c36217f) {
            verifyExtensionContainingType(c36217f);
            return this.extensions.m147594m(c36217f.f135428d);
        }

        public final <Type> Type getExtension(C36217f<MessageType, List<Type>> c36217f, int i11) {
            verifyExtensionContainingType(c36217f);
            return (Type) c36217f.m147477e(this.extensions.m147591i(c36217f.f135428d, i11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$b */
    public static abstract class AbstractC36213b<MessageType extends GeneratedMessageLite, BuilderType extends AbstractC36213b> extends AbstractC36223a.a<BuilderType> {

        /* renamed from: a */
        public AbstractC36226d f135417a = AbstractC36226d.f135442a;

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        /* renamed from: e */
        public abstract MessageType getDefaultInstanceForType();

        /* renamed from: g */
        public abstract BuilderType mo146712g(MessageType messagetype);

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a
        /* renamed from: d */
        public BuilderType mo146800m() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        /* renamed from: f */
        public final AbstractC36226d m147459f() {
            return this.f135417a;
        }

        /* renamed from: j */
        public final BuilderType m147460j(AbstractC36226d abstractC36226d) {
            this.f135417a = abstractC36226d;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$c */
    public static abstract class AbstractC36214c<MessageType extends ExtendableMessage<MessageType>, BuilderType extends AbstractC36214c<MessageType, BuilderType>> extends AbstractC36213b<MessageType, BuilderType> implements InterfaceC36215d<MessageType> {

        /* renamed from: b */
        public C36229g<C36216e> f135418b = C36229g.m147579g();

        /* renamed from: c */
        public boolean f135419c;

        /* renamed from: l */
        public final C36229g<C36216e> m147462l() {
            this.f135418b.m147598q();
            this.f135419c = false;
            return this.f135418b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
        /* renamed from: m */
        public BuilderType mo146800m() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        /* renamed from: n */
        public final void m147463n() {
            if (this.f135419c) {
                return;
            }
            this.f135418b = this.f135418b.clone();
            this.f135419c = true;
        }

        /* renamed from: o */
        public boolean m147464o() {
            return this.f135418b.m147595n();
        }

        /* renamed from: p */
        public final void m147465p(MessageType messagetype) {
            m147463n();
            this.f135418b.m147599r(((ExtendableMessage) messagetype).extensions);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$d */
    public interface InterfaceC36215d<MessageType extends ExtendableMessage> extends InterfaceC36237o {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$e */
    public static final class C36216e implements C36229g.b<C36216e> {

        /* renamed from: a */
        public final C36230h.b<?> f135420a;

        /* renamed from: b */
        public final int f135421b;

        /* renamed from: c */
        public final WireFormat.FieldType f135422c;

        /* renamed from: d */
        public final boolean f135423d;

        /* renamed from: e */
        public final boolean f135424e;

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36229g.b
        /* renamed from: D */
        public WireFormat.FieldType mo147466D() {
            return this.f135422c;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36229g.b
        /* renamed from: E */
        public WireFormat.JavaType mo147467E() {
            return this.f135422c.getJavaType();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36229g.b
        /* renamed from: J */
        public InterfaceC36236n.a mo147468J(InterfaceC36236n.a aVar, InterfaceC36236n interfaceC36236n) {
            return ((AbstractC36213b) aVar).mo146712g((GeneratedMessageLite) interfaceC36236n);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36229g.b
        /* renamed from: K */
        public boolean mo147469K() {
            return this.f135423d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36229g.b
        /* renamed from: S */
        public boolean mo147470S() {
            return this.f135424e;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C36216e c36216e) {
            return this.f135421b - c36216e.f135421b;
        }

        /* renamed from: b */
        public C36230h.b<?> m147472b() {
            return this.f135420a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36229g.b
        public int getNumber() {
            return this.f135421b;
        }

        public C36216e(C36230h.b<?> bVar, int i11, WireFormat.FieldType fieldType, boolean z11, boolean z12) {
            this.f135420a = bVar;
            this.f135421b = i11;
            this.f135422c = fieldType;
            this.f135423d = z11;
            this.f135424e = z12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$f */
    public static class C36217f<ContainingType extends InterfaceC36236n, Type> {

        /* renamed from: a */
        public final ContainingType f135425a;

        /* renamed from: b */
        public final Type f135426b;

        /* renamed from: c */
        public final InterfaceC36236n f135427c;

        /* renamed from: d */
        public final C36216e f135428d;

        /* renamed from: e */
        public final Class f135429e;

        /* renamed from: f */
        public final Method f135430f;

        /* renamed from: a */
        public Object m147473a(Object obj) {
            if (!this.f135428d.mo147469K()) {
                return m147477e(obj);
            }
            if (this.f135428d.mo147467E() != WireFormat.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(m147477e(it.next()));
            }
            return arrayList;
        }

        /* renamed from: b */
        public ContainingType m147474b() {
            return this.f135425a;
        }

        /* renamed from: c */
        public InterfaceC36236n m147475c() {
            return this.f135427c;
        }

        /* renamed from: d */
        public int m147476d() {
            return this.f135428d.getNumber();
        }

        /* renamed from: e */
        public Object m147477e(Object obj) {
            return this.f135428d.mo147467E() == WireFormat.JavaType.ENUM ? GeneratedMessageLite.invokeOrDie(this.f135430f, null, (Integer) obj) : obj;
        }

        /* renamed from: f */
        public Object m147478f(Object obj) {
            return this.f135428d.mo147467E() == WireFormat.JavaType.ENUM ? Integer.valueOf(((C36230h.a) obj).getNumber()) : obj;
        }

        public C36217f(ContainingType containingtype, Type type, InterfaceC36236n interfaceC36236n, C36216e c36216e, Class cls) {
            if (containingtype != null) {
                if (c36216e.mo147466D() == WireFormat.FieldType.MESSAGE && interfaceC36236n == null) {
                    throw new IllegalArgumentException("Null messageDefaultInstance");
                }
                this.f135425a = containingtype;
                this.f135426b = type;
                this.f135427c = interfaceC36236n;
                this.f135428d = c36216e;
                this.f135429e = cls;
                if (C36230h.a.class.isAssignableFrom(cls)) {
                    this.f135430f = GeneratedMessageLite.getMethodOrDie(cls, "valueOf", Integer.TYPE);
                    return;
                } else {
                    this.f135430f = null;
                    return;
                }
            }
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
    }

    public GeneratedMessageLite() {
    }

    public static <ContainingType extends InterfaceC36236n, Type> C36217f<ContainingType, Type> newRepeatedGeneratedExtension(ContainingType containingtype, InterfaceC36236n interfaceC36236n, C36230h.b<?> bVar, int i11, WireFormat.FieldType fieldType, boolean z11, Class cls) {
        return new C36217f<>(containingtype, Collections.EMPTY_LIST, interfaceC36236n, new C36216e(bVar, i11, fieldType, true, z11), cls);
    }

    public static <ContainingType extends InterfaceC36236n, Type> C36217f<ContainingType, Type> newSingularGeneratedExtension(ContainingType containingtype, Type type, InterfaceC36236n interfaceC36236n, C36230h.b<?> bVar, int i11, WireFormat.FieldType fieldType, Class cls) {
        return new C36217f<>(containingtype, type, interfaceC36236n, new C36216e(bVar, i11, fieldType, false, false), cls);
    }

    public boolean parseUnknownField(C36227e c36227e, CodedOutputStream codedOutputStream, C36228f c36228f, int i11) throws IOException {
        return c36227e.m147544P(i11, codedOutputStream);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$a */
    public static /* synthetic */ class C36212a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135416a;

        static {
            int[] iArr = new int[WireFormat.JavaType.values().length];
            f135416a = iArr;
            try {
                iArr[WireFormat.JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f135416a[WireFormat.JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public GeneratedMessageLite(AbstractC36213b abstractC36213b) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends InterfaceC36236n> boolean parseUnknownField(C36229g<C36216e> c36229g, MessageType messagetype, C36227e c36227e, CodedOutputStream codedOutputStream, C36228f c36228f, int i11) throws IOException {
        boolean z11;
        boolean z12;
        Object objBuild;
        InterfaceC36236n interfaceC36236n;
        int iM147480b = WireFormat.m147480b(i11);
        C36217f c36217fM147575b = c36228f.m147575b(messagetype, WireFormat.m147479a(i11));
        if (c36217fM147575b == null) {
            z11 = true;
            z12 = false;
        } else if (iM147480b == C36229g.m147580l(c36217fM147575b.f135428d.mo147466D(), false)) {
            z11 = false;
            z12 = false;
        } else {
            C36216e c36216e = c36217fM147575b.f135428d;
            if (c36216e.f135423d && c36216e.f135422c.isPackable() && iM147480b == C36229g.m147580l(c36217fM147575b.f135428d.mo147466D(), true)) {
                z11 = false;
                z12 = true;
            }
            z11 = true;
            z12 = false;
        }
        if (z11) {
            return c36227e.m147544P(i11, codedOutputStream);
        }
        if (z12) {
            int iM147554j = c36227e.m147554j(c36227e.m147530A());
            if (c36217fM147575b.f135428d.mo147466D() == WireFormat.FieldType.ENUM) {
                while (c36227e.m147551e() > 0) {
                    C36230h.a aVarMo146694a = c36217fM147575b.f135428d.m147472b().mo146694a(c36227e.m147558n());
                    if (aVarMo146694a == null) {
                        return true;
                    }
                    c36229g.m147587a(c36217fM147575b.f135428d, c36217fM147575b.m147478f(aVarMo146694a));
                }
            } else {
                while (c36227e.m147551e() > 0) {
                    c36229g.m147587a(c36217fM147575b.f135428d, C36229g.m147582u(c36227e, c36217fM147575b.f135428d.mo147466D(), false));
                }
            }
            c36227e.m147553i(iM147554j);
        } else {
            int i12 = C36212a.f135416a[c36217fM147575b.f135428d.mo147467E().ordinal()];
            if (i12 == 1) {
                InterfaceC36236n.a builder = (c36217fM147575b.f135428d.mo147469K() || (interfaceC36236n = (InterfaceC36236n) c36229g.m147590h(c36217fM147575b.f135428d)) == null) ? null : interfaceC36236n.toBuilder();
                if (builder == null) {
                    builder = c36217fM147575b.m147475c().newBuilderForType();
                }
                if (c36217fM147575b.f135428d.mo147466D() == WireFormat.FieldType.GROUP) {
                    c36227e.m147562r(c36217fM147575b.m147476d(), builder, c36228f);
                } else {
                    c36227e.m147566v(builder, c36228f);
                }
                objBuild = builder.build();
            } else if (i12 != 2) {
                objBuild = C36229g.m147582u(c36227e, c36217fM147575b.f135428d.mo147466D(), false);
            } else {
                int iM147558n = c36227e.m147558n();
                C36230h.a aVarMo146694a2 = c36217fM147575b.f135428d.m147472b().mo146694a(iM147558n);
                if (aVarMo146694a2 == null) {
                    codedOutputStream.m147446o0(i11);
                    codedOutputStream.m147456y0(iM147558n);
                    return true;
                }
                objBuild = aVarMo146694a2;
            }
            if (c36217fM147575b.f135428d.mo147469K()) {
                c36229g.m147587a(c36217fM147575b.f135428d, c36217fM147575b.m147478f(objBuild));
            } else {
                c36229g.m147601v(c36217fM147575b.f135428d, c36217fM147575b.m147478f(objBuild));
            }
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
    public InterfaceC36238p<? extends InterfaceC36236n> getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e11) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb2 = new StringBuilder(name.length() + 45 + strValueOf.length());
            sb2.append("Generated message class \"");
            sb2.append(name);
            sb2.append("\" missing method \"");
            sb2.append(strValueOf);
            sb2.append("\".");
            throw new RuntimeException(sb2.toString(), e11);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e11);
        } catch (InvocationTargetException e12) {
            Throwable cause = e12.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public void makeExtensionsImmutable() {
    }
}
