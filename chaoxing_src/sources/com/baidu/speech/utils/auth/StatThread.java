package com.baidu.speech.utils.auth;

import android.content.Context;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class StatThread extends Thread {
    private String mAppId;
    private Context mContext;

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.mContext = null;
    }

    public StatThread(Context context, String str) {
        this.mContext = context;
        this.mAppId = str;
    }
}
