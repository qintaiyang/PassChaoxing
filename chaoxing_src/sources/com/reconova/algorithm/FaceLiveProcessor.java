package com.reconova.algorithm;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import com.chaoxing.facedetection.p211rw.FaceDetectAction;
import com.chaoxing.facedetection.p211rw.capture.picture.C6884b;
import com.chaoxing.facedetection.p211rw.capture.picture.C6885c;
import com.chaoxing.facedetection.p211rw.util.C6890a;
import com.chaoxing.facedetection.p211rw.util.C6893d;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.reconova.algorithm.LiveDataCache;
import com.reconova.facesdk.detect.bean.RwFaceRect;
import com.reconova.facesdk.liveRgbV2.bean.FaceInfo;
import com.reconova.facesdk.liveRgbV2.bean.RgbLiveResult;
import com.reconova.facesdk.model.RecoImage;
import com.reconova.java.CoordnationJniInf;
import com.reconova.java.FaceInitializer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p542eb.C32796a;
import p542eb.C32801f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FaceLiveProcessor {
    private static final String TAG = "zzz::";
    private volatile boolean isStart;
    private LiveListener liveListener;
    private final Context mAppContext;
    private volatile int mCheckMode;
    private FaceDetectAction mCurAction;
    private volatile boolean mSilentDetecting;
    private final Handler mSilentHandler;
    private final HandlerThread mSilentThread;
    private float rgbMsLiveScore = 0.6f;
    private long lastPersonId = -1;
    private long personStartTime = 0;
    private long windowTime = C23470c.f86893b;
    private volatile int mActionStartState = 0;
    private final C32801f mLiveLog = new C32801f();

    /* renamed from: a */
    public static /* synthetic */ void m121098a(FaceLiveProcessor faceLiveProcessor, RecoImage recoImage, RwFaceRect rwFaceRect, C32796a c32796a) {
        faceLiveProcessor.mSilentDetecting = true;
        try {
            faceLiveProcessor.silentLiveCheck(recoImage, rwFaceRect, c32796a);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        faceLiveProcessor.mSilentDetecting = false;
    }

    private void detectAction(RecoImage recoImage, RwFaceRect rwFaceRect, C32796a c32796a) {
        this.mActionStartState = 2;
        int iDetectActiveLive = detectActiveLive(recoImage, rwFaceRect);
        if (iDetectActiveLive != 3 || this.mCurAction != c32796a.m133332a()) {
            startActionLive(c32796a.m133332a());
        }
        int i11 = iDetectActiveLive != 0 ? iDetectActiveLive == 1 ? 0 : -1 : 1;
        C32801f c32801f = this.mLiveLog;
        c32801f.f126441e = 2;
        c32801f.f126440d = i11;
        Log.d(TAG, "动作结果:" + i11);
        LiveListener liveListener = this.liveListener;
        if (liveListener != null) {
            liveListener.onActionLive(i11);
        }
        LiveListener liveListener2 = this.liveListener;
        if (liveListener2 != null) {
            liveListener2.onCxLiveResult(i11);
        }
    }

    private synchronized void startActionLive(FaceDetectAction faceDetectAction) {
        this.mCurAction = faceDetectAction;
        stopActionLive();
        CoordnationJniInf.getInstance().startLiveDetect(faceDetectAction.getAction(), 20);
        this.mActionStartState = 1;
        this.mLiveLog.f126441e = 1;
        Log.d(TAG, "start action:" + faceDetectAction.toString());
    }

    private synchronized void stopActionLive() {
        try {
            if (FaceInitializer.get().isInitSuccess()) {
                CoordnationJniInf.getInstance().stopLiveDetect();
            }
            this.mActionStartState = 0;
            this.mLiveLog.f126441e = 0;
            Log.d(TAG, "stop action");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void detect(RecoImage recoImage, C32796a c32796a) {
        if (this.isStart) {
            List<RwFaceRect> listDetect = detect(recoImage);
            RectF[] rectFArrM25363a = C6893d.m25363a(listDetect, c32796a.m133333b());
            LiveListener liveListener = this.liveListener;
            boolean z11 = liveListener != null && liveListener.onFace(rectFArrM25363a, listDetect.size(), c32796a.m133332a(), this.mActionStartState);
            if (listDetect.isEmpty()) {
                return;
            }
            RwFaceRect biggestFace = getBiggestFace(listDetect);
            if (this.mCheckMode == 0) {
                detectLive(recoImage, biggestFace, z11, c32796a);
            } else {
                detectAction(recoImage, biggestFace, c32796a);
            }
        }
    }

    private void clear() {
        this.lastPersonId = -1L;
        LiveDataCache.get().clear();
        this.personStartTime = 0L;
    }

    private static int detectActiveLive(RecoImage recoImage, RwFaceRect rwFaceRect) {
        int i11 = rwFaceRect.right - rwFaceRect.left;
        int i12 = rwFaceRect.bottom - rwFaceRect.f152709top;
        CoordnationJniInf coordnationJniInf = CoordnationJniInf.getInstance();
        byte[] bArr = recoImage.imagedata;
        int i13 = recoImage.width;
        return coordnationJniInf.rwNDynamicLiveDetectorDynamic(bArr, i13, recoImage.height, i13, rwFaceRect.left, rwFaceRect.f152709top, i11, i12);
    }

    private void detectLive(final RecoImage recoImage, final RwFaceRect rwFaceRect, boolean z11, final C32796a c32796a) {
        int i11;
        if (this.mSilentDetecting || rwFaceRect == null || (i11 = rwFaceRect.track_no) == -1) {
            return;
        }
        if (!z11) {
            clear();
            return;
        }
        if (this.lastPersonId != i11) {
            this.personStartTime = System.currentTimeMillis();
            this.lastPersonId = rwFaceRect.track_no;
            LiveDataCache.get().clear();
        }
        this.mSilentHandler.removeCallbacksAndMessages(null);
        this.mSilentHandler.post(new Runnable() { // from class: com.reconova.algorithm.a
            @Override // java.lang.Runnable
            public final void run() {
                FaceLiveProcessor.m121098a(this.f113449a, recoImage, rwFaceRect, c32796a);
            }
        });
    }

    private static RgbLiveResult detectSilentLive(RecoImage recoImage, RwFaceRect rwFaceRect, float f11) {
        return RecoLiveRgbMsProcessor.getInstance().predict(recoImage, new Rect(rwFaceRect.left, rwFaceRect.f152709top, rwFaceRect.right, rwFaceRect.bottom), f11);
    }

    private void saveAttackPic(RecoImage recoImage) {
        C6885c c6885c = new C6885c();
        c6885c.m25312j(recoImage.imagedata);
        c6885c.m25317o(recoImage.width);
        c6885c.m25316n(recoImage.height);
        c6885c.m25313k(0);
        c6885c.m25315m(17);
        this.mLiveLog.f126438b = C6890a.m25356d(c6885c, C6884b.m25276T(this.mAppContext).getAbsolutePath(), System.currentTimeMillis() + C19747o.f72588d, true);
    }

    public C32801f getLiveLog() {
        return this.mLiveLog.m133367a();
    }

    public void release() {
        Handler handler = this.mSilentHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.mSilentThread;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    public void setLiveListener(LiveListener liveListener) {
        this.liveListener = liveListener;
    }

    public void setRgbMsLiveScore(float f11) {
        this.rgbMsLiveScore = f11;
        LiveDataCache.get().setLiveScore(f11);
    }

    public void setWindowTime(long j11) {
        this.windowTime = j11;
        LiveDataCache.get().setWindowTime(j11);
    }

    public void start() {
        this.mSilentHandler.removeCallbacksAndMessages(null);
        clear();
        this.mCheckMode = 0;
        this.mSilentDetecting = false;
        this.mCurAction = null;
        this.mActionStartState = 0;
        this.isStart = true;
        this.mLiveLog.m133368b();
    }

    public void stop() {
        this.mSilentHandler.removeCallbacksAndMessages(null);
        clear();
        stopActionLive();
        this.isStart = false;
    }

    public FaceLiveProcessor(Context context) {
        this.mAppContext = context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("thread_silent");
        this.mSilentThread = handlerThread;
        handlerThread.start();
        this.mSilentHandler = new Handler(handlerThread.getLooper());
    }

    private RwFaceRect getBiggestFace(List<RwFaceRect> list) {
        int i11 = 0;
        RwFaceRect rwFaceRect = null;
        for (RwFaceRect rwFaceRect2 : list) {
            int i12 = (rwFaceRect2.right - rwFaceRect2.left) * (rwFaceRect2.bottom - rwFaceRect2.f152709top);
            if (i11 < i12) {
                rwFaceRect = rwFaceRect2;
                i11 = i12;
            }
        }
        return rwFaceRect;
    }

    private void onSilentLive(RgbLiveResult rgbLiveResult, RwFaceRect rwFaceRect, int i11, C32796a c32796a) {
        float f11;
        Log.d(TAG, "静默活体");
        ArrayList arrayList = new ArrayList();
        for (LiveDataCache.Entity liveCache = LiveDataCache.get().getLiveCache(); liveCache != null; liveCache = LiveDataCache.get().getLiveCache()) {
            FaceInfo faceInfo = liveCache.msInfo;
            if (faceInfo != null) {
                f11 = faceInfo.person;
            } else {
                f11 = 0.0f;
            }
            arrayList.add(Float.valueOf(f11));
        }
        Log.d(TAG, "score::活体:" + arrayList);
        float f12 = rgbLiveResult.msFaceInfo.person;
        float f13 = rgbLiveResult.ssFaceInfo.person;
        LiveListener liveListener = this.liveListener;
        if (liveListener != null) {
            liveListener.onSilentLive(i11);
        }
        clear();
        this.mCheckMode = 1;
        startActionLive(c32796a.m133332a());
    }

    private void onSilentMiddle(RgbLiveResult rgbLiveResult, int i11, long j11) {
        Log.d(TAG, "中间状态");
        Log.d(TAG, "ms:" + rgbLiveResult.msFaceInfo.person);
        LiveListener liveListener = this.liveListener;
        if (liveListener != null) {
            liveListener.onSilentLive(i11);
        }
    }

    private void onSilentNoLive(RgbLiveResult rgbLiveResult, RwFaceRect rwFaceRect, int i11) {
        float f11;
        Log.d(TAG, "静默非活体");
        ArrayList arrayList = new ArrayList();
        for (LiveDataCache.Entity liveCache = LiveDataCache.get().getLiveCache(); liveCache != null; liveCache = LiveDataCache.get().getLiveCache()) {
            FaceInfo faceInfo = liveCache.msInfo;
            if (faceInfo != null) {
                f11 = faceInfo.person;
            } else {
                f11 = 0.0f;
            }
            arrayList.add(Float.valueOf(f11));
        }
        Log.d(TAG, "score::非活体:" + arrayList);
        float f12 = rgbLiveResult.msFaceInfo.person;
        LiveListener liveListener = this.liveListener;
        if (liveListener != null) {
            liveListener.onSilentLive(i11);
        }
        clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void silentLiveCheck(RecoImage recoImage, RwFaceRect rwFaceRect, C32796a c32796a) {
        int iIsLive;
        long jCurrentTimeMillis = System.currentTimeMillis();
        RgbLiveResult rgbLiveResultDetectSilentLive = detectSilentLive(recoImage, rwFaceRect, this.rgbMsLiveScore);
        LiveDataCache.get().addCache(rgbLiveResultDetectSilentLive.msFaceInfo, rwFaceRect.track_no);
        Log.d(TAG, "result err" + rgbLiveResultDetectSilentLive.err + " result " + rgbLiveResultDetectSilentLive.result + " interval " + (System.currentTimeMillis() - this.personStartTime));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ssFaceInfo ");
        sb2.append(rgbLiveResultDetectSilentLive.ssFaceInfo.person);
        Log.d(TAG, sb2.toString());
        Log.d(TAG, "msFaceInfo " + rgbLiveResultDetectSilentLive.msFaceInfo.person);
        if (this.personStartTime != 0 && System.currentTimeMillis() - this.personStartTime > this.windowTime) {
            iIsLive = LiveDataCache.get().isLive();
        } else {
            iIsLive = -1;
        }
        C32801f c32801f = this.mLiveLog;
        c32801f.f126439c = iIsLive;
        float f11 = rgbLiveResultDetectSilentLive.msFaceInfo.person;
        if (f11 < this.rgbMsLiveScore) {
            c32801f.f126437a = f11;
            saveAttackPic(recoImage);
        }
        if (iIsLive != -1) {
            if (iIsLive != 1) {
                onSilentNoLive(rgbLiveResultDetectSilentLive, rwFaceRect, iIsLive);
                return;
            } else {
                onSilentLive(rgbLiveResultDetectSilentLive, rwFaceRect, iIsLive, c32796a);
                return;
            }
        }
        onSilentMiddle(rgbLiveResultDetectSilentLive, iIsLive, jCurrentTimeMillis);
    }

    private static List<RwFaceRect> detect(RecoImage recoImage) {
        RwFaceRect[] rwFaceRectArrDetectFaceFast = RecoDetectProcessor.getInstance().detectFaceFast(recoImage);
        return rwFaceRectArrDetectFaceFast != null ? Arrays.asList(rwFaceRectArrDetectFaceFast) : new ArrayList();
    }
}
