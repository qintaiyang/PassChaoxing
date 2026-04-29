package com.meizu.p371x;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.x.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29042e implements Serializable, Comparable<C29042e> {

    /* renamed from: d */
    static final char[] f109367d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: e */
    public static final C29042e f109368e = m116453a(new byte[0]);
    private static final long serialVersionUID = 1;

    /* renamed from: a */
    final byte[] f109369a;

    /* renamed from: b */
    transient int f109370b;

    /* renamed from: c */
    transient String f109371c;

    /* renamed from: a */
    public byte m116455a(int i11) {
        return this.f109369a[i11];
    }

    /* renamed from: b */
    public C29042e m116460b() {
        return m116452a("MD5");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C29042e) {
            C29042e c29042e = (C29042e) obj;
            int iM116461c = c29042e.m116461c();
            byte[] bArr = this.f109369a;
            if (iM116461c == bArr.length && c29042e.m116459a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static C29042e m116454b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        C29042e c29042e = new C29042e(str.getBytes(C29052o.f109397a));
        c29042e.f109371c = str;
        return c29042e;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f109369a.length);
        objectOutputStream.write(this.f109369a);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C29042e c29042e) {
        int iM116461c = m116461c();
        int iM116461c2 = c29042e.m116461c();
        int iMin = Math.min(iM116461c, iM116461c2);
        for (int i11 = 0; i11 < iMin; i11++) {
            int iM116455a = m116455a(i11) & 255;
            int iM116455a2 = c29042e.m116455a(i11) & 255;
            if (iM116455a != iM116455a2) {
                return iM116455a < iM116455a2 ? -1 : 1;
            }
        }
        if (iM116461c == iM116461c2) {
            return 0;
        }
        return iM116461c < iM116461c2 ? -1 : 1;
    }

    /* renamed from: c */
    public int m116461c() {
        return this.f109369a.length;
    }

    /* renamed from: d */
    public String m116462d() {
        String str = this.f109371c;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f109369a, C29052o.f109397a);
        this.f109371c = str2;
        return str2;
    }

    public int hashCode() {
        int i11 = this.f109370b;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = Arrays.hashCode(this.f109369a);
        this.f109370b = iHashCode;
        return iHashCode;
    }

    public String toString() {
        byte[] bArr = this.f109369a;
        if (bArr.length == 0) {
            return "ByteString[size=0]";
        }
        int length = bArr.length;
        Integer numValueOf = Integer.valueOf(bArr.length);
        return length <= 16 ? String.format("ByteString[size=%s data=%s]", numValueOf, m116457a()) : String.format("ByteString[size=%s md5=%s]", numValueOf, m116460b().m116457a());
    }

    public C29042e(byte[] bArr) {
        this.f109369a = bArr;
    }

    /* renamed from: a */
    public static C29042e m116451a(InputStream inputStream, int i11) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + i11);
        }
        byte[] bArr = new byte[i11];
        int i12 = 0;
        while (i12 < i11) {
            int i13 = inputStream.read(bArr, i12, i11 - i12);
            if (i13 == -1) {
                throw new EOFException();
            }
            i12 += i13;
        }
        return new C29042e(bArr);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException, SecurityException, IllegalArgumentException {
        C29042e c29042eM116451a = m116451a(objectInputStream, objectInputStream.readInt());
        try {
            Field declaredField = C29042e.class.getDeclaredField("a");
            declaredField.setAccessible(true);
            declaredField.set(this, c29042eM116451a.f109369a);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    private C29042e m116452a(String str) {
        try {
            return m116453a(MessageDigest.getInstance(str).digest(this.f109369a));
        } catch (NoSuchAlgorithmException e11) {
            throw new AssertionError(e11);
        }
    }

    /* renamed from: a */
    public static C29042e m116453a(byte... bArr) {
        if (bArr != null) {
            return new C29042e((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    /* renamed from: a */
    public String m116457a() {
        byte[] bArr = this.f109369a;
        char[] cArr = new char[bArr.length * 2];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            char[] cArr2 = f109367d;
            cArr[i11] = cArr2[(b11 >> 4) & 15];
            i11 += 2;
            cArr[i12] = cArr2[b11 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public void m116458a(C29039b c29039b) {
        byte[] bArr = this.f109369a;
        c29039b.write(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public boolean m116459a(int i11, byte[] bArr, int i12, int i13) {
        byte[] bArr2 = this.f109369a;
        return i11 <= bArr2.length - i13 && i12 <= bArr.length - i13 && C29052o.m116484a(bArr2, i11, bArr, i12, i13);
    }
}
