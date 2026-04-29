package okio;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38194f0 extends AbstractC38236r {

    /* renamed from: e */
    @NotNull
    public final FileChannel f140993e;

    @Override // okio.AbstractC38236r
    /* renamed from: c0 */
    public synchronized void mo157274c0() {
        this.f140993e.close();
    }

    @Override // okio.AbstractC38236r
    /* renamed from: f0 */
    public synchronized void mo157275f0() {
        this.f140993e.force(true);
    }

    @Override // okio.AbstractC38236r
    /* renamed from: i0 */
    public synchronized int mo157276i0(long j11, @NotNull byte[] array, int i11, int i12) {
        C35645f0.m144276p(array, "array");
        this.f140993e.position(j11);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(array, i11, i12);
        int i13 = 0;
        while (true) {
            if (i13 >= i12) {
                break;
            }
            int i14 = this.f140993e.read(byteBufferWrap);
            if (i14 != -1) {
                i13 += i14;
            } else if (i13 == 0) {
                return -1;
            }
        }
        return i13;
    }

    @Override // okio.AbstractC38236r
    /* renamed from: l0 */
    public synchronized void mo157277l0(long j11) throws Throwable {
        try {
            try {
                long size = size();
                long j12 = j11 - size;
                if (j12 > 0) {
                    int i11 = (int) j12;
                    mo157279n0(size, new byte[i11], 0, i11);
                } else {
                    this.f140993e.truncate(j11);
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    @Override // okio.AbstractC38236r
    /* renamed from: m0 */
    public synchronized long mo157278m0() {
        return this.f140993e.size();
    }

    @Override // okio.AbstractC38236r
    /* renamed from: n0 */
    public synchronized void mo157279n0(long j11, @NotNull byte[] array, int i11, int i12) {
        C35645f0.m144276p(array, "array");
        this.f140993e.position(j11);
        this.f140993e.write(ByteBuffer.wrap(array, i11, i12));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38194f0(boolean z11, @NotNull FileChannel fileChannel) {
        super(z11);
        C35645f0.m144276p(fileChannel, "fileChannel");
        this.f140993e = fileChannel;
    }
}
