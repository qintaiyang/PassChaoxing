package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36240r extends AbstractC36226d {

    /* renamed from: i */
    public static final int[] f135491i;

    /* renamed from: c */
    public final int f135492c;

    /* renamed from: d */
    public final AbstractC36226d f135493d;

    /* renamed from: e */
    public final AbstractC36226d f135494e;

    /* renamed from: f */
    public final int f135495f;

    /* renamed from: g */
    public final int f135496g;

    /* renamed from: h */
    public int f135497h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.r$c */
    public static class c implements Iterator<C36235m> {

        /* renamed from: a */
        public final Stack<C36240r> f135499a;

        /* renamed from: b */
        public C36235m f135500b;

        public c(AbstractC36226d abstractC36226d) {
            this.f135499a = new Stack<>();
            this.f135500b = m147634a(abstractC36226d);
        }

        /* renamed from: a */
        public final C36235m m147634a(AbstractC36226d abstractC36226d) {
            while (abstractC36226d instanceof C36240r) {
                C36240r c36240r = (C36240r) abstractC36226d;
                this.f135499a.push(c36240r);
                abstractC36226d = c36240r.f135493d;
            }
            return (C36235m) abstractC36226d;
        }

        /* renamed from: b */
        public final C36235m m147635b() {
            while (!this.f135499a.isEmpty()) {
                C36235m c36235mM147634a = m147634a(this.f135499a.pop().f135494e);
                if (!c36235mM147634a.isEmpty()) {
                    return c36235mM147634a;
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C36235m next() {
            C36235m c36235m = this.f135500b;
            if (c36235m == null) {
                throw new NoSuchElementException();
            }
            this.f135500b = m147635b();
            return c36235m;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f135500b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.r$d */
    public class d implements AbstractC36226d.a {

        /* renamed from: a */
        public final c f135501a;

        /* renamed from: b */
        public AbstractC36226d.a f135502b;

        /* renamed from: c */
        public int f135503c;

        public d() {
            c cVar = new c(C36240r.this);
            this.f135501a = cVar;
            this.f135502b = cVar.next().iterator();
            this.f135503c = C36240r.this.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d.a
        /* renamed from: g */
        public byte mo147499g() {
            if (!this.f135502b.hasNext()) {
                this.f135502b = this.f135501a.next().iterator();
            }
            this.f135503c--;
            return this.f135502b.mo147499g();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f135503c > 0;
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.r$e */
    public class e extends InputStream {

        /* renamed from: a */
        public c f135505a;

        /* renamed from: b */
        public C36235m f135506b;

        /* renamed from: c */
        public int f135507c;

        /* renamed from: d */
        public int f135508d;

        /* renamed from: e */
        public int f135509e;

        /* renamed from: f */
        public int f135510f;

        /* renamed from: i */
        public final int m147640i(byte[] bArr, int i11, int i12) {
            int i13 = i12;
            while (true) {
                if (i13 <= 0) {
                    break;
                }
                m147638g();
                if (this.f135506b != null) {
                    int iMin = Math.min(this.f135507c - this.f135508d, i13);
                    if (bArr != null) {
                        this.f135506b.m147509i(bArr, this.f135508d, i11, iMin);
                        i11 += iMin;
                    }
                    this.f135508d += iMin;
                    i13 -= iMin;
                } else if (i13 == i12) {
                    return -1;
                }
            }
            return i12 - i13;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) {
            bArr.getClass();
            if (i11 < 0 || i12 < 0 || i12 > bArr.length - i11) {
                throw new IndexOutOfBoundsException();
            }
            return m147640i(bArr, i11, i12);
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            m147639h();
            m147640i(null, 0, this.f135510f);
        }

        public e() {
            m147639h();
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return C36240r.this.size() - (this.f135509e + this.f135508d);
        }

        /* renamed from: g */
        public final void m147638g() {
            if (this.f135506b != null) {
                int i11 = this.f135508d;
                int i12 = this.f135507c;
                if (i11 == i12) {
                    this.f135509e += i12;
                    this.f135508d = 0;
                    if (!this.f135505a.hasNext()) {
                        this.f135506b = null;
                        this.f135507c = 0;
                    } else {
                        C36235m next = this.f135505a.next();
                        this.f135506b = next;
                        this.f135507c = next.size();
                    }
                }
            }
        }

        /* renamed from: h */
        public final void m147639h() {
            c cVar = new c(C36240r.this);
            this.f135505a = cVar;
            C36235m next = cVar.next();
            this.f135506b = next;
            this.f135507c = next.size();
            this.f135508d = 0;
            this.f135509e = 0;
        }

        @Override // java.io.InputStream
        public void mark(int i11) {
            this.f135510f = this.f135509e + this.f135508d;
        }

        @Override // java.io.InputStream
        public long skip(long j11) {
            if (j11 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j11 > 2147483647L) {
                j11 = 2147483647L;
            }
            return m147640i(null, 0, (int) j11);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            m147638g();
            C36235m c36235m = this.f135506b;
            if (c36235m == null) {
                return -1;
            }
            int i11 = this.f135508d;
            this.f135508d = i11 + 1;
            return c36235m.mo147494C(i11) & 255;
        }
    }

    public boolean equals(Object obj) {
        int iMo147516w;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC36226d)) {
            return false;
        }
        AbstractC36226d abstractC36226d = (AbstractC36226d) obj;
        if (this.f135492c != abstractC36226d.size()) {
            return false;
        }
        if (this.f135492c == 0) {
            return true;
        }
        if (this.f135497h == 0 || (iMo147516w = abstractC36226d.mo147516w()) == 0 || this.f135497h == iMo147516w) {
            return m147628I(abstractC36226d);
        }
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.r$b */
    public static class b {

        /* renamed from: a */
        public final Stack<AbstractC36226d> f135498a;

        public b() {
            this.f135498a = new Stack<>();
        }

        /* renamed from: b */
        public final AbstractC36226d m147630b(AbstractC36226d abstractC36226d, AbstractC36226d abstractC36226d2) {
            m147631c(abstractC36226d);
            m147631c(abstractC36226d2);
            AbstractC36226d abstractC36226dPop = this.f135498a.pop();
            while (!this.f135498a.isEmpty()) {
                abstractC36226dPop = new C36240r(this.f135498a.pop(), abstractC36226dPop);
            }
            return abstractC36226dPop;
        }

        /* renamed from: c */
        public final void m147631c(AbstractC36226d abstractC36226d) {
            if (abstractC36226d.mo147511m()) {
                m147633e(abstractC36226d);
                return;
            }
            if (abstractC36226d instanceof C36240r) {
                C36240r c36240r = (C36240r) abstractC36226d;
                m147631c(c36240r.f135493d);
                m147631c(c36240r.f135494e);
            } else {
                String strValueOf = String.valueOf(abstractC36226d.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
                sb2.append("Has a new type of ByteString been created? Found ");
                sb2.append(strValueOf);
                throw new IllegalArgumentException(sb2.toString());
            }
        }

        /* renamed from: d */
        public final int m147632d(int i11) {
            int iBinarySearch = Arrays.binarySearch(C36240r.f135491i, i11);
            if (iBinarySearch < 0) {
                return (-(iBinarySearch + 1)) - 1;
            }
            return iBinarySearch;
        }

        /* renamed from: e */
        public final void m147633e(AbstractC36226d abstractC36226d) {
            int iM147632d = m147632d(abstractC36226d.size());
            int i11 = C36240r.f135491i[iM147632d + 1];
            if (!this.f135498a.isEmpty() && this.f135498a.peek().size() < i11) {
                int i12 = C36240r.f135491i[iM147632d];
                AbstractC36226d abstractC36226dPop = this.f135498a.pop();
                while (true) {
                    if (this.f135498a.isEmpty() || this.f135498a.peek().size() >= i12) {
                        break;
                    } else {
                        abstractC36226dPop = new C36240r(this.f135498a.pop(), abstractC36226dPop);
                    }
                }
                C36240r c36240r = new C36240r(abstractC36226dPop, abstractC36226d);
                while (!this.f135498a.isEmpty()) {
                    if (this.f135498a.peek().size() >= C36240r.f135491i[m147632d(c36240r.size()) + 1]) {
                        break;
                    } else {
                        c36240r = new C36240r(this.f135498a.pop(), c36240r);
                    }
                }
                this.f135498a.push(c36240r);
                return;
            }
            this.f135498a.push(abstractC36226d);
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        int i12 = 1;
        while (i11 > 0) {
            arrayList.add(Integer.valueOf(i11));
            int i13 = i12 + i11;
            i12 = i11;
            i11 = i13;
        }
        arrayList.add(Integer.MAX_VALUE);
        f135491i = new int[arrayList.size()];
        int i14 = 0;
        while (true) {
            int[] iArr = f135491i;
            if (i14 >= iArr.length) {
                return;
            }
            iArr[i14] = ((Integer) arrayList.get(i14)).intValue();
            i14++;
        }
    }

    public C36240r(AbstractC36226d abstractC36226d, AbstractC36226d abstractC36226d2) {
        this.f135497h = 0;
        this.f135493d = abstractC36226d;
        this.f135494e = abstractC36226d2;
        int size = abstractC36226d.size();
        this.f135495f = size;
        this.f135492c = size + abstractC36226d2.size();
        this.f135496g = Math.max(abstractC36226d.mo147510l(), abstractC36226d2.mo147510l()) + 1;
    }

    /* renamed from: G */
    public static AbstractC36226d m147626G(AbstractC36226d abstractC36226d, AbstractC36226d abstractC36226d2) {
        C36240r c36240r = abstractC36226d instanceof C36240r ? (C36240r) abstractC36226d : null;
        if (abstractC36226d2.size() == 0) {
            return abstractC36226d;
        }
        if (abstractC36226d.size() == 0) {
            return abstractC36226d2;
        }
        int size = abstractC36226d.size() + abstractC36226d2.size();
        if (size < 128) {
            return m147627H(abstractC36226d, abstractC36226d2);
        }
        if (c36240r != null && c36240r.f135494e.size() + abstractC36226d2.size() < 128) {
            return new C36240r(c36240r.f135493d, m147627H(c36240r.f135494e, abstractC36226d2));
        }
        if (c36240r == null || c36240r.f135493d.mo147510l() <= c36240r.f135494e.mo147510l() || c36240r.mo147510l() <= abstractC36226d2.mo147510l()) {
            return size >= f135491i[Math.max(abstractC36226d.mo147510l(), abstractC36226d2.mo147510l()) + 1] ? new C36240r(abstractC36226d, abstractC36226d2) : new b().m147630b(abstractC36226d, abstractC36226d2);
        }
        return new C36240r(c36240r.f135493d, new C36240r(c36240r.f135494e, abstractC36226d2));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: B */
    public void mo147507B(OutputStream outputStream, int i11, int i12) throws IOException {
        int i13 = i11 + i12;
        int i14 = this.f135495f;
        if (i13 <= i14) {
            this.f135493d.mo147507B(outputStream, i11, i12);
        } else {
            if (i11 >= i14) {
                this.f135494e.mo147507B(outputStream, i11 - i14, i12);
                return;
            }
            int i15 = i14 - i11;
            this.f135493d.mo147507B(outputStream, i11, i15);
            this.f135494e.mo147507B(outputStream, 0, i12 - i15);
        }
    }

    /* renamed from: I */
    public final boolean m147628I(AbstractC36226d abstractC36226d) {
        c cVar = new c(this);
        C36235m next = cVar.next();
        c cVar2 = new c(abstractC36226d);
        C36235m next2 = cVar2.next();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int size = next.size() - i11;
            int size2 = next2.size() - i12;
            int iMin = Math.min(size, size2);
            if (!(i11 == 0 ? next.m147621E(next2, i12, iMin) : next2.m147621E(next, i11, iMin))) {
                return false;
            }
            i13 += iMin;
            int i14 = this.f135492c;
            if (i13 >= i14) {
                if (i13 == i14) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                next = cVar.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
            if (iMin == size2) {
                next2 = cVar2.next();
                i12 = 0;
            } else {
                i12 += iMin;
            }
        }
    }

    public int hashCode() {
        int iMo147514t = this.f135497h;
        if (iMo147514t == 0) {
            int i11 = this.f135492c;
            iMo147514t = mo147514t(i11, 0, i11);
            if (iMo147514t == 0) {
                iMo147514t = 1;
            }
            this.f135497h = iMo147514t;
        }
        return iMo147514t;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: k */
    public void mo147496k(byte[] bArr, int i11, int i12, int i13) {
        int i14 = i11 + i13;
        int i15 = this.f135495f;
        if (i14 <= i15) {
            this.f135493d.mo147496k(bArr, i11, i12, i13);
        } else {
            if (i11 >= i15) {
                this.f135494e.mo147496k(bArr, i11 - i15, i12, i13);
                return;
            }
            int i16 = i15 - i11;
            this.f135493d.mo147496k(bArr, i11, i12, i16);
            this.f135494e.mo147496k(bArr, 0, i12 + i16, i13 - i16);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: l */
    public int mo147510l() {
        return this.f135496g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: m */
    public boolean mo147511m() {
        return this.f135492c >= f135491i[this.f135496g];
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: n */
    public boolean mo147512n() {
        int iMo147515u = this.f135493d.mo147515u(0, 0, this.f135495f);
        AbstractC36226d abstractC36226d = this.f135494e;
        return abstractC36226d.mo147515u(iMo147515u, 0, abstractC36226d.size()) == 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d, java.lang.Iterable
    /* renamed from: o */
    public AbstractC36226d.a iterator() {
        return new d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: r */
    public C36227e mo147513r() {
        return C36227e.m147528g(new e());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    public int size() {
        return this.f135492c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: t */
    public int mo147514t(int i11, int i12, int i13) {
        int i14 = i12 + i13;
        int i15 = this.f135495f;
        if (i14 <= i15) {
            return this.f135493d.mo147514t(i11, i12, i13);
        }
        if (i12 >= i15) {
            return this.f135494e.mo147514t(i11, i12 - i15, i13);
        }
        int i16 = i15 - i12;
        return this.f135494e.mo147514t(this.f135493d.mo147514t(i11, i12, i16), 0, i13 - i16);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: u */
    public int mo147515u(int i11, int i12, int i13) {
        int i14 = i12 + i13;
        int i15 = this.f135495f;
        if (i14 <= i15) {
            return this.f135493d.mo147515u(i11, i12, i13);
        }
        if (i12 >= i15) {
            return this.f135494e.mo147515u(i11, i12 - i15, i13);
        }
        int i16 = i15 - i12;
        return this.f135494e.mo147515u(this.f135493d.mo147515u(i11, i12, i16), 0, i13 - i16);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: w */
    public int mo147516w() {
        return this.f135497h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: y */
    public String mo147518y(String str) throws UnsupportedEncodingException {
        return new String(m147517x(), str);
    }

    /* renamed from: H */
    public static C36235m m147627H(AbstractC36226d abstractC36226d, AbstractC36226d abstractC36226d2) {
        int size = abstractC36226d.size();
        int size2 = abstractC36226d2.size();
        byte[] bArr = new byte[size + size2];
        abstractC36226d.m147509i(bArr, 0, 0, size);
        abstractC36226d2.m147509i(bArr, 0, size, size2);
        return new C36235m(bArr);
    }
}
