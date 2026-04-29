package com.landicorp.uns;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UNS_SubFileInfo {
    private static final String DEBUG_TAG = "UNS_SubFileInfo";
    public byte[] acFileType = new byte[3];
    public byte[] acReserved1 = new byte[3];
    public byte[] acReserved2 = new byte[8];
    public char cDefaultDla;
    public char ucOpreate;
    public int uiExtendLen;
    public int uiFileEOFlen;
    public int uiFileLen;
    public int uiFileOffSet;

    public byte[] get_acFileType() {
        return this.acFileType;
    }

    public byte[] get_acReserved1() {
        return this.acReserved1;
    }

    public byte[] get_acReserved2() {
        return this.acReserved2;
    }

    public int set_acFileType(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_acFileType--(data==null)");
            return -1;
        }
        if (bArr.length > this.acFileType.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.acFileType;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.acFileType[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_acReserved1(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_acReserved1--(data==null)");
            return -1;
        }
        if (bArr.length > this.acReserved1.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.acReserved1;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.acReserved1[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_acReserved2(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_acReserved2--(data==null)");
            return -1;
        }
        if (bArr.length > this.acReserved2.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.acReserved2;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.acReserved2[i12] = bArr[i12];
            }
        }
        return 0;
    }
}
