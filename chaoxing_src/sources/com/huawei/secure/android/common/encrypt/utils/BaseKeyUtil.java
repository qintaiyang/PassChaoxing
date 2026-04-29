package com.huawei.secure.android.common.encrypt.utils;

import android.annotation.SuppressLint;
import com.huawei.secure.android.common.encrypt.hash.PBKDF2;
import java.io.UnsupportedEncodingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BaseKeyUtil {

    /* renamed from: a */
    private static final String f105272a = "BaseKeyUtil";

    /* renamed from: b */
    private static final int f105273b = 16;

    /* renamed from: c */
    private static final int f105274c = 16;

    /* renamed from: d */
    private static final int f105275d = 10000;

    /* renamed from: e */
    private static final int f105276e = 32;

    /* renamed from: f */
    private static final int f105277f = 1;

    /* renamed from: a */
    private static int m112694a(int i11, int i12, int i13) {
        if (i12 < i11) {
            i11 = i12;
        }
        return i13 < i11 ? i13 : i11;
    }

    @SuppressLint({"NewApi"})
    public static byte[] exportRootKey(String str, String str2, String str3, byte[] bArr, boolean z11) {
        return exportRootKey(str, str2, str3, bArr, 16, z11);
    }

    public static byte[] exportRootKey32Iteration1(String str, String str2, String str3, byte[] bArr, boolean z11) {
        return exportRootKey(str, str2, str3, bArr, 1, 32, z11);
    }

    @SuppressLint({"NewApi"})
    public static byte[] exportRootKeyIteration1(String str, String str2, String str3, byte[] bArr, boolean z11) {
        return exportRootKey(str, str2, str3, bArr, 1, 16, z11);
    }

    /* renamed from: a */
    private static boolean m112695a(int i11) {
        return i11 >= 16;
    }

    @SuppressLint({"NewApi"})
    public static byte[] exportRootKey(String str, String str2, String str3, byte[] bArr, int i11, boolean z11) {
        return exportRootKey(str, str2, str3, bArr, 10000, i11, z11);
    }

    public static byte[] exportRootKey32(String str, String str2, String str3, byte[] bArr, boolean z11) {
        return exportRootKey(str, str2, str3, bArr, 32, z11);
    }

    /* renamed from: a */
    private static boolean m112696a(int i11, byte[] bArr) {
        return m112695a(i11) & m112697a(bArr);
    }

    public static String exportHexRootKey(String str, String str2, String str3, byte[] bArr, int i11, boolean z11) {
        return HexUtil.byteArray2HexStr(exportRootKey(str, str2, str3, bArr, i11, z11));
    }

    public static byte[] exportRootKey(String str, String str2, String str3, byte[] bArr, int i11, int i12, boolean z11) throws UnsupportedEncodingException {
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray3 = HexUtil.hexStr2ByteArray(str3);
        int iM112694a = m112694a(bArrHexStr2ByteArray.length, bArrHexStr2ByteArray2.length, bArrHexStr2ByteArray3.length);
        if (m112696a(iM112694a, bArr)) {
            char[] cArr = new char[iM112694a];
            for (int i13 = 0; i13 < iM112694a; i13++) {
                cArr[i13] = (char) ((bArrHexStr2ByteArray[i13] ^ bArrHexStr2ByteArray2[i13]) ^ bArrHexStr2ByteArray3[i13]);
            }
            if (!z11) {
                C27868b.m112718c(f105272a, "exportRootKey: sha1");
                return PBKDF2.pbkdf2(cArr, bArr, i11, i12 * 8);
            }
            C27868b.m112718c(f105272a, "exportRootKey: sha256");
            return PBKDF2.pbkdf2SHA256(cArr, bArr, i11, i12 * 8);
        }
        throw new IllegalArgumentException("key length must be more than 128bit.");
    }

    /* renamed from: a */
    private static boolean m112697a(byte[] bArr) {
        return bArr.length >= 16;
    }

    public static byte[] exportRootKey(String str, String str2, String str3, String str4, int i11, boolean z11) {
        return exportRootKey(str, str2, str3, HexUtil.hexStr2ByteArray(str4), i11, z11);
    }
}
