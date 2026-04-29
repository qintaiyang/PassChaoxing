package com.chaoxing.mobile.course.screenRecorder;

import android.app.Service;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.MediaRecorder;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Binder;
import android.os.IBinder;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.chaoxing.libraryscreencast.C8175R;
import com.chaoxing.mobile.common.NotificationChannelInfo;
import com.chaoxing.mobile.course.screenRecorder.C11625i;
import com.ksyun.media.streamer.kit.StreamerConstants;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ScreenRecordService extends Service {

    /* renamed from: a */
    public MediaProjectionManager f39822a;

    /* renamed from: b */
    public MediaProjection f39823b;

    /* renamed from: c */
    public MediaRecorder f39824c;

    /* renamed from: d */
    public VirtualDisplay f39825d;

    /* renamed from: e */
    public boolean f39826e;

    /* renamed from: f */
    public int f39827f = C11617a.m44758c();

    /* renamed from: g */
    public int f39828g = C11617a.m44757b();

    /* renamed from: h */
    public int f39829h = C11617a.m44756a();

    /* renamed from: i */
    public int f39830i;

    /* renamed from: j */
    public Intent f39831j;

    /* renamed from: k */
    public String f39832k;

    /* renamed from: l */
    public String f39833l;

    /* renamed from: m */
    public String f39834m;

    /* renamed from: n */
    public C11625i f39835n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.ScreenRecordService$a */
    public class C11615a implements C11625i.b {
        public C11615a() {
        }

        @Override // com.chaoxing.mobile.course.screenRecorder.C11625i.b
        /* renamed from: a */
        public void mo44754a(long time, String formatTime) {
            C11622f.m44825i().m44837q(formatTime);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.ScreenRecordService$b */
    public class BinderC11616b extends Binder {
        public BinderC11616b() {
        }

        /* renamed from: a */
        public ScreenRecordService m44755a() {
            return ScreenRecordService.this;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return 1;
    }

    @RequiresApi(api = 21)
    /* renamed from: a */
    public final void m44740a() {
        this.f39825d = this.f39823b.createVirtualDisplay("MainScreen", this.f39827f, this.f39828g, this.f39829h, 16, this.f39824c.getSurface(), null, null);
    }

    /* renamed from: b */
    public String m44741b() {
        return this.f39833l;
    }

    /* renamed from: d */
    public boolean m44743d() {
        return (this.f39823b == null || this.f39831j == null) ? false : true;
    }

    /* renamed from: e */
    public boolean m44744e() {
        return this.f39826e;
    }

    @RequiresApi(api = 21)
    /* renamed from: f */
    public boolean m44745f() throws IllegalStateException {
        if (!this.f39826e) {
            return false;
        }
        this.f39826e = false;
        try {
            this.f39835n.m44853i();
            this.f39824c.pause();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        C11622f.m44825i().m44836p(this.f39832k);
        return true;
    }

    @RequiresApi(api = 21)
    /* renamed from: g */
    public void m44746g() {
        VirtualDisplay virtualDisplay = this.f39825d;
        if (virtualDisplay != null) {
            virtualDisplay.release();
            this.f39825d = null;
        }
        MediaProjection mediaProjection = this.f39823b;
        if (mediaProjection != null) {
            mediaProjection.stop();
            this.f39823b = null;
        }
    }

    /* renamed from: h */
    public final void m44747h() {
        MediaRecorder mediaRecorder = this.f39824c;
        if (mediaRecorder != null) {
            mediaRecorder.reset();
            this.f39824c.release();
            this.f39824c = null;
        }
    }

    /* renamed from: i */
    public void m44748i(String fileName) {
        this.f39834m = fileName;
    }

    @RequiresApi(21)
    /* renamed from: j */
    public void m44749j(int resultCode, Intent resultData) {
        this.f39830i = resultCode;
        this.f39831j = resultData;
        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) getSystemService("media_projection");
        this.f39822a = mediaProjectionManager;
        if (mediaProjectionManager != null) {
            this.f39823b = mediaProjectionManager.getMediaProjection(this.f39830i, this.f39831j);
        }
    }

    /* renamed from: k */
    public final void m44750k() throws IllegalStateException, IOException {
        if (C33960f.m137127c(this.f39834m)) {
            this.f39833l = System.currentTimeMillis() + ".mp4";
        } else {
            this.f39833l = this.f39834m + ".mp4";
        }
        this.f39832k = m44742c() + File.separator + this.f39833l;
        if (this.f39824c == null) {
            this.f39824c = new MediaRecorder();
        }
        this.f39824c.setAudioSource(1);
        this.f39824c.setVideoSource(2);
        this.f39824c.setOutputFormat(2);
        this.f39824c.setVideoEncoder(2);
        this.f39824c.setAudioEncoder(3);
        this.f39824c.setAudioChannels(1);
        this.f39824c.setAudioSamplingRate(StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE);
        this.f39824c.setAudioEncodingBitRate(64);
        this.f39824c.setOutputFile(this.f39832k);
        this.f39824c.setVideoSize(this.f39827f, this.f39828g);
        this.f39824c.setVideoEncodingBitRate(4194304);
        this.f39824c.setVideoFrameRate(30);
        try {
            this.f39824c.prepare();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: l */
    public void m44751l() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, NotificationChannelInfo.CHANNEL_DEFAULT.getChannelId());
        builder.setContentTitle("录屏服务");
        builder.setContentText("录屏服务正在后台运行");
        builder.setDefaults(-1);
        builder.setAutoCancel(true);
        builder.setShowWhen(true);
        builder.setSmallIcon(C8175R.drawable.study_screencast_ic_launcher);
        NotificationManagerCompat.from(this).notify(4097, builder.build());
        startForeground(4097, builder.build());
    }

    @RequiresApi(api = 21)
    /* renamed from: m */
    public boolean m44752m() {
        if (this.f39826e) {
            return false;
        }
        if (this.f39823b == null) {
            this.f39823b = this.f39822a.getMediaProjection(this.f39830i, this.f39831j);
        }
        m44750k();
        m44740a();
        try {
            this.f39824c.start();
            this.f39835n.m44852h();
            C11622f.m44825i().m44835o();
            this.f39826e = true;
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            m44747h();
            C11622f.m44825i().m44834n("ScreenRecorder start fail");
            return false;
        }
    }

    @RequiresApi(api = 21)
    /* renamed from: n */
    public boolean m44753n() {
        if (!this.f39826e) {
            return false;
        }
        this.f39826e = false;
        try {
            try {
                this.f39835n.m44853i();
                this.f39824c.stop();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            C11622f.m44825i().m44836p(this.f39832k);
            return true;
        } finally {
            m44747h();
            m44746g();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new BinderC11616b();
    }

    /* renamed from: c */
    public final String m44742c() {
        File directory = C39258a.m159705g(getApplicationContext(), "video", new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        return directory.getAbsolutePath();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f39826e = false;
        C11625i c11625i = new C11625i();
        this.f39835n = c11625i;
        c11625i.m44851g(new C11615a());
    }

    @Override // android.app.Service
    public void onDestroy() {
        m44747h();
        m44746g();
        stopForeground(true);
        super.onDestroy();
    }
}
