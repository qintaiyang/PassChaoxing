package com.baidu.location;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface LLSInterface {
    double getVersion();

    IBinder onBind(Intent intent);

    void onCreate(Context context);

    void onDestroy();

    int onStartCommand(Intent intent, int i11, int i12);

    void onTaskRemoved(Intent intent);

    boolean onUnBind(Intent intent);
}
