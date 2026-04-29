package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.NoSuchElementException;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36235m extends AbstractC36226d {

    /* renamed from: c */
    public final byte[] f135486c;

    /* renamed from: d */
    public int f135487d = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.m$b */
    public class b implements AbstractC36226d.a {

        /* renamed from: a */
        public int f135488a;

        /* renamed from: b */
        public final int f135489b;

        public b() {
            this.f135488a = 0;
            this.f135489b = C36235m.this.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d.a
        /* renamed from: g */
        public byte mo147499g() {
            try {
                byte[] bArr = C36235m.this.f135486c;
                int i11 = this.f135488a;
                this.f135488a = i11 + 1;
                return bArr[i11];
            } catch (ArrayIndexOutOfBoundsException e11) {
                throw new NoSuchElementException(e11.getMessage());
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f135488a < this.f135489b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(mo147499g());
        }
    }

    /* renamed from: G */
    public static int m147620G(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = i12; i14 < i12 + i13; i14++) {
            i11 = (i11 * 31) + bArr[i14];
        }
        return i11;
    }

    /* renamed from: F */
    public int mo147495F() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC36226d) || size() != ((AbstractC36226d) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof C36235m) {
            return m147621E((C36235m) obj, 0, size());
        }
        if (obj instanceof C36240r) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
        sb2.append("Has a new type of ByteString been created? Found ");
        sb2.append(strValueOf);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: l */
    public int mo147510l() {
        return 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: m */
    public boolean mo147511m() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: B */
    public void mo147507B(OutputStream outputStream, int i11, int i12) throws IOException {
        outputStream.write(this.f135486c, mo147495F() + i11, i12);
    }

    /* renamed from: C */
    public byte mo147494C(int i11) {
        return this.f135486c[i11];
    }

    public int hashCode() {
        int iMo147514t = this.f135487d;
        if (iMo147514t == 0) {
            int size = size();
            iMo147514t = mo147514t(size, 0, size);
            if (iMo147514t == 0) {
                iMo147514t = 1;
            }
            this.f135487d = iMo147514t;
        }
        return iMo147514t;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: k */
    public void mo147496k(byte[] bArr, int i11, int i12, int i13) {
        System.arraycopy(this.f135486c, i11, bArr, i12, i13);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d, java.lang.Iterable
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC36226d.a iterator() {
        return new b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    public int size() {
        return this.f135486c.length;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: t */
    public int mo147514t(int i11, int i12, int i13) {
        return m147620G(i11, this.f135486c, mo147495F() + i12, i13);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: w */
    public int mo147516w() {
        return this.f135487d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: y */
    public String mo147518y(String str) throws UnsupportedEncodingException {
        return new String(this.f135486c, mo147495F(), size(), str);
    }

    public C36235m(byte[] bArr) {
        this.f135486c = bArr;
    }

    /* renamed from: E */
    public boolean m147621E(C36235m c36235m, int i11, int i12) {
        if (i12 <= c36235m.size()) {
            if (i11 + i12 <= c36235m.size()) {
                byte[] bArr = this.f135486c;
                byte[] bArr2 = c36235m.f135486c;
                int iMo147495F = mo147495F() + i12;
                int iMo147495F2 = mo147495F();
                int iMo147495F3 = c36235m.mo147495F() + i11;
                while (iMo147495F2 < iMo147495F) {
                    if (bArr[iMo147495F2] != bArr2[iMo147495F3]) {
                        return false;
                    }
                    iMo147495F2++;
                    iMo147495F3++;
                }
                return true;
            }
            int size = c36235m.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: ");
            sb2.append(i11);
            sb2.append(", ");
            sb2.append(i12);
            sb2.append(", ");
            sb2.append(size);
            throw new IllegalArgumentException(sb2.toString());
        }
        int size2 = size();
        StringBuilder sb3 = new StringBuilder(40);
        sb3.append("Length too large: ");
        sb3.append(i12);
        sb3.append(size2);
        throw new IllegalArgumentException(sb3.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: n */
    public boolean mo147512n() {
        int iMo147495F = mo147495F();
        return C36243u.m147677f(this.f135486c, iMo147495F, size() + iMo147495F);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: r */
    public C36227e mo147513r() {
        return C36227e.m147529h(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: u */
    public int mo147515u(int i11, int i12, int i13) {
        int iMo147495F = mo147495F() + i12;
        return C36243u.m147678g(i11, this.f135486c, iMo147495F, i13 + iMo147495F);
    }
}
