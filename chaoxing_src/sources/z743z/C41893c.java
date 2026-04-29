package z743z;

import java.util.LinkedList;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z743z.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41893c {

    /* renamed from: c */
    public int f152086c;

    /* renamed from: d */
    public long f152087d;

    /* renamed from: e */
    public long f152088e;

    /* renamed from: i */
    public boolean f152092i;

    /* renamed from: j */
    public boolean f152093j;

    /* renamed from: k */
    public long f152094k;

    /* renamed from: a */
    public final LinkedList<b> f152084a = new LinkedList<>();

    /* renamed from: b */
    public final LinkedList<b> f152085b = new LinkedList<>();

    /* renamed from: f */
    public long f152089f = 0;

    /* renamed from: g */
    public long f152090g = 0;

    /* renamed from: h */
    public long f152091h = 0;

    /* renamed from: l */
    public final Object f152095l = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z743z.c$a */
    public static class a<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        public K f152096a;

        /* renamed from: b */
        public V f152097b;

        /* renamed from: b */
        public void mo169418b() {
            this.f152096a = null;
            this.f152097b = null;
        }

        /* renamed from: a */
        public K mo169417a(K k11) {
            this.f152096a = k11;
            return k11;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f152096a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f152097b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            V v12 = this.f152097b;
            this.f152097b = v11;
            return v12;
        }

        public a(K k11, V v11) {
            this.f152096a = k11;
            this.f152097b = v11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z743z.c$b */
    public static class b extends a<byte[], Integer> {
        public b(byte[] bArr, Integer num) {
            super(bArr, num);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [byte[], java.lang.Object] */
        @Override // z743z.C41893c.a
        /* renamed from: a */
        public /* bridge */ /* synthetic */ byte[] mo169417a(byte[] bArr) {
            return super.mo169417a(bArr);
        }

        @Override // z743z.C41893c.a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ void mo169418b() {
            super.mo169418b();
        }

        @Override // z743z.C41893c.a, java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object getKey() {
            return super.getKey();
        }

        @Override // z743z.C41893c.a, java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object getValue() {
            return super.getValue();
        }

        @Override // z743z.C41893c.a, java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object setValue(Object obj) {
            return super.setValue(obj);
        }
    }

    /* renamed from: a */
    public void m169402a() {
        synchronized (this.f152095l) {
            try {
                this.f152090g = 0L;
                this.f152091h = 0L;
                while (!this.f152084a.isEmpty()) {
                    b bVarPop = this.f152084a.pop();
                    if (this.f152092i) {
                        bVarPop.mo169418b();
                    }
                    this.f152085b.add(bVarPop);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public void m169403b(long j11) {
        synchronized (this.f152095l) {
            long j12 = this.f152088e + j11;
            this.f152088e = j12;
            this.f152094k = j12 + (this.f152086c * 2);
        }
    }

    /* renamed from: c */
    public void m169404c(b bVar) {
        synchronized (this.f152095l) {
            if (bVar != null) {
                try {
                    if (this.f152092i) {
                        bVar.mo169418b();
                        this.f152085b.add(bVar);
                    } else if (this.f152089f < this.f152088e && bVar.getKey() != null) {
                        this.f152085b.add(bVar);
                        this.f152089f += ((byte[]) bVar.getKey()).length;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009f A[Catch: all -> 0x0065, TryCatch #0 {all -> 0x0065, blocks: (B:12:0x0012, B:15:0x001c, B:17:0x0020, B:20:0x002c, B:21:0x0064, B:24:0x0068, B:26:0x006c, B:30:0x0079, B:33:0x008d, B:37:0x009f, B:39:0x00a3, B:41:0x00bd, B:43:0x00d9, B:44:0x00de, B:46:0x00e3, B:40:0x00a8, B:34:0x0098, B:47:0x00e8), top: B:53:0x0012 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00e3 -> B:35:0x009c). Please report as a decompilation issue!!! */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m169405d(byte[] bArr, int i11, int i12) throws IllegalArgumentException, NullPointerException, OutOfMemoryError {
        int iIntValue;
        int iMin;
        int i13 = i11 + i12;
        if (bArr == null || bArr.length < i13 || i12 < 0 || (this.f152092i && i11 > 0)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.f152095l) {
            try {
                long j11 = this.f152088e;
                if (0 < j11 && i12 > 0) {
                    if (!this.f152093j && (this.f152091h - this.f152090g) + i12 > j11) {
                        throw new OutOfMemoryError("current start=" + this.f152090g + ", current end=" + this.f152091h + ", data len=" + i12 + ", has over max len=" + this.f152088e);
                    }
                    b bVarPeekLast = !this.f152092i ? this.f152084a.peekLast() : null;
                    if (bVarPeekLast != null && ((byte[]) bVarPeekLast.getKey()).length != ((Integer) bVarPeekLast.getValue()).intValue()) {
                        iIntValue = ((Integer) bVarPeekLast.getValue()).intValue();
                        while (i11 < i13) {
                            if (this.f152092i) {
                                bVarPeekLast.mo169417a(bArr);
                                iMin = i12;
                            } else {
                                iMin = Math.min(i13 - i11, ((byte[]) bVarPeekLast.getKey()).length - iIntValue);
                                System.arraycopy(bArr, i11, bVarPeekLast.getKey(), iIntValue, iMin);
                            }
                            i11 += iMin;
                            bVarPeekLast.setValue(Integer.valueOf(iIntValue + iMin));
                            this.f152091h += iMin;
                            if (!bVarPeekLast.equals(this.f152084a.peekLast())) {
                                this.f152084a.add(bVarPeekLast);
                            }
                            m169416o();
                            if (i11 < i13) {
                                bVarPeekLast = m169408g();
                                iIntValue = 0;
                                while (i11 < i13) {
                                }
                            }
                        }
                    }
                    bVarPeekLast = m169408g();
                    iIntValue = 0;
                    while (i11 < i13) {
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public void m169406e() {
        boolean z11;
        synchronized (this.f152095l) {
            z11 = false;
            while (this.f152087d < this.f152089f && !this.f152085b.isEmpty()) {
                try {
                    this.f152085b.remove();
                    this.f152089f -= this.f152086c;
                    z11 = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (z11) {
            System.gc();
        }
    }

    /* renamed from: f */
    public long m169407f() {
        long size;
        synchronized (this.f152095l) {
            size = this.f152085b.size() * this.f152086c;
        }
        return size;
    }

    /* renamed from: g */
    public final b m169408g() throws OutOfMemoryError {
        int i11;
        byte[] bArr = null;
        b bVarRemove = !this.f152085b.isEmpty() ? this.f152085b.remove() : null;
        if (bVarRemove != null) {
            return bVarRemove;
        }
        if (this.f152092i || !m169414m()) {
            if (this.f152092i) {
                i11 = 0;
            } else {
                i11 = this.f152086c;
                bArr = new byte[i11];
                this.f152089f += i11;
            }
            return new b(bArr, Integer.valueOf(i11));
        }
        throw new OutOfMemoryError("current buffer len=" + this.f152089f + ", has match max len: " + this.f152088e);
    }

    /* renamed from: h */
    public long m169409h() {
        long j11;
        synchronized (this.f152095l) {
            j11 = this.f152091h - this.f152090g;
        }
        return j11;
    }

    /* renamed from: i */
    public int m169410i() {
        int size;
        synchronized (this.f152095l) {
            size = this.f152084a.size();
        }
        return size;
    }

    /* renamed from: j */
    public long m169411j() {
        long j11;
        synchronized (this.f152095l) {
            j11 = this.f152088e;
        }
        return j11;
    }

    /* renamed from: k */
    public final void m169412k() {
        long j11 = this.f152087d;
        if (0 < j11) {
            int i11 = (int) ((j11 / this.f152086c) + 2);
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = this.f152086c;
                this.f152085b.add(new b(new byte[i13], Integer.valueOf(i13)));
                this.f152089f += this.f152086c;
            }
        }
    }

    /* renamed from: l */
    public boolean m169413l() {
        boolean zIsEmpty;
        synchronized (this.f152095l) {
            zIsEmpty = this.f152084a.isEmpty();
        }
        return zIsEmpty;
    }

    /* renamed from: m */
    public final boolean m169414m() {
        return -1 != this.f152088e && this.f152094k <= this.f152089f;
    }

    /* renamed from: n */
    public b m169415n() {
        b bVarPop;
        synchronized (this.f152095l) {
            try {
                if (this.f152084a.isEmpty()) {
                    bVarPop = null;
                } else {
                    bVarPop = this.f152084a.pop();
                    this.f152090g += ((Integer) bVarPop.getValue()).intValue();
                    if (!this.f152092i && bVarPop.getKey() != null) {
                        this.f152089f -= ((byte[]) bVarPop.getKey()).length;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVarPop;
    }

    /* renamed from: o */
    public final void m169416o() throws OutOfMemoryError {
        if (this.f152084a.peek() != null) {
            long jIntValue = this.f152090g + ((Integer) r0.getValue()).intValue();
            if (m169411j() <= this.f152091h - jIntValue) {
                b bVarRemove = this.f152084a.remove();
                if (this.f152092i) {
                    bVarRemove.mo169418b();
                }
                this.f152085b.add(bVarRemove);
                this.f152090g = jIntValue;
            }
        }
    }

    public C41893c(long j11, int i11, long j12, boolean z11, boolean z12) {
        this.f152088e = j11;
        this.f152087d = j12;
        this.f152086c = i11;
        this.f152092i = z11;
        this.f152093j = z12;
        this.f152094k = j11 + (i11 * 2);
        if (!z11) {
            m169412k();
        }
    }
}
