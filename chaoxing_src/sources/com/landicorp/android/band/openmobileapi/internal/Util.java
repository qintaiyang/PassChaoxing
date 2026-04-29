package com.landicorp.android.band.openmobileapi.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.security.AccessControlException;
import p501d1.InterfaceC32369r;
import uy.C40588c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Util {
    public static final byte END = -1;

    public static byte[] appendResponse(byte[] bArr, byte[] bArr2, int i11) {
        byte[] bArr3 = new byte[bArr.length + i11];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, i11);
        return bArr3;
    }

    @Deprecated
    public static String bytesToString(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            sb2.append(String.format("%02x ", Integer.valueOf(b11 & 255)));
        }
        String string = sb2.toString();
        return string.length() > 0 ? string.substring(0, string.length() - 1) : string;
    }

    public static String createMessage(String str, int i11) {
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(str);
            sb2.append(" ");
        }
        sb2.append("SW1/2 error: ");
        sb2.append(Integer.toHexString(65536 | i11).substring(1));
        return sb2.toString();
    }

    public static byte[] mergeBytes(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte setChannelToClassByte(byte b11, int i11) {
        int i12;
        if (i11 < 4) {
            i12 = (b11 & 188) | i11;
        } else {
            if (i11 >= 20) {
                throw new IllegalArgumentException("Channel number must be within [0..19]");
            }
            boolean z11 = (b11 & 12) != 0;
            byte b12 = (byte) ((b11 & InterfaceC32369r.f125192c1) | 64 | (i11 - 4));
            if (!z11) {
                return b12;
            }
            i12 = b12 | ISO7816.INS_VERIFY_20;
        }
        return (byte) i12;
    }

    public static byte clearChannelNumber(byte b11) {
        return (byte) ((b11 & InterfaceC3877j.a.f7832g0) == 0 ? b11 & C40588c.f148091l : b11 & InterfaceC3877j.a.f7822b0);
    }

    public static byte[] getMid(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        return bArr2;
    }

    public static int parseChannelNumber(byte b11) {
        return (b11 & InterfaceC3877j.a.f7832g0) == 0 ? b11 & 3 : (b11 & 15) + 4;
    }

    public static String getPackageNameFromCallingUid(Context context, int i11) {
        String[] packagesForUid;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null && (packagesForUid = packageManager.getPackagesForUid(i11)) != null && packagesForUid.length > 0) {
            return packagesForUid[0];
        }
        throw new AccessControlException("Caller PackageName can not be determined");
    }

    public static String createMessage(String str, String str2) {
        if (str == null) {
            return str2;
        }
        return str + " " + str2;
    }

    @Deprecated
    public static String bytesToString(byte[] bArr, int i11, int i12, String str) {
        if (bArr == null) {
            return null;
        }
        if (i12 == -1) {
            i12 = bArr.length - i11;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            sb2.append(str);
            sb2.append(Integer.toHexString((bArr[i13] & 255) + 256).substring(1));
        }
        return sb2.toString();
    }
}
