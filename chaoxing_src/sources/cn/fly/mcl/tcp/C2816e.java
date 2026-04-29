package cn.fly.mcl.tcp;

import anet.channel.request.Request;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* renamed from: cn.fly.mcl.tcp.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2816e implements Serializable {

    /* renamed from: a */
    public final int f3340a;

    /* renamed from: b */
    public final int f3341b;

    /* renamed from: c */
    public long f3342c;

    /* renamed from: d */
    public String f3343d;

    public C2816e(int i2) {
        this(i2, null);
    }

    /* renamed from: b */
    public static C2816e m3582b(ByteBuffer byteBuffer) {
        int i2;
        C2816e c2816eM3583c = m3583c(byteBuffer);
        if (c2816eM3583c != null && (i2 = c2816eM3583c.f3340a) > 0) {
            if (i2 > byteBuffer.remaining()) {
                return null;
            }
            byte[] bArr = new byte[c2816eM3583c.f3340a];
            byteBuffer.get(bArr);
            c2816eM3583c.f3343d = new String(bArr);
        }
        return c2816eM3583c;
    }

    /* renamed from: a */
    public byte[] m3584a() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(m3585b());
        byteBufferAllocate.put((byte) 1);
        byteBufferAllocate.putInt(this.f3340a);
        byteBufferAllocate.putInt(this.f3341b);
        byteBufferAllocate.putLong(this.f3342c);
        String str = this.f3343d;
        if (str != null) {
            byteBufferAllocate.put(str.getBytes(Charset.forName(Request.DEFAULT_CHARSET)));
        }
        return byteBufferAllocate.array();
    }

    public C2816e(int i2, String str) {
        this(str != null ? str.length() : 0, i2, 0L, str);
    }

    public C2816e(int i2, int i3, long j2, String str) {
        this.f3340a = i2;
        this.f3341b = i3;
        this.f3342c = j2;
        this.f3343d = str;
    }

    /* renamed from: c */
    public static C2816e m3583c(ByteBuffer byteBuffer) {
        if (byteBuffer.get() != 1) {
            return null;
        }
        int i2 = byteBuffer.getInt();
        int i3 = byteBuffer.getInt();
        if (i3 > 9999) {
            return null;
        }
        return new C2816e(i2, i3, byteBuffer.getLong(), null);
    }

    /* renamed from: b */
    public int m3585b() {
        return this.f3340a + 17;
    }

    /* renamed from: a */
    public static List<C2816e> m3581a(ByteBuffer byteBuffer) {
        C2816e c2816eM3582b;
        ArrayList arrayList = new ArrayList();
        while (byteBuffer.remaining() >= 17 && (c2816eM3582b = m3582b(byteBuffer)) != null) {
            arrayList.add(c2816eM3582b);
        }
        return arrayList;
    }
}
