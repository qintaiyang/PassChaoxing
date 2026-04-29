package com.umeng.message;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.umeng.message.entity.UMessage;
import com.umeng.message.proguard.C31046bh;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class UmengNotifyClickActivity extends Activity {

    /* renamed from: a */
    public final C31046bh f119616a = new C31046bh(this);

    public boolean canChangeBadgeNum(UMessage uMessage) {
        return true;
    }

    public void onMessage(Intent intent) {
    }

    public void onMessage(UMessage uMessage) {
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f119616a.onCreate(this, getIntent());
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f119616a.onNewIntent(intent);
    }
}
