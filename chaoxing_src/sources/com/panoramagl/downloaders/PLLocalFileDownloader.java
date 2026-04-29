package com.panoramagl.downloaders;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLLocalFileDownloader extends PLFileDownloaderBase {
    private Context mContext;

    public PLLocalFileDownloader(Context context) {
        this(context, null, null);
    }

    @Override // com.panoramagl.downloaders.PLFileDownloaderBase
    public void finalize() throws Throwable {
        this.mContext = null;
        super.finalize();
    }

    public PLLocalFileDownloader(Context context, String str) {
        this(context, str, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(1:10)|13|(1:15)(4:16|(2:18|(2:20|21)(1:22))(0)|49|50)|64|23|(6:25|(1:27)|59|31|49|50)(2:35|36)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009f, code lost:
    
        r5 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ba, code lost:
    
        if (isRunning() != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bc, code lost:
    
        com.panoramagl.utils.PLLog.error("PLLocalFileDownloader::downloadFile", r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bf, code lost:
    
        if (r1 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c1, code lost:
    
        r3.didErrorDownload(r2, r5.toString(), -1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ca, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d3, code lost:
    
        if (r8 != null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d5, code lost:
    
        r8.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00da, code lost:
    
        com.panoramagl.utils.PLLog.error("PLLocalFileDownloader::downloadFile", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00dd, code lost:
    
        throw r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    @Override // com.panoramagl.downloaders.PLFileDownloaderBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] downloadFile() throws IOException {
        InputStream fileInputStream;
        setRunning(true);
        String url = getURL();
        PLFileDownloaderListener listener = getListener();
        boolean z11 = listener != null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArr = null;
        try {
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        if (!isRunning()) {
            throw new PLRequestInvalidatedException(url);
        }
        if (z11) {
            listener.didBeginDownload(url, jCurrentTimeMillis);
        }
        if (!url.startsWith("res://")) {
            if (url.startsWith("file://")) {
                File file = new File(url.substring(7));
                fileInputStream = file.canRead() ? new FileInputStream(file) : null;
            }
            setRunning(false);
            return bArr;
        }
        int iLastIndexOf = url.lastIndexOf("/");
        fileInputStream = this.mContext.getResources().openRawResource(this.mContext.getResources().getIdentifier(url.substring(iLastIndexOf + 1), url.substring(6, iLastIndexOf), this.mContext.getPackageName()));
        if (!isRunning()) {
            throw new PLRequestInvalidatedException(url);
        }
        bArr = new byte[fileInputStream.available()];
        fileInputStream.read(bArr);
        if (z11) {
            listener.didProgressDownload(url, 100);
            listener.didEndDownload(url, bArr, System.currentTimeMillis() - jCurrentTimeMillis);
        }
        setRunning(false);
        return bArr;
    }

    public Context getContext() {
        return this.mContext;
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public PLLocalFileDownloader(Context context, String str, PLFileDownloaderListener pLFileDownloaderListener) {
        super(str, pLFileDownloaderListener);
        this.mContext = context;
    }
}
