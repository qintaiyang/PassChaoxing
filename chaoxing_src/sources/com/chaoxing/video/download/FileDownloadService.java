package com.chaoxing.video.download;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.StatFs;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.video.database.SSVideoLocalVideoBean;
import com.chaoxing.video.download.InterfaceC24895h;
import ht.C33691f;
import ht.C33692g;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FileDownloadService extends Service {

    /* renamed from: f */
    public static final String f94588f = "System.out";

    /* renamed from: a */
    public Map<String, C24885c> f94589a;

    /* renamed from: b */
    public C33692g f94590b;

    /* renamed from: c */
    public C33691f f94591c;

    /* renamed from: d */
    public BinderC24884b f94592d;

    /* renamed from: e */
    public final int f94593e = 3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.download.FileDownloadService$a */
    public class C24883a implements InterfaceC24892e {

        /* renamed from: a */
        public Set<InterfaceC24892e> f94594a = new HashSet();

        public C24883a() {
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        /* renamed from: a */
        public void mo26079a(String videoId, int length) {
            Iterator<InterfaceC24892e> it = this.f94594a.iterator();
            while (it.hasNext()) {
                it.next().mo26079a(videoId, length);
            }
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        /* renamed from: b */
        public void mo26080b(String videoId) {
            Iterator<InterfaceC24892e> it = this.f94594a.iterator();
            while (it.hasNext()) {
                it.next().mo26080b(videoId);
            }
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        /* renamed from: c */
        public void mo26081c(String videoId, Exception e11) {
            Iterator<InterfaceC24892e> it = this.f94594a.iterator();
            while (it.hasNext()) {
                it.next().mo26081c(videoId, e11);
            }
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        /* renamed from: d */
        public void mo26082d(String videoId) {
            Iterator<InterfaceC24892e> it = this.f94594a.iterator();
            while (it.hasNext()) {
                it.next().mo26082d(videoId);
            }
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        /* renamed from: e */
        public void mo26083e(String videoId, int exist, int total) {
            Iterator<InterfaceC24892e> it = this.f94594a.iterator();
            while (it.hasNext()) {
                it.next().mo26083e(videoId, exist, total);
            }
        }

        /* renamed from: g */
        public void m101719g(InterfaceC24892e downloadListener) {
            this.f94594a.add(downloadListener);
        }

        /* renamed from: h */
        public void m101720h(InterfaceC24892e downloadListener) {
            this.f94594a.remove(downloadListener);
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        public void onComplete(String videoId) {
            Iterator<InterfaceC24892e> it = this.f94594a.iterator();
            while (it.hasNext()) {
                it.next().onComplete(videoId);
            }
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        /* renamed from: f */
        public void mo26084f(String videoId) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.download.FileDownloadService$b */
    public class BinderC24884b extends InterfaceC24895h.b {
        public BinderC24884b() {
        }

        /* renamed from: k */
        public void m101721k(String videoId, InterfaceC24892e downloadListener) {
            C24885c c24885c = (C24885c) FileDownloadService.this.f94589a.get(videoId);
            if (c24885c == null) {
                return;
            }
            c24885c.getDownloadListenerManager().m101719g(downloadListener);
        }

        /* renamed from: n */
        public void m101722n(SSVideoLocalVideoBean localVideoBean) {
            C24885c c24885c = (C24885c) FileDownloadService.this.f94589a.get(localVideoBean.getVideoId());
            if (c24885c == null) {
                return;
            }
            c24885c.stopDownloader();
            c24885c.getDownloadListenerManager().mo26080b(localVideoBean.getVideoId());
            FileDownloadService.this.f94589a.remove(localVideoBean.getVideoId());
            if (localVideoBean.getLocalPath() != null) {
                File file = new File(localVideoBean.getLocalPath());
                if (file.exists()) {
                    file.delete();
                }
            }
            FileDownloadService.this.f94591c.m136357a(localVideoBean.getVideoId());
        }

        /* renamed from: r */
        public boolean m101723r(String videoId) {
            return FileDownloadService.this.f94589a.containsKey(videoId);
        }

        /* renamed from: s */
        public void m101724s(SSVideoLocalVideoBean localVideoBean) {
            C24885c c24885c = (C24885c) FileDownloadService.this.f94589a.get(localVideoBean.getVideoId());
            if (c24885c == null) {
                return;
            }
            c24885c.stopDownloader();
            FileDownloadService.this.f94589a.remove(localVideoBean.getVideoId());
        }

        /* renamed from: t */
        public void m101725t(String videoId, InterfaceC24892e downloadListener) {
            C24885c c24885c = (C24885c) FileDownloadService.this.f94589a.get(videoId);
            if (c24885c == null) {
                return;
            }
            c24885c.getDownloadListenerManager().m101720h(downloadListener);
        }

        /* renamed from: u */
        public void m101726u(SSVideoLocalVideoBean localVideoBean, InterfaceC24892e downloadListener) {
            if (m101723r(localVideoBean.getVideoId())) {
                m101725t(localVideoBean.getVideoId(), downloadListener);
                m101721k(localVideoBean.getVideoId(), downloadListener);
            } else {
                if (FileDownloadService.this.f94589a.size() >= 3) {
                    downloadListener.mo26084f(localVideoBean.getVideoId());
                    return;
                }
                C24885c c24885c = FileDownloadService.this.new C24885c(downloadListener);
                c24885c.setRemoteFilePath(localVideoBean.getRemoteFileUrl());
                c24885c.setVideoId(localVideoBean.getVideoId());
                c24885c.setSaveFileName(localVideoBean.getLocalPath());
                c24885c.setDownloadSize(0);
                c24885c.start();
                FileDownloadService.this.f94589a.put(localVideoBean.getVideoId(), c24885c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.download.FileDownloadService$c */
    public class C24885c extends Thread {
        private C24883a downloadListenerManager;
        private int downloadSize;
        private C24894g downloader = null;
        private int fileLen;
        private String remoteFilePath;
        private String saveFileName;
        private String videoId;

        public C24885c(InterfaceC24892e downloadListener) {
            C24883a c24883a = FileDownloadService.this.new C24883a();
            this.downloadListenerManager = c24883a;
            c24883a.m101719g(downloadListener);
        }

        public C24883a getDownloadListenerManager() {
            return this.downloadListenerManager;
        }

        public int getFileLen() {
            return this.fileLen;
        }

        public long getSDCardAviailSize() {
            StatFs statFs = new StatFs(C39258a.m159706h(FileDownloadService.this.getApplicationContext()).getDirectory().getPath());
            long blockSize = statFs.getBlockSize();
            long availableBlocks = statFs.getAvailableBlocks();
            C6335d.m22919d().mo22909i("System.out", "SDCard block size===============" + blockSize);
            C6335d.m22919d().mo22909i("System.out", "SDCard available block count===============" + availableBlocks);
            return blockSize * availableBlocks;
        }

        public String getVideoId() {
            return this.videoId;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C24894g c24894g = new C24894g(FileDownloadService.this.f94591c, this.videoId, this.remoteFilePath, this.saveFileName, 1, this.downloadSize);
            this.downloader = c24894g;
            try {
                c24894g.m101751g(this.downloadListenerManager);
                int iM101748d = this.downloader.m101748d();
                this.fileLen = iM101748d;
                if (iM101748d <= 0) {
                    this.downloadListenerManager.mo26081c(this.videoId, null);
                    return;
                }
                this.downloadListenerManager.mo26079a(this.videoId, iM101748d);
                if (getSDCardAviailSize() < this.fileLen) {
                    this.downloadListenerManager.mo26082d(this.videoId);
                    return;
                }
                C6335d.m22919d().mo22909i("System.out", "File Service fileSize " + this.fileLen);
                this.downloader.m101746b();
                if (this.downloader.m101750f()) {
                    FileDownloadService.this.f94591c.m136357a(this.videoId);
                    C24883a c24883a = this.downloadListenerManager;
                    if (c24883a != null) {
                        c24883a.onComplete(this.videoId);
                    }
                    C6335d.m22919d().mo22909i("System.out", this.videoId + " download finished11111111111111111");
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        public void setDownloadListenerManager(C24883a downloadListenerManager) {
            this.downloadListenerManager = downloadListenerManager;
        }

        public void setDownloadSize(int downloadSize) {
            this.downloadSize = downloadSize;
        }

        public void setRemoteFilePath(String remoteFilePath) {
            this.remoteFilePath = remoteFilePath;
        }

        public void setSaveFileName(String saveFileName) {
            this.saveFileName = saveFileName;
        }

        public void setVideoId(String videoId) {
            this.videoId = videoId;
        }

        public void stopDownloader() {
            C24894g c24894g = this.downloader;
            if (c24894g != null) {
                c24894g.m101752h();
            }
        }
    }

    /* renamed from: c */
    public final void m101718c() {
        Iterator<String> it = this.f94589a.keySet().iterator();
        while (it.hasNext()) {
            this.f94589a.get(it.next()).stopDownloader();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f94592d;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f94589a = new HashMap();
        this.f94590b = C33692g.m136364m(this);
        this.f94591c = C33691f.m136356e(this);
        this.f94592d = new BinderC24884b();
    }

    @Override // android.app.Service
    public void onDestroy() {
        m101718c();
        C33692g c33692g = this.f94590b;
        if (c33692g != null) {
            c33692g.m136386w();
        }
    }
}
