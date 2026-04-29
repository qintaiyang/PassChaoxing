package com.ksy.statlibrary.interval;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class IntervalClient {
    private static IntervalClient _instance;
    private static Context mContenxt;
    private IntervalTask mIntervalTask;
    private IntervalResultListener mListener;

    public static IntervalClient getInstance(Context context) {
        if (_instance == null) {
            mContenxt = context;
            _instance = new IntervalClient();
        }
        return _instance;
    }

    private void release() throws InterruptedException {
        IntervalTask intervalTask = this.mIntervalTask;
        if (intervalTask != null) {
            try {
                intervalTask.join();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
    }

    public static void unInstance() {
        IntervalClient intervalClient = _instance;
        if (intervalClient != null) {
            intervalClient.release();
            _instance = null;
        }
    }

    public void sendIntervalRequest(String str, IntervalResultListener intervalResultListener) {
        IntervalTask intervalTask = new IntervalTask(intervalResultListener, str);
        this.mIntervalTask = intervalTask;
        intervalTask.start();
    }
}
