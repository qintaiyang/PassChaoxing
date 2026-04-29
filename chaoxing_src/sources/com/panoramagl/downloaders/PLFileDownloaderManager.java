package com.panoramagl.downloaders;

import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLFileDownloaderManager implements PLIFileDownloaderManager {
    private boolean mIsRunning = false;
    private List<PLIFileDownloader> mDownloaders = new ArrayList();
    private Thread mThread = null;
    private Runnable mThreadRunnable = new Runnable() { // from class: com.panoramagl.downloaders.PLFileDownloaderManager.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            while (PLFileDownloaderManager.this.isRunning()) {
                if (PLFileDownloaderManager.this.getDownloaders().size() > 0) {
                    try {
                        PLFileDownloaderManager.this.getDownloaders().get(0).download();
                        PLFileDownloaderManager.this.getDownloaders().remove(0);
                    } catch (Throwable unused) {
                    }
                } else {
                    PLFileDownloaderManager.this.stop();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    public void finalize() throws Throwable {
        this.mThread = null;
        this.mThreadRunnable = null;
        this.mDownloaders = null;
        super.finalize();
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloaderManager
    public void add(PLIFileDownloader pLIFileDownloader) {
        if (pLIFileDownloader != null) {
            synchronized (this.mDownloaders) {
                this.mDownloaders.add(pLIFileDownloader);
            }
        }
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloaderManager
    public void download(PLIFileDownloader pLIFileDownloader) {
        if (pLIFileDownloader != null) {
            synchronized (this.mDownloaders) {
                this.mDownloaders.add(pLIFileDownloader);
                start();
            }
        }
    }

    public List<PLIFileDownloader> getDownloaders() {
        List<PLIFileDownloader> list;
        synchronized (this.mDownloaders) {
            list = this.mDownloaders;
        }
        return list;
    }

    public Thread getThread() {
        return this.mThread;
    }

    public Runnable getThreadRunnable() {
        return this.mThreadRunnable;
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloaderManager
    public boolean isRunning() {
        boolean z11;
        synchronized (this.mDownloaders) {
            z11 = this.mIsRunning;
        }
        return z11;
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloaderManager
    public boolean remove(PLIFileDownloader pLIFileDownloader) {
        if (pLIFileDownloader == null || !this.mDownloaders.contains(pLIFileDownloader)) {
            return false;
        }
        synchronized (this.mDownloaders) {
            this.mDownloaders.remove(pLIFileDownloader);
        }
        return true;
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloaderManager
    public boolean removeAll() {
        if (this.mIsRunning) {
            return stop();
        }
        if (this.mDownloaders.size() <= 0) {
            return false;
        }
        synchronized (this.mDownloaders) {
            this.mDownloaders.clear();
        }
        return true;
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

    @Override // com.panoramagl.downloaders.PLIFileDownloaderManager
    public boolean start() {
        if (this.mIsRunning) {
            return false;
        }
        synchronized (this) {
            this.mIsRunning = true;
            Thread thread = new Thread(this.mThreadRunnable);
            this.mThread = thread;
            thread.start();
        }
        return true;
    }

    @Override // com.panoramagl.downloaders.PLIFileDownloaderManager
    public boolean stop() {
        if (!this.mIsRunning) {
            return false;
        }
        synchronized (this) {
            this.mIsRunning = false;
            this.mThread = null;
            int size = this.mDownloaders.size();
            for (int i11 = 0; i11 < size; i11++) {
                try {
                    this.mDownloaders.get(i11).stop();
                } catch (Throwable unused) {
                }
            }
            this.mDownloaders.clear();
        }
        return true;
    }
}
