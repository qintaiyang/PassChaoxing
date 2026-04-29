package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25599ba;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25638cm;
import com.efs.sdk.memleaksdk.monitor.internal.EnumC25616br;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.C35485h0;
import kotlin.C35632j1;
import kotlin.InterfaceC35477f0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35407q;
import kotlin.collections.C35411r0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC36574n;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.av */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC25593av {

    /* renamed from: a */
    static final Set<String> f97624a;

    /* renamed from: b */
    @NotNull
    public static final a f97625b = new a(0 == true ? 1 : 0);

    /* renamed from: c */
    @NotNull
    private static final Map<String, EnumC25616br> f97626c;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$b */
    public static final class b extends AbstractC25593av {

        /* renamed from: c */
        private InterfaceC36625m<b> f97627c;

        /* renamed from: d */
        private final C25596ay f97628d;

        /* renamed from: e */
        private final AbstractC25638cm.a f97629e;

        /* renamed from: f */
        private final long f97630f;

        /* renamed from: g */
        private final int f97631g;

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$b$a */
        public static final class a extends Lambda implements InterfaceC39210l<b, b> {

            /* renamed from: a */
            public static final a f97632a = new a();

            public a() {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b invoke(@NotNull b it) {
                C35645f0.m144276p(it, "it");
                return it.m104598j();
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$b$b, reason: collision with other inner class name */
        public static final class C42189b extends Lambda implements InterfaceC39210l<c, Boolean> {
            public C42189b() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104606a(@NotNull c it) {
                C35645f0.m144276p(it, "it");
                return it.f97635c.f98014a == b.this.mo104585a();
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(c cVar) {
                return Boolean.valueOf(m104606a(cVar));
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$b$c */
        public static final class c extends Lambda implements InterfaceC39210l<AbstractC25599ba.a.AbstractC42190a.C42191a.b, C25591at> {
            public c() {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C25591at invoke(@NotNull AbstractC25599ba.a.AbstractC42190a.C42191a.b fieldRecord) {
                C35645f0.m144276p(fieldRecord, "fieldRecord");
                b bVar = b.this;
                return new C25591at(bVar, bVar.f97628d.m104648a(b.this.mo104585a(), fieldRecord), new C25594aw(b.this.f97628d, fieldRecord.f97697b));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull C25596ay hprofGraph, @NotNull AbstractC25638cm.a indexedObject, long j11, int i11) {
            super((byte) 0);
            C35645f0.m144276p(hprofGraph, "hprofGraph");
            C35645f0.m144276p(indexedObject, "indexedObject");
            this.f97628d = hprofGraph;
            this.f97629e = indexedObject;
            this.f97630f = j11;
            this.f97631g = i11;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av
        /* renamed from: a */
        public long mo104585a() {
            return this.f97630f;
        }

        @Nullable
        /* renamed from: b */
        public final C25591at m104593b(@NotNull String fieldName) {
            C35645f0.m144276p(fieldName, "fieldName");
            return m104591a(fieldName);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av
        /* renamed from: c */
        public int mo104587c() {
            return (int) this.f97629e.mo104819b();
        }

        @NotNull
        /* renamed from: f */
        public final String m104594f() {
            return this.f97628d.m104654d(mo104585a());
        }

        /* renamed from: g */
        public final int m104595g() {
            return this.f97629e.f98010b;
        }

        /* renamed from: h */
        public final boolean m104596h() {
            return this.f97628d.m104653c(this.f97629e);
        }

        @Nullable
        /* renamed from: j */
        public final b m104598j() {
            long j11 = this.f97629e.f98009a;
            if (j11 == 0) {
                return null;
            }
            AbstractC25593av abstractC25593avMo104578a = this.f97628d.mo104578a(j11);
            if (abstractC25593avMo104578a != null) {
                return (b) abstractC25593avMo104578a;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.HeapObject.HeapClass");
        }

        @NotNull
        /* renamed from: k */
        public final InterfaceC36625m<b> m104599k() {
            if (this.f97627c == null) {
                this.f97627c = SequencesKt__SequencesKt.m149293t(this, a.f97632a);
            }
            InterfaceC36625m<b> interfaceC36625m = this.f97627c;
            C35645f0.m144273m(interfaceC36625m);
            return interfaceC36625m;
        }

        @NotNull
        /* renamed from: l */
        public final InterfaceC36625m<c> m104600l() {
            return SequencesKt___SequencesKt.m149360P0(this.f97628d.mo104584e(), new C42189b());
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av
        @NotNull
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public AbstractC25599ba.a.AbstractC42190a.C42191a mo104586b() {
            return this.f97628d.m104642a(mo104585a(), this.f97629e);
        }

        @NotNull
        /* renamed from: n */
        public final List<AbstractC25599ba.a.AbstractC42190a.C42191a.b> m104602n() {
            return this.f97628d.m104649a(this.f97629e);
        }

        @NotNull
        /* renamed from: o */
        public final List<AbstractC25599ba.a.AbstractC42190a.C42191a.C42192a> m104603o() {
            return this.f97628d.m104652b(this.f97629e);
        }

        @NotNull
        public String toString() {
            return "class " + m104594f();
        }

        @NotNull
        /* renamed from: a */
        public final String m104592a(@NotNull AbstractC25599ba.a.AbstractC42190a.C42191a.C42192a fieldRecord) {
            C35645f0.m144276p(fieldRecord, "fieldRecord");
            return this.f97628d.m104647a(mo104585a(), fieldRecord);
        }

        /* renamed from: i */
        public final int m104597i() {
            int iIntValue;
            int i11 = 0;
            for (AbstractC25599ba.a.AbstractC42190a.C42191a.C42192a c42192a : m104603o()) {
                if (c42192a.f97695b == 2) {
                    iIntValue = this.f97628d.mo104576a();
                } else {
                    EnumC25616br.a aVar = EnumC25616br.f97883k;
                    iIntValue = ((Number) C35391k1.m142618K(EnumC25616br.f97885m, Integer.valueOf(c42192a.f97695b))).intValue();
                }
                i11 += iIntValue;
            }
            return i11;
        }

        @NotNull
        /* renamed from: p */
        public final InterfaceC36625m<C25591at> m104604p() {
            return SequencesKt___SequencesKt.m149353N1(C35411r0.m143174E1(m104602n()), new c());
        }

        @Nullable
        /* renamed from: a */
        public final C25591at m104591a(@NotNull String fieldName) {
            C35645f0.m144276p(fieldName, "fieldName");
            for (AbstractC25599ba.a.AbstractC42190a.C42191a.b bVar : m104602n()) {
                if (C35645f0.m144267g(this.f97628d.m104648a(mo104585a(), bVar), fieldName)) {
                    return new C25591at(this, fieldName, new C25594aw(this.f97628d, bVar.f97697b));
                }
            }
            return null;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$c */
    public static final class c extends AbstractC25593av {

        /* renamed from: c */
        @NotNull
        public final AbstractC25638cm.b f97635c;

        /* renamed from: d */
        private final C25596ay f97636d;

        /* renamed from: e */
        private final long f97637e;

        /* renamed from: f */
        private final int f97638f;

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$c$a */
        public static final class a extends Lambda implements InterfaceC39210l<b, InterfaceC36625m<? extends C25591at>> {

            /* renamed from: b */
            final /* synthetic */ InterfaceC35477f0 f97640b;

            /* renamed from: c */
            final /* synthetic */ InterfaceC36574n f97641c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC35477f0 interfaceC35477f0, InterfaceC36574n interfaceC36574n) {
                super(1);
                this.f97640b = interfaceC35477f0;
                this.f97641c = interfaceC36574n;
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC36625m<C25591at> invoke(@NotNull final b heapClass) {
                C35645f0.m144276p(heapClass, "heapClass");
                return SequencesKt___SequencesKt.m149353N1(C35411r0.m143174E1(heapClass.m104603o()), new InterfaceC39210l<AbstractC25599ba.a.AbstractC42190a.C42191a.C42192a, C25591at>() { // from class: com.efs.sdk.memleaksdk.monitor.internal.av.c.a.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // q50.InterfaceC39210l
                    @NotNull
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final C25591at invoke(@NotNull AbstractC25599ba.a.AbstractC42190a.C42191a.C42192a fieldRecord) {
                        C35645f0.m144276p(fieldRecord, "fieldRecord");
                        return new C25591at(heapClass, c.this.f97636d.m104647a(heapClass.mo104585a(), fieldRecord), new C25594aw(c.this.f97636d, ((C25634ci) a.this.f97640b.getValue()).m104801a(fieldRecord)));
                    }
                });
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$c$b */
        public static final class b extends Lambda implements InterfaceC39199a<C25634ci> {
            public b() {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C25634ci invoke() {
                return c.this.f97636d.m104646a(c.this.mo104586b());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull C25596ay hprofGraph, @NotNull AbstractC25638cm.b indexedObject, long j11, int i11) {
            super((byte) 0);
            C35645f0.m144276p(hprofGraph, "hprofGraph");
            C35645f0.m144276p(indexedObject, "indexedObject");
            this.f97636d = hprofGraph;
            this.f97635c = indexedObject;
            this.f97637e = j11;
            this.f97638f = i11;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av
        /* renamed from: a */
        public long mo104585a() {
            return this.f97637e;
        }

        @Nullable
        /* renamed from: b */
        public final C25591at m104613b(@NotNull InterfaceC35725d<? extends Object> declaringClass, @NotNull String fieldName) {
            C35645f0.m144276p(declaringClass, "declaringClass");
            C35645f0.m144276p(fieldName, "fieldName");
            return m104610a(declaringClass, fieldName);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av
        /* renamed from: c */
        public int mo104587c() {
            return (int) this.f97635c.mo104819b();
        }

        /* renamed from: f */
        public final boolean m104614f() {
            return AbstractC25593av.f97624a.contains(m104616h());
        }

        @NotNull
        /* renamed from: g */
        public InterfaceC25592au m104615g() {
            return this.f97636d;
        }

        @NotNull
        /* renamed from: h */
        public final String m104616h() {
            return this.f97636d.m104654d(this.f97635c.f98014a);
        }

        @NotNull
        /* renamed from: i */
        public final b m104617i() {
            AbstractC25593av abstractC25593avMo104578a = this.f97636d.mo104578a(this.f97635c.f98014a);
            if (abstractC25593avMo104578a != null) {
                return (b) abstractC25593avMo104578a;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.HeapObject.HeapClass");
        }

        /* renamed from: j */
        public final long m104618j() {
            return this.f97635c.f98014a;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av
        @NotNull
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public AbstractC25599ba.a.AbstractC42190a.b mo104586b() {
            return this.f97636d.m104643a(mo104585a(), this.f97635c);
        }

        @NotNull
        /* renamed from: l */
        public final InterfaceC36625m<C25591at> m104620l() {
            return SequencesKt__SequencesKt.m149287n(SequencesKt___SequencesKt.m149353N1(m104617i().m104599k(), new a(C35485h0.m143661c(new b()), null)));
        }

        @NotNull
        public String toString() {
            return "instance @" + mo104585a() + " of " + m104616h();
        }

        /* renamed from: a */
        public final boolean m104611a(@NotNull String className) {
            C35645f0.m144276p(className, "className");
            Iterator<b> it = m104617i().m104599k().iterator();
            while (it.hasNext()) {
                if (C35645f0.m144267g(it.next().m104594f(), className)) {
                    return true;
                }
            }
            return false;
        }

        @Nullable
        /* renamed from: b */
        public final C25591at m104612b(@NotNull String declaringClassName, @NotNull String fieldName) {
            C35645f0.m144276p(declaringClassName, "declaringClassName");
            C35645f0.m144276p(fieldName, "fieldName");
            return m104609a(declaringClassName, fieldName);
        }

        @Nullable
        /* renamed from: m */
        public final String m104621m() {
            Integer numM104632b;
            char[] cArrM143008g1;
            int iIntValue;
            C25594aw c25594aw;
            C25594aw c25594aw2;
            Integer numM104632b2 = null;
            if (!C35645f0.m144267g(m104616h(), "java.lang.String")) {
                return null;
            }
            C25591at c25591atM104612b = m104612b("java.lang.String", "count");
            if (c25591atM104612b != null && (c25594aw2 = c25591atM104612b.f97623c) != null) {
                numM104632b = c25594aw2.m104632b();
            } else {
                numM104632b = null;
            }
            if (numM104632b != null && numM104632b.intValue() == 0) {
                return "";
            }
            C25591at c25591atM104612b2 = m104612b("java.lang.String", "value");
            C35645f0.m144273m(c25591atM104612b2);
            AbstractC25593av abstractC25593avM104636f = c25591atM104612b2.f97623c.m104636f();
            C35645f0.m144273m(abstractC25593avM104636f);
            AbstractC25599ba.a.AbstractC42190a abstractC42190aMo104586b = abstractC25593avM104636f.mo104586b();
            if (abstractC42190aMo104586b instanceof AbstractC25599ba.a.AbstractC42190a.d.c) {
                C25591at c25591atM104612b3 = m104612b("java.lang.String", "offset");
                if (c25591atM104612b3 != null && (c25594aw = c25591atM104612b3.f97623c) != null) {
                    numM104632b2 = c25594aw.m104632b();
                }
                if (numM104632b != null && numM104632b2 != null) {
                    int iIntValue2 = numM104632b2.intValue() + numM104632b.intValue();
                    AbstractC25599ba.a.AbstractC42190a.d.c cVar = (AbstractC25599ba.a.AbstractC42190a.d.c) abstractC42190aMo104586b;
                    char[] cArr = cVar.f97713a;
                    if (iIntValue2 > cArr.length) {
                        iIntValue = cArr.length;
                    } else {
                        iIntValue = numM104632b.intValue() + numM104632b2.intValue();
                    }
                    cArrM143008g1 = C35407q.m143008g1(cVar.f97713a, numM104632b2.intValue(), iIntValue);
                } else {
                    cArrM143008g1 = ((AbstractC25599ba.a.AbstractC42190a.d.c) abstractC42190aMo104586b).f97713a;
                }
                return new String(cArrM143008g1);
            }
            if (abstractC42190aMo104586b instanceof AbstractC25599ba.a.AbstractC42190a.d.b) {
                byte[] bArr = ((AbstractC25599ba.a.AbstractC42190a.d.b) abstractC42190aMo104586b).f97710a;
                Charset charsetForName = Charset.forName("UTF-8");
                C35645f0.m144275o(charsetForName, "Charset.forName(\"UTF-8\")");
                return new String(bArr, charsetForName);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("'value' field ");
            C25591at c25591atM104612b4 = m104612b("java.lang.String", "value");
            C35645f0.m144273m(c25591atM104612b4);
            sb2.append(c25591atM104612b4.f97623c);
            sb2.append(" was expected to be either");
            sb2.append(" a char or byte array in string instance with id ");
            sb2.append(mo104585a());
            throw new UnsupportedOperationException(sb2.toString());
        }

        @Nullable
        /* renamed from: a */
        public final C25591at m104610a(@NotNull InterfaceC35725d<? extends Object> declaringClass, @NotNull String fieldName) {
            C35645f0.m144276p(declaringClass, "declaringClass");
            C35645f0.m144276p(fieldName, "fieldName");
            String name = C38917b.m158879e(declaringClass).getName();
            C35645f0.m144275o(name, "declaringClass.java.name");
            return m104609a(name, fieldName);
        }

        @Nullable
        /* renamed from: a */
        public final C25591at m104609a(@NotNull String declaringClassName, @NotNull String fieldName) {
            C25591at next;
            C35645f0.m144276p(declaringClassName, "declaringClassName");
            C35645f0.m144276p(fieldName, "fieldName");
            Iterator<C25591at> it = m104620l().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                C25591at c25591at = next;
                if (C35645f0.m144267g(c25591at.f97621a.m104594f(), declaringClassName) && C35645f0.m144267g(c25591at.f97622b, fieldName)) {
                    break;
                }
            }
            return next;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$d */
    public static final class d extends AbstractC25593av {

        /* renamed from: c */
        private final C25596ay f97645c;

        /* renamed from: d */
        @NotNull
        private final AbstractC25638cm.c f97646d;

        /* renamed from: e */
        private final long f97647e;

        /* renamed from: f */
        private final int f97648f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull C25596ay hprofGraph, @NotNull AbstractC25638cm.c indexedObject, long j11, int i11) {
            super((byte) 0);
            C35645f0.m144276p(hprofGraph, "hprofGraph");
            C35645f0.m144276p(indexedObject, "indexedObject");
            this.f97645c = hprofGraph;
            this.f97646d = indexedObject;
            this.f97647e = j11;
            this.f97648f = i11;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av
        /* renamed from: a */
        public long mo104585a() {
            return this.f97647e;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av
        /* renamed from: c */
        public int mo104587c() {
            return (int) this.f97646d.mo104819b();
        }

        @NotNull
        /* renamed from: f */
        public final String m104625f() {
            return this.f97645c.m104654d(this.f97646d.f98017a);
        }

        /* renamed from: g */
        public final int m104626g() {
            return this.f97645c.m104650b(mo104585a(), this.f97646d);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av
        @NotNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public AbstractC25599ba.a.AbstractC42190a.c mo104586b() {
            return this.f97645c.m104644a(mo104585a(), this.f97646d);
        }

        @NotNull
        public String toString() {
            return "object array @" + mo104585a() + " of " + m104625f();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$e */
    public static final class e extends AbstractC25593av {

        /* renamed from: c */
        private final C25596ay f97649c;

        /* renamed from: d */
        private final AbstractC25638cm.d f97650d;

        /* renamed from: e */
        private final long f97651e;

        /* renamed from: f */
        private final int f97652f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull C25596ay hprofGraph, @NotNull AbstractC25638cm.d indexedObject, long j11, int i11) {
            super((byte) 0);
            C35645f0.m144276p(hprofGraph, "hprofGraph");
            C35645f0.m144276p(indexedObject, "indexedObject");
            this.f97649c = hprofGraph;
            this.f97650d = indexedObject;
            this.f97651e = j11;
            this.f97652f = i11;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av
        /* renamed from: a */
        public long mo104585a() {
            return this.f97651e;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av
        /* renamed from: c */
        public int mo104587c() {
            return (int) this.f97650d.mo104819b();
        }

        /* renamed from: f */
        public final int m104628f() {
            return this.f97649c.m104651b(mo104585a(), this.f97650d);
        }

        @NotNull
        /* renamed from: g */
        public final String m104629g() {
            StringBuilder sb2 = new StringBuilder();
            String strName = this.f97650d.m104820c().name();
            Locale locale = Locale.US;
            C35645f0.m144275o(locale, "Locale.US");
            if (strName == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = strName.toLowerCase(locale);
            C35645f0.m144275o(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            sb2.append(lowerCase);
            sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return sb2.toString();
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av
        @NotNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public AbstractC25599ba.a.AbstractC42190a.d mo104586b() {
            return this.f97649c.m104645a(mo104585a(), this.f97650d);
        }

        @NotNull
        public String toString() {
            return "primitive array @" + mo104585a() + " of " + m104629g();
        }
    }

    private AbstractC25593av() {
    }

    /* renamed from: a */
    public abstract long mo104585a();

    @NotNull
    /* renamed from: b */
    public abstract AbstractC25599ba.a.AbstractC42190a mo104586b();

    /* renamed from: c */
    public abstract int mo104587c();

    /* JADX WARN: Multi-variable type inference failed */
    static {
        EnumC25616br[] enumC25616brArrValues = EnumC25616br.values();
        ArrayList arrayList = new ArrayList(enumC25616brArrValues.length);
        for (EnumC25616br enumC25616br : enumC25616brArrValues) {
            StringBuilder sb2 = new StringBuilder();
            String strName = enumC25616br.name();
            Locale locale = Locale.US;
            C35645f0.m144275o(locale, "Locale.US");
            if (strName == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = strName.toLowerCase(locale);
            C35645f0.m144275o(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            sb2.append(lowerCase);
            sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            arrayList.add(C35632j1.m144207a(sb2.toString(), enumC25616br));
        }
        f97626c = C35391k1.m142601B0(arrayList);
        String name = Boolean.class.getName();
        C35645f0.m144275o(name, "Boolean::class.javaObjectType.name");
        String name2 = Character.class.getName();
        C35645f0.m144275o(name2, "Char::class.javaObjectType.name");
        String name3 = Float.class.getName();
        C35645f0.m144275o(name3, "Float::class.javaObjectType.name");
        String name4 = Double.class.getName();
        C35645f0.m144275o(name4, "Double::class.javaObjectType.name");
        String name5 = Byte.class.getName();
        C35645f0.m144275o(name5, "Byte::class.javaObjectType.name");
        String name6 = Short.class.getName();
        C35645f0.m144275o(name6, "Short::class.javaObjectType.name");
        String name7 = Integer.class.getName();
        C35645f0.m144275o(name7, "Int::class.javaObjectType.name");
        String name8 = Long.class.getName();
        C35645f0.m144275o(name8, "Long::class.javaObjectType.name");
        f97624a = C35424v1.m143446u(name, name2, name3, name4, name5, name6, name7, name8);
    }

    public /* synthetic */ AbstractC25593av(byte b11) {
        this();
    }

    @Nullable
    /* renamed from: d */
    public final b m104588d() {
        if (this instanceof b) {
            return (b) this;
        }
        return null;
    }

    @Nullable
    /* renamed from: e */
    public final c m104589e() {
        if (this instanceof c) {
            return (c) this;
        }
        return null;
    }
}
