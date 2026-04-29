package com.umeng.message.proguard;

import android.content.Intent;
import com.umeng.message.UmengNotifyClick;
import com.umeng.message.UmengNotifyClickActivity;
import com.umeng.message.entity.UMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.bh */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31046bh extends UmengNotifyClick {

    /* renamed from: a */
    public final /* synthetic */ UmengNotifyClickActivity f119811a;

    public C31046bh(UmengNotifyClickActivity umengNotifyClickActivity) {
        this.f119811a = umengNotifyClickActivity;
    }

    @Override // com.umeng.message.UmengNotifyClick
    public final void onChangeBadgeNumber(UMessage uMessage) {
        if (this.f119811a.canChangeBadgeNum(uMessage)) {
            super.onChangeBadgeNumber(uMessage);
        }
    }

    @Override // com.umeng.message.UmengNotifyClick
    public final void onMessage(UMessage uMessage) {
        if (this.f119811a.isFinishing()) {
            return;
        }
        this.f119811a.runOnUiThread(new RunnableC31045bg(this, uMessage));
    }

    @Override // com.umeng.message.UmengNotifyClick
    public final void onMessageReceived(Intent intent) {
        this.f119811a.onMessage(intent);
    }
}
