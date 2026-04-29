package com.landicorp.uns;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FILE_VersionInfo {
    private static final String DEBUG_TAG = "FILE_VersionInfo";
    public byte[] ucPlatform = new byte[11];
    public byte[] ucSubPlatform = new byte[5];
    public byte[] ucFileType = new byte[11];
    public byte[] ucMaintainerID = new byte[5];
    public byte[] ucFileLevel = new byte[2];
    public byte[] ucFileSN = new byte[4];
    public byte[] ucVersion = new byte[5];
    public byte[] ucDependVer = new byte[5];
    public byte[] ucVerFlag = new byte[3];
    public byte[] Year = new byte[5];
    public byte[] Month = new byte[3];
    public byte[] Day = new byte[3];

    public byte[] get_Day() {
        return this.Day;
    }

    public byte[] get_Month() {
        return this.Month;
    }

    public byte[] get_Year() {
        return this.Year;
    }

    public byte[] get_ucDependVer() {
        return this.ucDependVer;
    }

    public byte[] get_ucFileLevel() {
        return this.ucFileLevel;
    }

    public byte[] get_ucFileSN() {
        return this.ucFileSN;
    }

    public byte[] get_ucFileType() {
        return this.ucFileType;
    }

    public byte[] get_ucMaintainerID() {
        return this.ucMaintainerID;
    }

    public byte[] get_ucPlatform() {
        return this.ucPlatform;
    }

    public byte[] get_ucSubPlatform() {
        return this.ucSubPlatform;
    }

    public byte[] get_ucVerFlag() {
        return this.ucVerFlag;
    }

    public byte[] get_ucVersion() {
        return this.ucVersion;
    }

    public int set_Day(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_Day--(data==null)");
            return -1;
        }
        if (bArr.length > this.Day.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.Day;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.Day[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_Month(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_Month--(data==null)");
            return -1;
        }
        if (bArr.length > this.Month.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.Month;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.Month[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_Year(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_Year--(data==null)");
            return -1;
        }
        if (bArr.length > this.Year.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.Year;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.Year[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucDependVer(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucDependVer--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucDependVer.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucDependVer;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucDependVer[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucFileLevel(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucFileLevel--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucFileLevel.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucFileLevel;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucFileLevel[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucFileSN(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucFileSN--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucFileSN.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucFileSN;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucFileSN[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucFileType(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucFileType--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucFileType.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucFileType;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucFileType[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucMaintainerID(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucMaintainerID--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucMaintainerID.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucMaintainerID;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucMaintainerID[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucPlatform(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucPlatform--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucPlatform.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucPlatform;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucPlatform[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucSubPlatform(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucSubPlatform--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucSubPlatform.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucSubPlatform;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucSubPlatform[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucVerFlag(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucVerFlag--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucVerFlag.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucVerFlag;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucVerFlag[i12] = bArr[i12];
            }
        }
        return 0;
    }

    public int set_ucVersion(byte[] bArr) {
        if (bArr == null) {
            Log.e(DEBUG_TAG, "set_ucVersion--(data==null)");
            return -1;
        }
        if (bArr.length > this.ucVersion.length) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.ucVersion;
                if (i11 >= bArr2.length) {
                    break;
                }
                bArr2[i11] = bArr[i11];
                i11++;
            }
        } else {
            for (int i12 = 0; i12 < bArr.length; i12++) {
                this.ucVersion[i12] = bArr[i12];
            }
        }
        return 0;
    }
}
