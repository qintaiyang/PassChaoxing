package q80;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import q80.InterfaceC6717c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q80.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6720f implements Closeable, InterfaceC6717c {

    /* renamed from: a */
    public final int f20283a = 1179403647;

    /* renamed from: b */
    public final FileChannel f20284b;

    /* renamed from: D */
    public long m22123D(ByteBuffer byteBuffer, long j9) throws IOException {
        m22127i(byteBuffer, j9, 4);
        return byteBuffer.getInt() & 4294967295L;
    }

    /* renamed from: i */
    public void m22127i(ByteBuffer byteBuffer, long j9, int i9) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i9);
        long j10 = 0;
        while (j10 < i9) {
            int i10 = this.f20284b.read(byteBuffer, j9 + j10);
            if (i10 == -1) {
                throw new EOFException();
            }
            j10 += i10;
        }
        byteBuffer.position(0);
    }

    /* renamed from: j */
    public short m22128j(ByteBuffer byteBuffer, long j9) throws IOException {
        m22127i(byteBuffer, j9, 1);
        return (short) (byteBuffer.get() & 255);
    }

    /* renamed from: p */
    public int m22129p(ByteBuffer byteBuffer, long j9) throws IOException {
        m22127i(byteBuffer, j9, 2);
        return byteBuffer.getShort() & 65535;
    }

    /* renamed from: a */
    public final long m22124a(InterfaceC6717c.b bVar, long j9, long j10) throws IOException {
        for (long j11 = 0; j11 < j9; j11++) {
            InterfaceC6717c.c cVarMo22121b = bVar.mo22121b(j11);
            if (cVarMo22121b.f20276a == 1) {
                long j12 = cVarMo22121b.f20278c;
                if (j12 <= j10 && j10 <= cVarMo22121b.f20279d + j12) {
                    return (j10 - j12) + cVarMo22121b.f20277b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f20284b.close();
    }

    /* renamed from: g */
    public InterfaceC6717c.b m22125g() throws IOException {
        this.f20284b.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (m22123D(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sM22128j = m22128j(byteBufferAllocate, 4L);
        boolean z9 = m22128j(byteBufferAllocate, 5L) == 2;
        if (sM22128j == 1) {
            return new C6718d(z9, this);
        }
        if (sM22128j == 2) {
            return new C6719e(z9, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    /* renamed from: h */
    public List<String> m22126h() throws IOException {
        long j9;
        long j10;
        this.f20284b.position(0L);
        ArrayList arrayList = new ArrayList();
        InterfaceC6717c.b bVarM22125g = m22125g();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(bVarM22125g.f20265a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j11 = bVarM22125g.f20270f;
        int i9 = 0;
        if (j11 == 65535) {
            j11 = bVarM22125g.mo22122c(0).f20280a;
        }
        long j12 = 0;
        while (true) {
            j9 = 1;
            if (j12 >= j11) {
                j10 = 0;
                break;
            }
            InterfaceC6717c.c cVarMo22121b = bVarM22125g.mo22121b(j12);
            if (cVarMo22121b.f20276a == 2) {
                j10 = cVarMo22121b.f20277b;
                break;
            }
            j12++;
        }
        if (j10 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j13 = 0;
        while (true) {
            InterfaceC6717c.a aVarMo22120a = bVarM22125g.mo22120a(j10, i9);
            long j14 = j9;
            long j15 = aVarMo22120a.f20260a;
            if (j15 == j14) {
                arrayList2.add(Long.valueOf(aVarMo22120a.f20261b));
            } else if (j15 == 5) {
                j13 = aVarMo22120a.f20261b;
            }
            i9++;
            if (aVarMo22120a.f20260a == 0) {
                break;
            }
            j9 = j14;
            j11 = j11;
        }
        if (j13 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jM22124a = m22124a(bVarM22125g, j11, j13);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(m22131v(byteBufferAllocate, ((Long) it.next()).longValue() + jM22124a));
        }
        return arrayList;
    }

    /* renamed from: q */
    public long m22130q(ByteBuffer byteBuffer, long j9) throws IOException {
        m22127i(byteBuffer, j9, 8);
        return byteBuffer.getLong();
    }

    /* renamed from: v */
    public String m22131v(ByteBuffer byteBuffer, long j9) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j10 = 1 + j9;
            short sM22128j = m22128j(byteBuffer, j9);
            if (sM22128j == 0) {
                return sb.toString();
            }
            sb.append((char) sM22128j);
            j9 = j10;
        }
    }

    public C6720f(File file) throws FileNotFoundException {
        if (file != null && file.exists()) {
            this.f20284b = new FileInputStream(file).getChannel();
            return;
        }
        throw new IllegalArgumentException("File is null or does not exist");
    }
}
