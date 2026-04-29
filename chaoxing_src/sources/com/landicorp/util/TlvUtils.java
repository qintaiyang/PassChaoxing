package com.landicorp.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TlvUtils {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TLVParseException extends Exception {
        private static final long serialVersionUID = -5338216933203693041L;

        public TLVParseException(String str) {
            super(str);
        }

        public TLVParseException(String str, Throwable th2) {
            super(str, th2);
        }

        public TLVParseException(Throwable th2) {
            super(th2);
        }
    }

    public static byte[] makeTlvHex(List<BERTLV> list) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator<BERTLV> it = list.iterator();
        while (it.hasNext()) {
            try {
                byteArrayOutputStream.write(it.next().toBERTLVByteArray());
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] makeLength(int i11) {
        if (i11 < 128) {
            return new byte[]{(byte) i11};
        }
        String hexString = Integer.toHexString(i11);
        if (hexString.length() % 2 != 0) {
            hexString = "0" + hexString;
        }
        byte[] bArrHexString2ByteArray = ByteUtils.hexString2ByteArray(hexString);
        byte[] bArr = new byte[bArrHexString2ByteArray.length + 1];
        bArr[0] = (byte) (((byte) bArrHexString2ByteArray.length) | Byte.MIN_VALUE);
        System.arraycopy(bArrHexString2ByteArray, 0, bArr, 1, bArrHexString2ByteArray.length);
        return bArr;
    }

    public static Hashtable<String, BERTLV> parseTLV(byte[] bArr) {
        Hashtable<String, BERTLV> hashtable = new Hashtable<>();
        if (bArr != null) {
            while (true) {
                try {
                    BERTLV nextTLV = getNextTLV(new ByteArrayInputStream(bArr));
                    hashtable.put(ByteUtils.byteArray2HexString(nextTLV.getTagBytes()).toUpperCase(), nextTLV);
                } catch (TLVParseException unused) {
                }
            }
        }
        return hashtable;
    }

    public static byte[] readTag(ByteArrayInputStream byteArrayInputStream) throws TLVParseException {
        byte b11;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (byteArrayInputStream.available() < 1) {
            throw new TLVParseException("");
        }
        byte b12 = (byte) byteArrayInputStream.read();
        byteArrayOutputStream.write(b12);
        if ((b12 & 31) == 31) {
            do {
                int i11 = byteArrayInputStream.read();
                b11 = (byte) i11;
                if (-1 == i11) {
                    throw new TLVParseException("Error parsing TAG. TAG is incomplete.");
                }
                byteArrayOutputStream.write(b11);
            } while (ByteUtils.isBitSet(b11, 8));
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static BERTLV getNextTLV(ByteArrayInputStream byteArrayInputStream) throws TLVParseException {
        if (byteArrayInputStream.available() >= 2) {
            byte[] tag = readTag(byteArrayInputStream);
            byteArrayInputStream.mark(0);
            int iAvailable = byteArrayInputStream.available();
            int length = readLength(byteArrayInputStream);
            int iAvailable2 = byteArrayInputStream.available();
            byteArrayInputStream.reset();
            int i11 = iAvailable - iAvailable2;
            byte[] bArr = new byte[i11];
            byteArrayInputStream.read(bArr, 0, i11);
            byte[] bArr2 = new byte[length];
            byteArrayInputStream.read(bArr2, 0, length);
            return new BERTLV(tag, length, bArr, bArr2);
        }
        throw new TLVParseException("");
    }

    public static int readLength(ByteArrayInputStream byteArrayInputStream) throws TLVParseException {
        int i11 = byteArrayInputStream.read();
        if (-1 != i11) {
            if (i11 <= 127 || i11 == 128) {
                return i11;
            }
            int i12 = i11 & 127;
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = byteArrayInputStream.read();
                if (-1 != i15) {
                    i13 = (i13 << 8) | i15;
                } else {
                    throw new TLVParseException("Error parsing LENGTH. LENGTH is incomplete.");
                }
            }
            return i13;
        }
        throw new TLVParseException("Error parsing LENGTH. Available bytes < 1 . Length=" + byteArrayInputStream.available());
    }

    public static byte[] makeTlvHex(Hashtable<String, BERTLV> hashtable) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Enumeration<BERTLV> enumerationElements = hashtable.elements();
        while (enumerationElements.hasMoreElements()) {
            try {
                byteArrayOutputStream.write(enumerationElements.nextElement().toBERTLVByteArray());
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        return byteArrayOutputStream.toByteArray();
    }
}
