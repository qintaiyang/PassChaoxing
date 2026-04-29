package com.panoramagl.downloaders;

import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.panoramagl.PLObjectBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class PLFileDownloaderBase extends PLObjectBase implements PLIFileDownloader {
    public static final int kDefaultMaxAttempts = 1;
    private boolean mIsRunning;
    private PLFileDownloaderListener mListener;
    private int mMaxAttempts;
    private Thread mThread;
    private Runnable mThreadRunnable;
    private String mURL;

    public PLFileDownloaderBase() {
        this(null, null);
    }

    public abstract byte[] downloadFile();

    public void finalize() throws Throwable {
        this.mURL = null;
        this.mThread = null;
        this.mThreadRunnable = null;
        this.mListener = null;
        super.finalize();
    }

    @Override // com.panoramagl.PLObjectBase
    public void initializeValues() {
        this.mURL = null;
        this.mIsRunning = false;
        this.mMaxAttempts = 1;
        this.mThread = null;
        this.mThreadRunnable = null;
        this.mListener = null;
    }

    public PLFileDownloaderBase(String str) {
        this(str, null);
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloader
    public byte[] download() {
        byte[] bArrDownloadFile;
        if (this.mIsRunning) {
            return null;
        }
        synchronized (this) {
            bArrDownloadFile = downloadFile();
        }
        return bArrDownloadFile;
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloader
    public boolean downloadAsynchronously() {
        if (this.mIsRunning) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.mThreadRunnable == null) {
                    this.mThreadRunnable = new Runnable() { // from class: com.panoramagl.downloaders.PLFileDownloaderBase.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            PLFileDownloaderBase.this.downloadFile();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    };
                }
                Thread thread = new Thread(this.mThreadRunnable);
                this.mThread = thread;
                thread.start();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloader
    public PLFileDownloaderListener getListener() {
        return this.mListener;
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloader
    public int getMaxAttempts() {
        return this.mMaxAttempts;
    }

    public Thread getThread() {
        return this.mThread;
    }

    public Runnable getThreadRunnable() {
        return this.mThreadRunnable;
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloader
    public String getURL() {
        return this.mURL;
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloader
    public boolean isRunning() {
        return this.mIsRunning;
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloader
    public PLIFileDownloader setListener(PLFileDownloaderListener pLFileDownloaderListener) {
        if (this.mIsRunning) {
            return this;
        }
        synchronized (this) {
            this.mListener = pLFileDownloaderListener;
        }
        return this;
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloader
    public PLIFileDownloader setMaxAttempts(int i11) {
        if (this.mIsRunning || i11 <= 0) {
            return this;
        }
        synchronized (this) {
            this.mMaxAttempts = i11;
        }
        return this;
    }

    public void setRunning(boolean z11) {
        this.mIsRunning = z11;
    }

    public void setThread(Thread thread) {
        this.mThread = thread;
    }

    public void setThreadRunnable(Runnable runnable) {
        this.mThreadRunnable = runnable;
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloader
    public PLIFileDownloader setURL(String str) {
        if (this.mIsRunning || str == null) {
            return this;
        }
        synchronized (this) {
            this.mURL = str.trim();
        }
        return this;
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloader
    public boolean stop() {
        if (!this.mIsRunning) {
            return false;
        }
        synchronized (this) {
            try {
                this.mIsRunning = false;
                this.mThread = null;
                PLFileDownloaderListener pLFileDownloaderListener = this.mListener;
                if (pLFileDownloaderListener != null) {
                    pLFileDownloaderListener.didStopDownload(this.mURL);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    public PLFileDownloaderBase(String str, PLFileDownloaderListener pLFileDownloaderListener) {
        this.mURL = str;
        this.mListener = pLFileDownloaderListener;
    }
}
