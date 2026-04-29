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
import kotlin.C35467d2;
import okhttp3.internal.p819ws.WebSocketProtocol;
import q80.InterfaceC39250c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q80.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39253f implements Closeable, InterfaceC39250c {

    /* renamed from: a */
    public final int f142635a = 1179403647;

    /* renamed from: b */
    public final FileChannel f142636b;

    /* renamed from: D */
    public long m159690D(ByteBuffer byteBuffer, long j11) throws IOException {
        m159694i(byteBuffer, j11, 4);
        return byteBuffer.getInt() & 4294967295L;
    }

    /* renamed from: i */
    public void m159694i(ByteBuffer byteBuffer, long j11, int i11) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i11);
        long j12 = 0;
        while (j12 < i11) {
            int i12 = this.f142636b.read(byteBuffer, j11 + j12);
            if (i12 == -1) {
                throw new EOFException();
            }
            j12 += i12;
        }
        byteBuffer.position(0);
    }

    /* renamed from: j */
    public short m159695j(ByteBuffer byteBuffer, long j11) throws IOException {
        m159694i(byteBuffer, j11, 1);
        return (short) (byteBuffer.get() & 255);
    }

    /* renamed from: p */
    public int m159696p(ByteBuffer byteBuffer, long j11) throws IOException {
        m159694i(byteBuffer, j11, 2);
        return byteBuffer.getShort() & C35467d2.f133506d;
    }

    /* renamed from: a */
    public final long m159691a(InterfaceC39250c.b bVar, long j11, long j12) throws IOException {
        for (long j13 = 0; j13 < j11; j13++) {
            InterfaceC39250c.c cVarMo159688b = bVar.mo159688b(j13);
            if (cVarMo159688b.f142628a == 1) {
                long j14 = cVarMo159688b.f142630c;
                if (j14 <= j12 && j12 <= cVarMo159688b.f142631d + j14) {
                    return (j12 - j14) + cVarMo159688b.f142629b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f142636b.close();
    }

    /* renamed from: g */
    public InterfaceC39250c.b m159692g() throws IOException {
        this.f142636b.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (m159690D(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sM159695j = m159695j(byteBufferAllocate, 4L);
        boolean z11 = m159695j(byteBufferAllocate, 5L) == 2;
        if (sM159695j == 1) {
            return new C39251d(z11, this);
        }
        if (sM159695j == 2) {
            return new C39252e(z11, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    /* renamed from: h */
    public List<String> m159693h() throws IOException {
        long j11;
        long j12;
        this.f142636b.position(0L);
        ArrayList arrayList = new ArrayList();
        InterfaceC39250c.b bVarM159692g = m159692g();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(bVarM159692g.f142617a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j13 = bVarM159692g.f142622f;
        int i11 = 0;
        if (j13 == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            j13 = bVarM159692g.mo159689c(0).f142632a;
        }
        long j14 = 0;
        while (true) {
            j11 = 1;
            if (j14 >= j13) {
                j12 = 0;
                break;
            }
            InterfaceC39250c.c cVarMo159688b = bVarM159692g.mo159688b(j14);
            if (cVarMo159688b.f142628a == 2) {
                j12 = cVarMo159688b.f142629b;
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
            InterfaceC39250c.a aVarMo159687a = bVarM159692g.mo159687a(j12, i11);
            long j16 = j11;
            long j17 = aVarMo159687a.f142612a;
            if (j17 == j16) {
                arrayList2.add(Long.valueOf(aVarMo159687a.f142613b));
            } else if (j17 == 5) {
                j15 = aVarMo159687a.f142613b;
            }
            i11++;
            if (aVarMo159687a.f142612a == 0) {
                break;
            }
            j11 = j16;
            j13 = j13;
        }
        if (j15 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jM159691a = m159691a(bVarM159692g, j13, j15);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(m159698v(byteBufferAllocate, ((Long) it.next()).longValue() + jM159691a));
        }
        return arrayList;
    }

    /* renamed from: q */
    public long m159697q(ByteBuffer byteBuffer, long j11) throws IOException {
        m159694i(byteBuffer, j11, 8);
        return byteBuffer.getLong();
    }

    /* renamed from: v */
    public String m159698v(ByteBuffer byteBuffer, long j11) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            long j12 = 1 + j11;
            short sM159695j = m159695j(byteBuffer, j11);
            if (sM159695j == 0) {
                return sb2.toString();
            }
            sb2.append((char) sM159695j);
            j11 = j12;
        }
    }

    public C39253f(File file) throws FileNotFoundException {
        if (file != null && file.exists()) {
            this.f142636b = new FileInputStream(file).getChannel();
            return;
        }
        throw new IllegalArgumentException("File is null or does not exist");
    }
}
