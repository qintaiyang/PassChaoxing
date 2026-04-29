package com.chaoxing.mobile.chat.util;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.hyphenate.chat.EMClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10007c {
    /* renamed from: a */
    public static void m38182a(Context context, String uid, ContactPersonInfo personInfo) {
        C6335d.m22919d().m23008u().mo22935D("startVoiceCall...");
        if (!EMClient.getInstance().isConnected()) {
            C8717g0.m33312u0(context).m33363q1();
            C6518a.m23606k(context, context.getResources().getString(C8207R.string.not_connect_to_server)).m23623s();
        } else {
            if (VoiceCallManager.m32820i0()) {
                C6518a.m23606k(context, "正在通话中").m23623s();
                return;
            }
            VoiceCallManager.m32808A0();
            VoiceCallManager voiceCallManagerM32812L = VoiceCallManager.m32812L(context.getApplicationContext());
            voiceCallManagerM32812L.m32854L0(uid, false, personInfo);
            voiceCallManagerM32812L.mo32553d();
        }
    }
}
