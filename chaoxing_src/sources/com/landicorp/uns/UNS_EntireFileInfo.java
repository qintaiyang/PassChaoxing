package com.landicorp.uns;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UNS_EntireFileInfo {
    private static final String DEBUG_TAG = "UNS_EntireFileInfo";
    public char cClearUserFile;
    public char cClearWater;
    public char cDelInvalidDrv;
    public char cDownAllDrv;
    public char cDownPCT;
    public char cDwnTMSDrv;
    public int lDependBase;
    public int lDependSize;
    public int lParaInfoOffset;
    public short sFileNum;
    public byte[] acSoftInfo = new byte[16];
    public byte[] acCRC = new byte[2];
    public byte[] acUNSMac = new byte[4];
    public byte[] acReserve = new byte[22];
    public byte[] acVerInfo = new byte[16];
    public byte[] acDescrip = new byte[32];
    public byte[] acCreateTime = new byte[16];

    public byte[] get_acCRC() {
        return this.acCRC;
    }

    public byte[] get_acCreateTime() {
        return this.acCreateTime;
    }

    public byte[] get_acDescrip() {
        return this.acDescrip;
    }

    public byte[] get_acReserve() {
        return this.acReserve;
    }

    public byte[] get_acSoftInfo() {
        return this.acSoftInfo;
    }

    public byte[] get_acUNSMac() {
        return this.acUNSMac;
    }

    public byte[] get_acVerInfo() {
        return this.acVerInfo;
    }

    public char get_cClearUserFile() {
        return this.cClearUserFile;
    }

    public char get_cClearWater() {
        return this.cClearWater;
    }

    public char get_cDelInvalidDrv() {
        return this.cDelInvalidDrv;
    }

    public char get_cDownAllDrv() {
        return this.cDownAllDrv;
    }

    public char get_cDownPCT() {
        return this.cDownPCT;
    }

    public char get_cDwnTMSDrv() {
        return this.cDwnTMSDrv;
    }

    public int get_lDependBase() {
        return this.lDependBase;
    }

    public int get_lDependSize() {
        return this.lDependSize;
    }

    public int get_lParaInfoOffset() {
        return this.lParaInfoOffset;
    }

    public short get_sFileNum() {
        return this.sFileNum;
    }

    public int set_acCRC(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_acCRC--(data==null)");
            return -1;
        }
        if (bArr.length > this.acCRC.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.acCRC;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.acCRC[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_acCreateTime(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_acCreateTime--(data==null)");
            return -1;
        }
        if (bArr.length > this.acCreateTime.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.acCreateTime;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.acCreateTime[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_acDescrip(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_acDescrip--(data==null)");
            return -1;
        }
        if (bArr.length > this.acDescrip.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.acDescrip;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.acDescrip[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_acReserve(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_acReserve--(data==null)");
            return -1;
        }
        if (bArr.length > this.acReserve.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.acReserve;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.acReserve[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_acSoftInfo(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_acSoftInfo--(data==null)");
            return -1;
        }
        if (bArr.length > this.acSoftInfo.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.acSoftInfo;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.acSoftInfo[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_acUNSMac(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_acUNSMac--(data==null)");
            return -1;
        }
        if (bArr.length > this.acUNSMac.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.acUNSMac;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.acUNSMac[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_acVerInfo(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_acVerInfo--(data==null)");
            return -1;
        }
        if (bArr.length > this.acVerInfo.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.acVerInfo;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.acVerInfo[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_cClearUserFile(char c11) {
        this.cClearUserFile = c11;
        return 0;
    }

    public int set_cClearWater(char c11) {
        this.cClearWater = c11;
        return 0;
    }

    public int set_cDelInvalidDrv(char c11) {
        this.cDelInvalidDrv = c11;
        return 0;
    }

    public int set_cDownAllDrv(char c11) {
        this.cDownAllDrv = c11;
        return 0;
    }

    public int set_cDownPCT(char c11) {
        this.cDownPCT = c11;
        return 0;
    }

    public int set_cDwnTMSDrv(char c11) {
        this.cDwnTMSDrv = c11;
        return 0;
    }

    public int set_lDependBase(int i11) {
        this.lDependBase = i11;
        return 0;
    }

    public int set_lDependSize(int i11) {
        this.lDependSize = i11;
        return 0;
    }

    public int set_lParaInfoOffset(int i11) {
        this.lParaInfoOffset = i11;
        return 0;
    }

    public int set_sFileNum(short s11) {
        this.sFileNum = s11;
        return 0;
    }
}
