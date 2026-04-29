package com.reconova.facesdk.liveRgbV2.processor;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.reconova.facesdk.detect.bean.RwFaceRect;
import com.reconova.facesdk.liveRgbV2.bean.RgbLiveResult;
import com.reconova.facesdk.liveRgbV2.processor.LiveDataCache;
import com.reconova.facesdk.model.RecoImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FaceLiveProcessor {
    private Context context;
    private String TAG = "FaceLiveProcessor";
    private ExecutorService detectEs = Executors.newSingleThreadExecutor();
    private Future<?> detectJob = null;
    private ExecutorService liveEs = Executors.newSingleThreadExecutor();
    private Future<?> liveJob = null;
    private LiveListener liveListener = null;
    private volatile boolean startDetect = false;
    private float rgbMsLiveScore = 0.6f;
    private int lastPersonId = -1;
    private long personStartTime = 0;
    private Rect maxFaceRect = null;
    private float maxFaceRatio = 0.9f;
    private long windowTime = C23470c.f86893b;

    public void clear() {
        this.lastPersonId = -1;
        LiveDataCache.getInstance().clear();
        this.personStartTime = 0L;
        RecoImage recoImage = new RecoImage();
        recoImage.width = 640;
        recoImage.height = 480;
        recoImage.imagedata = new byte[460800];
        recoImage.format = 3;
        for (int i11 = 0; i11 <= 3; i11++) {
            RecoDetectProcessor.getInstance().detectFace(recoImage);
        }
    }

    public void startDetect() {
        this.startDetect = true;
    }

    public void stopDetect() {
        this.startDetect = false;
    }

    /* renamed from: b */
    public static /* synthetic */ void m121100b(FaceLiveProcessor faceLiveProcessor, RecoImage recoImage, RwFaceRect rwFaceRect) {
        faceLiveProcessor.getClass();
        RgbLiveResult rgbLiveResultPredict = RecoLiveRgbMsProcessor.getInstance().predict(recoImage, new Rect(rwFaceRect.left, rwFaceRect.f152709top, rwFaceRect.right, rwFaceRect.bottom), faceLiveProcessor.rgbMsLiveScore);
        LiveDataCache.getInstance().addCache(rgbLiveResultPredict.msFaceInfo, rwFaceRect.track_no);
        int i11 = (faceLiveProcessor.personStartTime == 0 || System.currentTimeMillis() - faceLiveProcessor.personStartTime <= faceLiveProcessor.windowTime) ? -1 : LiveDataCache.getInstance().isLive() ? 1 : 0;
        if (i11 == 0) {
            Log.d(faceLiveProcessor.TAG, "静默非活体");
            ArrayList<Float> arrayList = new ArrayList<>();
            for (LiveDataCache.Entity liveCache = LiveDataCache.getInstance().getLiveCache(); liveCache != null; liveCache = LiveDataCache.getInstance().getLiveCache()) {
                arrayList.add(Float.valueOf(liveCache.msInfo.person));
            }
            LiveListener liveListener = faceLiveProcessor.liveListener;
            if (liveListener != null) {
                liveListener.onLive(i11, rgbLiveResultPredict.msFaceInfo.person + "", System.currentTimeMillis() - faceLiveProcessor.personStartTime, arrayList, Integer.valueOf(rwFaceRect.track_no));
            }
            faceLiveProcessor.lastPersonId = -1;
            LiveDataCache.getInstance().clear();
            faceLiveProcessor.personStartTime = 0L;
            faceLiveProcessor.startDetect = false;
            return;
        }
        if (i11 != 1) {
            Log.d(faceLiveProcessor.TAG, "中间状态");
            LiveListener liveListener2 = faceLiveProcessor.liveListener;
            if (liveListener2 != null) {
                liveListener2.onLive(i11, "ms:" + rgbLiveResultPredict.msFaceInfo.person, System.currentTimeMillis() - faceLiveProcessor.personStartTime, null, null);
                return;
            }
            return;
        }
        Log.d(faceLiveProcessor.TAG, "静默活体");
        ArrayList<Float> arrayList2 = new ArrayList<>();
        for (LiveDataCache.Entity liveCache2 = LiveDataCache.getInstance().getLiveCache(); liveCache2 != null; liveCache2 = LiveDataCache.getInstance().getLiveCache()) {
            arrayList2.add(Float.valueOf(liveCache2.msInfo.person));
        }
        float f11 = rgbLiveResultPredict.msFaceInfo.person;
        float f12 = rgbLiveResultPredict.ssFaceInfo.person;
        LiveListener liveListener3 = faceLiveProcessor.liveListener;
        if (liveListener3 != null) {
            liveListener3.onLive(i11, f11 + "", System.currentTimeMillis() - faceLiveProcessor.personStartTime, arrayList2, Integer.valueOf(rwFaceRect.track_no));
        }
        faceLiveProcessor.lastPersonId = -1;
        LiveDataCache.getInstance().clear();
        faceLiveProcessor.personStartTime = 0L;
        faceLiveProcessor.startDetect = false;
    }

    private boolean isFaceInSize(RwFaceRect rwFaceRect) {
        Rect rect = this.maxFaceRect;
        if (rect == null) {
            return true;
        }
        return rect.contains(rwFaceRect.left, rwFaceRect.f152709top) && this.maxFaceRect.contains(rwFaceRect.right, rwFaceRect.bottom);
    }

    private void liveRgbMsDetect(final RecoImage recoImage, final RwFaceRect rwFaceRect) {
        Future<?> future = this.liveJob;
        if (future == null || future.isDone()) {
            this.liveJob = this.liveEs.submit(new Runnable() { // from class: com.reconova.facesdk.liveRgbV2.processor.b
                @Override // java.lang.Runnable
                public final void run() {
                    FaceLiveProcessor.m121100b(this.f113456a, recoImage, rwFaceRect);
                }
            });
        }
    }

    public void faceLiveDetect(final RecoImage recoImage) {
        Future<?> future = this.detectJob;
        if (future == null || future.isDone()) {
            this.detectJob = this.detectEs.submit(new Runnable() { // from class: com.reconova.facesdk.liveRgbV2.processor.a
                @Override // java.lang.Runnable
                public final void run() {
                    FaceLiveProcessor.m121099a(this.f113454a, recoImage);
                }
            });
        }
    }

    public float getLiveScore() {
        return this.rgbMsLiveScore;
    }

    public Rect getMaxFaceRect() {
        return this.maxFaceRect;
    }

    public long getWindowTime() {
        return this.windowTime;
    }

    public void setLiveListener(LiveListener liveListener) {
        this.liveListener = liveListener;
    }

    public void setLiveScore(float f11) {
        this.rgbMsLiveScore = f11;
        LiveDataCache.getInstance().setLiveScore(f11);
    }

    public void setMaxFaceRect(Rect rect) {
        this.maxFaceRect = rect;
    }

    public void setWindowTime(long j11) {
        this.windowTime = j11;
        LiveDataCache.getInstance().setWindowTime(j11);
    }

    public FaceLiveProcessor(Context context) {
        this.context = context;
    }

    /* renamed from: a */
    public static /* synthetic */ void m121099a(FaceLiveProcessor faceLiveProcessor, RecoImage recoImage) {
        RwFaceRect biggestFace;
        int i11;
        faceLiveProcessor.getClass();
        try {
            RwFaceRect[] rwFaceRectArrDetectFace = RecoDetectProcessor.getInstance().detectFace(recoImage);
            ArrayList<RwFaceRect> arrayList = new ArrayList<>();
            if (rwFaceRectArrDetectFace != null) {
                arrayList.addAll(Arrays.asList(rwFaceRectArrDetectFace));
            }
            LiveListener liveListener = faceLiveProcessor.liveListener;
            if (liveListener != null) {
                liveListener.onDetect(arrayList);
            }
            if (faceLiveProcessor.startDetect && !arrayList.isEmpty() && (biggestFace = faceLiveProcessor.getBiggestFace(arrayList)) != null && biggestFace.track_no != -1) {
                if (!faceLiveProcessor.isFacePass(biggestFace)) {
                    faceLiveProcessor.clear();
                    LiveListener liveListener2 = faceLiveProcessor.liveListener;
                    if (liveListener2 != null) {
                        Rect rect = faceLiveProcessor.maxFaceRect;
                        int i12 = rect.right;
                        int i13 = rect.left;
                        int i14 = biggestFace.right;
                        int i15 = biggestFace.left;
                        if (i14 - i15 > (i12 - i13) * faceLiveProcessor.maxFaceRatio) {
                            i11 = 1;
                        } else if (biggestFace.f152709top < rect.top) {
                            i11 = 2;
                        } else if (biggestFace.bottom > rect.bottom) {
                            i11 = 3;
                        } else if (i15 < i13) {
                            i11 = 4;
                        } else if (i14 > i12) {
                            i11 = 5;
                        } else {
                            i11 = 0;
                        }
                        liveListener2.onFaceNoPass(biggestFace, Integer.valueOf(i11));
                        return;
                    }
                    return;
                }
                if (faceLiveProcessor.lastPersonId != biggestFace.track_no) {
                    faceLiveProcessor.personStartTime = System.currentTimeMillis();
                    faceLiveProcessor.lastPersonId = biggestFace.track_no;
                    LiveDataCache.getInstance().clear();
                }
                faceLiveProcessor.liveRgbMsDetect(recoImage, biggestFace);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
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

    private boolean isFacePass(RwFaceRect rwFaceRect) {
        return isFaceInSize(rwFaceRect);
    }
}
