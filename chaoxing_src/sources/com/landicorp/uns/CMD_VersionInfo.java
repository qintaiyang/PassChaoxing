package com.landicorp.uns;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CMD_VersionInfo {
    private static final String DEBUG_TAG = "CMD_VersionInfo";
    public byte[] ucHardwareType = new byte[17];
    public FILE_VersionInfo viBootVer = new FILE_VersionInfo();
    public FILE_VersionInfo viCtrlVer = new FILE_VersionInfo();
    public FILE_VersionInfo viUserVer = new FILE_VersionInfo();
    public byte[] ucEmvKernalVer = new byte[11];
    public byte[] ucKeyVer = new byte[11];
    public byte[] ucPedVer = new byte[11];
    public FILE_VersionInfo viFontVer = new FILE_VersionInfo();
    public FILE_VersionInfo viUscfgVer = new FILE_VersionInfo();
    public FILE_VersionInfo viDbcfgVer = new FILE_VersionInfo();
    public FILE_VersionInfo viPmptVer = new FILE_VersionInfo();
    public FILE_VersionInfo viInitVer = new FILE_VersionInfo();
    public byte[] ucProductSN = new byte[32];
    public byte[] ucMacAddress = new byte[20];

    public byte[] get_ucEmvKernalVer() {
        return this.ucEmvKernalVer;
    }

    public byte[] get_ucHardwareType() {
        return this.ucHardwareType;
    }

    public byte[] get_ucKeyVer() {
        return this.ucKeyVer;
    }

    public byte[] get_ucMacAddress() {
        return this.ucMacAddress;
    }

    public byte[] get_ucPedVer() {
        return this.ucPedVer;
    }

    public byte[] get_ucProductSN() {
        return this.ucProductSN;
    }

    public int set_ucEmvKernalVer(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucEmvKernalVer--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucEmvKernalVer.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucEmvKernalVer;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucEmvKernalVer[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucHardwareType(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucHardwareType--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucHardwareType.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucHardwareType;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucHardwareType[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucKeyVer(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucKeyVer--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucKeyVer.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucKeyVer;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucKeyVer[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucMacAddress(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucMacAddress--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucMacAddress.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucMacAddress;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucMacAddress[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucPedVer(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucPedVer--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucPedVer.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucPedVer;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucPedVer[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucProductSN(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucProductSN--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucProductSN.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucProductSN;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucProductSN[i12] = bArr[i12];
            }
        }
        return 0;
    }
}
