package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36226d implements Iterable<Byte> {

    /* renamed from: a */
    public static final AbstractC36226d f135442a = new C36235m(new byte[0]);

    /* renamed from: b */
    public static final /* synthetic */ boolean f135443b = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d$a */
    public interface a extends Iterator<Byte> {
        /* renamed from: g */
        byte mo147499g();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d$b */
    public static final class b extends OutputStream {

        /* renamed from: f */
        public static final byte[] f135444f = new byte[0];

        /* renamed from: a */
        public final int f135445a;

        /* renamed from: b */
        public final ArrayList<AbstractC36226d> f135446b;

        /* renamed from: c */
        public int f135447c;

        /* renamed from: d */
        public byte[] f135448d;

        /* renamed from: e */
        public int f135449e;

        /* renamed from: h */
        public synchronized int m147523h() {
            return this.f135447c + this.f135449e;
        }

        /* renamed from: i */
        public synchronized AbstractC36226d m147524i() {
            m147522g();
            return AbstractC36226d.m147501d(this.f135446b);
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i11) {
            try {
                if (this.f135449e == this.f135448d.length) {
                    m147521b(1);
                }
                byte[] bArr = this.f135448d;
                int i12 = this.f135449e;
                this.f135449e = i12 + 1;
                bArr[i12] = (byte) i11;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* renamed from: a */
        public final byte[] m147520a(byte[] bArr, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i11));
            return bArr2;
        }

        /* renamed from: b */
        public final void m147521b(int i11) {
            this.f135446b.add(new C36235m(this.f135448d));
            int length = this.f135447c + this.f135448d.length;
            this.f135447c = length;
            this.f135448d = new byte[Math.max(this.f135445a, Math.max(i11, length >>> 1))];
            this.f135449e = 0;
        }

        /* renamed from: g */
        public final void m147522g() {
            int i11 = this.f135449e;
            byte[] bArr = this.f135448d;
            if (i11 >= bArr.length) {
                this.f135446b.add(new C36235m(this.f135448d));
                this.f135448d = f135444f;
            } else if (i11 > 0) {
                this.f135446b.add(new C36235m(m147520a(bArr, i11)));
            }
            this.f135447c += this.f135449e;
            this.f135449e = 0;
        }

        public b(int i11) {
            if (i11 >= 0) {
                this.f135445a = i11;
                this.f135446b = new ArrayList<>();
                this.f135448d = new byte[i11];
                return;
            }
            throw new IllegalArgumentException("Buffer size < 0");
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(m147523h()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i11, int i12) {
            try {
                byte[] bArr2 = this.f135448d;
                int length = bArr2.length;
                int i13 = this.f135449e;
                if (i12 <= length - i13) {
                    System.arraycopy(bArr, i11, bArr2, i13, i12);
                    this.f135449e += i12;
                } else {
                    int length2 = bArr2.length - i13;
                    System.arraycopy(bArr, i11, bArr2, i13, length2);
                    int i14 = i12 - length2;
                    m147521b(i14);
                    System.arraycopy(bArr, i11 + length2, this.f135448d, 0, i14);
                    this.f135449e = i14;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static AbstractC36226d m147500a(Iterator<AbstractC36226d> it, int i11) {
        if (i11 == 1) {
            return it.next();
        }
        int i12 = i11 >>> 1;
        return m147500a(it, i12).m147508c(m147500a(it, i11 - i12));
    }

    /* renamed from: e */
    public static AbstractC36226d m147502e(byte[] bArr) {
        return m147503f(bArr, 0, bArr.length);
    }

    /* renamed from: B */
    public abstract void mo147507B(OutputStream outputStream, int i11, int i12) throws IOException;

    /* renamed from: k */
    public abstract void mo147496k(byte[] bArr, int i11, int i12, int i13);

    /* renamed from: l */
    public abstract int mo147510l();

    /* renamed from: m */
    public abstract boolean mo147511m();

    /* renamed from: n */
    public abstract boolean mo147512n();

    @Override // java.lang.Iterable
    /* renamed from: o */
    public abstract a iterator();

    /* renamed from: r */
    public abstract C36227e mo147513r();

    public abstract int size();

    /* renamed from: t */
    public abstract int mo147514t(int i11, int i12, int i13);

    /* renamed from: u */
    public abstract int mo147515u(int i11, int i12, int i13);

    /* renamed from: w */
    public abstract int mo147516w();

    /* renamed from: y */
    public abstract String mo147518y(String str) throws UnsupportedEncodingException;

    /* renamed from: d */
    public static AbstractC36226d m147501d(Iterable<AbstractC36226d> iterable) {
        Collection arrayList;
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            arrayList = new ArrayList();
            Iterator<AbstractC36226d> it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return arrayList.isEmpty() ? f135442a : m147500a(arrayList.iterator(), arrayList.size());
    }

    /* renamed from: f */
    public static AbstractC36226d m147503f(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        return new C36235m(bArr2);
    }

    /* renamed from: h */
    public static AbstractC36226d m147504h(String str) {
        try {
            return new C36235m(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException("UTF-8 not supported?", e11);
        }
    }

    /* renamed from: s */
    public static b m147505s() {
        return new b(128);
    }

    /* renamed from: A */
    public void m147506A(OutputStream outputStream, int i11, int i12) throws IOException {
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i11);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i12 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i12);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i13 = i11 + i12;
        if (i13 <= size()) {
            if (i12 > 0) {
                mo147507B(outputStream, i11, i12);
            }
        } else {
            StringBuilder sb4 = new StringBuilder(39);
            sb4.append("Source end offset exceeded: ");
            sb4.append(i13);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
    }

    /* renamed from: i */
    public void m147509i(byte[] bArr, int i11, int i12, int i13) {
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i11);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i12 < 0) {
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Target offset < 0: ");
            sb3.append(i12);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        if (i13 < 0) {
            StringBuilder sb4 = new StringBuilder(23);
            sb4.append("Length < 0: ");
            sb4.append(i13);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i14 = i11 + i13;
        if (i14 > size()) {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Source end offset < 0: ");
            sb5.append(i14);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
        int i15 = i12 + i13;
        if (i15 <= bArr.length) {
            if (i13 > 0) {
                mo147496k(bArr, i11, i12, i13);
            }
        } else {
            StringBuilder sb6 = new StringBuilder(34);
            sb6.append("Target end offset < 0: ");
            sb6.append(i15);
            throw new IndexOutOfBoundsException(sb6.toString());
        }
    }

    /* renamed from: z */
    public String m147519z() {
        try {
            return mo147518y("UTF-8");
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException("UTF-8 not supported?", e11);
        }
    }

    /* renamed from: c */
    public AbstractC36226d m147508c(AbstractC36226d abstractC36226d) {
        int size = size();
        int size2 = abstractC36226d.size();
        if (size + size2 < 2147483647L) {
            return C36240r.m147626G(this, abstractC36226d);
        }
        StringBuilder sb2 = new StringBuilder(53);
        sb2.append("ByteString would be too long: ");
        sb2.append(size);
        sb2.append("+");
        sb2.append(size2);
        throw new IllegalArgumentException(sb2.toString());
    }

    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    /* renamed from: x */
    public byte[] m147517x() {
        int size = size();
        if (size == 0) {
            return C36230h.f135475a;
        }
        byte[] bArr = new byte[size];
        mo147496k(bArr, 0, 0, size);
        return bArr;
    }
}
