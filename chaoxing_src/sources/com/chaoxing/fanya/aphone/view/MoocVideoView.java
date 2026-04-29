package com.chaoxing.fanya.aphone.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.VideoView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.fanya.common.model.VideoBean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MoocVideoView extends VideoView {

    /* renamed from: f */
    public static final int f23499f = 12;

    /* renamed from: a */
    public int f23500a;

    /* renamed from: b */
    public InterfaceC7390b f23501b;

    /* renamed from: c */
    public C7391c f23502c;

    /* renamed from: d */
    public VideoBean f23503d;

    /* renamed from: e */
    public int f23504e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.view.MoocVideoView$a */
    public class C7389a extends Thread {
        final /* synthetic */ int val$pos;

        public C7389a(final int val$pos) {
            this.val$pos = val$pos;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            MoocVideoView.this.f23501b.m27437b(this.val$pos);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.view.MoocVideoView$b */
    public interface InterfaceC7390b {
        /* renamed from: a */
        void m27436a(int errCode);

        /* renamed from: b */
        void m27437b(int progress);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.view.MoocVideoView$c */
    public class C7391c extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            int i11 = 0;
            while (true) {
                if (MoocVideoView.this.isPlaying()) {
                    int currentPosition = MoocVideoView.this.getCurrentPosition();
                    if (currentPosition > MoocVideoView.this.f23500a && MoocVideoView.this.f23500a >= 0) {
                        MoocVideoView.this.f23500a = currentPosition;
                    }
                    if (MoocVideoView.this.f23501b != null && i11 >= MoocVideoView.this.f23503d.getReportTimeInterval() * 1000) {
                        MoocVideoView.this.f23501b.m27437b(currentPosition);
                        i11 = 0;
                    }
                }
                try {
                    Thread.sleep(5000L);
                    i11 += 5000;
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
        }

        public C7391c() {
            super("PlayProgressThread");
        }
    }

    public MoocVideoView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f23500a = -1;
        this.f23504e = -1;
        C6335d.m22919d().mo22905d("MoocVideoView", "MoocVideoView(Context context, AttributeSet attrs, int defStyle)");
    }

    public int getCurPos() {
        return this.f23504e;
    }

    public int getMaxProgress() {
        return this.f23500a;
    }

    public VideoBean getVideo() {
        return this.f23503d;
    }

    public void setCurPos(int curPos) {
        this.f23504e = curPos;
    }

    public void setMaxProgress(int maxProgress) {
        this.f23500a = maxProgress;
    }

    public void setPlayCallback(InterfaceC7390b playCallback) {
        this.f23501b = playCallback;
    }

    public void setVideo(VideoBean video) {
        this.f23503d = video;
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public void pause() {
        super.pause();
        int currentPosition = getCurrentPosition();
        C6335d.m22919d().mo22905d("MoocVideoView", "pause:" + currentPosition);
        if (currentPosition > 0) {
            this.f23504e = currentPosition;
        }
        int i11 = this.f23500a;
        if (i11 >= 0 && currentPosition > i11) {
            this.f23500a = this.f23504e;
        }
        this.f23503d.setPlayTime(currentPosition / 1000);
        this.f23503d.setHeadOffset(this.f23500a / 1000);
        if (this.f23501b != null) {
            new C7389a(currentPosition).start();
        }
        C7391c c7391c = this.f23502c;
        if (c7391c != null && !c7391c.isInterrupted()) {
            this.f23502c.interrupt();
            this.f23502c = null;
        }
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public void seekTo(int msec) {
        C6335d.m22919d().mo22905d("MoocVideoView", "seekTo:" + msec);
        if (msec < 0) {
            msec = 0;
        }
        if (msec > this.f23500a && !this.f23503d.isFastforward()) {
            int i11 = this.f23500a;
            this.f23504e = i11;
            super.seekTo(i11);
        } else {
            this.f23504e = msec;
            super.seekTo(msec);
        }
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public void start() {
        super.start();
        C6335d.m22919d().mo22905d("MoocVideoView", "start:" + getCurrentPosition() + ";curPos:" + this.f23504e);
        C7391c c7391c = this.f23502c;
        if (c7391c != null && !c7391c.isInterrupted()) {
            return;
        }
        C7391c c7391c2 = new C7391c();
        this.f23502c = c7391c2;
        c7391c2.start();
    }

    public MoocVideoView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f23500a = -1;
        this.f23504e = -1;
        C6335d.m22919d().mo22905d("MoocVideoView", "MoocVideoView(Context context, AttributeSet attrs)");
    }

    public MoocVideoView(Context context) {
        super(context);
        this.f23500a = -1;
        this.f23504e = -1;
        C6335d.m22919d().mo22905d("MoocVideoView", "MoocVideoView(Context context)");
    }
}
