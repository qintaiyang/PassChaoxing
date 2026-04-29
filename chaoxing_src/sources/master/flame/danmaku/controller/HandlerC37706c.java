package master.flame.danmaku.controller;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.DisplayMetrics;
import android.view.Choreographer;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.LinkedList;
import l70.AbstractC37391a;
import l70.AbstractC37392b;
import l70.AbstractC37394d;
import l70.C37396f;
import l70.InterfaceC37403m;
import l70.InterfaceC37404n;
import master.flame.danmaku.controller.InterfaceC37711h;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import o70.AbstractC38110a;
import q70.InterfaceC39239a;
import s70.C40025c;
import tv.cjump.jni.DeviceUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: master.flame.danmaku.controller.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HandlerC37706c extends Handler {
    private static final int CLEAR_DANMAKUS_ON_SCREEN = 13;
    private static final int FORCE_RENDER = 14;
    private static final int HIDE_DANMAKUS = 9;
    private static final long INDEFINITE_TIME = 10000000;
    private static final int MAX_RECORD_SIZE = 500;
    private static final int NOTIFY_DISP_SIZE_CHANGED = 10;
    private static final int NOTIFY_RENDERING = 11;
    private static final int PAUSE = 7;
    public static final int PREPARE = 5;
    private static final int QUIT = 6;
    public static final int RESUME = 3;
    public static final int SEEK_POS = 4;
    private static final int SHOW_DANMAKUS = 8;
    public static final int START = 1;
    public static final int UPDATE = 2;
    private static final int UPDATE_WHEN_PAUSED = 12;
    public InterfaceC37711h drawTask;
    private d mCallback;
    private DanmakuContext mContext;
    private long mCordonTime;
    private long mCordonTime2;
    private InterfaceC37710g mDanmakuView;
    private boolean mDanmakusVisible;
    private long mDesireSeekingTime;
    private AbstractC37392b mDisp;
    private LinkedList<Long> mDrawTimes;
    private e mFrameCallback;
    private long mFrameUpdateRate;
    private boolean mIdleSleep;
    private boolean mInSeekingAction;
    private boolean mInSyncAction;
    private boolean mInWaitingState;
    private long mLastDeltaTime;
    private boolean mNonBlockModeEnable;
    private AbstractC38110a mParser;
    private boolean mReady;
    private long mRemainingTime;
    private final InterfaceC39239a.c mRenderingState;
    private C37712i mThread;
    private long mThresholdTime;
    private long mTimeBase;
    private boolean mUpdateInSeparateThread;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private long pausedPosition;
    private boolean quitFlag;
    private C37396f timer;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: master.flame.danmaku.controller.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HandlerC37706c.this.pausedPosition = 0L;
            HandlerC37706c.this.mReady = true;
            if (HandlerC37706c.this.mCallback != null) {
                HandlerC37706c.this.mCallback.mo64751v();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.c$b */
    public class b extends C37712i {
        public b(String str) {
            super(str);
        }

        @Override // master.flame.danmaku.controller.C37712i, java.lang.Thread, java.lang.Runnable
        public void run() {
            long jM162717b = C40025c.m162717b();
            while (!isQuited() && !HandlerC37706c.this.quitFlag) {
                long jM162717b2 = C40025c.m162717b();
                if (HandlerC37706c.this.mFrameUpdateRate - (C40025c.m162717b() - jM162717b) <= 1 || HandlerC37706c.this.mNonBlockModeEnable) {
                    long jSyncTimer = HandlerC37706c.this.syncTimer(jM162717b2);
                    if (jSyncTimer < 0 && !HandlerC37706c.this.mNonBlockModeEnable) {
                        C40025c.m162716a(60 - jSyncTimer);
                    } else {
                        long jMo155023i = HandlerC37706c.this.mDanmakuView.mo155023i();
                        if (jMo155023i > HandlerC37706c.this.mCordonTime2) {
                            HandlerC37706c.this.timer.m153655a(jMo155023i);
                            HandlerC37706c.this.mDrawTimes.clear();
                        }
                        if (!HandlerC37706c.this.mDanmakusVisible) {
                            HandlerC37706c.this.waitRendering(HandlerC37706c.INDEFINITE_TIME);
                        } else if (HandlerC37706c.this.mRenderingState.f142596p && HandlerC37706c.this.mIdleSleep) {
                            long j11 = HandlerC37706c.this.mRenderingState.f142595o - HandlerC37706c.this.timer.f138022a;
                            if (j11 > 500) {
                                HandlerC37706c.this.notifyRendering();
                                HandlerC37706c.this.waitRendering(j11 - 10);
                            }
                        }
                    }
                    jM162717b = jM162717b2;
                } else {
                    C40025c.m162716a(1L);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.c$c */
    public class c implements InterfaceC37711h.a {

        /* renamed from: a */
        public final /* synthetic */ Runnable f138937a;

        public c(Runnable runnable) {
            this.f138937a = runnable;
        }

        @Override // master.flame.danmaku.controller.InterfaceC37711h.a
        /* renamed from: b */
        public void mo154976b(AbstractC37394d abstractC37394d) {
            if (HandlerC37706c.this.mCallback != null) {
                HandlerC37706c.this.mCallback.mo64750u(abstractC37394d);
            }
        }

        @Override // master.flame.danmaku.controller.InterfaceC37711h.a
        /* renamed from: c */
        public void mo154977c() {
            if (HandlerC37706c.this.mCallback != null) {
                HandlerC37706c.this.mCallback.mo64749s();
            }
        }

        @Override // master.flame.danmaku.controller.InterfaceC37711h.a
        /* renamed from: d */
        public void mo154978d() {
            HandlerC37706c.this.redrawIfNeeded();
        }

        @Override // master.flame.danmaku.controller.InterfaceC37711h.a
        /* renamed from: e */
        public void mo154979e() {
            HandlerC37706c.this.initRenderingConfigs();
            this.f138937a.run();
        }

        @Override // master.flame.danmaku.controller.InterfaceC37711h.a
        /* renamed from: a */
        public void mo154975a(AbstractC37394d abstractC37394d) {
            if (!abstractC37394d.m153653y()) {
                long jM153630b = abstractC37394d.m153630b() - HandlerC37706c.this.getCurrentTime();
                if (jM153630b < HandlerC37706c.this.mContext.f138984A.f138806e && (HandlerC37706c.this.mInWaitingState || HandlerC37706c.this.mRenderingState.f142596p)) {
                    HandlerC37706c.this.notifyRendering();
                } else if (jM153630b > 0 && jM153630b <= HandlerC37706c.this.mContext.f138984A.f138806e) {
                    HandlerC37706c.this.sendEmptyMessageDelayed(11, jM153630b);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.c$d */
    public interface d {
        /* renamed from: o */
        void mo64748o(C37396f c37396f);

        /* renamed from: s */
        void mo64749s();

        /* renamed from: u */
        void mo64750u(AbstractC37394d abstractC37394d);

        /* renamed from: v */
        void mo64751v();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(16)
    /* renamed from: master.flame.danmaku.controller.c$e */
    public class e implements Choreographer.FrameCallback {
        public e() {
        }

        public /* synthetic */ e(HandlerC37706c handlerC37706c, a aVar) {
            this();
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j11) {
            HandlerC37706c.this.sendEmptyMessage(2);
        }
    }

    private synchronized long getAverageRenderingTime() {
        int size = this.mDrawTimes.size();
        if (size <= 0) {
            return 0L;
        }
        Long lPeekFirst = this.mDrawTimes.peekFirst();
        Long lPeekLast = this.mDrawTimes.peekLast();
        if (lPeekFirst != null && lPeekLast != null) {
            return (lPeekLast.longValue() - lPeekFirst.longValue()) / size;
        }
        return 0L;
    }

    private void prepare(Runnable runnable) {
        if (this.drawTask == null) {
            this.drawTask = createDrawTask(this.mDanmakuView.mo155010e(), this.timer, this.mDanmakuView.getContext(), this.mDanmakuView.getViewWidth(), this.mDanmakuView.getViewHeight(), this.mDanmakuView.isHardwareAccelerated(), new c(runnable));
        } else {
            runnable.run();
        }
    }

    private synchronized void quitUpdateThread() {
        C37712i c37712i = this.mThread;
        this.mThread = null;
        if (c37712i != null) {
            synchronized (this.drawTask) {
                this.drawTask.notifyAll();
            }
            c37712i.quit();
            try {
                c37712i.join(C23470c.f86893b);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
    }

    private synchronized void recordRenderingTime() {
        this.mDrawTimes.addLast(Long.valueOf(C40025c.m162717b()));
        if (this.mDrawTimes.size() > 500) {
            this.mDrawTimes.removeFirst();
        }
    }

    public void pause() {
        removeMessages(3);
        syncTimerIfNeeded();
        sendEmptyMessage(7);
    }

    public void quit() {
        this.quitFlag = true;
        sendEmptyMessage(6);
    }

    public void resume() {
        removeMessages(7);
        sendEmptyMessage(3);
    }

    public void seekTo(Long l11) {
        this.mInSeekingAction = true;
        this.mDesireSeekingTime = l11.longValue();
        removeMessages(2);
        removeMessages(3);
        removeMessages(4);
        obtainMessage(4, l11).sendToTarget();
    }

    public HandlerC37706c(Looper looper, InterfaceC37710g interfaceC37710g, boolean z11) {
        super(looper);
        this.pausedPosition = 0L;
        this.quitFlag = true;
        this.timer = new C37396f();
        this.mDanmakusVisible = true;
        this.mRenderingState = new InterfaceC39239a.c();
        this.mDrawTimes = new LinkedList<>();
        this.mCordonTime = 30L;
        this.mCordonTime2 = 60L;
        this.mFrameUpdateRate = 16L;
        this.mIdleSleep = true ^ DeviceUtils.isProblemBoxDevice();
        bindView(interfaceC37710g);
        if (z11) {
            showDanmakus(null);
        } else {
            hideDanmakus(false);
        }
        this.mDanmakusVisible = z11;
    }

    private void bindView(InterfaceC37710g interfaceC37710g) {
        this.mDanmakuView = interfaceC37710g;
    }

    private InterfaceC37711h createDrawTask(boolean z11, C37396f c37396f, Context context, int i11, int i12, boolean z12, InterfaceC37711h.a aVar) {
        AbstractC37392b abstractC37392bM155064j = this.mContext.m155064j();
        this.mDisp = abstractC37392bM155064j;
        abstractC37392bM155064j.mo153702r(i11, i12);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.mDisp.mo153688d(displayMetrics.density, displayMetrics.densityDpi, displayMetrics.scaledDensity);
        this.mDisp.mo153685a(this.mContext.f138990c);
        this.mDisp.mo153696l(z12);
        InterfaceC37711h c37704a = z11 ? new C37704a(c37396f, this.mContext, aVar) : new C37708e(c37396f, this.mContext, aVar);
        c37704a.mo154990k(this.mParser);
        c37704a.prepare();
        obtainMessage(10, Boolean.FALSE).sendToTarget();
        return c37704a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initRenderingConfigs() {
        long jMax = Math.max(33L, (long) (16 * 2.5f));
        this.mCordonTime = jMax;
        this.mCordonTime2 = (long) (jMax * 2.5f);
        long jMax2 = Math.max(16L, 15L);
        this.mFrameUpdateRate = jMax2;
        this.mThresholdTime = jMax2 + 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyRendering() {
        if (this.mInWaitingState) {
            InterfaceC37711h interfaceC37711h = this.drawTask;
            if (interfaceC37711h != null) {
                interfaceC37711h.mo154989j();
            }
            if (this.mUpdateInSeparateThread) {
                synchronized (this) {
                    this.mDrawTimes.clear();
                }
                synchronized (this.drawTask) {
                    this.drawTask.notifyAll();
                }
            } else {
                this.mDrawTimes.clear();
                removeMessages(2);
                sendEmptyMessage(2);
            }
            this.mInWaitingState = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void redrawIfNeeded() {
        if (this.quitFlag && this.mDanmakusVisible) {
            removeMessages(12);
            sendEmptyMessageDelayed(12, 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long syncTimer(long j11) {
        long jM153656b = 0;
        if (!this.mInSeekingAction && !this.mInSyncAction) {
            this.mInSyncAction = true;
            long j12 = j11 - this.mTimeBase;
            if (this.mNonBlockModeEnable) {
                d dVar = this.mCallback;
                if (dVar != null) {
                    dVar.mo64748o(this.timer);
                    jM153656b = this.timer.m153656b();
                }
            } else if (!this.mDanmakusVisible || this.mRenderingState.f142596p || this.mInWaitingState) {
                this.timer.m153657c(j12);
                this.mRemainingTime = 0L;
                d dVar2 = this.mCallback;
                if (dVar2 != null) {
                    dVar2.mo64748o(this.timer);
                }
            } else {
                long j13 = j12 - this.timer.f138022a;
                long jMax = Math.max(this.mFrameUpdateRate, getAverageRenderingTime());
                if (j13 <= C23470c.f86893b) {
                    long j14 = this.mRenderingState.f142593m;
                    long j15 = this.mCordonTime;
                    if (j14 <= j15 && jMax <= j15) {
                        long j16 = this.mFrameUpdateRate;
                        long jMin = Math.min(this.mCordonTime, Math.max(j16, jMax + (j13 / j16)));
                        long j17 = this.mLastDeltaTime;
                        long j18 = jMin - j17;
                        if (j18 > 3 && j18 < 8 && j17 >= this.mFrameUpdateRate && j17 <= this.mCordonTime) {
                            jMin = j17;
                        }
                        this.mLastDeltaTime = jMin;
                        jM153656b = j13 - jMin;
                        j13 = jMin;
                    }
                }
                this.mRemainingTime = jM153656b;
                this.timer.m153655a(j13);
                d dVar3 = this.mCallback;
                if (dVar3 != null) {
                    dVar3.mo64748o(this.timer);
                }
                jM153656b = j13;
            }
            this.mInSyncAction = false;
        }
        return jM153656b;
    }

    private void syncTimerIfNeeded() {
        if (this.mInWaitingState) {
            syncTimer(C40025c.m162717b());
        }
    }

    @TargetApi(16)
    private void updateInChoreographer() {
        if (this.quitFlag) {
            return;
        }
        Choreographer.getInstance().postFrameCallback(this.mFrameCallback);
        if (syncTimer(C40025c.m162717b()) < 0) {
            removeMessages(2);
            return;
        }
        long jMo155023i = this.mDanmakuView.mo155023i();
        removeMessages(2);
        if (jMo155023i > this.mCordonTime2) {
            this.timer.m153655a(jMo155023i);
            this.mDrawTimes.clear();
        }
        if (!this.mDanmakusVisible) {
            waitRendering(INDEFINITE_TIME);
            return;
        }
        InterfaceC39239a.c cVar = this.mRenderingState;
        if (cVar.f142596p && this.mIdleSleep) {
            long j11 = cVar.f142595o - this.timer.f138022a;
            if (j11 > 500) {
                waitRendering(j11 - 10);
            }
        }
    }

    private void updateInCurrentThread() {
        if (this.quitFlag) {
            return;
        }
        long jSyncTimer = syncTimer(C40025c.m162717b());
        if (jSyncTimer < 0 && !this.mNonBlockModeEnable) {
            removeMessages(2);
            sendEmptyMessageDelayed(2, 60 - jSyncTimer);
            return;
        }
        long jMo155023i = this.mDanmakuView.mo155023i();
        removeMessages(2);
        if (jMo155023i > this.mCordonTime2) {
            this.timer.m153655a(jMo155023i);
            this.mDrawTimes.clear();
        }
        if (!this.mDanmakusVisible) {
            waitRendering(INDEFINITE_TIME);
            return;
        }
        InterfaceC39239a.c cVar = this.mRenderingState;
        if (cVar.f142596p && this.mIdleSleep) {
            long j11 = cVar.f142595o - this.timer.f138022a;
            if (j11 > 500) {
                waitRendering(j11 - 10);
                return;
            }
        }
        long j12 = this.mFrameUpdateRate;
        if (jMo155023i < j12) {
            sendEmptyMessageDelayed(2, j12 - jMo155023i);
        } else {
            sendEmptyMessage(2);
        }
    }

    private void updateInNewThread() {
        if (this.mThread != null) {
            return;
        }
        b bVar = new b("DFM Update");
        this.mThread = bVar;
        bVar.start();
    }

    public void addDanmaku(AbstractC37394d abstractC37394d) {
        if (this.drawTask != null) {
            abstractC37394d.f137992I = this.mContext.f139012y;
            abstractC37394d.m153627I(this.timer);
            this.drawTask.mo154888a(abstractC37394d);
            obtainMessage(11).sendToTarget();
        }
    }

    public void clearDanmakusOnScreen() {
        obtainMessage(13).sendToTarget();
    }

    public InterfaceC39239a.c draw(Canvas canvas) {
        AbstractC37391a abstractC37391a;
        boolean zM153608d;
        if (this.drawTask == null) {
            return this.mRenderingState;
        }
        if (!this.mInWaitingState && (abstractC37391a = this.mContext.f139000m) != null && ((zM153608d = abstractC37391a.m153608d()) || !this.quitFlag)) {
            int iM153605a = abstractC37391a.m153605a();
            if (iM153605a == 2) {
                long j11 = this.timer.f138022a;
                long jM153607c = abstractC37391a.m153607c();
                long j12 = jM153607c - j11;
                if (Math.abs(j12) > abstractC37391a.m153606b()) {
                    if (zM153608d && this.quitFlag) {
                        resume();
                    }
                    this.drawTask.mo154892h(j11, jM153607c, j12);
                    this.timer.m153657c(jM153607c);
                    this.mTimeBase -= j12;
                    this.mRemainingTime = 0L;
                }
            } else if (iM153605a == 1 && zM153608d && !this.quitFlag) {
                pause();
            }
        }
        this.mDisp.mo153618z(canvas);
        this.mRenderingState.m159686f(this.drawTask.mo154889b(this.mDisp));
        recordRenderingTime();
        return this.mRenderingState;
    }

    public void enableNonBlockMode(boolean z11) {
        this.mNonBlockModeEnable = z11;
    }

    public void forceRender() {
        removeMessages(14);
        obtainMessage(14).sendToTarget();
    }

    public DanmakuContext getConfig() {
        return this.mContext;
    }

    public long getCurrentTime() {
        long jM162717b;
        long j11;
        if (!this.mReady) {
            return 0L;
        }
        if (this.mInSeekingAction) {
            return this.mDesireSeekingTime;
        }
        if (this.quitFlag || !this.mInWaitingState) {
            jM162717b = this.timer.f138022a;
            j11 = this.mRemainingTime;
        } else {
            jM162717b = C40025c.m162717b();
            j11 = this.mTimeBase;
        }
        return jM162717b - j11;
    }

    public InterfaceC37403m getCurrentVisibleDanmakus() {
        InterfaceC37711h interfaceC37711h = this.drawTask;
        if (interfaceC37711h != null) {
            return interfaceC37711h.mo154986e(getCurrentTime());
        }
        return null;
    }

    public InterfaceC37404n getDisplayer() {
        return this.mDisp;
    }

    public boolean getVisibility() {
        return this.mDanmakusVisible;
    }

    public long hideDanmakus(boolean z11) {
        if (!this.mDanmakusVisible) {
            return this.timer.f138022a;
        }
        this.mDanmakusVisible = false;
        removeMessages(8);
        removeMessages(9);
        obtainMessage(9, Boolean.valueOf(z11)).sendToTarget();
        return this.timer.f138022a;
    }

    public void invalidateDanmaku(AbstractC37394d abstractC37394d, boolean z11) {
        InterfaceC37711h interfaceC37711h = this.drawTask;
        if (interfaceC37711h != null && abstractC37394d != null) {
            interfaceC37711h.mo154890c(abstractC37394d, z11);
        }
        redrawIfNeeded();
    }

    public boolean isPrepared() {
        return this.mReady;
    }

    public boolean isStop() {
        return this.quitFlag;
    }

    public void notifyDispSizeChanged(int i11, int i12) {
        AbstractC37392b abstractC37392b = this.mDisp;
        if (abstractC37392b == null) {
            return;
        }
        if (abstractC37392b.getWidth() == i11 && this.mDisp.getHeight() == i12) {
            return;
        }
        this.mDisp.mo153702r(i11, i12);
        obtainMessage(10, Boolean.TRUE).sendToTarget();
    }

    public void removeAllDanmakus(boolean z11) {
        InterfaceC37711h interfaceC37711h = this.drawTask;
        if (interfaceC37711h != null) {
            interfaceC37711h.mo154891d(z11);
        }
    }

    public void removeAllLiveDanmakus() {
        InterfaceC37711h interfaceC37711h = this.drawTask;
        if (interfaceC37711h != null) {
            interfaceC37711h.mo154987f();
        }
    }

    public void setCallback(d dVar) {
        this.mCallback = dVar;
    }

    public void setConfig(DanmakuContext danmakuContext) {
        this.mContext = danmakuContext;
    }

    public void setIdleSleep(boolean z11) {
        this.mIdleSleep = z11;
    }

    public void setParser(AbstractC38110a abstractC38110a) {
        this.mParser = abstractC38110a;
        C37396f c37396fM156862c = abstractC38110a.m156862c();
        if (c37396fM156862c != null) {
            this.timer = c37396fM156862c;
        }
    }

    public void showDanmakus(Long l11) {
        if (this.mDanmakusVisible) {
            return;
        }
        this.mDanmakusVisible = true;
        removeMessages(8);
        removeMessages(9);
        obtainMessage(8, l11).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void waitRendering(long j11) {
        if (!isStop() && isPrepared() && !this.mInSeekingAction) {
            this.mRenderingState.f142597q = C40025c.m162717b();
            this.mInWaitingState = true;
            if (this.mUpdateInSeparateThread) {
                if (this.mThread != null) {
                    try {
                        synchronized (this.drawTask) {
                            try {
                                if (j11 == INDEFINITE_TIME) {
                                    this.drawTask.wait();
                                } else {
                                    this.drawTask.wait(j11);
                                }
                                sendEmptyMessage(11);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        return;
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (j11 == INDEFINITE_TIME) {
                removeMessages(11);
                removeMessages(2);
            } else {
                removeMessages(11);
                removeMessages(2);
                sendEmptyMessageDelayed(11, j11);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0094, code lost:
    
        if (r12.booleanValue() == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d5, code lost:
    
        if (r7 == false) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c2  */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) {
        boolean z11;
        InterfaceC37710g interfaceC37710g;
        InterfaceC37711h interfaceC37711h;
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = message.what;
        switch (i11) {
            case 1:
                Long l11 = (Long) message.obj;
                if (l11 != null) {
                    this.pausedPosition = l11.longValue();
                } else {
                    this.pausedPosition = 0L;
                }
                if (i11 == 4) {
                    this.quitFlag = true;
                    quitUpdateThread();
                    Long l12 = (Long) message.obj;
                    long jLongValue = l12.longValue();
                    C37396f c37396f = this.timer;
                    this.mTimeBase -= jLongValue - c37396f.f138022a;
                    c37396f.m153657c(l12.longValue());
                    this.mContext.f139012y.m153665e();
                    InterfaceC37711h interfaceC37711h2 = this.drawTask;
                    if (interfaceC37711h2 != null) {
                        interfaceC37711h2.seek(l12.longValue());
                    }
                    this.pausedPosition = l12.longValue();
                }
                removeMessages(7);
                this.quitFlag = false;
                if (this.mReady) {
                    this.mRenderingState.m159685e();
                    this.mDrawTimes.clear();
                    long jM162717b = C40025c.m162717b();
                    long j11 = this.pausedPosition;
                    this.mTimeBase = jM162717b - j11;
                    this.timer.m153657c(j11);
                    removeMessages(3);
                    sendEmptyMessage(2);
                    this.drawTask.start();
                    notifyRendering();
                    this.mInSeekingAction = false;
                    InterfaceC37711h interfaceC37711h3 = this.drawTask;
                    if (interfaceC37711h3 != null) {
                        interfaceC37711h3.mo154893i(1);
                        break;
                    }
                } else {
                    sendEmptyMessageDelayed(3, 100L);
                    break;
                }
                break;
            case 2:
                byte b11 = this.mContext.f138987D;
                if (b11 == 0) {
                    updateInChoreographer();
                    break;
                } else if (b11 == 1) {
                    updateInNewThread();
                    break;
                } else if (b11 == 2) {
                    updateInCurrentThread();
                    break;
                }
                break;
            case 3:
                removeMessages(7);
                this.quitFlag = false;
                if (this.mReady) {
                }
                break;
            case 4:
                if (i11 == 4) {
                }
                removeMessages(7);
                this.quitFlag = false;
                if (this.mReady) {
                }
                break;
            case 5:
                this.mTimeBase = C40025c.m162717b();
                if (this.mParser != null && this.mDanmakuView.mo155024n()) {
                    prepare(new a());
                    break;
                } else {
                    sendEmptyMessageDelayed(5, 100L);
                    break;
                }
                break;
            case 6:
                if (i11 == 6) {
                    removeCallbacksAndMessages(null);
                }
                this.quitFlag = true;
                syncTimerIfNeeded();
                this.pausedPosition = this.timer.f138022a;
                if (this.mUpdateInSeparateThread) {
                    notifyRendering();
                    quitUpdateThread();
                }
                if (this.mFrameCallback != null) {
                    Choreographer.getInstance().removeFrameCallback(this.mFrameCallback);
                }
                if (i11 == 6) {
                    InterfaceC37711h interfaceC37711h4 = this.drawTask;
                    if (interfaceC37711h4 != null) {
                        interfaceC37711h4.quit();
                    }
                    AbstractC38110a abstractC38110a = this.mParser;
                    if (abstractC38110a != null) {
                        abstractC38110a.m156864g();
                    }
                    if (getLooper() != Looper.getMainLooper()) {
                        getLooper().quit();
                        break;
                    }
                }
                break;
            case 7:
                removeMessages(3);
                removeMessages(2);
                InterfaceC37711h interfaceC37711h5 = this.drawTask;
                if (interfaceC37711h5 != null) {
                    interfaceC37711h5.mo154893i(2);
                }
                if (i11 == 6) {
                }
                this.quitFlag = true;
                syncTimerIfNeeded();
                this.pausedPosition = this.timer.f138022a;
                if (this.mUpdateInSeparateThread) {
                }
                if (this.mFrameCallback != null) {
                }
                if (i11 == 6) {
                }
                break;
            case 8:
                this.mDanmakusVisible = true;
                Long l13 = (Long) message.obj;
                InterfaceC37711h interfaceC37711h6 = this.drawTask;
                if (interfaceC37711h6 != null) {
                    if (l13 == null) {
                        this.timer.m153657c(getCurrentTime());
                        this.drawTask.mo154989j();
                        z11 = false;
                        if (this.quitFlag) {
                            interfaceC37710g.mo155023i();
                        }
                        notifyRendering();
                    } else {
                        interfaceC37711h6.start();
                        this.drawTask.seek(l13.longValue());
                        this.drawTask.mo154989j();
                        z11 = true;
                        if (this.quitFlag) {
                        }
                        notifyRendering();
                    }
                } else {
                    z11 = false;
                    if (this.quitFlag && (interfaceC37710g = this.mDanmakuView) != null) {
                        interfaceC37710g.mo155023i();
                    }
                    notifyRendering();
                    break;
                }
            case 9:
                this.mDanmakusVisible = false;
                InterfaceC37710g interfaceC37710g2 = this.mDanmakuView;
                if (interfaceC37710g2 != null) {
                    interfaceC37710g2.clear();
                }
                InterfaceC37711h interfaceC37711h7 = this.drawTask;
                if (interfaceC37711h7 != null) {
                    interfaceC37711h7.mo154989j();
                    this.drawTask.mo154992m();
                }
                Boolean bool = (Boolean) message.obj;
                if (bool.booleanValue() && (interfaceC37711h = this.drawTask) != null) {
                    interfaceC37711h.quit();
                }
                break;
            case 10:
                DanmakuContext danmakuContext = this.mContext;
                danmakuContext.f138984A.m154798j(danmakuContext);
                Boolean bool2 = (Boolean) message.obj;
                if (bool2 != null && bool2.booleanValue()) {
                    this.mContext.f139012y.m153665e();
                    this.mContext.f139012y.m153668h();
                    this.drawTask.mo154991l();
                    break;
                }
                break;
            case 11:
                notifyRendering();
                break;
            case 12:
                if (this.quitFlag && this.mDanmakuView != null) {
                    this.drawTask.mo154989j();
                    this.mDanmakuView.mo155023i();
                    notifyRendering();
                    break;
                }
                break;
            case 13:
                InterfaceC37711h interfaceC37711h8 = this.drawTask;
                if (interfaceC37711h8 != null) {
                    interfaceC37711h8.mo154988g(getCurrentTime());
                    break;
                }
                break;
            case 14:
                InterfaceC37711h interfaceC37711h9 = this.drawTask;
                if (interfaceC37711h9 != null) {
                    interfaceC37711h9.requestRender();
                    break;
                }
                break;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public void prepare() {
        this.mReady = false;
        if (this.mContext.f138987D == 0) {
            this.mFrameCallback = new e(this, null);
        }
        this.mUpdateInSeparateThread = this.mContext.f138987D == 1;
        sendEmptyMessage(5);
    }
}
