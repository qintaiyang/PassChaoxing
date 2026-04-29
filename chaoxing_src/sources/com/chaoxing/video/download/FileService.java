package com.chaoxing.video.download;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.StatFs;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.video.database.SSVideoCategoryBean;
import com.chaoxing.video.database.SSVideoLocalVideoBean;
import ht.C33690e;
import ht.C33691f;
import ht.C33692g;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.Iterator;
import java.util.Vector;
import okio.C38239s0;
import okio.InterfaceC38192e1;
import p678j9.C35095f;
import p733l4.C37319a;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FileService extends Service {

    /* renamed from: f */
    public static final String f94597f = "System.out";

    /* renamed from: a */
    public Vector<C24887b> f94598a;

    /* renamed from: b */
    public int f94599b;

    /* renamed from: c */
    public C33690e f94600c;

    /* renamed from: d */
    public C33692g f94601d;

    /* renamed from: e */
    public C33691f f94602e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.download.FileService$a */
    public class C24886a implements InterfaceC24888a {

        /* renamed from: a */
        public final /* synthetic */ SSVideoLocalVideoBean f94603a;

        public C24886a(final SSVideoLocalVideoBean val$localVideoBean) {
            this.f94603a = val$localVideoBean;
        }

        @Override // com.chaoxing.video.download.InterfaceC24888a
        /* renamed from: a */
        public long mo101734a(long fileLen) {
            if (fileLen <= 0) {
                FileService.this.f94599b = -1;
                return -1L;
            }
            FileService.this.f94599b = 0;
            this.f94603a.setFileLength((int) fileLen);
            C6335d.m22919d().mo22909i("System.out", "create downloader  file length=========================== " + this.f94603a.getFileLength());
            if (FileService.this.f94601d != null) {
                FileService.this.f94601d.m136379p(this.f94603a);
            }
            return 0L;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.download.FileService$b */
    public class C24887b extends Thread {
        private int downloadSize;
        private int fileLen;
        private InterfaceC24888a fileLenListener;
        private String remoteFilePath;
        private String saveFileName;
        private String savePath;
        private String videoId;
        C24894g loader = null;
        private int lastSize = 0;

        public C24887b(InterfaceC24888a listener) {
            this.fileLenListener = listener;
        }

        public int getFileLen() {
            return this.fileLen;
        }

        public long getSDCardAviailSize() {
            StatFs statFs = new StatFs(C39258a.m159706h(FileService.this.getApplicationContext()).getDirectory().getPath());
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
            C24894g c24894g = new C24894g(FileService.this.f94602e, this.videoId, this.remoteFilePath, this.saveFileName, 1, this.downloadSize);
            this.loader = c24894g;
            try {
                int iM101748d = c24894g.m101748d();
                this.fileLen = iM101748d;
                InterfaceC24888a interfaceC24888a = this.fileLenListener;
                if (interfaceC24888a != null) {
                    interfaceC24888a.mo101734a(iM101748d);
                }
                if (getSDCardAviailSize() < this.fileLen) {
                    Intent action = new Intent().setAction("com.chaoxing.video.download.DownloadBroadcastReceiver");
                    Bundle bundle = new Bundle();
                    bundle.putString("videoId", this.videoId);
                    bundle.putString("msg", "SD卡空间不足！");
                    bundle.putInt("type", 1);
                    action.putExtras(bundle);
                    LocalBroadcastManager.getInstance(FileService.this.getApplicationContext()).sendBroadcast(action);
                    return;
                }
                this.lastSize = this.downloadSize;
                C6335d.m22919d().mo22909i("System.out", "File Service fileSize " + this.fileLen);
                if (this.loader.m101750f()) {
                    SSVideoLocalVideoBean sSVideoLocalVideoBean = new SSVideoLocalVideoBean();
                    sSVideoLocalVideoBean.setDownloadStatus(0);
                    if (FileService.this.f94601d != null) {
                        FileService.this.f94601d.m136383t(this.remoteFilePath, sSVideoLocalVideoBean);
                    }
                    Intent action2 = new Intent().setAction("com.chaoxing.video.download.DownloadBroadcastReceiver");
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("videoId", this.videoId);
                    bundle2.putInt("progress", this.fileLen);
                    bundle2.putInt("fileLen", this.fileLen);
                    bundle2.putInt("status", 0);
                    bundle2.putInt("type", 0);
                    action2.putExtras(bundle2);
                    LocalBroadcastManager.getInstance(FileService.this.getApplicationContext()).sendBroadcast(action2);
                    FileService.this.f94602e.m136357a(this.videoId);
                    C6335d.m22919d().mo22909i("System.out", this.videoId + " download finished11111111111111111");
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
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

        public void setSavePath(String savePath) {
            this.savePath = savePath;
        }

        public void setVideoId(String videoId) {
            this.videoId = videoId;
        }

        public void stopDownloader() {
            C24894g c24894g = this.loader;
            if (c24894g != null) {
                c24894g.m101752h();
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* renamed from: d */
    public final void m101730d(Bundle bundle) throws IOException {
        SSVideoLocalVideoBean sSVideoLocalVideoBean = (SSVideoLocalVideoBean) bundle.getSerializable("localVideoBean");
        C6335d.m22919d().mo22909i("System.out", "localVideoBean remoteFileName------------>" + sSVideoLocalVideoBean.getRemoteFileUrl());
        C6335d.m22919d().mo22909i("System.out", "localVideoBean FileName------------>" + sSVideoLocalVideoBean.getFileName());
        C6335d.m22919d().mo22909i("System.out", "first down-----------");
        sSVideoLocalVideoBean.setDownloadStatus(1);
        SSVideoCategoryBean sSVideoCategoryBean = null;
        try {
            C33690e c33690e = this.f94600c;
            if (c33690e != null) {
                sSVideoCategoryBean = c33690e.m136351d(sSVideoLocalVideoBean.getCateId());
            }
        } catch (SQLException e11) {
            e11.printStackTrace();
        }
        if (sSVideoCategoryBean != null) {
            sSVideoLocalVideoBean.setLocalPath(new File(C37319a.m153571b(getApplicationContext(), "video", sSVideoCategoryBean.getStrCateName()).getDirectory(), sSVideoLocalVideoBean.getFileName() + ".mp4").getAbsolutePath());
        } else {
            sSVideoCategoryBean = new SSVideoCategoryBean();
            sSVideoCategoryBean.setStrCateId(sSVideoLocalVideoBean.getCateId());
            sSVideoCategoryBean.setStrCateName(sSVideoLocalVideoBean.getCateName());
            C33690e c33690e2 = this.f94600c;
            if (c33690e2 != null) {
                c33690e2.m136355i(sSVideoCategoryBean);
            }
            sSVideoLocalVideoBean.setLocalPath(new File(C37319a.m153571b(getApplicationContext(), "video", sSVideoLocalVideoBean.getCateName()).getDirectory(), sSVideoLocalVideoBean.getFileName() + ".mp4").getAbsolutePath());
        }
        try {
            InputStream inputStreamM139172b = C35095f.m139230l(sSVideoLocalVideoBean.getRemoteCoverUrl()).m139277n().m139172b();
            try {
                File file = new File(C39258a.m159707i(getApplicationContext(), "image", new String[0]).getDirectory(), sSVideoLocalVideoBean.getCoverName());
                if (file.exists()) {
                    file.delete();
                }
                if (file.getParentFile() != null && !file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
                InterfaceC38192e1 interfaceC38192e1M157779n = C38239s0.m157779n(file);
                try {
                    C38239s0.m157769d(interfaceC38192e1M157779n).mo157239X(C38239s0.m157786u(inputStreamM139172b));
                    if (interfaceC38192e1M157779n != null) {
                        interfaceC38192e1M157779n.close();
                    }
                    if (inputStreamM139172b != null) {
                        inputStreamM139172b.close();
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        C24887b c24887b = new C24887b(new C24886a(sSVideoLocalVideoBean));
        if (this.f94599b == -1) {
            Intent action = new Intent().setAction("com.chaoxing.video.download.DownloadBroadcastReceiver");
            Bundle bundle2 = new Bundle();
            bundle2.putString("msg", "文件不存在");
            bundle2.putInt("type", 1);
            action.putExtras(bundle);
            LocalBroadcastManager.getInstance(this).sendBroadcast(action);
        }
        c24887b.setRemoteFilePath(sSVideoLocalVideoBean.getRemoteFileUrl());
        c24887b.setSavePath(C37319a.m153571b(getApplicationContext(), "video", sSVideoCategoryBean.getStrCateName()).getDirectory().getAbsolutePath());
        c24887b.setVideoId(sSVideoLocalVideoBean.getVideoId());
        c24887b.setSaveFileName(sSVideoLocalVideoBean.getFileName() + ".mp4");
        c24887b.setDownloadSize(0);
        c24887b.start();
        this.f94598a.add(c24887b);
    }

    /* renamed from: e */
    public final void m101731e(Bundle bundle) {
        SSVideoLocalVideoBean sSVideoLocalVideoBean = (SSVideoLocalVideoBean) bundle.getSerializable("localVideoBean");
        C6335d.m22919d().mo22909i("System.out", "localVideoBean remoteFileName------------>" + sSVideoLocalVideoBean.getRemoteFileUrl());
        C6335d.m22919d().mo22909i("System.out", "localVideoBean FileName------------>" + sSVideoLocalVideoBean.getFileName());
        String videoId = sSVideoLocalVideoBean.getVideoId();
        Iterator<C24887b> it = this.f94598a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C24887b next = it.next();
            if (next.getVideoId().equals(videoId)) {
                next.stopDownloader();
                this.f94598a.remove(next);
                break;
            }
        }
        C33692g c33692g = this.f94601d;
        if (c33692g != null) {
            c33692g.m136367c(videoId);
        }
        new File(sSVideoLocalVideoBean.getLocalPath()).delete();
        new File(sSVideoLocalVideoBean.getCoverName()).delete();
    }

    /* renamed from: f */
    public final void m101732f(Bundle bundle) {
        SSVideoLocalVideoBean sSVideoLocalVideoBean = (SSVideoLocalVideoBean) bundle.getSerializable("localVideoBean");
        C6335d.m22919d().mo22909i("System.out", "localVideoBean remoteFileName------------>" + sSVideoLocalVideoBean.getRemoteFileUrl());
        C6335d.m22919d().mo22909i("System.out", "localVideoBean FileName------------>" + sSVideoLocalVideoBean.getFileName());
        C6335d.m22919d().mo22909i("System.out", "first down-----------");
        SSVideoLocalVideoBean sSVideoLocalVideoBean2 = new SSVideoLocalVideoBean();
        sSVideoLocalVideoBean2.setDownloadStatus(1);
        C33692g c33692g = this.f94601d;
        if (c33692g != null) {
            c33692g.m136384u(sSVideoLocalVideoBean.getVideoId(), sSVideoLocalVideoBean2);
        }
        C24887b c24887b = new C24887b(null);
        c24887b.setRemoteFilePath(sSVideoLocalVideoBean.getRemoteFileUrl());
        String localPath = sSVideoLocalVideoBean.getLocalPath();
        c24887b.setSavePath(localPath.substring(0, localPath.lastIndexOf(47)));
        c24887b.setVideoId(sSVideoLocalVideoBean.getVideoId());
        c24887b.setSaveFileName(sSVideoLocalVideoBean.getFileName() + ".mp4");
        c24887b.setDownloadSize(sSVideoLocalVideoBean.getDownloadProgress().intValue());
        c24887b.start();
        this.f94598a.add(c24887b);
    }

    /* renamed from: g */
    public final void m101733g(Bundle bundle) {
        SSVideoLocalVideoBean sSVideoLocalVideoBean = (SSVideoLocalVideoBean) bundle.getSerializable("localVideoBean");
        C6335d.m22919d().mo22909i("System.out", "localVideoBean remoteFileName------------>" + sSVideoLocalVideoBean.getRemoteFileUrl());
        C6335d.m22919d().mo22909i("System.out", "localVideoBean FileName------------>" + sSVideoLocalVideoBean.getFileName());
        String videoId = sSVideoLocalVideoBean.getVideoId();
        Iterator<C24887b> it = this.f94598a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C24887b next = it.next();
            if (next.getVideoId().equals(videoId)) {
                next.stopDownloader();
                this.f94598a.remove(next);
                break;
            }
        }
        SSVideoLocalVideoBean sSVideoLocalVideoBean2 = new SSVideoLocalVideoBean();
        sSVideoLocalVideoBean2.setDownloadStatus(2);
        C6335d.m22919d().mo22909i("System.out", "video id --------" + videoId + " video download status ========= " + sSVideoLocalVideoBean2.getDownloadStatus().intValue());
        C33692g c33692g = this.f94601d;
        if (c33692g != null) {
            c33692g.m136384u(sSVideoLocalVideoBean.getVideoId(), sSVideoLocalVideoBean2);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f94598a = new Vector<>();
        this.f94600c = C33690e.m136347g(this);
        this.f94601d = C33692g.m136364m(this);
        this.f94602e = C33691f.m136356e(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        C33692g c33692g = this.f94601d;
        if (c33692g != null) {
            c33692g.m136386w();
        }
        Iterator<C24887b> it = this.f94598a.iterator();
        while (it.hasNext()) {
            it.next().stopDownloader();
        }
        this.f94598a.clear();
        C6335d.m22919d().mo22909i("System.out", "file service detoryed---------------------------");
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int startId) throws IOException {
        Bundle extras;
        C6335d.m22919d().mo22909i("System.out", "file service is starting ------------------");
        if (intent != null && (extras = intent.getExtras()) != null) {
            int i11 = extras.getInt("op");
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 == 3) {
                            m101731e(extras);
                            return;
                        }
                        return;
                    }
                    m101733g(extras);
                    return;
                }
                m101732f(extras);
                return;
            }
            m101730d(extras);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return super.onStartCommand(intent, flags, startId);
    }
}
