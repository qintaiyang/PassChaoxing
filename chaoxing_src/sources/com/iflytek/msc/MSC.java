package com.iflytek.msc;

import android.graphics.Bitmap;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.io.FileDescriptor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MSC {

    /* renamed from: a */
    private static boolean f106110a;

    public static int AIUIClear(char[] cArr) {
        return 0;
    }

    public static int AIUIDataWrite(char[] cArr, byte[] bArr, byte[] bArr2, byte[] bArr3, int i11, MSCSessionInfo mSCSessionInfo) {
        return 0;
    }

    public static int AIUIGetParam(char[] cArr, byte[] bArr, MSCSessionInfo mSCSessionInfo) {
        return 0;
    }

    public static int AIUIRegisterNotify(char[] cArr, String str, String str2, String str3, String str4, String str5, Object obj) {
        return 0;
    }

    public static int AIUISendLog(char[] cArr, byte[] bArr, byte[] bArr2, int i11, MSCSessionInfo mSCSessionInfo) {
        return 0;
    }

    public static final char[] AIUISessionBegin(byte[] bArr, MSCSessionInfo mSCSessionInfo) {
        return null;
    }

    public static int AIUISessionEnd(char[] cArr, byte[] bArr) {
        return 0;
    }

    public static int AIUISetParam(char[] cArr, byte[] bArr, byte[] bArr2) {
        return 0;
    }

    public static int AIUISyncData(char[] cArr, byte[] bArr, byte[] bArr2, int i11, int i12, MSCSessionInfo mSCSessionInfo) {
        return 0;
    }

    public static final native int DebugLog(boolean z11);

    public static final native int QHCRDataWrite(char[] cArr, byte[] bArr, byte[] bArr2, int i11, int i12);

    public static final int QHCRFini() {
        return 0;
    }

    public static final native byte[] QHCRGetResult(char[] cArr, byte[] bArr, MSCSessionInfo mSCSessionInfo);

    public static final native int QHCRInit(byte[] bArr);

    public static final native int QHCRLogEvent(char[] cArr, byte[] bArr, byte[] bArr2);

    public static final native char[] QHCRSessionBegin(byte[] bArr, MSCSessionInfo mSCSessionInfo);

    public static final int QHCRSessionEnd(char[] cArr, byte[] bArr) {
        return 0;
    }

    public static native byte[] QIFDFacedetect(Bitmap bitmap, int i11, Object obj);

    public static native int QIFDFini();

    public static native void QIFDInit(byte[] bArr, Object obj);

    public static native byte[] QIFDMultitracker(byte[] bArr, int i11, int i12, int i13, int i14, int i15, Object obj);

    public static final native int QISEAudioWrite(char[] cArr, byte[] bArr, int i11, int i12, MSCSessionInfo mSCSessionInfo);

    public static final int QISEFini() {
        return 0;
    }

    public static final native int QISEGetParam(char[] cArr, byte[] bArr, MSCSessionInfo mSCSessionInfo);

    public static final native byte[] QISEGetResult(char[] cArr, MSCSessionInfo mSCSessionInfo);

    public static final int QISEInit(byte[] bArr) {
        return 0;
    }

    public static final native char[] QISESessionBegin(byte[] bArr, byte[] bArr2, MSCSessionInfo mSCSessionInfo);

    public static final native int QISESessionEnd(char[] cArr, byte[] bArr);

    public static final native int QISETextPut(char[] cArr, byte[] bArr, byte[] bArr2);

    public static final native int QISRAudioWrite(char[] cArr, byte[] bArr, int i11, int i12, MSCSessionInfo mSCSessionInfo);

    public static final native int QISRBuildGrammar(byte[] bArr, byte[] bArr2, int i11, byte[] bArr3, String str, Object obj);

    public static final int QISRFini() {
        return 0;
    }

    public static final native int QISRGetParam(char[] cArr, byte[] bArr, MSCSessionInfo mSCSessionInfo);

    public static final native byte[] QISRGetResult(char[] cArr, MSCSessionInfo mSCSessionInfo);

    public static final int QISRGrammarActivate(char[] cArr, byte[] bArr, byte[] bArr2) {
        return 0;
    }

    public static final int QISRInit(byte[] bArr) {
        return 0;
    }

    public static final int QISRLogEvent(char[] cArr, byte[] bArr, byte[] bArr2) {
        return 0;
    }

    public static final native int QISRRegisterNotify(char[] cArr, String str, String str2, String str3, Object obj);

    public static final native char[] QISRSessionBegin(byte[] bArr, byte[] bArr2, MSCSessionInfo mSCSessionInfo);

    public static final native int QISRSessionEnd(char[] cArr, byte[] bArr);

    public static final native int QISRSetParam(char[] cArr, byte[] bArr, byte[] bArr2);

    public static final native int QISRUpdateLexicon(byte[] bArr, byte[] bArr2, int i11, byte[] bArr3, String str, Object obj);

    public static final byte[] QISRUploadData(char[] cArr, byte[] bArr, byte[] bArr2, int i11, byte[] bArr3, MSCSessionInfo mSCSessionInfo) {
        return null;
    }

    public static final native int QISVAudioWrite(char[] cArr, char[] cArr2, byte[] bArr, int i11, int i12, MSCSessionInfo mSCSessionInfo);

    public static final int QISVFini() {
        return 0;
    }

    public static final native int QISVGetParam(char[] cArr, byte[] bArr, MSCSessionInfo mSCSessionInfo);

    public static final native byte[] QISVGetResult(char[] cArr, char[] cArr2, MSCSessionInfo mSCSessionInfo);

    public static final int QISVInit(byte[] bArr) {
        return 0;
    }

    public static final native char[] QISVQueDelModel(byte[] bArr, byte[] bArr2, MSCSessionInfo mSCSessionInfo);

    public static final native int QISVQueDelModelRelease(char[] cArr);

    public static final native char[] QISVSessionBegin(byte[] bArr, byte[] bArr2, MSCSessionInfo mSCSessionInfo);

    public static final native int QISVSessionEnd(char[] cArr, byte[] bArr);

    public static final native int QIVWAudioWrite(char[] cArr, byte[] bArr, int i11, int i12, MSCSessionInfo mSCSessionInfo);

    public static final native int QIVWGetResInfo(byte[] bArr, byte[] bArr2, MSCSessionInfo mSCSessionInfo);

    public static final native int QIVWRegisterNotify(char[] cArr, String str, Object obj);

    public static final native int QIVWResMerge(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static final native char[] QIVWSessionBegin(byte[] bArr, byte[] bArr2, MSCSessionInfo mSCSessionInfo);

    public static final native int QIVWSessionEnd(char[] cArr, byte[] bArr);

    public static final native int QMFVDataWrite(char[] cArr, byte[] bArr, byte[] bArr2, int i11, MSCSessionInfo mSCSessionInfo);

    public static final native int QMFVGetParam(char[] cArr, byte[] bArr, MSCSessionInfo mSCSessionInfo);

    public static final byte[] QMFVGetResult(char[] cArr, MSCSessionInfo mSCSessionInfo) {
        return null;
    }

    public static final native int QMFVRegisterNotify(char[] cArr, String str, String str2, String str3, Object obj);

    public static final native char[] QMFVSessionBegin(byte[] bArr, MSCSessionInfo mSCSessionInfo);

    public static final native int QMFVSessionEnd(char[] cArr, byte[] bArr);

    public static final native int QMFVSetParam(char[] cArr, byte[] bArr, byte[] bArr2);

    public static final int QMSPDownload(byte[] bArr, byte[] bArr2, Object obj) {
        return 0;
    }

    public static final native byte[] QMSPDownloadData(byte[] bArr, MSCSessionInfo mSCSessionInfo);

    public static final native int QMSPGetParam(byte[] bArr, MSCSessionInfo mSCSessionInfo);

    public static final native byte[] QMSPGetVersion(byte[] bArr, MSCSessionInfo mSCSessionInfo);

    public static final native int QMSPLogOut();

    public static final native int QMSPLogin(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static final int QMSPRegisterNotify(String str, String str2) {
        return 0;
    }

    public static final native byte[] QMSPSearch(byte[] bArr, byte[] bArr2, MSCSessionInfo mSCSessionInfo);

    public static final native int QMSPSetParam(byte[] bArr, byte[] bArr2);

    public static final native byte[] QMSPUploadData(byte[] bArr, byte[] bArr2, int i11, byte[] bArr3, MSCSessionInfo mSCSessionInfo);

    public static final native byte[] QTTSAudioGet(char[] cArr, MSCSessionInfo mSCSessionInfo);

    public static final native char[] QTTSAudioInfo(char[] cArr);

    public static final native int QTTSFini();

    public static final native int QTTSGetParam(char[] cArr, byte[] bArr, MSCSessionInfo mSCSessionInfo);

    public static final native int QTTSInit(byte[] bArr);

    public static final native char[] QTTSSessionBegin(byte[] bArr, MSCSessionInfo mSCSessionInfo);

    public static final native int QTTSSessionEnd(char[] cArr, byte[] bArr);

    public static final native int QTTSTextPut(char[] cArr, byte[] bArr);

    public static final native int SetLogLevel(int i11);

    public static final int UMSPLogin(byte[] bArr, byte[] bArr2, byte[] bArr3, Object obj) {
        return 0;
    }

    public static native boolean doARGB2Gray(Bitmap bitmap, Bitmap bitmap2);

    public static final native int getFileDescriptorFD(FileDescriptor fileDescriptor);

    public static boolean isIflyVersion() {
        DebugLog.LogD("MSC ifly ver: true");
        return true;
    }

    public static boolean isLoaded() {
        return f106110a;
    }

    public static boolean loadLibrary(String str) {
        boolean z11 = f106110a;
        if (z11) {
            return z11;
        }
        try {
            System.loadLibrary(str);
            f106110a = true;
            DebugLog.LogD("loadLibrary " + str + " success");
        } catch (UnsatisfiedLinkError e11) {
            DebugLog.LogE("loadLibrary " + str + " error:" + e11);
            f106110a = false;
        }
        return f106110a;
    }
}
