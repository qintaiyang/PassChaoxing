package cn.fly.mcl.tcp;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* renamed from: cn.fly.mcl.tcp.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3415e implements Serializable {

    /* renamed from: a */
    public final int f5289a;

    /* renamed from: b */
    public final int f5290b;

    /* renamed from: c */
    public long f5291c;

    /* renamed from: d */
    public String f5292d;

    public C3415e(int i11) {
        this(i11, null);
    }

    /* renamed from: b */
    public static C3415e m7105b(ByteBuffer byteBuffer) {
        int i11;
        C3415e c3415eM7106c = m7106c(byteBuffer);
        if (c3415eM7106c != null && (i11 = c3415eM7106c.f5289a) > 0) {
            if (i11 > byteBuffer.remaining()) {
                return null;
            }
            byte[] bArr = new byte[c3415eM7106c.f5289a];
            byteBuffer.get(bArr);
            c3415eM7106c.f5292d = new String(bArr);
        }
        return c3415eM7106c;
    }

    /* renamed from: a */
    public byte[] m7107a() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(m7108b());
        byteBufferAllocate.put((byte) 1);
        byteBufferAllocate.putInt(this.f5289a);
        byteBufferAllocate.putInt(this.f5290b);
        byteBufferAllocate.putLong(this.f5291c);
        String str = this.f5292d;
        if (str != null) {
            byteBufferAllocate.put(str.getBytes(Charset.forName("UTF-8")));
        }
        return byteBufferAllocate.array();
    }

    public C3415e(int i11, String str) {
        this(str != null ? str.length() : 0, i11, 0L, str);
    }

    public C3415e(int i11, int i12, long j11, String str) {
        this.f5289a = i11;
        this.f5290b = i12;
        this.f5291c = j11;
        this.f5292d = str;
    }

    /* renamed from: c */
    public static C3415e m7106c(ByteBuffer byteBuffer) {
        if (byteBuffer.get() != 1) {
            return null;
        }
        int i11 = byteBuffer.getInt();
        int i12 = byteBuffer.getInt();
        if (i12 > 9999) {
            return null;
        }
        return new C3415e(i11, i12, byteBuffer.getLong(), null);
    }

    /* renamed from: b */
    public int m7108b() {
        return this.f5289a + 17;
    }

    /* renamed from: a */
    public static List<C3415e> m7104a(ByteBuffer byteBuffer) {
        C3415e c3415eM7105b;
        ArrayList arrayList = new ArrayList();
        while (byteBuffer.remaining() >= 17 && (c3415eM7105b = m7105b(byteBuffer)) != null) {
            arrayList.add(c3415eM7105b);
        }
        return arrayList;
    }
}
