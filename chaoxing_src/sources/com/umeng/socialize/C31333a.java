package com.umeng.socialize;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.common.QueuedWork;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.handler.UMSSOHandler;
import com.umeng.socialize.net.analytics.SocialAnalytics;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import com.umeng.socialize.net.dplus.DplusApi;
import com.umeng.socialize.p460b.C31350a;
import com.umeng.socialize.uploadlog.UMLog;
import com.umeng.socialize.utils.ContextUtil;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.SocializeSpUtils;
import com.umeng.socialize.utils.SocializeUtils;
import com.umeng.socialize.utils.UmengText;
import com.umeng.socialize.utils.UrlUtil;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31333a extends UMShareAPI {

    /* renamed from: a */
    private final C31350a f120511a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.umeng.socialize.a$a */
    public static class a extends QueuedWork.UMAsyncTask<Void> {

        /* renamed from: a */
        private final Context f120535a;

        /* renamed from: b */
        private final boolean f120536b;

        /* renamed from: c */
        private final boolean f120537c = SocializeUtils.isHasDplusCache();

        /* renamed from: b */
        private boolean m126961b() {
            return this.f120535a.getSharedPreferences(SocializeConstants.SOCIAL_PREFERENCE_NAME, 0).getBoolean("newinstall", false);
        }

        /* renamed from: c */
        private void m126962c() {
            SharedPreferences.Editor editorEdit = this.f120535a.getSharedPreferences(SocializeConstants.SOCIAL_PREFERENCE_NAME, 0).edit();
            editorEdit.putBoolean("newinstall", true);
            editorEdit.commit();
        }

        public a(Context context) {
            this.f120535a = context;
            this.f120536b = SocializeUtils.isToday(SocializeSpUtils.getTime(context));
        }

        /* renamed from: a */
        public Void m126963a() {
            boolean zM126961b = m126961b();
            SLog.m127187E(UmengText.CHECK.SDKVERSION + "7.3.7");
            if (!this.f120536b) {
                SocializeSpUtils.putTime(this.f120535a);
                DplusApi.uploadDAU(ContextUtil.getContext());
                SocialAnalytics.dauStats(this.f120535a, true);
            } else if (this.f120537c) {
                DplusApi.uploadDAU(ContextUtil.getContext());
                SocialAnalytics.dauStats(this.f120535a, true);
            }
            SocialAnalytics.verifyStats(this.f120535a);
            if (zM126961b) {
                Context context = this.f120535a;
                UMWorkDispatch.sendEvent(context, SocializeConstants.AZX_TRIGGER, CommonNetImpl.get(context), null, 10000L);
                return null;
            }
            m126962c();
            return null;
        }

        @Override // com.umeng.socialize.common.QueuedWork.UMAsyncTask
        public /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM126963a = m126963a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM126963a;
        }
    }

    /* renamed from: a */
    private boolean m126958a(Activity activity, SHARE_MEDIA share_media) throws SecurityException {
        boolean z11 = false;
        for (Method method : activity.getClass().getDeclaredMethods()) {
            if (method.getName().equals("onActivityResult")) {
                z11 = true;
            }
        }
        if (!z11) {
            SLog.mutlE(UmengText.CHECK.ALL_NO_ONACTIVITY, UrlUtil.ALL_NO_ONACTIVITY);
        }
        if (share_media == SHARE_MEDIA.QQ) {
            SLog.m127187E(UmengTool.checkQQByself(activity));
            return true;
        }
        if (share_media == SHARE_MEDIA.WEIXIN) {
            SLog.m127187E(UmengTool.checkWxBySelf(activity));
            return true;
        }
        if (share_media == SHARE_MEDIA.SINA) {
            SLog.m127187E(UmengTool.checkSinaBySelf(activity));
            return true;
        }
        if (share_media == SHARE_MEDIA.FACEBOOK) {
            SLog.m127187E(UmengTool.checkFBByself(activity));
            return true;
        }
        if (share_media == SHARE_MEDIA.VKONTAKTE) {
            SLog.m127187E(UmengTool.checkVKByself(activity));
        }
        if (share_media == SHARE_MEDIA.LINKEDIN) {
            SLog.m127187E(UmengTool.checkLinkin(activity));
        }
        if (share_media == SHARE_MEDIA.KAKAO) {
            SLog.m127187E(UmengTool.checkKakao(activity));
        }
        return true;
    }

    @Override // com.umeng.socialize.UMShareAPI
    public void deleteOauth(final Activity activity, final SHARE_MEDIA share_media, final UMAuthListener uMAuthListener) {
        if (activity != null) {
            new QueuedWork.DialogThread<Void>(activity) { // from class: com.umeng.socialize.a.2
                @Override // com.umeng.socialize.common.QueuedWork.UMAsyncTask
                public Object doInBackground() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C31333a.this.f120511a.m127066a(activity, share_media, uMAuthListener);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
            }.execute();
        } else {
            SLog.m127187E(UmengText.CHECK.ACTIVITYNULL);
        }
    }

    @Override // com.umeng.socialize.UMShareAPI
    public void fetchAuthResultWithBundle(Activity activity, Bundle bundle, UMAuthListener uMAuthListener) {
        this.f120511a.m127064a(activity, bundle, uMAuthListener);
    }

    @Override // com.umeng.socialize.UMShareAPI
    public UMSSOHandler getHandler(SHARE_MEDIA share_media) {
        C31350a c31350a = this.f120511a;
        if (c31350a != null) {
            return c31350a.m127060a(share_media);
        }
        return null;
    }

    @Override // com.umeng.socialize.UMShareAPI
    public void getPlatformInfo(final Activity activity, final SHARE_MEDIA share_media, final UMAuthListener uMAuthListener) {
        if (activity == null) {
            SLog.m127187E(UmengText.CHECK.ACTIVITYNULL);
            return;
        }
        if (!UMConfigure.getInitStatus()) {
            SLog.selfLog(UmengText.CHECK.NOINT);
            return;
        }
        UMLog.putAuth();
        if (SLog.isDebug()) {
            if (!m126958a(activity, share_media)) {
                return;
            } else {
                UrlUtil.getInfoPrint(share_media);
            }
        }
        new QueuedWork.DialogThread<Void>(activity) { // from class: com.umeng.socialize.a.3
            @Override // com.umeng.socialize.common.QueuedWork.UMAsyncTask
            public Object doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C31333a.this.f120511a.m127071b(activity, share_media, uMAuthListener);
                Context context = ContextUtil.getContext();
                if (context != null) {
                    UMWorkDispatch.sendEvent(context, SocializeConstants.AZX_TRIGGER, CommonNetImpl.get(context), null, 5000L);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }.execute();
    }

    @Override // com.umeng.socialize.UMShareAPI
    public String getversion(Activity activity, SHARE_MEDIA share_media) {
        return this.f120511a.m127073c(activity, share_media);
    }

    @Override // com.umeng.socialize.UMShareAPI
    public boolean isAuthorize(Activity activity, SHARE_MEDIA share_media) {
        return this.f120511a.m127075d(activity, share_media);
    }

    @Override // com.umeng.socialize.UMShareAPI
    public boolean isInstall(Activity activity, SHARE_MEDIA share_media) {
        return this.f120511a.m127070a(activity, share_media);
    }

    @Override // com.umeng.socialize.UMShareAPI
    public boolean isSupport(Activity activity, SHARE_MEDIA share_media) {
        return this.f120511a.m127072b(activity, share_media);
    }

    @Override // com.umeng.socialize.UMShareAPI
    public void onActivityResult(int i11, int i12, Intent intent) {
        C31350a c31350a = this.f120511a;
        if (c31350a != null) {
            c31350a.m127062a(i11, i12, intent);
        } else {
            SLog.m127187E(UmengText.CHECK.ROUTERNULL);
        }
        SLog.m127188I(UmengText.CHECK.getActivityResult(i11, i12));
    }

    @Override // com.umeng.socialize.UMShareAPI
    public void onSaveInstanceState(Bundle bundle) {
        this.f120511a.m127068a(bundle);
    }

    @Override // com.umeng.socialize.UMShareAPI
    public void release() {
        this.f120511a.m127061a();
    }

    @Override // com.umeng.socialize.UMShareAPI
    public void setShareConfig(UMShareConfig uMShareConfig) {
        this.f120511a.m127069a(uMShareConfig);
    }

    public C31333a(Context context) {
        ContextUtil.setContext(context.getApplicationContext());
        this.f120511a = new C31350a(context.getApplicationContext());
        String currentProcessName = UMFrUtils.getCurrentProcessName(context);
        if (!TextUtils.isEmpty(currentProcessName) && currentProcessName.equals(ContextUtil.getPackageName())) {
            new a(context.getApplicationContext()).execute();
        }
    }

    @Override // com.umeng.socialize.UMShareAPI
    public void doOauthVerify(final Activity activity, final SHARE_MEDIA share_media, final UMAuthListener uMAuthListener) {
        UMLog.putAuth();
        if (!UMConfigure.getInitStatus()) {
            SLog.selfLog(UmengText.CHECK.NOINT);
            return;
        }
        if (SLog.isDebug() && !m126958a(activity, share_media)) {
            return;
        }
        if (activity != null) {
            new QueuedWork.DialogThread<Void>(activity) { // from class: com.umeng.socialize.a.1
                /* renamed from: a */
                public Void m126959a() {
                    C31333a.this.f120511a.m127074c(activity, share_media, uMAuthListener);
                    return null;
                }

                @Override // com.umeng.socialize.common.QueuedWork.UMAsyncTask
                public /* synthetic */ Object doInBackground() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    Void voidM126959a = m126959a();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return voidM126959a;
                }
            }.execute();
        } else {
            SLog.m127187E(UmengText.CHECK.ACTIVITYNULL);
        }
    }

    @Override // com.umeng.socialize.UMShareAPI
    public void doShare(Activity activity, final ShareAction shareAction, final UMShareListener uMShareListener) {
        UMLog.putShare();
        if (!UMConfigure.getInitStatus()) {
            SLog.selfLog(UmengText.CHECK.NOINT);
            return;
        }
        final WeakReference weakReference = new WeakReference(activity);
        if (SLog.isDebug()) {
            if (!m126958a(activity, shareAction.getPlatform())) {
                return;
            } else {
                UrlUtil.sharePrint(shareAction.getPlatform());
            }
        }
        if (weakReference.get() != null && !((Activity) weakReference.get()).isFinishing()) {
            new QueuedWork.DialogThread<Void>((Context) weakReference.get()) { // from class: com.umeng.socialize.a.4
                /* renamed from: a */
                public Void m126960a() {
                    if (weakReference.get() != null && !((Activity) weakReference.get()).isFinishing()) {
                        C31333a.this.f120511a.m127065a((Activity) weakReference.get(), shareAction, uMShareListener);
                        Context context = ContextUtil.getContext();
                        if (context != null) {
                            UMWorkDispatch.sendEvent(context, SocializeConstants.AZX_TRIGGER, CommonNetImpl.get(context), null, 5000L);
                        }
                    }
                    return null;
                }

                @Override // com.umeng.socialize.common.QueuedWork.UMAsyncTask
                public /* synthetic */ Object doInBackground() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    Void voidM126960a = m126960a();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return voidM126960a;
                }
            }.execute();
        } else {
            SLog.m127187E(UmengText.CHECK.ACTIVITYNULL);
        }
    }
}
