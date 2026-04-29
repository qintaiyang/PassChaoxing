package z743z;

import java.util.LinkedList;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z743z.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7920c {

    /* renamed from: c */
    public int f24794c;

    /* renamed from: d */
    public long f24795d;

    /* renamed from: e */
    public long f24796e;

    /* renamed from: i */
    public boolean f24800i;

    /* renamed from: j */
    public boolean f24801j;

    /* renamed from: k */
    public long f24802k;

    /* renamed from: a */
    public final LinkedList<b> f24792a = new LinkedList<>();

    /* renamed from: b */
    public final LinkedList<b> f24793b = new LinkedList<>();

    /* renamed from: f */
    public long f24797f = 0;

    /* renamed from: g */
    public long f24798g = 0;

    /* renamed from: h */
    public long f24799h = 0;

    /* renamed from: l */
    public final Object f24803l = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z743z.c$a */
    public static class a<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        public K f24804a;

        /* renamed from: b */
        public V f24805b;

        /* renamed from: b */
        public void mo26255b() {
            this.f24804a = null;
            this.f24805b = null;
        }

        /* renamed from: a */
        public K mo26254a(K k9) {
            this.f24804a = k9;
            return k9;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f24804a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f24805b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v9) {
            V v10 = this.f24805b;
            this.f24805b = v9;
            return v10;
        }

        public a(K k9, V v9) {
            this.f24804a = k9;
            this.f24805b = v9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z743z.c$b */
    public static class b extends a<byte[], Integer> {
        public b(byte[] bArr, Integer num) {
            super(bArr, num);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [byte[], java.lang.Object] */
        @Override // z743z.C7920c.a
        /* renamed from: a */
        public /* bridge */ /* synthetic */ byte[] mo26254a(byte[] bArr) {
            return super.mo26254a(bArr);
        }

        @Override // z743z.C7920c.a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ void mo26255b() {
            super.mo26255b();
        }

        @Override // z743z.C7920c.a, java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object getKey() {
            return super.getKey();
        }

        @Override // z743z.C7920c.a, java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object getValue() {
            return super.getValue();
        }

        @Override // z743z.C7920c.a, java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object setValue(Object obj) {
            return super.setValue(obj);
        }
    }

    /* renamed from: a */
    public void m26239a() {
        synchronized (this.f24803l) {
            try {
                this.f24798g = 0L;
                this.f24799h = 0L;
                while (!this.f24792a.isEmpty()) {
                    b bVarPop = this.f24792a.pop();
                    if (this.f24800i) {
                        bVarPop.mo26255b();
                    }
                    this.f24793b.add(bVarPop);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public void m26240b(long j9) {
        synchronized (this.f24803l) {
            long j10 = this.f24796e + j9;
            this.f24796e = j10;
            this.f24802k = j10 + (this.f24794c * 2);
        }
    }

    /* renamed from: c */
    public void m26241c(b bVar) {
        synchronized (this.f24803l) {
            if (bVar != null) {
                try {
                    if (this.f24800i) {
                        bVar.mo26255b();
                        this.f24793b.add(bVar);
                    } else if (this.f24797f < this.f24796e && bVar.getKey() != null) {
                        this.f24793b.add(bVar);
                        this.f24797f += ((byte[]) bVar.getKey()).length;
                    }
                } catch (Throwable th) {
                    throw th;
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
    public void m26242d(byte[] bArr, int i9, int i10) throws IllegalArgumentException, NullPointerException, OutOfMemoryError {
        int iIntValue;
        int iMin;
        int i11 = i9 + i10;
        if (bArr == null || bArr.length < i11 || i10 < 0 || (this.f24800i && i9 > 0)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.f24803l) {
            try {
                long j9 = this.f24796e;
                if (0 < j9 && i10 > 0) {
                    if (!this.f24801j && (this.f24799h - this.f24798g) + i10 > j9) {
                        throw new OutOfMemoryError("current start=" + this.f24798g + ", current end=" + this.f24799h + ", data len=" + i10 + ", has over max len=" + this.f24796e);
                    }
                    b bVarPeekLast = !this.f24800i ? this.f24792a.peekLast() : null;
                    if (bVarPeekLast != null && ((byte[]) bVarPeekLast.getKey()).length != ((Integer) bVarPeekLast.getValue()).intValue()) {
                        iIntValue = ((Integer) bVarPeekLast.getValue()).intValue();
                        while (i9 < i11) {
                            if (this.f24800i) {
                                bVarPeekLast.mo26254a(bArr);
                                iMin = i10;
                            } else {
                                iMin = Math.min(i11 - i9, ((byte[]) bVarPeekLast.getKey()).length - iIntValue);
                                System.arraycopy(bArr, i9, bVarPeekLast.getKey(), iIntValue, iMin);
                            }
                            i9 += iMin;
                            bVarPeekLast.setValue(Integer.valueOf(iIntValue + iMin));
                            this.f24799h += iMin;
                            if (!bVarPeekLast.equals(this.f24792a.peekLast())) {
                                this.f24792a.add(bVarPeekLast);
                            }
                            m26253o();
                            if (i9 < i11) {
                                bVarPeekLast = m26245g();
                                iIntValue = 0;
                                while (i9 < i11) {
                                }
                            }
                        }
                    }
                    bVarPeekLast = m26245g();
                    iIntValue = 0;
                    while (i9 < i11) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public void m26243e() {
        boolean z9;
        synchronized (this.f24803l) {
            z9 = false;
            while (this.f24795d < this.f24797f && !this.f24793b.isEmpty()) {
                try {
                    this.f24793b.remove();
                    this.f24797f -= this.f24794c;
                    z9 = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z9) {
            System.gc();
        }
    }

    /* renamed from: f */
    public long m26244f() {
        long size;
        synchronized (this.f24803l) {
            size = this.f24793b.size() * this.f24794c;
        }
        return size;
    }

    /* renamed from: g */
    public final b m26245g() throws OutOfMemoryError {
        int i9;
        byte[] bArr = null;
        b bVarRemove = !this.f24793b.isEmpty() ? this.f24793b.remove() : null;
        if (bVarRemove != null) {
            return bVarRemove;
        }
        if (this.f24800i || !m26251m()) {
            if (this.f24800i) {
                i9 = 0;
            } else {
                i9 = this.f24794c;
                bArr = new byte[i9];
                this.f24797f += i9;
            }
            return new b(bArr, Integer.valueOf(i9));
        }
        throw new OutOfMemoryError("current buffer len=" + this.f24797f + ", has match max len: " + this.f24796e);
    }

    /* renamed from: h */
    public long m26246h() {
        long j9;
        synchronized (this.f24803l) {
            j9 = this.f24799h - this.f24798g;
        }
        return j9;
    }

    /* renamed from: i */
    public int m26247i() {
        int size;
        synchronized (this.f24803l) {
            size = this.f24792a.size();
        }
        return size;
    }

    /* renamed from: j */
    public long m26248j() {
        long j9;
        synchronized (this.f24803l) {
            j9 = this.f24796e;
        }
        return j9;
    }

    /* renamed from: k */
    public final void m26249k() {
        long j9 = this.f24795d;
        if (0 < j9) {
            int i9 = (int) ((j9 / this.f24794c) + 2);
            for (int i10 = 0; i10 < i9; i10++) {
                int i11 = this.f24794c;
                this.f24793b.add(new b(new byte[i11], Integer.valueOf(i11)));
                this.f24797f += this.f24794c;
            }
        }
    }

    /* renamed from: l */
    public boolean m26250l() {
        boolean zIsEmpty;
        synchronized (this.f24803l) {
            zIsEmpty = this.f24792a.isEmpty();
        }
        return zIsEmpty;
    }

    /* renamed from: m */
    public final boolean m26251m() {
        return -1 != this.f24796e && this.f24802k <= this.f24797f;
    }

    /* renamed from: n */
    public b m26252n() {
        b bVarPop;
        synchronized (this.f24803l) {
            try {
                if (this.f24792a.isEmpty()) {
                    bVarPop = null;
                } else {
                    bVarPop = this.f24792a.pop();
                    this.f24798g += ((Integer) bVarPop.getValue()).intValue();
                    if (!this.f24800i && bVarPop.getKey() != null) {
                        this.f24797f -= ((byte[]) bVarPop.getKey()).length;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVarPop;
    }

    /* renamed from: o */
    public final void m26253o() throws OutOfMemoryError {
        if (this.f24792a.peek() != null) {
            long jIntValue = this.f24798g + ((Integer) r0.getValue()).intValue();
            if (m26248j() <= this.f24799h - jIntValue) {
                b bVarRemove = this.f24792a.remove();
                if (this.f24800i) {
                    bVarRemove.mo26255b();
                }
                this.f24793b.add(bVarRemove);
                this.f24798g = jIntValue;
            }
        }
    }

    public C7920c(long j9, int i9, long j10, boolean z9, boolean z10) {
        this.f24796e = j9;
        this.f24795d = j10;
        this.f24794c = i9;
        this.f24800i = z9;
        this.f24801j = z10;
        this.f24802k = j9 + (i9 * 2);
        if (!z9) {
            m26249k();
        }
    }
}
