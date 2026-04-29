package cn.fly.mcl.tcp;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* renamed from: cn.fly.mcl.tcp.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2899e implements Serializable {

    /* renamed from: a */
    public final int f3582a;

    /* renamed from: b */
    public final int f3583b;

    /* renamed from: c */
    public long f3584c;

    /* renamed from: d */
    public String f3585d;

    public C2899e(int i9) {
        this(i9, null);
    }

    /* renamed from: b */
    public static C2899e m3814b(ByteBuffer byteBuffer) {
        int i9;
        C2899e c2899eM3815c = m3815c(byteBuffer);
        if (c2899eM3815c != null && (i9 = c2899eM3815c.f3582a) > 0) {
            if (i9 > byteBuffer.remaining()) {
                return null;
            }
            byte[] bArr = new byte[c2899eM3815c.f3582a];
            byteBuffer.get(bArr);
            c2899eM3815c.f3585d = new String(bArr);
        }
        return c2899eM3815c;
    }

    /* renamed from: a */
    public byte[] m3816a() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(m3817b());
        byteBufferAllocate.put((byte) 1);
        byteBufferAllocate.putInt(this.f3582a);
        byteBufferAllocate.putInt(this.f3583b);
        byteBufferAllocate.putLong(this.f3584c);
        String str = this.f3585d;
        if (str != null) {
            byteBufferAllocate.put(str.getBytes(Charset.forName("UTF-8")));
        }
        return byteBufferAllocate.array();
    }

    public C2899e(int i9, String str) {
        this(str != null ? str.length() : 0, i9, 0L, str);
    }

    public C2899e(int i9, int i10, long j9, String str) {
        this.f3582a = i9;
        this.f3583b = i10;
        this.f3584c = j9;
        this.f3585d = str;
    }

    /* renamed from: c */
    public static C2899e m3815c(ByteBuffer byteBuffer) {
        if (byteBuffer.get() != 1) {
            return null;
        }
        int i9 = byteBuffer.getInt();
        int i10 = byteBuffer.getInt();
        if (i10 > 9999) {
            return null;
        }
        return new C2899e(i9, i10, byteBuffer.getLong(), null);
    }

    /* renamed from: b */
    public int m3817b() {
        return this.f3582a + 17;
    }

    /* renamed from: a */
    public static List<C2899e> m3813a(ByteBuffer byteBuffer) {
        C2899e c2899eM3814b;
        ArrayList arrayList = new ArrayList();
        while (byteBuffer.remaining() >= 17 && (c2899eM3814b = m3814b(byteBuffer)) != null) {
            arrayList.add(c2899eM3814b);
        }
        return arrayList;
    }
}
