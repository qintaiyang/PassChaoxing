package com.umeng.message.proguard;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.taobao.agoo.ICallback;
import com.tencent.open.SocialConstants;
import com.umeng.message.common.UPLog;
import com.umeng.message.component.UmengMessageHandlerService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.w7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31282w7 extends ICallback {

    /* renamed from: a */
    public final /* synthetic */ Context f120323a;

    @Override // com.taobao.agoo.ICallback
    public final void onFailure(String str, String str2) {
        UPLog.m126626e("Mgr", "push disable failed. code:", str, "desc:", str2);
        Intent intent = new Intent("com.umeng.message.action");
        intent.putExtra("um_command", "disable");
        intent.putExtra("status", false);
        intent.putExtra("code", str);
        intent.putExtra(SocialConstants.PARAM_APP_DESC, str2);
        AbstractServiceC31016ao.enqueueWork(this.f120323a, UmengMessageHandlerService.class, intent);
    }

    @Override // com.taobao.agoo.ICallback
    public final void onSuccess() {
        UPLog.m126627i("Mgr", "push disable success.");
        Intent intent = new Intent("com.umeng.message.action");
        intent.putExtra("um_command", "disable");
        intent.putExtra("status", true);
        AbstractServiceC31016ao.enqueueWork(this.f120323a, UmengMessageHandlerService.class, intent);
    }

    public C31282w7(Application application) {
        this.f120323a = application;
    }
}
