package com.baidu.speech.utils.auth;

import android.util.Log;
import com.baidu.speech.utils.LogUtil;
import com.baidu.speech.utils.auth.IMResult;
import com.baidu.speech.utils.auth.IMemorizable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Memorizer<A extends IMemorizable<A, R>, R extends IMResult> {
    private static final String TAG = "Memorizer";
    private final ConcurrentMap<A, Future<R>> mCache = new ConcurrentHashMap();

    private A getKey(A a11) {
        for (A a12 : this.mCache.keySet()) {
            if (a11.compareTo(a12) == 0) {
                return a12;
            }
        }
        return null;
    }

    public void clear() {
        ConcurrentMap<A, Future<R>> concurrentMap = this.mCache;
        if (concurrentMap != null) {
            concurrentMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0079  */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.concurrent.Future] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.concurrent.FutureTask] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public R memory(A a11) throws Exception {
        Future<R> future;
        IMemorizable key = getKey(a11);
        ?? futureTask = 0;
        if (key != null) {
            future = this.mCache.get(key);
        } else {
            future = null;
        }
        if (future != null) {
            LogUtil.m16921d(TAG, "+ get f=" + future);
            R r11 = future.get();
            LogUtil.m16921d(TAG, "- get f=" + future);
            if (!r11.isValid()) {
                Log.d(TAG, "haowei44");
                LogUtil.m16921d(TAG, "arg invalid r=" + r11);
                this.mCache.remove(key);
            } else {
                futureTask = future;
            }
        }
        if (futureTask == 0) {
            futureTask = new FutureTask(a11);
            Future future2 = (Future) this.mCache.putIfAbsent(a11, futureTask);
            if (future2 == null) {
                LogUtil.m16921d(TAG, "+ run f=" + futureTask);
                futureTask.run();
                LogUtil.m16921d(TAG, "- run f=" + futureTask);
            } else {
                futureTask = future2;
            }
        }
        try {
            return (R) futureTask.get();
        } catch (ExecutionException e11) {
            this.mCache.remove(a11, futureTask);
            throw ((Exception) e11.getCause());
        } catch (Exception e12) {
            this.mCache.remove(a11, futureTask);
            throw e12;
        }
    }
}
