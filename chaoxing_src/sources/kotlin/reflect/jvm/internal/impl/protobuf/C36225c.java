package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.NoSuchElementException;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36225c extends C36235m {

    /* renamed from: e */
    public final int f135437e;

    /* renamed from: f */
    public final int f135438f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.c$b */
    public class b implements AbstractC36226d.a {

        /* renamed from: a */
        public int f135439a;

        /* renamed from: b */
        public final int f135440b;

        public b() {
            int iMo147495F = C36225c.this.mo147495F();
            this.f135439a = iMo147495F;
            this.f135440b = iMo147495F + C36225c.this.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d.a
        /* renamed from: g */
        public byte mo147499g() {
            int i11 = this.f135439a;
            if (i11 >= this.f135440b) {
                throw new NoSuchElementException();
            }
            byte[] bArr = C36225c.this.f135486c;
            this.f135439a = i11 + 1;
            return bArr[i11];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f135439a < this.f135440b;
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

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36235m
    /* renamed from: C */
    public byte mo147494C(int i11) {
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(28);
            sb2.append("Index too small: ");
            sb2.append(i11);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < size()) {
            return this.f135486c[this.f135437e + i11];
        }
        int size = size();
        StringBuilder sb3 = new StringBuilder(41);
        sb3.append("Index too large: ");
        sb3.append(i11);
        sb3.append(", ");
        sb3.append(size);
        throw new ArrayIndexOutOfBoundsException(sb3.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36235m
    /* renamed from: F */
    public int mo147495F() {
        return this.f135437e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36235m, kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    /* renamed from: k */
    public void mo147496k(byte[] bArr, int i11, int i12, int i13) {
        System.arraycopy(this.f135486c, mo147495F() + i11, bArr, i12, i13);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36235m, kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d, java.lang.Iterable
    /* renamed from: o */
    public AbstractC36226d.a iterator() {
        return new b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36235m, kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d
    public int size() {
        return this.f135438f;
    }

    public C36225c(byte[] bArr, int i11, int i12) {
        super(bArr);
        if (i11 >= 0) {
            if (i12 >= 0) {
                if (i11 + i12 <= bArr.length) {
                    this.f135437e = i11;
                    this.f135438f = i12;
                    return;
                }
                StringBuilder sb2 = new StringBuilder(48);
                sb2.append("Offset+Length too large: ");
                sb2.append(i11);
                sb2.append("+");
                sb2.append(i12);
                throw new IllegalArgumentException(sb2.toString());
            }
            StringBuilder sb3 = new StringBuilder(29);
            sb3.append("Length too small: ");
            sb3.append(i11);
            throw new IllegalArgumentException(sb3.toString());
        }
        StringBuilder sb4 = new StringBuilder(29);
        sb4.append("Offset too small: ");
        sb4.append(i11);
        throw new IllegalArgumentException(sb4.toString());
    }
}
