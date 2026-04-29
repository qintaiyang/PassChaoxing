package com.reconova.algorithm;

import android.util.Log;
import com.reconova.facesdk.liveRgbV2.bean.FaceInfo;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LiveDataCache {
    private static final int LIMIT = 20;
    private static final String TAG = "FaceCache";
    private static final LiveDataCache sInstance = new LiveDataCache();
    private final Queue<Entity> mQueue = new ConcurrentLinkedQueue();
    private long windowTime = 1500;
    private float rgbMsLiveScore = 0.6f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Entity {
        FaceInfo msInfo;

        /* renamed from: id */
        int f113448id = 0;
        long enqueueTime = 0;
    }

    public static LiveDataCache get() {
        return sInstance;
    }

    private void removeExpiredCache() {
        Entity entityPeek = this.mQueue.peek();
        while (entityPeek != null && System.currentTimeMillis() - entityPeek.enqueueTime >= this.windowTime) {
            Log.d(TAG, " entity expired");
            this.mQueue.poll();
            entityPeek = this.mQueue.peek();
        }
    }

    public void addCache(FaceInfo faceInfo, int i11) {
        Entity entity = new Entity();
        entity.msInfo = faceInfo;
        entity.f113448id = i11;
        entity.enqueueTime = System.currentTimeMillis();
        this.mQueue.offer(entity);
    }

    public void clear() {
        if (this.mQueue.size() == 0) {
            return;
        }
        while (this.mQueue.poll() != null) {
        }
    }

    public void setLiveScore(float f11) {
        this.rgbMsLiveScore = f11;
    }

    public void setWindowTime(long j11) {
        this.windowTime = j11;
    }

    private LiveDataCache() {
    }

    public int cacheSize() {
        removeExpiredCache();
        return this.mQueue.size();
    }

    public Entity getLiveCache() {
        removeExpiredCache();
        return this.mQueue.poll();
    }

    public boolean isLive() {
        FaceInfo faceInfo;
        removeExpiredCache();
        int i11 = 0;
        int i12 = 0;
        for (Entity entity : this.mQueue) {
            if (entity != null && (faceInfo = entity.msInfo) != null && faceInfo.person >= this.rgbMsLiveScore) {
                i11++;
            } else {
                i12++;
            }
        }
        if (i11 <= i12) {
            return false;
        }
        return true;
    }
}
