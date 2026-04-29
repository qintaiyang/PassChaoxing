package org.apache.commons.httpclient.auth;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.chaoxing.mobile.chat.util.C10021j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.httpclient.util.EncodingUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
final class NTLM {
    public static final String DEFAULT_CHARSET = "ASCII";
    private byte[] currentResponse;
    private int currentPosition = 0;
    private String credentialCharset = "ASCII";

    private void addBytes(byte[] bArr) {
        for (byte b11 : bArr) {
            byte[] bArr2 = this.currentResponse;
            int i11 = this.currentPosition;
            bArr2[i11] = b11;
            this.currentPosition = i11 + 1;
        }
    }

    private void calcResp(byte[] bArr, byte[] bArr2, byte[] bArr3) throws AuthenticationException {
        byte[] bArr4 = new byte[7];
        byte[] bArr5 = new byte[7];
        byte[] bArr6 = new byte[7];
        for (int i11 = 0; i11 < 7; i11++) {
            bArr4[i11] = bArr[i11];
        }
        for (int i12 = 0; i12 < 7; i12++) {
            bArr5[i12] = bArr[i12 + 7];
        }
        for (int i13 = 0; i13 < 7; i13++) {
            bArr6[i13] = bArr[i13 + 14];
        }
        byte[] bArrEncrypt = encrypt(bArr4, bArr2);
        byte[] bArrEncrypt2 = encrypt(bArr5, bArr2);
        byte[] bArrEncrypt3 = encrypt(bArr6, bArr2);
        for (int i14 = 0; i14 < 8; i14++) {
            bArr3[i14] = bArrEncrypt[i14];
        }
        for (int i15 = 0; i15 < 8; i15++) {
            bArr3[i15 + 8] = bArrEncrypt2[i15];
        }
        for (int i16 = 0; i16 < 8; i16++) {
            bArr3[i16 + 16] = bArrEncrypt3[i16];
        }
    }

    private void addByte(byte b11) {
        byte[] bArr = this.currentResponse;
        int i11 = this.currentPosition;
        bArr[i11] = b11;
        this.currentPosition = i11 + 1;
    }

    private byte[] convertShort(int i11) {
        String string = Integer.toString(i11, 16);
        while (string.length() < 4) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("0");
            stringBuffer.append(string);
            string = stringBuffer.toString();
        }
        return new byte[]{(byte) Integer.parseInt(string.substring(2, 4), 16), (byte) Integer.parseInt(string.substring(0, 2), 16)};
    }

    private Cipher getCipher(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, AuthenticationException, InvalidKeyException {
        try {
            Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
            cipher.init(1, new SecretKeySpec(setupKey(bArr), C10021j.f33519d));
            return cipher;
        } catch (InvalidKeyException e11) {
            throw new AuthenticationException("Invalid key for DES encryption.", e11);
        } catch (NoSuchAlgorithmException e12) {
            throw new AuthenticationException("DES encryption is not available.", e12);
        } catch (NoSuchPaddingException e13) {
            throw new AuthenticationException("NoPadding option for DES is not available.", e13);
        }
    }

    private String getResponse() {
        byte[] bArr = this.currentResponse;
        int length = bArr.length;
        int i11 = this.currentPosition;
        if (length > i11) {
            bArr = new byte[i11];
            for (int i12 = 0; i12 < this.currentPosition; i12++) {
                bArr[i12] = this.currentResponse[i12];
            }
        }
        return EncodingUtil.getAsciiString(Base64.encodeBase64(bArr));
    }

    private void prepareResponse(int i11) {
        this.currentResponse = new byte[i11];
        this.currentPosition = 0;
    }

    private byte[] setupKey(byte[] bArr) {
        byte[] bArr2 = new byte[8];
        bArr2[0] = (byte) ((bArr[0] >> 1) & 255);
        bArr2[1] = (byte) ((((bArr[0] & 1) << 6) | (((bArr[1] & 255) >> 2) & 255)) & 255);
        bArr2[2] = (byte) ((((bArr[1] & 3) << 5) | (((bArr[2] & 255) >> 3) & 255)) & 255);
        bArr2[3] = (byte) ((((bArr[2] & 7) << 4) | (((bArr[3] & 255) >> 4) & 255)) & 255);
        bArr2[4] = (byte) ((((bArr[3] & 15) << 3) | (((bArr[4] & 255) >> 5) & 255)) & 255);
        bArr2[5] = (byte) ((((bArr[4] & 31) << 2) | (((bArr[5] & 255) >> 6) & 255)) & 255);
        bArr2[6] = (byte) ((((bArr[5] & 63) << 1) | (((bArr[6] & 255) >> 7) & 255)) & 255);
        bArr2[7] = (byte) (bArr[6] & Byte.MAX_VALUE);
        for (int i11 = 0; i11 < 8; i11++) {
            bArr2[i11] = (byte) (bArr2[i11] << 1);
        }
        return bArr2;
    }

    public String getCredentialCharset() {
        return this.credentialCharset;
    }

    public final String getResponseFor(String str, String str2, String str3, String str4, String str5) throws AuthenticationException {
        return (str == null || str.trim().equals("")) ? getType1Message(str4, str5) : getType3Message(str2, str3, str4, str5, parseType2Message(str));
    }

    public byte[] parseType2Message(String str) {
        byte[] bArrDecodeBase64 = Base64.decodeBase64(EncodingUtil.getBytes(str, "ASCII"));
        byte[] bArr = new byte[8];
        for (int i11 = 0; i11 < 8; i11++) {
            bArr[i11] = bArrDecodeBase64[i11 + 24];
        }
        return bArr;
    }

    public void setCredentialCharset(String str) {
        this.credentialCharset = str;
    }

    private byte[] encrypt(byte[] bArr, byte[] bArr2) throws AuthenticationException {
        try {
            return getCipher(bArr).doFinal(bArr2);
        } catch (BadPaddingException e11) {
            throw new AuthenticationException("Data not padded correctly for DES encryption.", e11);
        } catch (IllegalBlockSizeException e12) {
            throw new AuthenticationException("Invalid block size for DES encryption.", e12);
        }
    }

    private byte[] hashPassword(String str, byte[] bArr) throws AuthenticationException {
        byte[] bytes = EncodingUtil.getBytes(str.toUpperCase(), this.credentialCharset);
        int i11 = 7;
        byte[] bArr2 = new byte[7];
        byte[] bArr3 = new byte[7];
        int length = bytes.length;
        if (length > 7) {
            length = 7;
        }
        int i12 = 0;
        while (i12 < length) {
            bArr2[i12] = bytes[i12];
            i12++;
        }
        while (i12 < 7) {
            bArr2[i12] = 0;
            i12++;
        }
        int length2 = bytes.length;
        if (length2 > 14) {
            length2 = 14;
        }
        while (i11 < length2) {
            bArr3[i11 - 7] = bytes[i11];
            i11++;
        }
        while (i11 < 14) {
            bArr3[i11 - 7] = 0;
            i11++;
        }
        byte[] bArr4 = {75, InterfaceC3877j.a.f7836i0, 83, ISO7816.INS_VERIFY_21, InterfaceC3877j.a.f7832g0, 35, ISO7816.INS_CHANGE_REF_DATA, 37};
        byte[] bArrEncrypt = encrypt(bArr2, bArr4);
        byte[] bArrEncrypt2 = encrypt(bArr3, bArr4);
        byte[] bArr5 = new byte[21];
        for (int i13 = 0; i13 < bArrEncrypt.length; i13++) {
            bArr5[i13] = bArrEncrypt[i13];
        }
        for (int i14 = 0; i14 < bArrEncrypt2.length; i14++) {
            bArr5[i14 + 8] = bArrEncrypt2[i14];
        }
        for (int i15 = 0; i15 < 5; i15++) {
            bArr5[i15 + 16] = 0;
        }
        byte[] bArr6 = new byte[24];
        calcResp(bArr5, bArr, bArr6);
        return bArr6;
    }

    public String getType1Message(String str, String str2) {
        String upperCase = str.toUpperCase();
        String upperCase2 = str2.toUpperCase();
        byte[] bytes = EncodingUtil.getBytes(upperCase, "ASCII");
        byte[] bytes2 = EncodingUtil.getBytes(upperCase2, "ASCII");
        prepareResponse(bytes.length + 32 + bytes2.length);
        addBytes(EncodingUtil.getBytes("NTLMSSP", "ASCII"));
        addByte((byte) 0);
        addByte((byte) 1);
        addByte((byte) 0);
        addByte((byte) 0);
        addByte((byte) 0);
        addByte((byte) 6);
        addByte((byte) 82);
        addByte((byte) 0);
        addByte((byte) 0);
        byte[] bArrConvertShort = convertShort(bytes2.length);
        addByte(bArrConvertShort[0]);
        addByte(bArrConvertShort[1]);
        addByte(bArrConvertShort[0]);
        addByte(bArrConvertShort[1]);
        byte[] bArrConvertShort2 = convertShort(bytes.length + 32);
        addByte(bArrConvertShort2[0]);
        addByte(bArrConvertShort2[1]);
        addByte((byte) 0);
        addByte((byte) 0);
        byte[] bArrConvertShort3 = convertShort(bytes.length);
        addByte(bArrConvertShort3[0]);
        addByte(bArrConvertShort3[1]);
        addByte(bArrConvertShort3[0]);
        addByte(bArrConvertShort3[1]);
        byte[] bArrConvertShort4 = convertShort(32);
        addByte(bArrConvertShort4[0]);
        addByte(bArrConvertShort4[1]);
        addByte((byte) 0);
        addByte((byte) 0);
        addBytes(bytes);
        addBytes(bytes2);
        return getResponse();
    }

    public String getType3Message(String str, String str2, String str3, String str4, byte[] bArr) throws AuthenticationException {
        String upperCase = str4.toUpperCase();
        String upperCase2 = str3.toUpperCase();
        String upperCase3 = str.toUpperCase();
        byte[] bytes = EncodingUtil.getBytes(upperCase, "ASCII");
        byte[] bytes2 = EncodingUtil.getBytes(upperCase2, "ASCII");
        byte[] bytes3 = EncodingUtil.getBytes(upperCase3, this.credentialCharset);
        int length = bytes.length;
        int length2 = bytes2.length;
        int length3 = bytes3.length;
        int i11 = 88 + length + length3 + length2;
        prepareResponse(i11);
        addBytes(EncodingUtil.getBytes("NTLMSSP", "ASCII"));
        addByte((byte) 0);
        addByte((byte) 3);
        addByte((byte) 0);
        addByte((byte) 0);
        addByte((byte) 0);
        addBytes(convertShort(24));
        addBytes(convertShort(24));
        addBytes(convertShort(i11 - 24));
        addByte((byte) 0);
        addByte((byte) 0);
        addBytes(convertShort(0));
        addBytes(convertShort(0));
        addBytes(convertShort(i11));
        addByte((byte) 0);
        addByte((byte) 0);
        addBytes(convertShort(length));
        addBytes(convertShort(length));
        addBytes(convertShort(64));
        addByte((byte) 0);
        addByte((byte) 0);
        addBytes(convertShort(length3));
        addBytes(convertShort(length3));
        int i12 = length + 64;
        addBytes(convertShort(i12));
        addByte((byte) 0);
        addByte((byte) 0);
        addBytes(convertShort(length2));
        addBytes(convertShort(length2));
        addBytes(convertShort(i12 + length3));
        for (int i13 = 0; i13 < 6; i13++) {
            addByte((byte) 0);
        }
        addBytes(convertShort(i11));
        addByte((byte) 0);
        addByte((byte) 0);
        addByte((byte) 6);
        addByte((byte) 82);
        addByte((byte) 0);
        addByte((byte) 0);
        addBytes(bytes);
        addBytes(bytes3);
        addBytes(bytes2);
        addBytes(hashPassword(str2, bArr));
        return getResponse();
    }
}
