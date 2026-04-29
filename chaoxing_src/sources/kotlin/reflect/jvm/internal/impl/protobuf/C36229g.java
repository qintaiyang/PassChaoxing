package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.C36229g.b;
import kotlin.reflect.jvm.internal.impl.protobuf.C36230h;
import kotlin.reflect.jvm.internal.impl.protobuf.C36231i;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36229g<FieldDescriptorType extends b<FieldDescriptorType>> {

    /* renamed from: d */
    public static final C36229g f135469d = new C36229g(true);

    /* renamed from: b */
    public boolean f135471b;

    /* renamed from: c */
    public boolean f135472c = false;

    /* renamed from: a */
    public final C36241s<FieldDescriptorType, Object> f135470a = C36241s.m147645p(16);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.g$b */
    public interface b<T extends b<T>> extends Comparable<T> {
        /* renamed from: D */
        WireFormat.FieldType mo147466D();

        /* renamed from: E */
        WireFormat.JavaType mo147467E();

        /* renamed from: J */
        InterfaceC36236n.a mo147468J(InterfaceC36236n.a aVar, InterfaceC36236n interfaceC36236n);

        /* renamed from: K */
        boolean mo147469K();

        /* renamed from: S */
        boolean mo147470S();

        int getNumber();
    }

    public C36229g() {
    }

    /* renamed from: k */
    public int m147593k() {
        int iM147578f = 0;
        for (int i11 = 0; i11 < this.f135470a.m147650k(); i11++) {
            Map.Entry<K, Object> entryM147649j = this.f135470a.m147649j(i11);
            iM147578f += m147578f((b) entryM147649j.getKey(), entryM147649j.getValue());
        }
        Iterator it = this.f135470a.m147651l().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM147578f += m147578f((b) entry.getKey(), entry.getValue());
        }
        return iM147578f;
    }

    /* renamed from: n */
    public boolean m147595n() {
        for (int i11 = 0; i11 < this.f135470a.m147650k(); i11++) {
            if (!m147596o(this.f135470a.m147649j(i11))) {
                return false;
            }
        }
        Iterator it = this.f135470a.m147651l().iterator();
        while (it.hasNext()) {
            if (!m147596o((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    public void m147599r(C36229g<FieldDescriptorType> c36229g) {
        for (int i11 = 0; i11 < c36229g.f135470a.m147650k(); i11++) {
            m147600s(c36229g.f135470a.m147649j(i11));
        }
        Iterator it = c36229g.f135470a.m147651l().iterator();
        while (it.hasNext()) {
            m147600s((Map.Entry) it.next());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135473a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f135474b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f135474b = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f135474b[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f135474b[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f135474b[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f135474b[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f135474b[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f135474b[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f135474b[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f135474b[WireFormat.FieldType.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f135474b[WireFormat.FieldType.BYTES.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f135474b[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f135474b[WireFormat.FieldType.SFIXED32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f135474b[WireFormat.FieldType.SFIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f135474b[WireFormat.FieldType.SINT32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f135474b[WireFormat.FieldType.SINT64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f135474b[WireFormat.FieldType.GROUP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f135474b[WireFormat.FieldType.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f135474b[WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            f135473a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f135473a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f135473a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f135473a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f135473a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f135473a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f135473a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f135473a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f135473a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* renamed from: e */
    public static int m147577e(WireFormat.FieldType fieldType, Object obj) {
        switch (a.f135474b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.m147395g(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.m147401m(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.m147405q(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.m147385F(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.m147404p(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.m147399k(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m147398j(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.m147390b(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.m147382C((String) obj);
            case 10:
                return obj instanceof AbstractC36226d ? CodedOutputStream.m147393e((AbstractC36226d) obj) : CodedOutputStream.m147391c((byte[]) obj);
            case 11:
                return CodedOutputStream.m147384E(((Integer) obj).intValue());
            case 12:
                return CodedOutputStream.m147412x(((Integer) obj).intValue());
            case 13:
                return CodedOutputStream.m147413y(((Long) obj).longValue());
            case 14:
                return CodedOutputStream.m147414z(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.m147381B(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.m147402n((InterfaceC36236n) obj);
            case 17:
                return obj instanceof C36231i ? CodedOutputStream.m147406r((C36231i) obj) : CodedOutputStream.m147408t((InterfaceC36236n) obj);
            case 18:
                return obj instanceof C36230h.a ? CodedOutputStream.m147397i(((C36230h.a) obj).getNumber()) : CodedOutputStream.m147397i(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* renamed from: g */
    public static <T extends b<T>> C36229g<T> m147579g() {
        return f135469d;
    }

    /* renamed from: l */
    public static int m147580l(WireFormat.FieldType fieldType, boolean z11) {
        if (z11) {
            return 2;
        }
        return fieldType.getWireType();
    }

    /* renamed from: t */
    public static <T extends b<T>> C36229g<T> m147581t() {
        return new C36229g<>();
    }

    /* renamed from: u */
    public static Object m147582u(C36227e c36227e, WireFormat.FieldType fieldType, boolean z11) throws IOException {
        switch (a.f135474b[fieldType.ordinal()]) {
            case 1:
                return Double.valueOf(c36227e.m147557m());
            case 2:
                return Float.valueOf(c36227e.m147561q());
            case 3:
                return Long.valueOf(c36227e.m147564t());
            case 4:
                return Long.valueOf(c36227e.m147541M());
            case 5:
                return Integer.valueOf(c36227e.m147563s());
            case 6:
                return Long.valueOf(c36227e.m147560p());
            case 7:
                return Integer.valueOf(c36227e.m147559o());
            case 8:
                return Boolean.valueOf(c36227e.m147555k());
            case 9:
                return z11 ? c36227e.m147538J() : c36227e.m147537I();
            case 10:
                return c36227e.m147556l();
            case 11:
                return Integer.valueOf(c36227e.m147540L());
            case 12:
                return Integer.valueOf(c36227e.m147533E());
            case 13:
                return Long.valueOf(c36227e.m147534F());
            case 14:
                return Integer.valueOf(c36227e.m147535G());
            case 15:
                return Long.valueOf(c36227e.m147536H());
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* renamed from: x */
    public static void m147584x(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i11, Object obj) throws IOException {
        if (fieldType == WireFormat.FieldType.GROUP) {
            codedOutputStream.m147430Y(i11, (InterfaceC36236n) obj);
        } else {
            codedOutputStream.m147454w0(i11, m147580l(fieldType, false));
            m147585y(codedOutputStream, fieldType, obj);
        }
    }

    /* renamed from: y */
    public static void m147585y(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) throws IOException {
        switch (a.f135474b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.m147423R(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.m147429X(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.m147434c0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.m147457z0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.m147433b0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.m147427V(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.m147426U(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.m147418M(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.m147453v0((String) obj);
                break;
            case 10:
                if (!(obj instanceof AbstractC36226d)) {
                    codedOutputStream.m147419N((byte[]) obj);
                    break;
                } else {
                    codedOutputStream.m147421P((AbstractC36226d) obj);
                    break;
                }
            case 11:
                codedOutputStream.m147456y0(((Integer) obj).intValue());
                break;
            case 12:
                codedOutputStream.m147448q0(((Integer) obj).intValue());
                break;
            case 13:
                codedOutputStream.m147449r0(((Long) obj).longValue());
                break;
            case 14:
                codedOutputStream.m147450s0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.m147452u0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.m147431Z((InterfaceC36236n) obj);
                break;
            case 17:
                codedOutputStream.m147436e0((InterfaceC36236n) obj);
                break;
            case 18:
                if (!(obj instanceof C36230h.a)) {
                    codedOutputStream.m147425T(((Integer) obj).intValue());
                    break;
                } else {
                    codedOutputStream.m147425T(((C36230h.a) obj).getNumber());
                    break;
                }
        }
    }

    /* renamed from: c */
    public final Object m147589c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* renamed from: h */
    public Object m147590h(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f135470a.get(fielddescriptortype);
        return obj instanceof C36231i ? ((C36231i) obj).m147604e() : obj;
    }

    /* renamed from: p */
    public Iterator<Map.Entry<FieldDescriptorType, Object>> m147597p() {
        return this.f135472c ? new C36231i.c(this.f135470a.entrySet().iterator()) : this.f135470a.entrySet().iterator();
    }

    /* renamed from: q */
    public void m147598q() {
        if (this.f135471b) {
            return;
        }
        this.f135470a.mo147654o();
        this.f135471b = true;
    }

    /* renamed from: d */
    public static int m147576d(WireFormat.FieldType fieldType, int i11, Object obj) {
        int iM147383D = CodedOutputStream.m147383D(i11);
        if (fieldType == WireFormat.FieldType.GROUP) {
            iM147383D *= 2;
        }
        return iM147383D + m147577e(fieldType, obj);
    }

    /* renamed from: f */
    public static int m147578f(b<?> bVar, Object obj) {
        WireFormat.FieldType fieldTypeMo147466D = bVar.mo147466D();
        int number = bVar.getNumber();
        if (bVar.mo147469K()) {
            int iM147576d = 0;
            if (bVar.mo147470S()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iM147576d += m147577e(fieldTypeMo147466D, it.next());
                }
                return CodedOutputStream.m147383D(number) + iM147576d + CodedOutputStream.m147410v(iM147576d);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iM147576d += m147576d(fieldTypeMo147466D, number, it2.next());
            }
            return iM147576d;
        }
        return m147576d(fieldTypeMo147466D, number, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m147583w(WireFormat.FieldType fieldType, Object obj) {
        obj.getClass();
        boolean z11 = true;
        boolean z12 = false;
        switch (a.f135473a[fieldType.getJavaType().ordinal()]) {
            case 1:
                z12 = obj instanceof Integer;
                break;
            case 2:
                z12 = obj instanceof Long;
                break;
            case 3:
                z12 = obj instanceof Float;
                break;
            case 4:
                z12 = obj instanceof Double;
                break;
            case 5:
                z12 = obj instanceof Boolean;
                break;
            case 6:
                z12 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof AbstractC36226d) && !(obj instanceof byte[])) {
                    z11 = false;
                }
                z12 = z11;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof C36230h.a)) {
                }
                z12 = z11;
                break;
            case 9:
                if (!(obj instanceof InterfaceC36236n) && !(obj instanceof C36231i)) {
                }
                z12 = z11;
                break;
        }
        if (z12) {
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    /* renamed from: z */
    public static void m147586z(b<?> bVar, Object obj, CodedOutputStream codedOutputStream) throws IOException {
        WireFormat.FieldType fieldTypeMo147466D = bVar.mo147466D();
        int number = bVar.getNumber();
        if (bVar.mo147469K()) {
            List list = (List) obj;
            if (bVar.mo147470S()) {
                codedOutputStream.m147454w0(number, 2);
                Iterator it = list.iterator();
                int iM147577e = 0;
                while (it.hasNext()) {
                    iM147577e += m147577e(fieldTypeMo147466D, it.next());
                }
                codedOutputStream.m147446o0(iM147577e);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    m147585y(codedOutputStream, fieldTypeMo147466D, it2.next());
                }
                return;
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                m147584x(codedOutputStream, fieldTypeMo147466D, number, it3.next());
            }
            return;
        }
        if (obj instanceof C36231i) {
            m147584x(codedOutputStream, fieldTypeMo147466D, number, ((C36231i) obj).m147604e());
        } else {
            m147584x(codedOutputStream, fieldTypeMo147466D, number, obj);
        }
    }

    /* renamed from: a */
    public void m147587a(FieldDescriptorType fielddescriptortype, Object obj) {
        List arrayList;
        if (fielddescriptortype.mo147469K()) {
            m147583w(fielddescriptortype.mo147466D(), obj);
            Object objM147590h = m147590h(fielddescriptortype);
            if (objM147590h == null) {
                arrayList = new ArrayList();
                this.f135470a.put(fielddescriptortype, arrayList);
            } else {
                arrayList = (List) objM147590h;
            }
            arrayList.add(obj);
            return;
        }
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C36229g<FieldDescriptorType> clone() {
        C36229g<FieldDescriptorType> c36229gM147581t = m147581t();
        for (int i11 = 0; i11 < this.f135470a.m147650k(); i11++) {
            Map.Entry<K, Object> entryM147649j = this.f135470a.m147649j(i11);
            c36229gM147581t.m147601v((b) entryM147649j.getKey(), entryM147649j.getValue());
        }
        Iterator it = this.f135470a.m147651l().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c36229gM147581t.m147601v((b) entry.getKey(), entry.getValue());
        }
        c36229gM147581t.f135472c = this.f135472c;
        return c36229gM147581t;
    }

    /* renamed from: i */
    public Object m147591i(FieldDescriptorType fielddescriptortype, int i11) {
        if (fielddescriptortype.mo147469K()) {
            Object objM147590h = m147590h(fielddescriptortype);
            if (objM147590h != null) {
                return ((List) objM147590h).get(i11);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    /* renamed from: j */
    public int m147592j(FieldDescriptorType fielddescriptortype) {
        if (fielddescriptortype.mo147469K()) {
            Object objM147590h = m147590h(fielddescriptortype);
            if (objM147590h == null) {
                return 0;
            }
            return ((List) objM147590h).size();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    /* renamed from: m */
    public boolean m147594m(FieldDescriptorType fielddescriptortype) {
        if (!fielddescriptortype.mo147469K()) {
            if (this.f135470a.get(fielddescriptortype) != null) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
    }

    /* renamed from: o */
    public final boolean m147596o(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.mo147467E() == WireFormat.JavaType.MESSAGE) {
            if (key.mo147469K()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((InterfaceC36236n) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof InterfaceC36236n) {
                    if (!((InterfaceC36236n) value).isInitialized()) {
                        return false;
                    }
                } else {
                    if (value instanceof C36231i) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    /* renamed from: s */
    public final void m147600s(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C36231i) {
            value = ((C36231i) value).m147604e();
        }
        if (key.mo147469K()) {
            Object objM147590h = m147590h(key);
            if (objM147590h == null) {
                objM147590h = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM147590h).add(m147589c(it.next()));
            }
            this.f135470a.put(key, objM147590h);
            return;
        }
        if (key.mo147467E() == WireFormat.JavaType.MESSAGE) {
            Object objM147590h2 = m147590h(key);
            if (objM147590h2 == null) {
                this.f135470a.put(key, m147589c(value));
                return;
            } else {
                this.f135470a.put(key, key.mo147468J(((InterfaceC36236n) objM147590h2).toBuilder(), (InterfaceC36236n) value).build());
                return;
            }
        }
        this.f135470a.put(key, m147589c(value));
    }

    /* renamed from: v */
    public void m147601v(FieldDescriptorType fielddescriptortype, Object obj) {
        if (fielddescriptortype.mo147469K()) {
            if (obj instanceof List) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((List) obj);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m147583w(fielddescriptortype.mo147466D(), it.next());
                }
                obj = arrayList;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        } else {
            m147583w(fielddescriptortype.mo147466D(), obj);
        }
        if (obj instanceof C36231i) {
            this.f135472c = true;
        }
        this.f135470a.put(fielddescriptortype, obj);
    }

    public C36229g(boolean z11) {
        m147598q();
    }
}
