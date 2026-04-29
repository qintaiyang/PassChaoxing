package com.ksyun.media.streamer.avsync;

import android.media.AudioTrack;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import android.view.TextureView;
import com.ksyun.media.streamer.filter.imgtex.ImgTexPreview;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVSyncRenderer {

    /* renamed from: a */
    private static final String f106772a = "AVSyncRenderer";

    /* renamed from: b */
    private static final boolean f106773b = false;

    /* renamed from: c */
    private static final int f106774c = 4;

    /* renamed from: d */
    private static final int f106775d = 120;

    /* renamed from: e */
    private static final int f106776e = 5;

    /* renamed from: f */
    private static final int f106777f = 1;

    /* renamed from: g */
    private static final int f106778g = 2;

    /* renamed from: h */
    private static final int f106779h = 3;

    /* renamed from: i */
    private SinkPin<ImgTexFrame> f106780i;

    /* renamed from: j */
    private SinkPin<AudioBufFrame> f106781j;

    /* renamed from: l */
    private volatile boolean f106783l;

    /* renamed from: m */
    private volatile boolean f106784m;

    /* renamed from: n */
    private GLRender f106785n;

    /* renamed from: p */
    private HandlerThread f106787p;

    /* renamed from: q */
    private Handler f106788q;

    /* renamed from: r */
    private BlockingQueue<ImgTexFrame> f106789r;

    /* renamed from: s */
    private AudioTrack f106790s;

    /* renamed from: t */
    private short[] f106791t;

    /* renamed from: u */
    private long f106792u;

    /* renamed from: v */
    private GLRender.GLRenderListener f106793v = new GLRender.GLRenderListener() { // from class: com.ksyun.media.streamer.avsync.AVSyncRenderer.3
        @Override // com.ksyun.media.streamer.util.gles.GLRender.GLRenderListener
        public void onReady() {
            AVSyncRenderer.this.f106786o.setEGL10Context(AVSyncRenderer.this.f106785n.getEGL10Context());
        }

        @Override // com.ksyun.media.streamer.util.gles.GLRender.GLRenderListener
        public void onDrawFrame() {
        }

        @Override // com.ksyun.media.streamer.util.gles.GLRender.GLRenderListener
        public void onReleased() {
        }

        @Override // com.ksyun.media.streamer.util.gles.GLRender.GLRenderListener
        public void onSizeChanged(int i11, int i12) {
        }
    };

    /* renamed from: k */
    private StcMgt f106782k = new StcMgt();

    /* renamed from: o */
    private ImgTexPreview f106786o = new ImgTexPreview();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.avsync.AVSyncRenderer$a */
    public class C28293a extends SinkPin<AudioBufFrame> {
        private C28293a() {
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onFrameAvailable(AudioBufFrame audioBufFrame) {
            if (audioBufFrame == null || audioBufFrame.buf == null || AVSyncRenderer.this.f106790s == null || AVSyncRenderer.this.f106784m || AVSyncRenderer.this.f106784m) {
                return;
            }
            int iLimit = audioBufFrame.buf.limit() / 2;
            if (AVSyncRenderer.this.f106791t == null || AVSyncRenderer.this.f106791t.length < iLimit) {
                AVSyncRenderer.this.f106791t = new short[iLimit];
            }
            audioBufFrame.buf.asShortBuffer().get(AVSyncRenderer.this.f106791t, 0, iLimit);
            AVSyncRenderer.this.f106790s.write(AVSyncRenderer.this.f106791t, 0, iLimit);
            int i11 = iLimit / audioBufFrame.format.channels;
            long j11 = i11;
            AVSyncRenderer.this.f106792u += j11;
            if (!AVSyncRenderer.this.f106782k.isValid()) {
                AVSyncRenderer.this.f106782k.updateStc(audioBufFrame.pts);
                return;
            }
            long playbackHeadPosition = audioBufFrame.pts - ((((AVSyncRenderer.this.f106792u - j11) - AVSyncRenderer.this.f106790s.getPlaybackHeadPosition()) * 1000) / audioBufFrame.format.sampleRate);
            if (AVSyncRenderer.this.f106783l) {
                return;
            }
            AVSyncRenderer.this.f106782k.updateStc(playbackHeadPosition);
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) throws IllegalStateException {
            if (AVSyncRenderer.this.f106790s != null) {
                AVSyncRenderer.this.f106790s.release();
                AVSyncRenderer.this.f106790s = null;
            }
            AudioBufFormat audioBufFormat = (AudioBufFormat) obj;
            int i11 = audioBufFormat.channels == 1 ? 4 : 12;
            AVSyncRenderer.this.f106790s = new AudioTrack(3, audioBufFormat.sampleRate, i11, 2, AudioTrack.getMinBufferSize(audioBufFormat.sampleRate, i11, 2), 1);
            AVSyncRenderer.this.f106790s.play();
            AVSyncRenderer.this.f106792u = 0L;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.avsync.AVSyncRenderer$b */
    public class C28294b extends SinkPin<ImgTexFrame> {
        private C28294b() {
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onFrameAvailable(ImgTexFrame imgTexFrame) throws InterruptedException {
            if (AVSyncRenderer.this.f106784m || imgTexFrame == null || (imgTexFrame.flags & 4) != 0) {
                return;
            }
            if (!AVSyncRenderer.this.f106782k.isValid()) {
                AVSyncRenderer.this.f106786o.getSinkPin().onFrameAvailable(imgTexFrame);
                AVSyncRenderer.this.f106782k.updateStc(imgTexFrame.pts);
                return;
            }
            long currentStc = imgTexFrame.pts - AVSyncRenderer.this.f106782k.getCurrentStc();
            if (currentStc < -120 || currentStc > 600) {
                return;
            }
            AVSyncRenderer.this.f106785n.getFboManager().lock(imgTexFrame.textureId);
            try {
                AVSyncRenderer.this.f106789r.put(imgTexFrame);
                AVSyncRenderer.this.f106788q.sendEmptyMessageDelayed(1, (imgTexFrame.pts - AVSyncRenderer.this.f106782k.getCurrentStc()) - 4);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) {
            AVSyncRenderer.this.f106786o.getSinkPin().onFormatChanged(obj);
        }
    }

    public void pause() {
        this.f106783l = true;
        this.f106782k.pause();
    }

    public void release() throws InterruptedException {
        this.f106783l = false;
        this.f106784m = true;
        m113738c();
        this.f106785n.removeListener(this.f106793v);
    }

    public void resume() {
        this.f106783l = false;
        this.f106782k.start();
    }

    public void setDisplayPreview(GLSurfaceView gLSurfaceView) {
        this.f106786o.setDisplayPreview(gLSurfaceView);
    }

    public void start() {
        this.f106783l = false;
        this.f106784m = false;
    }

    public void stop() {
        this.f106783l = false;
        this.f106784m = true;
        m113732a();
    }

    /* renamed from: b */
    private void m113735b() {
        this.f106789r = new ArrayBlockingQueue(5);
        HandlerThread handlerThread = new HandlerThread("VideoRender", 10);
        this.f106787p = handlerThread;
        handlerThread.start();
        this.f106788q = new Handler(this.f106787p.getLooper()) { // from class: com.ksyun.media.streamer.avsync.AVSyncRenderer.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = message.what;
                if (i11 == 1) {
                    AVSyncRenderer.this.m113740d();
                } else if (i11 == 2) {
                    AVSyncRenderer.this.m113742e();
                } else if (i11 == 3) {
                    AVSyncRenderer.this.m113742e();
                    AVSyncRenderer.this.f106787p.quit();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* renamed from: c */
    private void m113738c() throws InterruptedException {
        Handler handler = this.f106788q;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f106788q.sendEmptyMessage(3);
            try {
                this.f106787p.join();
            } catch (InterruptedException e11) {
                Log.e(f106772a, "join VideoRender thread interrupted");
                e11.printStackTrace();
            }
            this.f106788q = null;
            this.f106787p = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m113740d() {
        final ImgTexFrame imgTexFramePoll = this.f106789r.poll();
        if (imgTexFramePoll != null) {
            if (this.f106784m) {
                this.f106785n.getFboManager().unlock(imgTexFramePoll.textureId);
            } else {
                this.f106785n.queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.avsync.AVSyncRenderer.2
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        AVSyncRenderer.this.f106786o.getSinkPin().onFrameAvailable(imgTexFramePoll);
                        AVSyncRenderer.this.f106785n.getFboManager().unlock(imgTexFramePoll.textureId);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m113742e() {
        while (true) {
            ImgTexFrame imgTexFramePoll = this.f106789r.poll();
            if (imgTexFramePoll == null) {
                return;
            } else {
                this.f106785n.getFboManager().unlock(imgTexFramePoll.textureId);
            }
        }
    }

    public SinkPin<AudioBufFrame> getAudioSinkPin() {
        return this.f106781j;
    }

    public ImgTexPreview getImgTexPreview() {
        return this.f106786o;
    }

    public StcMgt getStcMgt() {
        return this.f106782k;
    }

    public SinkPin<ImgTexFrame> getVideoSinkPin() {
        return this.f106780i;
    }

    public void setDisplayPreview(TextureView textureView) {
        this.f106786o.setDisplayPreview(textureView);
    }

    public AVSyncRenderer(GLRender gLRender) {
        this.f106785n = gLRender;
        this.f106780i = new C28294b();
        this.f106781j = new C28293a();
        if (this.f106785n.getEGL10Context() != null) {
            this.f106786o.setEGL10Context(this.f106785n.getEGL10Context());
        }
        this.f106785n.addListener(this.f106793v);
        m113735b();
    }

    public void seekTo(long j11) {
        m113732a();
        this.f106782k.updateStc(j11);
    }

    /* renamed from: a */
    private void m113732a() {
        Handler handler = this.f106788q;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f106788q.sendEmptyMessage(2);
        }
    }
}
