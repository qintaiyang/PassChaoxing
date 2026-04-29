package anet.channel.bytes;

import java.util.Arrays;
import java.util.Random;
import java.util.TreeSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.bytes.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2609a {
    public static final int MAX_POOL_SIZE = 524288;
    public static final String TAG = "awcn.ByteArrayPool";

    /* renamed from: a */
    private final TreeSet<ByteArray> f2031a = new TreeSet<>();

    /* renamed from: b */
    private final ByteArray f2032b = ByteArray.create(0);

    /* renamed from: c */
    private final Random f2033c = new Random();

    /* renamed from: d */
    private long f2034d = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.bytes.a$a */
    public static class a {

        /* renamed from: a */
        public static C2609a f2035a = new C2609a();
    }

    /* renamed from: a */
    public synchronized void m2387a(ByteArray byteArray) {
        if (byteArray != null) {
            try {
                int i11 = byteArray.bufferLength;
                if (i11 < 524288) {
                    this.f2034d += i11;
                    this.f2031a.add(byteArray);
                    while (this.f2034d > 524288) {
                        this.f2034d -= (this.f2033c.nextBoolean() ? this.f2031a.pollFirst() : this.f2031a.pollLast()).bufferLength;
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: a */
    public synchronized ByteArray m2385a(int i11) {
        if (i11 >= 524288) {
            return ByteArray.create(i11);
        }
        ByteArray byteArray = this.f2032b;
        byteArray.bufferLength = i11;
        ByteArray byteArrayCeiling = this.f2031a.ceiling(byteArray);
        if (byteArrayCeiling == null) {
            byteArrayCeiling = ByteArray.create(i11);
        } else {
            Arrays.fill(byteArrayCeiling.buffer, (byte) 0);
            byteArrayCeiling.dataLength = 0;
            this.f2031a.remove(byteArrayCeiling);
            this.f2034d -= byteArrayCeiling.bufferLength;
        }
        return byteArrayCeiling;
    }

    /* renamed from: a */
    public ByteArray m2386a(byte[] bArr, int i11) {
        ByteArray byteArrayM2385a = m2385a(i11);
        System.arraycopy(bArr, 0, byteArrayM2385a.buffer, 0, i11);
        byteArrayM2385a.dataLength = i11;
        return byteArrayM2385a;
    }
}
