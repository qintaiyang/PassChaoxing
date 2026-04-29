package com.hihonor.push.sdk;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HonorPushClient {

    /* renamed from: a */
    public static final HonorPushClient f102226a = new HonorPushClient();

    public static HonorPushClient getInstance() {
        return f102226a;
    }

    public boolean checkSupportHonorPush(Context context) {
        return C27169l.f102282e.m109301a(context);
    }

    public void deletePushToken(HonorPushCallback<Void> honorPushCallback) {
        C27169l c27169l = C27169l.f102282e;
        c27169l.m109300a(new RunnableC27157g(c27169l, honorPushCallback), honorPushCallback);
    }

    public void getNotificationCenterStatus(HonorPushCallback<Boolean> honorPushCallback) {
        C27169l c27169l = C27169l.f102282e;
        c27169l.m109300a(new RunnableC27160h(c27169l, honorPushCallback), honorPushCallback);
    }

    public void getPushToken(HonorPushCallback<String> honorPushCallback) {
        C27169l c27169l = C27169l.f102282e;
        c27169l.m109300a(new RunnableC27154f(c27169l, honorPushCallback, false), honorPushCallback);
    }

    public void getUnReadMessageBox(HonorPushCallback<List<HonorPushDataMsg>> honorPushCallback) {
        C27169l c27169l = C27169l.f102282e;
        c27169l.m109300a(new RunnableC27167k(c27169l, honorPushCallback), honorPushCallback);
    }

    public void init(Context context, boolean z11) {
        C27169l c27169l = C27169l.f102282e;
        C27189v c27189v = new C27189v();
        c27189v.f102324a = context.getApplicationContext();
        c27189v.f102325b = z11;
        C27143b1.m109279a(new RunnableC27151e(c27169l, c27189v));
    }

    public void turnOffNotificationCenter(HonorPushCallback<Void> honorPushCallback) {
        C27169l c27169l = C27169l.f102282e;
        c27169l.m109300a(new RunnableC27165j(c27169l, honorPushCallback), honorPushCallback);
    }

    public void turnOnNotificationCenter(HonorPushCallback<Void> honorPushCallback) {
        C27169l c27169l = C27169l.f102282e;
        c27169l.m109300a(new RunnableC27163i(c27169l, honorPushCallback), honorPushCallback);
    }
}
