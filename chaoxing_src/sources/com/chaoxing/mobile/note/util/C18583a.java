package com.chaoxing.mobile.note.util;

import java.io.UnsupportedEncodingException;
import java.nio.CharBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18583a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.a$a */
    public static class a {

        /* renamed from: a */
        public int[] f67373a;

        /* renamed from: b */
        public int f67374b;

        /* renamed from: c */
        public byte[] f67375c;

        /* renamed from: b */
        public int m73049b(byte[] text, int startIndex) {
            if (text.length != 0 && startIndex <= text.length) {
                int i11 = 0;
                while (startIndex < text.length) {
                    while (i11 > 0 && this.f67375c[i11] != text[startIndex]) {
                        i11 = this.f67373a[i11 - 1];
                    }
                    byte[] bArr = this.f67375c;
                    if (bArr[i11] == text[startIndex]) {
                        i11++;
                    }
                    if (i11 == bArr.length) {
                        int length = (startIndex - bArr.length) + 1;
                        this.f67374b = length;
                        return length;
                    }
                    startIndex++;
                }
            }
            return -1;
        }

        /* renamed from: c */
        public int m73050c(byte[] text, int startIndex) {
            this.f67374b = -1;
            if (text.length == 0 || startIndex > text.length) {
                return -1;
            }
            int length = text.length;
            int i11 = 0;
            int i12 = startIndex;
            while (startIndex < length) {
                while (i11 > 0 && this.f67375c[i11] != text[startIndex]) {
                    i11 = this.f67373a[i11 - 1];
                }
                byte[] bArr = this.f67375c;
                if (bArr[i11] == text[startIndex]) {
                    i11++;
                }
                if (i11 == bArr.length) {
                    int length2 = (startIndex - bArr.length) + 1;
                    this.f67374b = length2;
                    if (text.length - startIndex <= bArr.length) {
                        return length2;
                    }
                    i11 = 0;
                } else if (i12 != 0 && startIndex + 1 == length) {
                    length = i12;
                    startIndex = -1;
                    i12 = 0;
                }
                startIndex++;
            }
            return this.f67374b;
        }

        /* renamed from: d */
        public int m73051d(byte[] text, int startIndex) {
            this.f67374b = -1;
            if (text.length == 0 || startIndex > text.length) {
                return -1;
            }
            int i11 = 0;
            while (startIndex < text.length) {
                while (i11 > 0 && this.f67375c[i11] != text[startIndex]) {
                    i11 = this.f67373a[i11 - 1];
                }
                byte[] bArr = this.f67375c;
                if (bArr[i11] == text[startIndex]) {
                    i11++;
                }
                if (i11 == bArr.length) {
                    int length = (startIndex - bArr.length) + 1;
                    this.f67374b = length;
                    if (text.length - startIndex <= bArr.length) {
                        return length;
                    }
                    i11 = 0;
                }
                startIndex++;
            }
            return this.f67374b;
        }

        /* renamed from: a */
        public void m73048a(byte[] patternStr) {
            this.f67375c = patternStr;
            int length = patternStr.length;
            this.f67373a = new int[length];
            int i11 = 0;
            for (int i12 = 1; i12 < length; i12++) {
                while (i11 > 0) {
                    byte[] bArr = this.f67375c;
                    if (bArr[i11] == bArr[i12]) {
                        break;
                    } else {
                        i11 = this.f67373a[i11 - 1];
                    }
                }
                byte[] bArr2 = this.f67375c;
                if (bArr2[i11] == bArr2[i12]) {
                    i11++;
                }
                this.f67373a[i12] = i11;
            }
        }
    }

    /* renamed from: a */
    public static void m73038a(byte[] org2, int from, byte[] append) {
        System.arraycopy(append, 0, org2, from, append.length);
    }

    /* renamed from: b */
    public static byte[] m73039b(byte[] org2, byte to2) {
        byte[] bArr = new byte[org2.length + 1];
        System.arraycopy(org2, 0, bArr, 0, org2.length);
        bArr[org2.length] = to2;
        return bArr;
    }

    /* renamed from: c */
    public static byte[] m73040c(byte[] org2, byte[] to2) {
        byte[] bArr = new byte[org2.length + to2.length];
        System.arraycopy(org2, 0, bArr, 0, org2.length);
        System.arraycopy(to2, 0, bArr, org2.length, to2.length);
        return bArr;
    }

    /* renamed from: g */
    public static int m73044g(byte[] org2, byte[] search) {
        return m73045h(org2, search, 0);
    }

    /* renamed from: i */
    public static int m73046i(byte[] org2, byte[] search) {
        return m73047j(org2, search, 0);
    }

    /* renamed from: f */
    public static byte[] m73043f(byte[] original, int from, int to2) {
        int i11 = to2 - from;
        if (i11 >= 0) {
            byte[] bArr = new byte[i11];
            System.arraycopy(original, from, bArr, 0, Math.min(original.length - from, i11));
            return bArr;
        }
        throw new IllegalArgumentException(from + " > " + to2);
    }

    /* renamed from: h */
    public static int m73045h(byte[] org2, byte[] search, int startIndex) {
        a aVar = new a();
        aVar.m73048a(search);
        return aVar.m73049b(org2, startIndex);
    }

    /* renamed from: j */
    public static int m73047j(byte[] org2, byte[] search, int fromIndex) {
        a aVar = new a();
        aVar.m73048a(search);
        return aVar.m73050c(org2, fromIndex);
    }

    /* renamed from: d */
    public static byte[] m73041d(byte[] org2, byte[] search, byte[] replace, int startIndex) throws UnsupportedEncodingException {
        int iM73045h = m73045h(org2, search, startIndex);
        if (iM73045h != -1) {
            int length = (org2.length + replace.length) - search.length;
            byte[] bArr = new byte[length];
            System.arraycopy(org2, 0, bArr, 0, iM73045h);
            System.arraycopy(replace, 0, bArr, iM73045h, replace.length);
            System.arraycopy(org2, search.length + iM73045h, bArr, replace.length + iM73045h, (org2.length - iM73045h) - search.length);
            int length2 = iM73045h + replace.length;
            if (length - length2 > replace.length) {
                return m73041d(bArr, search, replace, length2);
            }
            return bArr;
        }
        return org2;
    }

    /* renamed from: e */
    public static byte[] m73042e(String encode, char... chars) {
        Charset charsetForName = Charset.forName(encode);
        CharBuffer charBufferAllocate = CharBuffer.allocate(chars.length);
        charBufferAllocate.put(chars);
        charBufferAllocate.flip();
        return charsetForName.encode(charBufferAllocate).array();
    }
}
