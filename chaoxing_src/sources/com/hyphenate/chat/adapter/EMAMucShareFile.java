package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAMucShareFile extends EMABase {
    public EMAMucShareFile() {
        nativeInit();
    }

    public native void nativeFinalize();

    public native String nativeGetFileId();

    public native String nativeGetFileName();

    public native String nativeGetFileOwner();

    public native long nativeGetFileSize();

    public native long nativeGetUpdateTime();

    public native void nativeInit();

    public native void nativeInit(EMAMucShareFile eMAMucShareFile);

    public EMAMucShareFile(EMAMucShareFile eMAMucShareFile) {
        nativeInit(eMAMucShareFile);
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public String getFileId() {
        return nativeGetFileId();
    }

    public String getFileName() {
        return nativeGetFileName();
    }

    public String getFileOwner() {
        return nativeGetFileOwner();
    }

    public long getFileSize() {
        return nativeGetFileSize();
    }

    public long getUpdateTime() {
        return nativeGetUpdateTime();
    }
}
