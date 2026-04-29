package anet.channel.bytes;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Arrays;
import java.util.Random;
import java.util.TreeSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.bytes.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2413a {
    public static final int MAX_POOL_SIZE = 524288;
    public static final String TAG = "awcn.ByteArrayPool";

    /* renamed from: a */
    private final TreeSet<ByteArray> f1301a = new TreeSet<>();

    /* renamed from: b */
    private final ByteArray f1302b = ByteArray.create(0);

    /* renamed from: c */
    private final Random f1303c = new Random();

    /* renamed from: d */
    private long f1304d = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.bytes.a$a */
    public static class a {

        /* renamed from: a */
        public static C2413a f1305a = new C2413a();
    }

    /* renamed from: a */
    public synchronized void m1451a(ByteArray byteArray) {
        if (byteArray != null) {
            try {
                int i2 = byteArray.bufferLength;
                if (i2 < 524288) {
                    this.f1304d += i2;
                    this.f1301a.add(byteArray);
                    while (this.f1304d > PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                        this.f1304d -= (this.f1303c.nextBoolean() ? this.f1301a.pollFirst() : this.f1301a.pollLast()).bufferLength;
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: a */
    public synchronized ByteArray m1449a(int i2) {
        if (i2 >= 524288) {
            return ByteArray.create(i2);
        }
        ByteArray byteArray = this.f1302b;
        byteArray.bufferLength = i2;
        ByteArray byteArrayCeiling = this.f1301a.ceiling(byteArray);
        if (byteArrayCeiling == null) {
            byteArrayCeiling = ByteArray.create(i2);
        } else {
            Arrays.fill(byteArrayCeiling.buffer, (byte) 0);
            byteArrayCeiling.dataLength = 0;
            this.f1301a.remove(byteArrayCeiling);
            this.f1304d -= byteArrayCeiling.bufferLength;
        }
        return byteArrayCeiling;
    }

    /* renamed from: a */
    public ByteArray m1450a(byte[] bArr, int i2) {
        ByteArray byteArrayM1449a = m1449a(i2);
        System.arraycopy(bArr, 0, byteArrayM1449a.buffer, 0, i2);
        byteArrayM1449a.dataLength = i2;
        return byteArrayM1449a;
    }
}
