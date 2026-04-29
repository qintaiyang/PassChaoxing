package com.efs.sdk.memleaksdk.monitor.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25599ba;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25638cm;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.p721io.C35493b;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25596ay implements InterfaceC25584am {

    /* renamed from: a */
    @NotNull
    public static final a f97661a = new a(0);

    /* renamed from: i */
    private static int f97662i = 3000;

    /* renamed from: b */
    @NotNull
    private final C25588aq f97663b;

    /* renamed from: c */
    private final C25639cn<Long, AbstractC25599ba.a.AbstractC42190a> f97664c;

    /* renamed from: d */
    private final AbstractC25593av.b f97665d;

    /* renamed from: e */
    @NotNull
    private Map<Long, AbstractC25599ba.a.AbstractC42190a.C42191a> f97666e;

    /* renamed from: f */
    private final C25595ax f97667f;

    /* renamed from: g */
    private final C25618bt f97668g;

    /* renamed from: h */
    private final C25635cj f97669h;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$a */
    public static final class a {
        private a() {
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC25584am m104657a(@NotNull File openHeapGraph, @Nullable C25617bs c25617bs, @NotNull Set<? extends EnumC25601bc> indexedGcRootTypes) {
            C35645f0.m144276p(openHeapGraph, "$this$openHeapGraph");
            C35645f0.m144276p(indexedGcRootTypes, "indexedGcRootTypes");
            return m104656a(new C25586ao(openHeapGraph), c25617bs, indexedGcRootTypes);
        }

        public /* synthetic */ a(byte b11) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC25584am m104656a(@NotNull InterfaceC25585an openHeapGraph, @Nullable C25617bs c25617bs, @NotNull Set<? extends EnumC25601bc> indexedGcRootTypes) {
            C35645f0.m144276p(openHeapGraph, "$this$openHeapGraph");
            C35645f0.m144276p(indexedGcRootTypes, "indexedGcRootTypes");
            InterfaceC25668n interfaceC25668nMo104552a = openHeapGraph.mo104552a();
            try {
                C25595ax c25595axM104639a = C25595ax.f97655d.m104639a(interfaceC25668nMo104552a);
                C35493b.m143717a(interfaceC25668nMo104552a, null);
                return C25597az.f97679a.m104667a(openHeapGraph, c25595axM104639a, c25617bs, indexedGcRootTypes).m104666a();
            } finally {
            }
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$b */
    public static final class b extends Lambda implements InterfaceC39210l<C25654db<? extends AbstractC25638cm.b>, AbstractC25593av.c> {

        /* renamed from: b */
        final /* synthetic */ Ref.IntRef f97671b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.IntRef intRef) {
            super(1);
            this.f97671b = intRef;
        }

        @Override // q50.InterfaceC39210l
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC25593av.c invoke(@NotNull C25654db<AbstractC25638cm.b> it) {
            C35645f0.m144276p(it, "it");
            long j11 = it.f98132a;
            AbstractC25638cm.b bVar = it.f98133b;
            C25596ay c25596ay = C25596ay.this;
            Ref.IntRef intRef = this.f97671b;
            int i11 = intRef.element;
            intRef.element = i11 + 1;
            return new AbstractC25593av.c(c25596ay, bVar, j11, i11);
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$c */
    public static final class c extends Lambda implements InterfaceC39210l<C25600bb, AbstractC25599ba.a.AbstractC42190a.C42191a> {

        /* renamed from: a */
        public static final c f97672a = new c();

        public c() {
            super(1);
        }

        @Override // q50.InterfaceC39210l
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC25599ba.a.AbstractC42190a.C42191a invoke(@NotNull C25600bb receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            return receiver.m104716r();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$d */
    public static final class d extends Lambda implements InterfaceC39210l<C25600bb, AbstractC25599ba.a.AbstractC42190a.b> {

        /* renamed from: a */
        public static final d f97673a = new d();

        public d() {
            super(1);
        }

        @Override // q50.InterfaceC39210l
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC25599ba.a.AbstractC42190a.b invoke(@NotNull C25600bb receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            return receiver.m104715q();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$e */
    public static final class e extends Lambda implements InterfaceC39210l<C25600bb, Integer> {

        /* renamed from: a */
        public static final e f97674a = new e();

        public e() {
            super(1);
        }

        /* renamed from: a */
        public final int m104661a(@NotNull C25600bb receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            return receiver.m104676G();
        }

        @Override // q50.InterfaceC39210l
        public /* synthetic */ Integer invoke(C25600bb c25600bb) {
            return Integer.valueOf(m104661a(c25600bb));
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$f */
    public static final class f extends Lambda implements InterfaceC39210l<C25600bb, AbstractC25599ba.a.AbstractC42190a.c> {

        /* renamed from: a */
        public static final f f97675a = new f();

        public f() {
            super(1);
        }

        @Override // q50.InterfaceC39210l
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC25599ba.a.AbstractC42190a.c invoke(@NotNull C25600bb receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            return receiver.m104718t();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$g */
    public static final class g<T> extends Lambda implements InterfaceC39210l<C25600bb, T> {

        /* renamed from: a */
        final /* synthetic */ InterfaceC39210l f97676a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC39210l interfaceC39210l) {
            super(1);
            this.f97676a = interfaceC39210l;
        }

        /* JADX WARN: Incorrect return type in method signature: (Lcom/efs/sdk/memleaksdk/monitor/internal/bb;)TT; */
        @Override // q50.InterfaceC39210l
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC25599ba.a.AbstractC42190a invoke(@NotNull C25600bb receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            return (AbstractC25599ba.a.AbstractC42190a) this.f97676a.invoke(receiver);
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$h */
    public static final class h extends Lambda implements InterfaceC39210l<C25600bb, Integer> {

        /* renamed from: a */
        public static final h f97677a = new h();

        public h() {
            super(1);
        }

        /* renamed from: a */
        public final int m104664a(@NotNull C25600bb receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            return receiver.m104676G();
        }

        @Override // q50.InterfaceC39210l
        public /* synthetic */ Integer invoke(C25600bb c25600bb) {
            return Integer.valueOf(m104664a(c25600bb));
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$i */
    public static final class i extends Lambda implements InterfaceC39210l<C25600bb, AbstractC25599ba.a.AbstractC42190a.d> {

        /* renamed from: a */
        public static final i f97678a = new i();

        public i() {
            super(1);
        }

        @Override // q50.InterfaceC39210l
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC25599ba.a.AbstractC42190a.d invoke(@NotNull C25600bb receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            return receiver.m104717s();
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25592au
    /* renamed from: a */
    public int mo104576a() {
        return this.f97667f.f97659c;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25592au
    @NotNull
    /* renamed from: b */
    public C25588aq mo104579b() {
        return this.f97663b;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25592au
    /* renamed from: c */
    public int mo104581c() {
        return this.f97669h.f97965b.f98082c;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25592au
    @NotNull
    /* renamed from: d */
    public List<AbstractC25587ap> mo104583d() {
        return this.f97669h.f97966c;
    }

    public C25596ay(@NotNull C25595ax header, @NotNull C25618bt reader, @NotNull C25635cj index) {
        C35645f0.m144276p(header, "header");
        C35645f0.m144276p(reader, "reader");
        C35645f0.m144276p(index, "index");
        this.f97667f = header;
        this.f97668g = reader;
        this.f97669h = index;
        this.f97663b = new C25588aq();
        this.f97664c = new C25639cn<>(f97662i);
        this.f97665d = mo104577a("java.lang.Object");
        this.f97666e = new LinkedHashMap();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25592au
    @Nullable
    /* renamed from: b */
    public AbstractC25593av mo104580b(long j11) {
        AbstractC25593av.b bVar = this.f97665d;
        if (bVar != null && j11 == bVar.mo104585a()) {
            return this.f97665d;
        }
        C25650cy<AbstractC25638cm> c25650cyM104810b = this.f97669h.m104810b(j11);
        if (c25650cyM104810b != null) {
            return m104640a(c25650cyM104810b.f98114a, c25650cyM104810b.f98115b, j11);
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f97668g.close();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25592au
    @NotNull
    /* renamed from: e */
    public InterfaceC36625m<AbstractC25593av.c> mo104584e() {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = m104655f();
        return SequencesKt___SequencesKt.m149353N1(this.f97669h.m104809a(), new b(intRef));
    }

    /* renamed from: f */
    public int m104655f() {
        return this.f97669h.f97964a.f98082c;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25592au
    @NotNull
    /* renamed from: a */
    public AbstractC25593av mo104578a(long j11) {
        AbstractC25593av abstractC25593avMo104580b = mo104580b(j11);
        if (abstractC25593avMo104580b != null) {
            return abstractC25593avMo104580b;
        }
        throw new IllegalArgumentException("Object id " + j11 + " not found in heap dump.");
    }

    @NotNull
    /* renamed from: d */
    public final String m104654d(long j11) {
        String strM104807a = this.f97669h.m104807a(j11);
        if (this.f97667f.f97658b == EnumC25602bd.ANDROID || !C36680l0.m150082A5(strM104807a, '[', false, 2, null)) {
            return strM104807a;
        }
        int iM150149X3 = C36680l0.m150149X3(strM104807a, '[', 0, false, 6, null);
        int i11 = iM150149X3 + 1;
        String strM149940v2 = C36670g0.m149940v2(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, i11);
        char cCharAt = strM104807a.charAt(i11);
        if (cCharAt == 'F') {
            return TypedValues.Custom.S_FLOAT + strM149940v2;
        }
        if (cCharAt == 'L') {
            StringBuilder sb2 = new StringBuilder();
            String strSubstring = strM104807a.substring(iM150149X3 + 2, strM104807a.length() - 1);
            C35645f0.m144275o(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb2.append(strSubstring);
            sb2.append(strM149940v2);
            return sb2.toString();
        }
        if (cCharAt == 'S') {
            return "short" + strM149940v2;
        }
        if (cCharAt == 'Z') {
            return TypedValues.Custom.S_BOOLEAN + strM149940v2;
        }
        if (cCharAt == 'I') {
            return "int" + strM149940v2;
        }
        if (cCharAt != 'J') {
            switch (cCharAt) {
                case 'B':
                    return "byte" + strM149940v2;
                case 'C':
                    return "char" + strM149940v2;
                case 'D':
                    return "double" + strM149940v2;
                default:
                    throw new IllegalStateException(("Unexpected type char " + cCharAt).toString());
            }
        }
        return "long" + strM149940v2;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25592au
    /* renamed from: c */
    public boolean mo104582c(long j11) {
        return this.f97669h.m104811c(j11);
    }

    /* renamed from: c */
    public final boolean m104653c(@NotNull AbstractC25638cm.a indexedClass) {
        C35645f0.m144276p(indexedClass, "indexedClass");
        return this.f97669h.f97967d.m104783c(indexedClass);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25592au
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC25593av.b mo104577a(@NotNull String className) {
        String str;
        String string;
        Long lM104806a;
        Object obj;
        C35645f0.m144276p(className, "className");
        if (this.f97667f.f97658b != EnumC25602bd.ANDROID) {
            str = className;
            int iM150104I3 = C36680l0.m150104I3(str, '[', 0, false, 6, null);
            if (iM150104I3 != -1) {
                int length = (str.length() - iM150104I3) / 2;
                String strSubstring = str.substring(0, iM150104I3);
                C35645f0.m144275o(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C36670g0.m149940v2("[", length));
                switch (strSubstring.hashCode()) {
                    case -1325958191:
                        if (!strSubstring.equals("double")) {
                            obj = 'L' + strSubstring + ';';
                            break;
                        } else {
                            obj = 'D';
                            break;
                        }
                    case 104431:
                        if (strSubstring.equals("int")) {
                            obj = 'I';
                            break;
                        }
                        break;
                    case 3039496:
                        if (strSubstring.equals("byte")) {
                            obj = 'B';
                            break;
                        }
                        break;
                    case 3052374:
                        if (strSubstring.equals("char")) {
                            obj = 'C';
                            break;
                        }
                        break;
                    case 3327612:
                        if (strSubstring.equals("long")) {
                            obj = 'J';
                            break;
                        }
                        break;
                    case 97526364:
                        if (strSubstring.equals(TypedValues.Custom.S_FLOAT)) {
                            obj = 'F';
                            break;
                        }
                        break;
                    case 109413500:
                        if (strSubstring.equals("short")) {
                            obj = 'S';
                            break;
                        }
                        break;
                }
                sb2.append(obj);
                string = sb2.toString();
            }
            lM104806a = this.f97669h.m104806a(string);
            if (lM104806a != null) {
                return null;
            }
            AbstractC25593av abstractC25593avMo104578a = mo104578a(lM104806a.longValue());
            if (abstractC25593avMo104578a != null) {
                return (AbstractC25593av.b) abstractC25593avMo104578a;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.HeapObject.HeapClass");
        }
        str = className;
        string = str;
        lM104806a = this.f97669h.m104806a(string);
        if (lM104806a != null) {
        }
    }

    @NotNull
    /* renamed from: b */
    public final List<AbstractC25599ba.a.AbstractC42190a.C42191a.C42192a> m104652b(@NotNull AbstractC25638cm.a indexedClass) {
        C35645f0.m144276p(indexedClass, "indexedClass");
        return this.f97669h.f97967d.m104782b(indexedClass);
    }

    /* renamed from: b */
    public final int m104650b(long j11, @NotNull AbstractC25638cm.c indexedObject) {
        int iIntValue;
        int iMo104576a;
        C35645f0.m144276p(indexedObject, "indexedObject");
        AbstractC25599ba.a.AbstractC42190a.c cVar = (AbstractC25599ba.a.AbstractC42190a.c) this.f97664c.m104821a(Long.valueOf(j11));
        if (cVar != null) {
            iIntValue = cVar.f97703a.length;
            iMo104576a = mo104576a();
        } else {
            long jMo104818a = indexedObject.mo104818a() + mo104576a();
            int i11 = EnumC25616br.INT.f97888j;
            iIntValue = ((Number) this.f97668g.m104752a(jMo104818a + i11, i11, e.f97674a)).intValue();
            iMo104576a = mo104576a();
        }
        return iIntValue * iMo104576a;
    }

    /* renamed from: b */
    public final int m104651b(long j11, @NotNull AbstractC25638cm.d indexedObject) {
        int iIntValue;
        int i11;
        C35645f0.m144276p(indexedObject, "indexedObject");
        AbstractC25599ba.a.AbstractC42190a.d dVar = (AbstractC25599ba.a.AbstractC42190a.d) this.f97664c.m104821a(Long.valueOf(j11));
        if (dVar != null) {
            if (dVar instanceof AbstractC25599ba.a.AbstractC42190a.d.C42193a) {
                iIntValue = ((AbstractC25599ba.a.AbstractC42190a.d.C42193a) dVar).f97707a.length;
                i11 = EnumC25616br.BOOLEAN.f97888j;
            } else if (dVar instanceof AbstractC25599ba.a.AbstractC42190a.d.c) {
                iIntValue = ((AbstractC25599ba.a.AbstractC42190a.d.c) dVar).f97713a.length;
                i11 = EnumC25616br.CHAR.f97888j;
            } else if (dVar instanceof AbstractC25599ba.a.AbstractC42190a.d.e) {
                iIntValue = ((AbstractC25599ba.a.AbstractC42190a.d.e) dVar).f97719a.length;
                i11 = EnumC25616br.FLOAT.f97888j;
            } else if (dVar instanceof AbstractC25599ba.a.AbstractC42190a.d.C42194d) {
                iIntValue = ((AbstractC25599ba.a.AbstractC42190a.d.C42194d) dVar).f97716a.length;
                i11 = EnumC25616br.DOUBLE.f97888j;
            } else if (dVar instanceof AbstractC25599ba.a.AbstractC42190a.d.b) {
                iIntValue = ((AbstractC25599ba.a.AbstractC42190a.d.b) dVar).f97710a.length;
                i11 = EnumC25616br.BYTE.f97888j;
            } else if (dVar instanceof AbstractC25599ba.a.AbstractC42190a.d.h) {
                iIntValue = ((AbstractC25599ba.a.AbstractC42190a.d.h) dVar).f97728a.length;
                i11 = EnumC25616br.SHORT.f97888j;
            } else if (dVar instanceof AbstractC25599ba.a.AbstractC42190a.d.f) {
                iIntValue = ((AbstractC25599ba.a.AbstractC42190a.d.f) dVar).f97722a.length;
                i11 = EnumC25616br.INT.f97888j;
            } else if (dVar instanceof AbstractC25599ba.a.AbstractC42190a.d.g) {
                iIntValue = ((AbstractC25599ba.a.AbstractC42190a.d.g) dVar).f97725a.length;
                i11 = EnumC25616br.LONG.f97888j;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            long jMo104818a = indexedObject.mo104818a() + mo104576a();
            int i12 = EnumC25616br.INT.f97888j;
            iIntValue = ((Number) this.f97668g.m104752a(jMo104818a + i12, i12, h.f97677a)).intValue();
            i11 = indexedObject.m104820c().f97888j;
        }
        return iIntValue * i11;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC25599ba.a.AbstractC42190a.C42191a.b> m104649a(@NotNull AbstractC25638cm.a indexedClass) {
        C35645f0.m144276p(indexedClass, "indexedClass");
        return this.f97669h.f97967d.m104781a(indexedClass);
    }

    @NotNull
    /* renamed from: a */
    public final String m104647a(long j11, @NotNull AbstractC25599ba.a.AbstractC42190a.C42191a.C42192a fieldRecord) {
        C35645f0.m144276p(fieldRecord, "fieldRecord");
        return this.f97669h.m104808a(j11, fieldRecord.f97694a);
    }

    @NotNull
    /* renamed from: a */
    public final String m104648a(long j11, @NotNull AbstractC25599ba.a.AbstractC42190a.C42191a.b fieldRecord) {
        C35645f0.m144276p(fieldRecord, "fieldRecord");
        return this.f97669h.m104808a(j11, fieldRecord.f97696a);
    }

    @NotNull
    /* renamed from: a */
    public final C25634ci m104646a(@NotNull AbstractC25599ba.a.AbstractC42190a.b record) {
        C35645f0.m144276p(record, "record");
        return new C25634ci(record, mo104576a());
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC25599ba.a.AbstractC42190a.c m104644a(long j11, @NotNull AbstractC25638cm.c indexedObject) {
        C35645f0.m144276p(indexedObject, "indexedObject");
        return (AbstractC25599ba.a.AbstractC42190a.c) m104641a(j11, indexedObject, f.f97675a);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC25599ba.a.AbstractC42190a.d m104645a(long j11, @NotNull AbstractC25638cm.d indexedObject) {
        C35645f0.m144276p(indexedObject, "indexedObject");
        return (AbstractC25599ba.a.AbstractC42190a.d) m104641a(j11, indexedObject, i.f97678a);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC25599ba.a.AbstractC42190a.C42191a m104642a(long j11, @NotNull AbstractC25638cm.a indexedObject) {
        C35645f0.m144276p(indexedObject, "indexedObject");
        AbstractC25599ba.a.AbstractC42190a.C42191a c42191a = this.f97666e.get(Long.valueOf(j11));
        if (c42191a != null) {
            return c42191a;
        }
        AbstractC25599ba.a.AbstractC42190a.C42191a c42191a2 = (AbstractC25599ba.a.AbstractC42190a.C42191a) m104641a(j11, indexedObject, c.f97672a);
        this.f97666e.put(Long.valueOf(j11), c42191a2);
        return c42191a2;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC25599ba.a.AbstractC42190a.b m104643a(long j11, @NotNull AbstractC25638cm.b indexedObject) {
        C35645f0.m144276p(indexedObject, "indexedObject");
        return (AbstractC25599ba.a.AbstractC42190a.b) m104641a(j11, indexedObject, d.f97673a);
    }

    /* renamed from: a */
    private final <T extends AbstractC25599ba.a.AbstractC42190a> T m104641a(long j11, AbstractC25638cm abstractC25638cm, InterfaceC39210l<? super C25600bb, ? extends T> interfaceC39210l) {
        T t11 = (T) this.f97664c.m104821a(Long.valueOf(j11));
        if (t11 != null) {
            return t11;
        }
        T t12 = (T) this.f97668g.m104752a(abstractC25638cm.mo104818a(), abstractC25638cm.mo104819b(), new g(interfaceC39210l));
        this.f97664c.m104822a(Long.valueOf(j11), t12);
        return t12;
    }

    /* renamed from: a */
    private final AbstractC25593av m104640a(int i11, AbstractC25638cm abstractC25638cm, long j11) {
        if (abstractC25638cm instanceof AbstractC25638cm.a) {
            return new AbstractC25593av.b(this, (AbstractC25638cm.a) abstractC25638cm, j11, i11);
        }
        if (abstractC25638cm instanceof AbstractC25638cm.b) {
            return new AbstractC25593av.c(this, (AbstractC25638cm.b) abstractC25638cm, j11, i11);
        }
        if (abstractC25638cm instanceof AbstractC25638cm.c) {
            return new AbstractC25593av.d(this, (AbstractC25638cm.c) abstractC25638cm, j11, i11);
        }
        if (abstractC25638cm instanceof AbstractC25638cm.d) {
            return new AbstractC25593av.e(this, (AbstractC25638cm.d) abstractC25638cm, j11, i11);
        }
        throw new NoWhenBranchMatchedException();
    }
}
