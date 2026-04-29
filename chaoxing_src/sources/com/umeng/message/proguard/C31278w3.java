package com.umeng.message.proguard;

import android.app.Application;
import android.content.Intent;
import com.taobao.agoo.IRegister;
import com.tencent.open.SocialConstants;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.message.common.UPLog;
import com.umeng.message.component.UmengMessageHandlerService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.w3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31278w3 extends IRegister {
    @Override // com.taobao.agoo.IRegister, com.taobao.agoo.ICallback
    public final void onFailure(String str, String str2) {
        UPLog.m126626e("Mgr", "register failed! code:", str, "desc:", str2);
        Application applicationM126914a = AbstractC31313z5.m126914a();
        Intent intent = new Intent("com.umeng.message.action");
        intent.putExtra("um_command", "register");
        intent.putExtra("status", false);
        intent.putExtra("code", str);
        intent.putExtra(SocialConstants.PARAM_APP_DESC, str2);
        AbstractServiceC31016ao.enqueueWork(applicationM126914a, UmengMessageHandlerService.class, intent);
        UMLog.m125946aq(AbstractC31212q3.f120168a, 0, "\\|");
    }

    @Override // com.taobao.agoo.IRegister
    public final void onSuccess(String str) {
        UPLog.m126627i("Mgr", "register success. deviceToken:", str);
        Application applicationM126914a = AbstractC31313z5.m126914a();
        Intent intent = new Intent("com.umeng.message.action");
        intent.putExtra("um_command", "register");
        intent.putExtra("registration_id", str);
        intent.putExtra("status", true);
        AbstractServiceC31016ao.enqueueWork(applicationM126914a, UmengMessageHandlerService.class, intent);
    }
}
