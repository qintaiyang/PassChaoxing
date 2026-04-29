package com.chaoxing.video.download;

import com.chaoxing.android.log.C6335d;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import org.apache.http.protocol.HTTP;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.download.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24891d extends Thread {
    private static final String TAG = "System.out";
    private int block;
    private int downLength;
    private URL downUrl;
    private C24894g downloader;
    private String fileId;
    private boolean finish = false;
    private boolean isStoped = false;
    private File saveFile;
    private int threadId;

    public void stopThread() {
        this.isStoped = true;
    }

    public int getDownLength() {
        return this.downLength;
    }

    public String getFileId() {
        return this.fileId;
    }

    public int getThreadId() {
        return this.threadId;
    }

    public boolean isFinish() {
        return this.finish;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws IOException {
        int i11 = this.downLength;
        int i12 = this.block;
        if (i11 < i12) {
            int i13 = this.threadId;
            int i14 = ((i13 - 1) * i12) + i11;
            int i15 = (i12 * i13) - 1;
            try {
                InputStream inputStreamM139172b = C35095f.m139231m(this.downUrl).m139274k("Range", "bytes=" + i14 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i15).m139274k("User-Agent", "Mozilla/4.0 (compatible; MSIE 8.0; Windows NT 5.2; Trident/4.0; .NET CLR 1.1.4322; .NET CLR 2.0.50727; .NET CLR 3.0.04506.30; .NET CLR 3.0.4506.2152; .NET CLR 3.5.30729)").m139274k("Connection", HTTP.CONN_KEEP_ALIVE).m139278o().m139185B(2147483647L, TimeUnit.MILLISECONDS).m139209v().m139172b();
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.saveFile, "rwd");
                    try {
                        randomAccessFile.seek(i14);
                        byte[] bArr = new byte[524288];
                        while (true) {
                            int i16 = inputStreamM139172b.read(bArr, 0, 1024);
                            if (i16 == -1 || this.isStoped) {
                                break;
                            }
                            randomAccessFile.write(bArr, 0, i16);
                            this.downLength += i16;
                            this.downloader.m101745a(i16);
                        }
                        randomAccessFile.close();
                        inputStreamM139172b.close();
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (this.isStoped) {
                return;
            }
            C6335d.m22919d().mo22909i("System.out", "Thread " + this.threadId + " download finish");
            this.finish = true;
        }
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public C24891d(C24894g downloader, URL downUrl, File saveFile, int block, int downLength, int threadId) {
        this.downUrl = downUrl;
        this.saveFile = saveFile;
        this.block = block;
        this.downloader = downloader;
        this.threadId = threadId;
        this.downLength = downLength;
    }
}
