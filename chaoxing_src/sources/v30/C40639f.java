package v30;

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
import kotlin.C35467d2;
import okhttp3.internal.p819ws.WebSocketProtocol;
import v30.InterfaceC40636c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v30.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40639f implements Closeable, InterfaceC40636c {

    /* renamed from: a */
    public final int f148247a = 1179403647;

    /* renamed from: b */
    public final FileChannel f148248b;

    /* renamed from: D */
    public long m165317D(ByteBuffer byteBuffer, long j11) throws IOException {
        m165321i(byteBuffer, j11, 4);
        return byteBuffer.getInt() & 4294967295L;
    }

    /* renamed from: i */
    public void m165321i(ByteBuffer byteBuffer, long j11, int i11) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i11);
        long j12 = 0;
        while (j12 < i11) {
            int i12 = this.f148248b.read(byteBuffer, j11 + j12);
            if (i12 == -1) {
                throw new EOFException();
            }
            j12 += i12;
        }
        byteBuffer.position(0);
    }

    /* renamed from: j */
    public short m165322j(ByteBuffer byteBuffer, long j11) throws IOException {
        m165321i(byteBuffer, j11, 1);
        return (short) (byteBuffer.get() & 255);
    }

    /* renamed from: p */
    public int m165323p(ByteBuffer byteBuffer, long j11) throws IOException {
        m165321i(byteBuffer, j11, 2);
        return byteBuffer.getShort() & C35467d2.f133506d;
    }

    /* renamed from: a */
    public final long m165318a(InterfaceC40636c.b bVar, long j11, long j12) throws IOException {
        for (long j13 = 0; j13 < j11; j13++) {
            InterfaceC40636c.c cVarMo165315b = bVar.mo165315b(j13);
            if (cVarMo165315b.f148240a == 1) {
                long j14 = cVarMo165315b.f148242c;
                if (j14 <= j12 && j12 <= cVarMo165315b.f148243d + j14) {
                    return (j12 - j14) + cVarMo165315b.f148241b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f148248b.close();
    }

    /* renamed from: g */
    public InterfaceC40636c.b m165319g() throws IOException {
        this.f148248b.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (m165317D(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sM165322j = m165322j(byteBufferAllocate, 4L);
        boolean z11 = m165322j(byteBufferAllocate, 5L) == 2;
        if (sM165322j == 1) {
            return new C40637d(z11, this);
        }
        if (sM165322j == 2) {
            return new C40638e(z11, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    /* renamed from: h */
    public List<String> m165320h() throws IOException {
        long j11;
        long j12;
        this.f148248b.position(0L);
        ArrayList arrayList = new ArrayList();
        InterfaceC40636c.b bVarM165319g = m165319g();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(bVarM165319g.f148229a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j13 = bVarM165319g.f148234f;
        int i11 = 0;
        if (j13 == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            j13 = bVarM165319g.mo165316c(0).f148244a;
        }
        long j14 = 0;
        while (true) {
            j11 = 1;
            if (j14 >= j13) {
                j12 = 0;
                break;
            }
            InterfaceC40636c.c cVarMo165315b = bVarM165319g.mo165315b(j14);
            if (cVarMo165315b.f148240a == 2) {
                j12 = cVarMo165315b.f148241b;
                break;
            }
            j14++;
        }
        if (j12 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j15 = 0;
        while (true) {
            InterfaceC40636c.a aVarMo165314a = bVarM165319g.mo165314a(j12, i11);
            long j16 = j11;
            long j17 = aVarMo165314a.f148224a;
            if (j17 == j16) {
                arrayList2.add(Long.valueOf(aVarMo165314a.f148225b));
            } else if (j17 == 5) {
                j15 = aVarMo165314a.f148225b;
            }
            i11++;
            if (aVarMo165314a.f148224a == 0) {
                break;
            }
            j11 = j16;
            j13 = j13;
        }
        if (j15 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jM165318a = m165318a(bVarM165319g, j13, j15);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(m165325v(byteBufferAllocate, ((Long) it.next()).longValue() + jM165318a));
        }
        return arrayList;
    }

    /* renamed from: q */
    public long m165324q(ByteBuffer byteBuffer, long j11) throws IOException {
        m165321i(byteBuffer, j11, 8);
        return byteBuffer.getLong();
    }

    /* renamed from: v */
    public String m165325v(ByteBuffer byteBuffer, long j11) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            long j12 = 1 + j11;
            short sM165322j = m165322j(byteBuffer, j11);
            if (sM165322j == 0) {
                return sb2.toString();
            }
            sb2.append((char) sM165322j);
            j11 = j12;
        }
    }

    public C40639f(File file) throws FileNotFoundException {
        if (file != null && file.exists()) {
            this.f148248b = new FileInputStream(file).getChannel();
            return;
        }
        throw new IllegalArgumentException("File is null or does not exist");
    }
}
