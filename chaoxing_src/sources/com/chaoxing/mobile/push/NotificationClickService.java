package com.chaoxing.mobile.push;

import android.app.IntentService;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NotificationClickService extends IntentService {
    public NotificationClickService() {
        this("umengService");
    }

    public NotificationClickService(String name) {
        super(name);
    }

    @Override // android.app.IntentService
    public void onHandleIntent(@Nullable Intent intent) {
        if (intent != null) {
            String stringExtra = intent.getStringExtra("customMessage");
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            C20729q.m81990m().mo81933c(this, null, null, stringExtra);
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
    }
}
