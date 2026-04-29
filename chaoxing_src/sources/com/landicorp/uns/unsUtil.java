package com.landicorp.uns;

import android.util.Log;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class unsUtil {
    private static final String DEBUG_TAG = "unsUtil";

    public int unsUtil_CheckValid(byte[] bArr, int i11) {
        return new UNS_CheckValid().CheckValid(bArr, i11);
    }

    public UNS_EntireFileInfo unsUtil_GetEntireFileHeader(byte[] bArr, int i11) {
        UNS_GetEntireFileHeader uNS_GetEntireFileHeader = new UNS_GetEntireFileHeader();
        UNS_EntireFileInfo uNS_EntireFileInfo = new UNS_EntireFileInfo();
        uNS_GetEntireFileHeader.GetEntireFileHeader(bArr, i11, uNS_EntireFileInfo);
        return uNS_EntireFileInfo;
    }

    public int unsUtil_GetSubFileCount(byte[] bArr, int i11) {
        return new UNS_GetSubFileCount().GetSubFileCount(bArr, i11);
    }

    public UNS_SubFileInfo unsUtil_GetSubFileHeader(byte[] bArr, int i11, int i12) {
        UNS_GetSubFileHeader uNS_GetSubFileHeader = new UNS_GetSubFileHeader();
        UNS_SubFileInfo uNS_SubFileInfo = new UNS_SubFileInfo();
        uNS_GetSubFileHeader.GetSubFileHeader(bArr, i11, i12, uNS_SubFileInfo);
        return uNS_SubFileInfo;
    }

    public FILE_VersionInfo unsUtil_GetSubFileVersionInfo(byte[] bArr, int i11, int i12) {
        UNS_GetSubFileVersionInfo uNS_GetSubFileVersionInfo = new UNS_GetSubFileVersionInfo();
        FILE_VersionInfo fILE_VersionInfo = new FILE_VersionInfo();
        uNS_GetSubFileVersionInfo.GetSubFileVersionInfo(bArr, i11, i12, fILE_VersionInfo);
        return fILE_VersionInfo;
    }

    static {
        try {
            System.loadLibrary("landimposaudio");
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
        }
    }

    private byte[] getUnsBytes(String str) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                try {
                    fileInputStream.read(bArr);
                    try {
                        fileInputStream.close();
                        return bArr;
                    } catch (IOException unused) {
                        Log.d(DEBUG_TAG, "is.close() IOException");
                        return null;
                    }
                } catch (IOException unused2) {
                    Log.d(DEBUG_TAG, "is.read() IOException");
                    return null;
                }
            } catch (IOException unused3) {
                Log.d(DEBUG_TAG, "is.available() IOException");
                return null;
            }
        } catch (FileNotFoundException unused4) {
            Log.d(DEBUG_TAG, "FileNotFoundException");
            return null;
        }
    }

    public CMD_CrtVersionInfo unsUtil_GetCrtVersionInfo(byte[] bArr, int i11) {
        CMD_GetCrtVersionInfo cMD_GetCrtVersionInfo = new CMD_GetCrtVersionInfo();
        CMD_CrtVersionInfo cMD_CrtVersionInfo = new CMD_CrtVersionInfo();
        cMD_GetCrtVersionInfo.GetCrtVersionInfo(bArr, i11, cMD_CrtVersionInfo);
        return cMD_CrtVersionInfo;
    }

    public int unsUtil_GetPhaseValue(byte[] bArr, int i11) {
        return new CMD_GetPhaseValue().GetPhaseValue(bArr, i11);
    }

    public CMD_VersionInfo unsUtil_GetVersionInfo(byte[] bArr, int i11) {
        CMD_GetVersionInfo cMD_GetVersionInfo = new CMD_GetVersionInfo();
        CMD_VersionInfo cMD_VersionInfo = new CMD_VersionInfo();
        cMD_GetVersionInfo.GetVersionInfo(bArr, i11, cMD_VersionInfo);
        return cMD_VersionInfo;
    }

    public int unsUtil_CheckValid(String str) throws IOException {
        byte[] unsBytes = getUnsBytes(str);
        if (unsBytes == null) {
            return result.ERROR_UNS_FILE_PATH;
        }
        return unsUtil_CheckValid(unsBytes, unsBytes.length);
    }

    public int unsUtil_GetSubFileCount(String str) throws IOException {
        byte[] unsBytes = getUnsBytes(str);
        if (unsBytes == null) {
            return result.ERROR_UNS_FILE_PATH;
        }
        return unsUtil_GetSubFileCount(unsBytes, unsBytes.length);
    }

    public UNS_EntireFileInfo unsUtil_GetEntireFileHeader(String str) throws IOException {
        byte[] unsBytes = getUnsBytes(str);
        if (unsBytes == null) {
            return null;
        }
        return unsUtil_GetEntireFileHeader(unsBytes, unsBytes.length);
    }

    public UNS_SubFileInfo unsUtil_GetSubFileHeader(String str, int i11) throws IOException {
        byte[] unsBytes = getUnsBytes(str);
        if (unsBytes == null) {
            return null;
        }
        return unsUtil_GetSubFileHeader(unsBytes, unsBytes.length, i11);
    }

    public FILE_VersionInfo unsUtil_GetSubFileVersionInfo(String str, int i11) throws IOException {
        byte[] unsBytes = getUnsBytes(str);
        if (unsBytes == null) {
            return null;
        }
        return unsUtil_GetSubFileVersionInfo(unsBytes, unsBytes.length, i11);
    }

    private FILE_VersionInfo unsUtil_GetSubFileVersionInfo(byte[] bArr, int i11) {
        UNS_GetSubFileVersionInfo uNS_GetSubFileVersionInfo = new UNS_GetSubFileVersionInfo();
        FILE_VersionInfo fILE_VersionInfo = new FILE_VersionInfo();
        uNS_GetSubFileVersionInfo.GetSubFileVersionInfo(bArr, i11, fILE_VersionInfo);
        return fILE_VersionInfo;
    }

    private FILE_VersionInfo unsUtil_GetSubFileVersionInfo(String str) throws IOException {
        byte[] unsBytes = getUnsBytes(str);
        if (unsBytes == null) {
            return null;
        }
        return unsUtil_GetSubFileVersionInfo(unsBytes, unsBytes.length);
    }
}
