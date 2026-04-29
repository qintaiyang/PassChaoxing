package com.umeng.socialize.handler;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import com.umeng.socialize.common.QueuedWork;
import com.umeng.socialize.editorpage.IEditor;
import com.umeng.socialize.net.RestAPI;
import com.umeng.socialize.net.analytics.AnalyticsReqeust;
import com.umeng.socialize.net.analytics.AnalyticsResponse;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.UmengText;
import java.util.Map;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class UMAPIShareHandler extends UMSSOHandler implements IEditor {
    private Stack<StatHolder> mStatStack = new Stack<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class StatHolder {
        public ShareContent Content;
        private UMShareListener Listener;

        private StatHolder() {
        }
    }

    public abstract void authorizeCallBack(int i11, int i12, Intent intent);

    public abstract void deleteAuth();

    public abstract SHARE_MEDIA getPlatform();

    public abstract String getUID();

    public void doShare(ShareContent shareContent, UMShareListener uMShareListener) throws ClassNotFoundException {
        if (getShareConfig().isOpenShareEditActivity()) {
            StatHolder statHolder = new StatHolder();
            statHolder.Content = shareContent;
            statHolder.Listener = uMShareListener;
            this.mStatStack.push(statHolder);
            if (this.mWeakAct.get() != null && !this.mWeakAct.get().isFinishing()) {
                try {
                    Intent intent = new Intent(this.mWeakAct.get(), Class.forName("com.umeng.socialize.editorpage.ShareActivity"));
                    intent.putExtras(getEditable(shareContent));
                    this.mWeakAct.get().startActivityForResult(intent, getRequestCode());
                    return;
                } catch (ClassNotFoundException e11) {
                    sendShareRequest(shareContent, uMShareListener);
                    SLog.error(UmengText.INTER.NULLJAR, e11);
                    e11.printStackTrace();
                    return;
                }
            }
            return;
        }
        sendShareRequest(shareContent, uMShareListener);
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    public void onActivityResult(int i11, int i12, Intent intent) {
        StatHolder statHolderPop;
        if (i11 == getRequestCode()) {
            if (i12 == 1000) {
                if (!this.mStatStack.isEmpty() && (statHolderPop = this.mStatStack.pop()) != null) {
                    statHolderPop.Listener.onCancel(getPlatform());
                    return;
                }
                return;
            }
            if (intent != null && intent.hasExtra("txt")) {
                if (!this.mStatStack.empty()) {
                    final StatHolder statHolderPop2 = this.mStatStack.pop();
                    final Bundle extras = intent.getExtras();
                    if (i12 == -1) {
                        QueuedWork.runInBack(new Runnable() { // from class: com.umeng.socialize.handler.UMAPIShareHandler.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                UMAPIShareHandler.this.sendShareRequest(UMAPIShareHandler.this.getResult(statHolderPop2.Content, extras), statHolderPop2.Listener);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }, true);
                        return;
                    } else {
                        if (statHolderPop2.Listener != null) {
                            statHolderPop2.Listener.onCancel(getPlatform());
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            authorizeCallBack(i11, i12, intent);
        }
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    public void onCreate(Context context, PlatformConfig.Platform platform) {
        super.onCreate(context, platform);
    }

    public void sendShareRequest(final ShareContent shareContent, final UMShareListener uMShareListener) {
        final SHARE_MEDIA platform = getPlatform();
        String lowerCase = platform.toString().toLowerCase();
        String uid = getUID();
        AnalyticsReqeust analyticsReqeust = new AnalyticsReqeust(getContext(), lowerCase, shareContent.mText);
        analyticsReqeust.setMedia(shareContent.mMedia);
        analyticsReqeust.setmUsid(uid);
        analyticsReqeust.setReqType(0);
        final AnalyticsResponse analyticsResponseDoShareByRequest = RestAPI.doShareByRequest(analyticsReqeust);
        if (analyticsResponseDoShareByRequest == null) {
            QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.handler.UMAPIShareHandler.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    uMShareListener.onError(platform, new Throwable(UmengErrorCode.ShareFailed.getMessage() + "response is null"));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } else if (!analyticsResponseDoShareByRequest.isOk()) {
            QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.handler.UMAPIShareHandler.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() throws ClassNotFoundException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (analyticsResponseDoShareByRequest.mStCode == 5027) {
                        UMAPIShareHandler.this.deleteAuth();
                        UMAPIShareHandler.this.share(shareContent, uMShareListener);
                    } else {
                        uMShareListener.onError(platform, new Throwable(UmengErrorCode.ShareFailed.getMessage() + analyticsResponseDoShareByRequest.mMsg));
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } else {
            QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.handler.UMAPIShareHandler.5
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    uMShareListener.onResult(platform);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    public boolean share(final ShareContent shareContent, final UMShareListener uMShareListener) throws ClassNotFoundException {
        if (isAuthorize()) {
            doShare(shareContent, uMShareListener);
            return false;
        }
        authorize(new UMAuthListener() { // from class: com.umeng.socialize.handler.UMAPIShareHandler.2
            @Override // com.umeng.socialize.UMAuthListener
            public void onCancel(SHARE_MEDIA share_media, int i11) {
                uMShareListener.onCancel(share_media);
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onComplete(SHARE_MEDIA share_media, int i11, Map<String, String> map) {
                QueuedWork.runInBack(new Runnable() { // from class: com.umeng.socialize.handler.UMAPIShareHandler.2.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() throws ClassNotFoundException {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C313732 c313732 = C313732.this;
                        UMAPIShareHandler.this.doShare(shareContent, uMShareListener);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, true);
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onError(SHARE_MEDIA share_media, int i11, Throwable th2) {
                uMShareListener.onError(share_media, th2);
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onStart(SHARE_MEDIA share_media) {
                uMShareListener.onStart(share_media);
            }
        });
        return false;
    }
}
