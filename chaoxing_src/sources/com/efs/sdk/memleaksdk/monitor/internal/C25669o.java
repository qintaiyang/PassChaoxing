package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.Arrays;
import p054c0.C3046g;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25669o implements Serializable, Comparable<C25669o> {

    /* renamed from: a */
    static final char[] f98166a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    public static final C25669o f98167b = m105012a(new byte[0]);
    private static final long serialVersionUID = 1;

    /* renamed from: c */
    final byte[] f98168c;

    /* renamed from: d */
    transient int f98169d;

    /* renamed from: e */
    transient String f98170e;

    /* renamed from: a */
    public static C25669o m105012a(byte... bArr) {
        if (bArr != null) {
            return new C25669o((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C25669o) {
            C25669o c25669o = (C25669o) obj;
            int iMo105020c = c25669o.mo105020c();
            byte[] bArr = this.f98168c;
            if (iMo105020c == bArr.length && c25669o.mo105018a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f98168c.length);
        objectOutputStream.write(this.f98168c);
    }

    /* renamed from: b */
    public String mo105019b() {
        byte[] bArr = this.f98168c;
        char[] cArr = new char[bArr.length * 2];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            char[] cArr2 = f98166a;
            cArr[i11] = cArr2[(b11 >> 4) & 15];
            i11 += 2;
            cArr[i12] = cArr2[b11 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: c */
    public int mo105020c() {
        return this.f98168c.length;
    }

    /* renamed from: d */
    public byte[] mo105021d() {
        return (byte[]) this.f98168c.clone();
    }

    public int hashCode() {
        int i11 = this.f98169d;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = Arrays.hashCode(this.f98168c);
        this.f98169d = iHashCode;
        return iHashCode;
    }

    public String toString() {
        if (this.f98168c.length == 0) {
            return "[size=0]";
        }
        String strMo105016a = mo105016a();
        int iM105010a = m105010a(strMo105016a, 64);
        if (iM105010a == -1) {
            if (this.f98168c.length <= 64) {
                return "[hex=" + mo105019b() + "]";
            }
            return "[size=" + this.f98168c.length + " hex=" + mo105015a(0, 64).mo105019b() + "…]";
        }
        String strReplace = strMo105016a.substring(0, iM105010a).replace("\\", "\\\\").replace("\n", "\\n").replace(C3046g.f3414d, "\\r");
        if (iM105010a >= strMo105016a.length()) {
            return "[text=" + strReplace + "]";
        }
        return "[size=" + this.f98168c.length + " text=" + strReplace + "…]";
    }

    public C25669o(byte[] bArr) {
        this.f98168c = bArr;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException, SecurityException, IllegalArgumentException {
        C25669o c25669oM105011a = m105011a(objectInputStream, objectInputStream.readInt());
        try {
            Field declaredField = C25669o.class.getDeclaredField("c");
            declaredField.setAccessible(true);
            declaredField.set(this, c25669oM105011a.f98168c);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public String mo105016a() {
        String str = this.f98170e;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f98168c, C25678x.f98191a);
        this.f98170e = str2;
        return str2;
    }

    /* renamed from: a */
    public static C25669o m105011a(InputStream inputStream, int i11) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (i11 >= 0) {
            byte[] bArr = new byte[i11];
            int i12 = 0;
            while (i12 < i11) {
                int i13 = inputStream.read(bArr, i12, i11 - i12);
                if (i13 == -1) {
                    throw new EOFException();
                }
                i12 += i13;
            }
            return new C25669o(bArr);
        }
        throw new IllegalArgumentException("byteCount < 0: " + i11);
    }

    /* renamed from: a */
    public C25669o mo105015a(int i11, int i12) {
        if (i11 >= 0) {
            byte[] bArr = this.f98168c;
            if (i12 > bArr.length) {
                throw new IllegalArgumentException("endIndex > length(" + this.f98168c.length + ")");
            }
            int i13 = i12 - i11;
            if (i13 >= 0) {
                if (i11 == 0 && i12 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i13];
                System.arraycopy(bArr, i11, bArr2, 0, i13);
                return new C25669o(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    /* renamed from: a */
    public byte mo105013a(int i11) {
        return this.f98168c[i11];
    }

    /* renamed from: a */
    public boolean mo105017a(int i11, C25669o c25669o, int i12, int i13) {
        return c25669o.mo105018a(i12, this.f98168c, i11, i13);
    }

    /* renamed from: a */
    public boolean mo105018a(int i11, byte[] bArr, int i12, int i13) {
        if (i11 < 0) {
            return false;
        }
        byte[] bArr2 = this.f98168c;
        return i11 <= bArr2.length - i13 && i12 >= 0 && i12 <= bArr.length - i13 && C25678x.m105041a(bArr2, i11, bArr, i12, i13);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C25669o c25669o) {
        int iMo105020c = mo105020c();
        int iMo105020c2 = c25669o.mo105020c();
        int iMin = Math.min(iMo105020c, iMo105020c2);
        for (int i11 = 0; i11 < iMin; i11++) {
            int iMo105013a = mo105013a(i11) & 255;
            int iMo105013a2 = c25669o.mo105013a(i11) & 255;
            if (iMo105013a != iMo105013a2) {
                return iMo105013a < iMo105013a2 ? -1 : 1;
            }
        }
        if (iMo105020c == iMo105020c2) {
            return 0;
        }
        return iMo105020c < iMo105020c2 ? -1 : 1;
    }

    /* renamed from: a */
    public static int m105010a(String str, int i11) {
        int length = str.length();
        int iCharCount = 0;
        int i12 = 0;
        while (iCharCount < length) {
            if (i12 == i11) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i12++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }
}
