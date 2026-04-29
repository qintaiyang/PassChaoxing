package com.huawei.hms.hatool;

import android.util.Pair;
import com.huawei.secure.android.common.encrypt.aes.AesCbc;
import com.huawei.secure.android.common.encrypt.aes.AesGcm;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27441n {

    /* renamed from: a */
    public static final Charset f103304a = Charset.forName("UTF-8");

    /* renamed from: a */
    public static Pair<byte[], String> m110333a(String str, int i11) {
        if (str == null || str.length() < i11) {
            return new Pair<>(new byte[0], str);
        }
        String strSubstring = str.substring(0, i11);
        return new Pair<>(HexUtil.hexStr2ByteArray(strSubstring), str.substring(i11));
    }

    /* renamed from: a */
    public static String m110334a(String str, String str2) {
        Pair<byte[], String> pairM110333a = m110333a(str, 32);
        return new String(AesCbc.decrypt(HexUtil.hexStr2ByteArray((String) pairM110333a.second), HexUtil.hexStr2ByteArray(str2), (byte[]) pairM110333a.first), f103304a);
    }

    /* renamed from: b */
    public static String m110336b(String str, String str2) {
        return HexUtil.byteArray2HexStr(AesCbc.encrypt(str.getBytes(f103304a), HexUtil.hexStr2ByteArray(str2)));
    }

    /* renamed from: a */
    public static String m110335a(byte[] bArr, String str) throws UnsupportedEncodingException {
        String str2;
        if (bArr == null || bArr.length == 0 || str == null) {
            str2 = "cbc encrypt(byte) param is not right";
        } else {
            byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str);
            if (bArrHexStr2ByteArray.length >= 16) {
                return HexUtil.byteArray2HexStr(AesGcm.encrypt(bArr, bArrHexStr2ByteArray));
            }
            str2 = "key length is not right";
        }
        C27460v.m110471b("AesCipher", str2);
        return "";
    }
}
