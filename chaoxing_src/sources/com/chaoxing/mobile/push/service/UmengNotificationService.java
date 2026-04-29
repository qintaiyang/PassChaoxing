package com.chaoxing.mobile.push.service;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.push.C20722n;
import com.chaoxing.mobile.push.InterfaceC20716h;
import com.umeng.message.UmengMessageService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UmengNotificationService extends UmengMessageService {

    /* renamed from: c */
    public static final String f76173c = "MyCustomMessageService";

    /* renamed from: b */
    public InterfaceC20716h f76174b;

    /* renamed from: a */
    public final void m82032a(Context context, String message) {
        C6335d.m22919d().mo22909i("AppApplication", "透传=消息服务：-------->  " + message);
        if (!TextUtils.isEmpty(message)) {
            C20722n c20722nM81950q = C20722n.m81950q();
            this.f76174b = c20722nM81950q;
            if (c20722nM81950q != null) {
                c20722nM81950q.mo81929a(context, message);
            }
        }
    }

    @Override // com.umeng.message.UmengMessageService
    public void onMessage(Context context, Intent intent) {
        C6335d.m22919d().mo22909i(f76173c, "onMessage");
        try {
            m82032a(context, intent.getStringExtra("body"));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
