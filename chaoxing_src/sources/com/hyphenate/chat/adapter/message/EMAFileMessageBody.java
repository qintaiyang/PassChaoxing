package com.hyphenate.chat.adapter.message;

import android.net.Uri;
import com.hyphenate.chat.adapter.EMACallback;
import com.hyphenate.util.EMFileHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAFileMessageBody extends EMAMessageBody {
    public static final int EMDownloadStatus_DOWNLOADING = 0;
    public static final int EMDownloadStatus_FAILED = 2;
    public static final int EMDownloadStatus_PENDING = 3;
    public static final int EMDownloadStatus_SUCCESSED = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMADownloadStatus {
        DOWNLOADING,
        SUCCESSED,
        FAILED,
        PENDING
    }

    private EMAFileMessageBody() {
        this("", 5);
    }

    public native void nativeFinalize();

    public native void nativeInit(EMAFileMessageBody eMAFileMessageBody);

    public native void nativeInit(String str, int i11);

    public native void nativeSetDownloadCallback(EMACallback eMACallback);

    public native String nativedisplayName();

    public native int nativedownloadStatus();

    public native long nativefileLength();

    public native String nativelocalPath();

    public native String nativeremotePath();

    public native String nativesecretKey();

    public native void nativesetDisplayName(String str);

    public native void nativesetDownloadStatus(int i11);

    public native void nativesetFileLength(long j11);

    public native void nativesetLocalPath(String str);

    public native void nativesetRemotePath(String str);

    public native void nativesetSecretKey(String str);

    public EMAFileMessageBody(String str) {
        this(EMFileHelper.getInstance().formatInUri(str));
    }

    public void finalize() throws Throwable {
        if (this.type == 5) {
            nativeFinalize();
        }
        super.finalize();
    }

    public EMAFileMessageBody(Uri uri) {
        this(uri, 5);
    }

    public String displayName() {
        return nativedisplayName();
    }

    public EMADownloadStatus downloadStatus() {
        int iNativedownloadStatus = nativedownloadStatus();
        EMADownloadStatus eMADownloadStatus = EMADownloadStatus.DOWNLOADING;
        if (iNativedownloadStatus == eMADownloadStatus.ordinal()) {
            return eMADownloadStatus;
        }
        EMADownloadStatus eMADownloadStatus2 = EMADownloadStatus.SUCCESSED;
        if (iNativedownloadStatus == eMADownloadStatus2.ordinal()) {
            return eMADownloadStatus2;
        }
        EMADownloadStatus eMADownloadStatus3 = EMADownloadStatus.FAILED;
        if (iNativedownloadStatus == eMADownloadStatus3.ordinal()) {
            return eMADownloadStatus3;
        }
        return EMADownloadStatus.PENDING;
    }

    public long fileLength() {
        return nativefileLength();
    }

    public String getLocalUrl() {
        return nativelocalPath();
    }

    public String getRemoteUrl() {
        return nativeremotePath();
    }

    public String getSecret() {
        return nativesecretKey();
    }

    public void setDisplayName(String str) {
        nativesetDisplayName(str);
    }

    public void setDownloadCallback(EMACallback eMACallback) {
        nativeSetDownloadCallback(eMACallback);
    }

    public void setDownloadStatus(EMADownloadStatus eMADownloadStatus) {
        nativesetDownloadStatus(eMADownloadStatus.ordinal());
    }

    public void setFileLength(long j11) {
        nativesetFileLength(j11);
    }

    public void setLocalPath(String str) {
        nativesetLocalPath(str);
    }

    public void setRemotePath(String str) {
        nativesetRemotePath(str);
    }

    public void setSecretKey(String str) {
        nativesetSecretKey(str);
    }

    public EMAFileMessageBody(String str, int i11) {
        this(EMFileHelper.getInstance().formatInUri(str), i11);
    }

    public EMAFileMessageBody(Uri uri, int i11) {
        if (i11 == 5) {
            nativeInit(EMFileHelper.getInstance().uriToString(uri), i11);
        }
        this.type = i11;
    }

    public EMAFileMessageBody(EMAFileMessageBody eMAFileMessageBody) {
        nativeInit(eMAFileMessageBody);
    }
}
