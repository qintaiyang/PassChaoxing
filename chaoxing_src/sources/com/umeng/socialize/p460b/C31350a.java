package com.umeng.socialize.p460b;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.SocializeException;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.UMShareConfig;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.HandlerRequestCode;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import com.umeng.socialize.common.QueuedWork;
import com.umeng.socialize.handler.UMMoreHandler;
import com.umeng.socialize.handler.UMSSOHandler;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMVideo;
import com.umeng.socialize.media.UMWeb;
import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.media.UMusic;
import com.umeng.socialize.net.analytics.SocialAnalytics;
import com.umeng.socialize.net.dplus.DplusApi;
import com.umeng.socialize.net.dplus.cache1.DplusCacheApi;
import com.umeng.socialize.net.utils.SocializeNetUtils;
import com.umeng.socialize.utils.CommonUtil;
import com.umeng.socialize.utils.ContextUtil;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.SocializeUtils;
import com.umeng.socialize.utils.UmengText;
import com.umeng.socialize.utils.UrlUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31350a {

    /* renamed from: b */
    private static final String f120584b = "umeng_share_platform";

    /* renamed from: c */
    private static final String f120585c = "share_action";

    /* renamed from: a */
    private SHARE_MEDIA f120586a;

    /* renamed from: d */
    private final Map<SHARE_MEDIA, UMSSOHandler> f120587d;

    /* renamed from: e */
    private final List<Pair<SHARE_MEDIA, String>> f120588e;

    /* renamed from: f */
    private final a f120589f;

    /* renamed from: g */
    private Context f120590g;

    /* renamed from: h */
    private final SparseArray<UMAuthListener> f120591h;

    /* renamed from: i */
    private final SparseArray<UMShareListener> f120592i;

    /* renamed from: j */
    private final SparseArray<UMAuthListener> f120593j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.socialize.b.a$a */
    public static class a {

        /* renamed from: a */
        private final Map<SHARE_MEDIA, UMSSOHandler> f120652a;

        /* renamed from: a */
        private boolean m127076a(Context context) {
            return context != null;
        }

        /* renamed from: a */
        public boolean m127078a(Context context, SHARE_MEDIA share_media) {
            if (CommonUtil.isSilentMode(context) || !m127076a(context) || !m127077a(share_media)) {
                return false;
            }
            if (this.f120652a.get(share_media).isSupportAuth()) {
                return true;
            }
            SLog.m127187E(share_media.toString() + UmengText.AUTH.NOT_SUPPORT_PLATFROM);
            return false;
        }

        public a(Map<SHARE_MEDIA, UMSSOHandler> map) {
            this.f120652a = map;
        }

        /* renamed from: a */
        public boolean m127079a(ShareAction shareAction, Activity activity) {
            SHARE_MEDIA platform;
            if (CommonUtil.isSilentMode(activity) || (platform = shareAction.getPlatform()) == null) {
                return false;
            }
            if ((platform == SHARE_MEDIA.SINA || platform == SHARE_MEDIA.QQ) && !PlatformConfig.configs.get(platform).isConfigured()) {
                SLog.m127187E(UmengText.CHECK.noKey(platform));
                return false;
            }
            return m127077a(platform);
        }

        /* renamed from: a */
        private boolean m127077a(SHARE_MEDIA share_media) {
            if (this.f120652a.get(share_media) != null) {
                return true;
            }
            SLog.mutlE(UmengText.CHECK.noJar(share_media), UrlUtil.ALL_NO_JAR);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public synchronized UMShareListener m127059e(int i11) {
        UMShareListener uMShareListener;
        uMShareListener = this.f120592i.get(i11, null);
        if (uMShareListener != null) {
            this.f120592i.remove(i11);
        }
        return uMShareListener;
    }

    /* renamed from: d */
    public boolean m127075d(Activity activity, SHARE_MEDIA share_media) {
        if (!this.f120589f.m127078a(activity, share_media)) {
            return false;
        }
        this.f120587d.get(share_media).onCreate(activity, PlatformConfig.getPlatform(share_media));
        return this.f120587d.get(share_media).isAuthorize();
    }

    /* renamed from: b */
    private void m127054b(Context context) {
        String appkey = SocializeUtils.getAppkey(context);
        if (TextUtils.isEmpty(appkey)) {
            throw new SocializeException(UmengText.errorWithUrl(UmengText.CHECK.APPKEY_NOT_FOUND, UrlUtil.ALL_NO_APPKEY));
        }
        if (SocializeNetUtils.isConSpeCharacters(appkey)) {
            throw new SocializeException(UmengText.errorWithUrl(UmengText.CHECK.APPKEY_NOT_FOUND, UrlUtil.ALL_ERROR_APPKEY));
        }
        if (SocializeNetUtils.isSelfAppkey(appkey)) {
            throw new SocializeException(UmengText.errorWithUrl(UmengText.CHECK.APPKEY_NOT_FOUND, UrlUtil.ALL_ERROR_APPKEY));
        }
    }

    /* renamed from: c */
    public String m127073c(Activity activity, SHARE_MEDIA share_media) {
        if (!this.f120589f.m127078a(activity, share_media)) {
            return "";
        }
        this.f120587d.get(share_media).onCreate(activity, PlatformConfig.getPlatform(share_media));
        return this.f120587d.get(share_media).getSDKVersion();
    }

    public C31350a(Context context) {
        HashMap map = new HashMap();
        this.f120587d = map;
        ArrayList arrayList = new ArrayList();
        this.f120588e = arrayList;
        arrayList.add(Pair.create(SHARE_MEDIA.SINA, "com.umeng.socialize.handler.SinaSsoHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.QQ, "com.umeng.socialize.handler.UMQQSsoHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.QZONE, "com.umeng.socialize.handler.QZoneSsoHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.WEIXIN, "com.umeng.socialize.handler.UMWXHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.WEIXIN_CIRCLE, ""));
        arrayList.add(Pair.create(SHARE_MEDIA.WEIXIN_FAVORITE, ""));
        arrayList.add(Pair.create(SHARE_MEDIA.PINTEREST, "com.umeng.socialize.handler.UMPinterestHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.WXWORK, "com.umeng.socialize.handler.UMWXWorkHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.YIXIN, "com.umeng.socialize.handler.UMYXHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.YIXIN_CIRCLE, ""));
        arrayList.add(Pair.create(SHARE_MEDIA.EMAIL, "com.umeng.socialize.handler.EmailHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.EVERNOTE, "com.umeng.socialize.handler.UMEvernoteHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.FACEBOOK, "com.umeng.socialize.handler.UMFacebookHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.FACEBOOK_MESSAGER, ""));
        arrayList.add(Pair.create(SHARE_MEDIA.FLICKR, "com.umeng.socialize.handler.UMFlickrHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.FOURSQUARE, "com.umeng.socialize.handler.UMFourSquareHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.INSTAGRAM, "com.umeng.socialize.handler.UMInstagramHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.KAKAO, "com.umeng.socialize.handler.UMKakaoHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.LINE, "com.umeng.socialize.handler.UMLineHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.LINKEDIN, "com.umeng.socialize.handler.UMLinkedInHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.POCKET, "com.umeng.socialize.handler.UMPocketHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.WHATSAPP, "com.umeng.socialize.handler.UMWhatsAppHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.YNOTE, "com.umeng.socialize.handler.UMYNoteHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.SMS, "com.umeng.socialize.handler.SmsHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.DOUBAN, "com.umeng.socialize.handler.DoubanHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.TUMBLR, "com.umeng.socialize.handler.UMTumblrHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.TWITTER, "com.umeng.socialize.handler.TwitterHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.ALIPAY, "com.umeng.socialize.handler.AlipayHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.MORE, "com.umeng.socialize.handler.UMMoreHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.DINGTALK, "com.umeng.socialize.handler.UMDingSSoHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.VKONTAKTE, "com.umeng.socialize.handler.UMVKHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.DROPBOX, "com.umeng.socialize.handler.UMDropBoxHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.BYTEDANCE, "com.umeng.socialize.handler.UMDYHandler"));
        arrayList.add(Pair.create(SHARE_MEDIA.BYTEDANCE_PUBLISH, ""));
        arrayList.add(Pair.create(SHARE_MEDIA.BYTEDANCE_FRIENDS, ""));
        arrayList.add(Pair.create(SHARE_MEDIA.HONOR, "com.umeng.socialize.handler.UMHonorHandler"));
        this.f120589f = new a(map);
        this.f120591h = new SparseArray<>();
        this.f120592i = new SparseArray<>();
        this.f120593j = new SparseArray<>();
        this.f120590g = context;
        m127052b();
    }

    /* renamed from: a */
    public void m127067a(Context context) {
        if (context != null) {
            this.f120590g = context.getApplicationContext();
        }
    }

    /* renamed from: a */
    private UMSSOHandler m127043a(String str) {
        try {
            return (UMSSOHandler) Class.forName(str).newInstance();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public synchronized UMAuthListener m127058d(int i11) {
        UMAuthListener uMAuthListener;
        uMAuthListener = this.f120593j.get(i11, null);
        if (uMAuthListener != null) {
            this.f120593j.remove(i11);
        }
        return uMAuthListener;
    }

    /* renamed from: a */
    public UMSSOHandler m127060a(SHARE_MEDIA share_media) {
        UMSSOHandler uMSSOHandler = this.f120587d.get(share_media);
        if (uMSSOHandler != null) {
            uMSSOHandler.onCreate(this.f120590g, PlatformConfig.getPlatform(share_media));
        }
        return uMSSOHandler;
    }

    /* renamed from: c */
    public void m127074c(Activity activity, final SHARE_MEDIA share_media, final UMAuthListener uMAuthListener) {
        if (this.f120589f.m127078a(activity, share_media)) {
            UMSSOHandler uMSSOHandler = this.f120587d.get(share_media);
            uMSSOHandler.onCreate(activity, PlatformConfig.getPlatform(share_media));
            String strValueOf = String.valueOf(System.currentTimeMillis());
            if (ContextUtil.getContext() != null) {
                SocialAnalytics.authstart(ContextUtil.getContext(), share_media, uMSSOHandler.getSDKVersion(), uMSSOHandler.isInstall(), strValueOf);
            }
            int iOrdinal = share_media.ordinal();
            m127046a(iOrdinal, uMAuthListener);
            UMAuthListener uMAuthListenerM127040a = m127040a(iOrdinal, strValueOf, uMSSOHandler.isInstall());
            QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        uMAuthListener.onStart(share_media);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            uMSSOHandler.authorize(uMAuthListenerM127040a);
            this.f120586a = share_media;
        }
    }

    /* renamed from: a */
    public void m127062a(int i11, int i12, Intent intent) {
        UMSSOHandler uMSSOHandlerM127042a = m127042a(i11);
        if (uMSSOHandlerM127042a != null) {
            uMSSOHandlerM127042a.onActivityResult(i11, i12, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private void m127052b() {
        UMSSOHandler uMSSOHandlerM127043a;
        for (Pair<SHARE_MEDIA, String> pair : this.f120588e) {
            Object obj = pair.first;
            if (obj == SHARE_MEDIA.WEIXIN_CIRCLE) {
                uMSSOHandlerM127043a = this.f120587d.get(SHARE_MEDIA.WEIXIN);
            } else if (obj == SHARE_MEDIA.WEIXIN_FAVORITE) {
                uMSSOHandlerM127043a = this.f120587d.get(SHARE_MEDIA.WEIXIN);
            } else if (obj == SHARE_MEDIA.FACEBOOK_MESSAGER) {
                uMSSOHandlerM127043a = this.f120587d.get(SHARE_MEDIA.FACEBOOK);
            } else if (obj == SHARE_MEDIA.BYTEDANCE_PUBLISH) {
                uMSSOHandlerM127043a = this.f120587d.get(SHARE_MEDIA.BYTEDANCE);
            } else if (obj == SHARE_MEDIA.BYTEDANCE_FRIENDS) {
                uMSSOHandlerM127043a = this.f120587d.get(SHARE_MEDIA.BYTEDANCE);
            } else if (obj == SHARE_MEDIA.YIXIN_CIRCLE) {
                uMSSOHandlerM127043a = this.f120587d.get(SHARE_MEDIA.YIXIN);
            } else if (obj == SHARE_MEDIA.MORE) {
                uMSSOHandlerM127043a = new UMMoreHandler();
            } else {
                uMSSOHandlerM127043a = m127043a((String) pair.second);
            }
            this.f120587d.put(pair.first, uMSSOHandlerM127043a);
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m127063a(Activity activity, int i11, UMAuthListener uMAuthListener) {
        UMSSOHandler uMSSOHandlerM127042a = m127042a(i11);
        if (uMSSOHandlerM127042a != null) {
            if (i11 == 10103 || i11 == 11101) {
                uMSSOHandlerM127042a.onCreate(activity, PlatformConfig.getPlatform(m127051b(i11)));
                m127049a(SHARE_MEDIA.QQ, uMAuthListener, uMSSOHandlerM127042a, String.valueOf(System.currentTimeMillis()));
            }
        }
    }

    /* renamed from: a */
    private UMSSOHandler m127042a(int i11) {
        int i12 = 10103;
        if (i11 != 10103 && i11 != 11101) {
            i12 = i11;
        }
        if (i11 == 64207 || i11 == 64206 || i11 == 64208) {
            i12 = HandlerRequestCode.FACEBOOK_REQUEST_AUTH_CODE;
        }
        if (i11 == 32973 || i11 == 765) {
            i12 = 10001;
        }
        if (i11 == 5650) {
            i12 = HandlerRequestCode.SINA_REQUEST_CODE;
        }
        for (UMSSOHandler uMSSOHandler : this.f120587d.values()) {
            if (uMSSOHandler != null && i12 == uMSSOHandler.getRequestCode()) {
                return uMSSOHandler;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m127066a(Activity activity, SHARE_MEDIA share_media, UMAuthListener uMAuthListener) {
        if (this.f120589f.m127078a(activity, share_media)) {
            if (uMAuthListener == null) {
                uMAuthListener = new UMAuthListener() { // from class: com.umeng.socialize.b.a.1
                    @Override // com.umeng.socialize.UMAuthListener
                    public void onStart(SHARE_MEDIA share_media2) {
                    }

                    @Override // com.umeng.socialize.UMAuthListener
                    public void onCancel(SHARE_MEDIA share_media2, int i11) {
                    }

                    @Override // com.umeng.socialize.UMAuthListener
                    public void onComplete(SHARE_MEDIA share_media2, int i11, Map<String, String> map) {
                    }

                    @Override // com.umeng.socialize.UMAuthListener
                    public void onError(SHARE_MEDIA share_media2, int i11, Throwable th2) {
                    }
                };
            }
            this.f120587d.get(share_media).onCreate(activity, PlatformConfig.getPlatform(share_media));
            this.f120587d.get(share_media).deleteAuth(uMAuthListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public synchronized UMAuthListener m127055c(int i11) {
        UMAuthListener uMAuthListener;
        this.f120586a = null;
        uMAuthListener = this.f120591h.get(i11, null);
        if (uMAuthListener != null) {
            this.f120591h.remove(i11);
        }
        return uMAuthListener;
    }

    /* renamed from: a */
    public boolean m127070a(Activity activity, SHARE_MEDIA share_media) {
        this.f120587d.get(share_media).onCreate(activity, PlatformConfig.getPlatform(share_media));
        return this.f120587d.get(share_media).isInstall();
    }

    /* renamed from: a */
    private UMAuthListener m127040a(final int i11, final String str, final boolean z11) {
        return new UMAuthListener() { // from class: com.umeng.socialize.b.a.5
            @Override // com.umeng.socialize.UMAuthListener
            public void onCancel(final SHARE_MEDIA share_media, final int i12) {
                QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.5.4
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                            UMAuthListener uMAuthListenerM127055c = C31350a.this.m127055c(i11);
                            if (uMAuthListenerM127055c != null) {
                                uMAuthListenerM127055c.onCancel(share_media, i12);
                            }
                            if (ContextUtil.getContext() != null) {
                                Context context = ContextUtil.getContext();
                                SHARE_MEDIA share_media2 = share_media;
                                AnonymousClass5 anonymousClass52 = AnonymousClass5.this;
                                SocialAnalytics.authendt(context, share_media2, "cancel", z11, "", str, null);
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onComplete(final SHARE_MEDIA share_media, final int i12, final Map<String, String> map) {
                QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.5.2
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                            UMAuthListener uMAuthListenerM127055c = C31350a.this.m127055c(i11);
                            if (uMAuthListenerM127055c != null) {
                                uMAuthListenerM127055c.onComplete(share_media, i12, map);
                            }
                            if (ContextUtil.getContext() != null) {
                                Context context = ContextUtil.getContext();
                                SHARE_MEDIA share_media2 = share_media;
                                AnonymousClass5 anonymousClass52 = AnonymousClass5.this;
                                SocialAnalytics.authendt(context, share_media2, "success", z11, "", str, C31350a.this.m127045a(share_media2, (Map<String, String>) map));
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onError(final SHARE_MEDIA share_media, final int i12, final Throwable th2) {
                QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.5.3
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                            UMAuthListener uMAuthListenerM127055c = C31350a.this.m127055c(i11);
                            if (uMAuthListenerM127055c != null) {
                                uMAuthListenerM127055c.onError(share_media, i12, th2);
                            }
                            Throwable th3 = th2;
                            if (th3 != null) {
                                SLog.m127187E(th3.getMessage());
                                SLog.runtimePrint(th2.getMessage());
                            } else {
                                SLog.m127187E("null");
                                SLog.runtimePrint("null");
                            }
                            if (ContextUtil.getContext() != null && th2 != null) {
                                SocialAnalytics.authendt(ContextUtil.getContext(), share_media, "fail", z11, th2.getMessage(), str, null);
                            }
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onStart(final SHARE_MEDIA share_media) {
                QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.5.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                            UMAuthListener uMAuthListenerM127055c = C31350a.this.m127055c(i11);
                            if (uMAuthListenerM127055c != null) {
                                uMAuthListenerM127055c.onStart(share_media);
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        };
    }

    /* renamed from: c */
    private synchronized void m127057c() {
        this.f120591h.clear();
        this.f120592i.clear();
        this.f120593j.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Map<String, String> m127045a(SHARE_MEDIA share_media, Map<String, String> map) {
        String appid;
        String click_key;
        String appSecret;
        if (PlatformConfig.getPlatform(share_media) != null) {
            appid = PlatformConfig.getPlatform(share_media).getAppid();
            appSecret = PlatformConfig.getPlatform(share_media).getAppSecret();
            click_key = PlatformConfig.getPlatform(share_media).getClick_key();
        } else {
            appid = "";
            click_key = "";
            appSecret = click_key;
        }
        map.put("aid", appid);
        map.put("as", appSecret);
        map.put("at", click_key);
        return map;
    }

    /* renamed from: b */
    private SHARE_MEDIA m127051b(int i11) {
        if (i11 == 10103 || i11 == 11101) {
            return SHARE_MEDIA.QQ;
        }
        if (i11 != 32973 && i11 != 765) {
            return SHARE_MEDIA.QQ;
        }
        return SHARE_MEDIA.SINA;
    }

    /* renamed from: b */
    public void m127071b(Activity activity, final SHARE_MEDIA share_media, final UMAuthListener uMAuthListener) {
        if (this.f120589f.m127078a(activity, share_media)) {
            UMSSOHandler uMSSOHandler = this.f120587d.get(share_media);
            uMSSOHandler.onCreate(activity, PlatformConfig.getPlatform(share_media));
            final String strValueOf = String.valueOf(System.currentTimeMillis());
            if (ContextUtil.getContext() != null) {
                SocialAnalytics.getInfostart(ContextUtil.getContext(), share_media, strValueOf);
            }
            final int iOrdinal = share_media.ordinal();
            m127053b(iOrdinal, uMAuthListener);
            UMAuthListener uMAuthListener2 = new UMAuthListener() { // from class: com.umeng.socialize.b.a.2
                @Override // com.umeng.socialize.UMAuthListener
                public void onCancel(final SHARE_MEDIA share_media2, final int i11) {
                    QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.2.4
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            try {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                UMAuthListener uMAuthListenerM127058d = C31350a.this.m127058d(iOrdinal);
                                if (uMAuthListenerM127058d != null) {
                                    uMAuthListenerM127058d.onCancel(share_media2, i11);
                                }
                                if (ContextUtil.getContext() != null) {
                                    SocialAnalytics.getInfoendt(ContextUtil.getContext(), share_media2, "cancel", "", strValueOf, null);
                                }
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }

                @Override // com.umeng.socialize.UMAuthListener
                public void onComplete(final SHARE_MEDIA share_media2, final int i11, final Map<String, String> map) {
                    QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.2.2
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            try {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                UMAuthListener uMAuthListenerM127058d = C31350a.this.m127058d(iOrdinal);
                                if (uMAuthListenerM127058d != null) {
                                    uMAuthListenerM127058d.onComplete(share_media2, i11, map);
                                }
                                if (ContextUtil.getContext() != null) {
                                    SocialAnalytics.getInfoendt(ContextUtil.getContext(), share_media2, "success", "", strValueOf, map);
                                }
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }

                @Override // com.umeng.socialize.UMAuthListener
                public void onError(final SHARE_MEDIA share_media2, final int i11, final Throwable th2) {
                    QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.2.3
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            try {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                UMAuthListener uMAuthListenerM127058d = C31350a.this.m127058d(iOrdinal);
                                if (uMAuthListenerM127058d != null) {
                                    uMAuthListenerM127058d.onError(share_media2, i11, th2);
                                }
                                Throwable th3 = th2;
                                if (th3 != null) {
                                    SLog.m127187E(th3.getMessage());
                                    SLog.m127187E(UmengText.SOLVE + UrlUtil.ALL_AUTHFAIL);
                                    SLog.runtimePrint(th2.getMessage());
                                } else {
                                    SLog.m127187E(UmengText.SOLVE + UrlUtil.ALL_AUTHFAIL);
                                }
                                if (ContextUtil.getContext() != null && th2 != null) {
                                    SocialAnalytics.getInfoendt(ContextUtil.getContext(), share_media2, "fail", th2.getMessage(), strValueOf, null);
                                }
                            } catch (Throwable th4) {
                                th4.printStackTrace();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }

                @Override // com.umeng.socialize.UMAuthListener
                public void onStart(final SHARE_MEDIA share_media2) {
                    QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.2.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            try {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                UMAuthListener uMAuthListenerM127058d = C31350a.this.m127058d(iOrdinal);
                                if (uMAuthListenerM127058d != null) {
                                    uMAuthListenerM127058d.onStart(share_media2);
                                }
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }
            };
            QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        uMAuthListener.onStart(share_media);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            uMSSOHandler.getPlatformInfo(uMAuthListener2);
        }
    }

    /* renamed from: a */
    private void m127048a(ShareAction shareAction) {
        ShareContent shareContent = shareAction.getShareContent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(UmengText.SHARE.INFO);
        arrayList.add(UmengText.SHARE.SHAREPLAT + shareAction.getPlatform().toString());
        arrayList.add(UmengText.SHARE.SHARESTYLE + shareAction.getShareContent().getShareType());
        arrayList.add(UmengText.SHARE.SHARETEXT + shareContent.mText);
        UMediaObject uMediaObject = shareContent.mMedia;
        if (uMediaObject != null) {
            if (uMediaObject instanceof UMImage) {
                UMImage uMImage = (UMImage) uMediaObject;
                if (uMImage.isUrlMedia()) {
                    arrayList.add(UmengText.SHARE.URLIMAGE + uMImage.asUrlImage());
                } else {
                    byte[] bArrAsBinImage = uMImage.asBinImage();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(UmengText.SHARE.LOCALIMAGE);
                    sb2.append(bArrAsBinImage == null ? 0 : bArrAsBinImage.length);
                    arrayList.add(sb2.toString());
                }
                if (uMImage.getThumbImage() != null) {
                    UMImage thumbImage = uMImage.getThumbImage();
                    if (thumbImage.isUrlMedia()) {
                        arrayList.add(UmengText.SHARE.URLTHUMB + thumbImage.asUrlImage());
                    } else {
                        byte[] bArrAsBinImage2 = thumbImage.asBinImage();
                        if (bArrAsBinImage2 != null) {
                            arrayList.add(UmengText.SHARE.LOCALTHUMB + bArrAsBinImage2.length);
                        }
                    }
                }
            }
            UMediaObject uMediaObject2 = shareContent.mMedia;
            if (uMediaObject2 instanceof UMVideo) {
                UMVideo uMVideo = (UMVideo) uMediaObject2;
                arrayList.add(UmengText.SHARE.VIDEOURL + uMVideo.toUrl());
                arrayList.add(UmengText.SHARE.VIDEOTITLE + uMVideo.getTitle());
                arrayList.add(UmengText.SHARE.VIDEODES + uMVideo.getDescription());
                if (uMVideo.getThumbImage() != null) {
                    if (uMVideo.getThumbImage().isUrlMedia()) {
                        if (uMVideo.getThumbImage().asUrlImage() != null) {
                            arrayList.add(UmengText.SHARE.URLTHUMB + uMVideo.getThumbImage().asUrlImage());
                        }
                    } else {
                        byte[] bArrAsBinImage3 = uMVideo.getThumbImage().asBinImage();
                        if (bArrAsBinImage3 != null) {
                            arrayList.add(UmengText.SHARE.LOCALTHUMB + bArrAsBinImage3.length);
                        }
                    }
                }
            }
            UMediaObject uMediaObject3 = shareContent.mMedia;
            if (uMediaObject3 instanceof UMusic) {
                UMusic uMusic = (UMusic) uMediaObject3;
                arrayList.add(UmengText.SHARE.MUSICURL + uMusic.toUrl() + "   " + uMusic.getmTargetUrl());
                StringBuilder sb3 = new StringBuilder();
                sb3.append(UmengText.SHARE.MUSICTITLE);
                sb3.append(uMusic.getTitle());
                arrayList.add(sb3.toString());
                arrayList.add(UmengText.SHARE.MUSICDES + uMusic.getDescription());
                if (uMusic.getThumbImage() != null) {
                    if (uMusic.getThumbImage().isUrlMedia()) {
                        arrayList.add(UmengText.SHARE.URLTHUMB + uMusic.getThumbImage().asUrlImage());
                    } else {
                        byte[] bArrAsBinImage4 = uMusic.getThumbImage().asBinImage();
                        if (bArrAsBinImage4 != null) {
                            arrayList.add(UmengText.SHARE.LOCALTHUMB + bArrAsBinImage4.length);
                        }
                    }
                }
            }
            UMediaObject uMediaObject4 = shareContent.mMedia;
            if (uMediaObject4 instanceof UMWeb) {
                UMWeb uMWeb = (UMWeb) uMediaObject4;
                arrayList.add(UmengText.SHARE.URLURL + uMWeb.toUrl());
                arrayList.add(UmengText.SHARE.URLTITLE + uMWeb.getTitle());
                arrayList.add(UmengText.SHARE.URLDES + uMWeb.getDescription());
                if (uMWeb.getThumbImage() != null) {
                    if (uMWeb.getThumbImage().isUrlMedia()) {
                        arrayList.add(UmengText.SHARE.URLTHUMB + uMWeb.getThumbImage().asUrlImage());
                    } else {
                        byte[] bArrAsBinImage5 = uMWeb.getThumbImage().asBinImage();
                        if (bArrAsBinImage5 != null) {
                            arrayList.add(UmengText.SHARE.LOCALTHUMB + bArrAsBinImage5.length);
                        }
                    }
                }
            }
        }
        if (shareContent.file != null) {
            arrayList.add(UmengText.SHARE.FILENAME + shareContent.file.getName());
        }
        SLog.mutlI((String[]) arrayList.toArray(new String[1]));
    }

    /* renamed from: b */
    public boolean m127072b(Activity activity, SHARE_MEDIA share_media) {
        if (!this.f120589f.m127078a(activity, share_media)) {
            return false;
        }
        this.f120587d.get(share_media).onCreate(activity, PlatformConfig.getPlatform(share_media));
        return this.f120587d.get(share_media).isSupport();
    }

    /* renamed from: b */
    private synchronized void m127053b(int i11, UMAuthListener uMAuthListener) {
        this.f120593j.put(i11, uMAuthListener);
    }

    /* renamed from: a */
    public void m127065a(Activity activity, final ShareAction shareAction, final UMShareListener uMShareListener) {
        m127054b(activity);
        WeakReference weakReference = new WeakReference(activity);
        if (this.f120589f.m127079a(shareAction, activity)) {
            if (SLog.isDebug()) {
                SLog.m127187E(UmengText.SHARE.VERSION + "7.3.7");
                m127048a(shareAction);
            }
            SHARE_MEDIA platform = shareAction.getPlatform();
            UMSSOHandler uMSSOHandler = this.f120587d.get(platform);
            uMSSOHandler.onCreate((Context) weakReference.get(), PlatformConfig.getPlatform(platform));
            final String strValueOf = String.valueOf(System.currentTimeMillis());
            if (ContextUtil.getContext() != null) {
                DplusApi.uploadShare(ContextUtil.getContext(), shareAction.getShareContent(), uMSSOHandler.isInstall(), platform, strValueOf, shareAction.getShareContent().mMedia instanceof UMImage ? ((UMImage) shareAction.getShareContent().mMedia).isHasWaterMark() : false);
            }
            final int iOrdinal = platform.ordinal();
            m127047a(iOrdinal, uMShareListener);
            final UMShareListener uMShareListener2 = new UMShareListener() { // from class: com.umeng.socialize.b.a.6
                @Override // com.umeng.socialize.UMShareListener
                public void onCancel(final SHARE_MEDIA share_media) {
                    QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.6.4
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            try {
                                if (ContextUtil.getContext() != null) {
                                    SocialAnalytics.shareend(ContextUtil.getContext(), share_media, "cancel", "", strValueOf);
                                }
                                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                UMShareListener uMShareListenerM127059e = C31350a.this.m127059e(iOrdinal);
                                if (uMShareListenerM127059e != null) {
                                    uMShareListenerM127059e.onCancel(share_media);
                                }
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }

                @Override // com.umeng.socialize.UMShareListener
                public void onError(final SHARE_MEDIA share_media, final Throwable th2) {
                    QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.6.3
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            try {
                                if (ContextUtil.getContext() != null && th2 != null) {
                                    SocialAnalytics.shareend(ContextUtil.getContext(), share_media, "fail", th2.getMessage(), strValueOf);
                                }
                                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                UMShareListener uMShareListenerM127059e = C31350a.this.m127059e(iOrdinal);
                                if (uMShareListenerM127059e != null) {
                                    uMShareListenerM127059e.onError(share_media, th2);
                                }
                                Throwable th3 = th2;
                                if (th3 != null) {
                                    SLog.m127187E(th3.getMessage());
                                    SLog.m127187E(UmengText.SOLVE + UrlUtil.ALL_SHAREFAIL);
                                    SLog.runtimePrint(th2.getMessage());
                                } else {
                                    SLog.m127187E("null");
                                    SLog.m127187E(UmengText.SOLVE + UrlUtil.ALL_SHAREFAIL);
                                    SLog.runtimePrint("null");
                                }
                            } catch (Throwable th4) {
                                th4.printStackTrace();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }

                @Override // com.umeng.socialize.UMShareListener
                public void onResult(final SHARE_MEDIA share_media) {
                    QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.6.2
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            try {
                                if (ContextUtil.getContext() != null) {
                                    SocialAnalytics.shareend(ContextUtil.getContext(), share_media, "success", "", strValueOf);
                                }
                                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                UMShareListener uMShareListenerM127059e = C31350a.this.m127059e(iOrdinal);
                                if (uMShareListenerM127059e != null) {
                                    uMShareListenerM127059e.onResult(share_media);
                                }
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }

                @Override // com.umeng.socialize.UMShareListener
                public void onStart(final SHARE_MEDIA share_media) {
                    QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.6.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            try {
                                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                UMShareListener uMShareListenerM127059e = C31350a.this.m127059e(iOrdinal);
                                if (uMShareListenerM127059e != null) {
                                    uMShareListenerM127059e.onStart(share_media);
                                }
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }
            };
            if (!shareAction.getUrlValid()) {
                QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.7
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            uMShareListener2.onError(shareAction.getPlatform(), new Throwable(UmengErrorCode.ShareFailed.getMessage() + UmengText.SHARE.WEB_HTTP));
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                return;
            }
            QueuedWork.runInMain(new Runnable() { // from class: com.umeng.socialize.b.a.8
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        UMShareListener uMShareListener3 = uMShareListener;
                        if (uMShareListener3 != null) {
                            uMShareListener3.onStart(shareAction.getPlatform());
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            try {
                uMSSOHandler.share(shareAction.getShareContent(), uMShareListener2);
            } catch (Throwable th2) {
                SLog.error(th2);
            }
        }
    }

    /* renamed from: a */
    private synchronized void m127046a(int i11, UMAuthListener uMAuthListener) {
        this.f120591h.put(i11, uMAuthListener);
    }

    /* renamed from: a */
    private synchronized void m127047a(int i11, UMShareListener uMShareListener) {
        this.f120592i.put(i11, uMShareListener);
    }

    /* renamed from: a */
    private void m127049a(SHARE_MEDIA share_media, UMAuthListener uMAuthListener, UMSSOHandler uMSSOHandler, String str) {
        if (uMSSOHandler.isHasAuthListener()) {
            return;
        }
        int iOrdinal = share_media.ordinal();
        m127046a(iOrdinal, uMAuthListener);
        uMSSOHandler.setAuthListener(m127040a(iOrdinal, str, uMSSOHandler.isInstall()));
    }

    /* renamed from: a */
    public void m127061a() {
        m127057c();
        DplusCacheApi.getInstance().cleanCache(ContextUtil.getContext());
        UMSSOHandler uMSSOHandler = this.f120587d.get(SHARE_MEDIA.SINA);
        if (uMSSOHandler != null) {
            uMSSOHandler.release();
        }
        UMSSOHandler uMSSOHandler2 = this.f120587d.get(SHARE_MEDIA.MORE);
        if (uMSSOHandler2 != null) {
            uMSSOHandler2.release();
        }
        UMSSOHandler uMSSOHandler3 = this.f120587d.get(SHARE_MEDIA.DINGTALK);
        if (uMSSOHandler3 != null) {
            uMSSOHandler3.release();
        }
        UMSSOHandler uMSSOHandler4 = this.f120587d.get(SHARE_MEDIA.WEIXIN);
        if (uMSSOHandler4 != null) {
            uMSSOHandler4.release();
        }
        UMSSOHandler uMSSOHandler5 = this.f120587d.get(SHARE_MEDIA.QQ);
        if (uMSSOHandler5 != null) {
            uMSSOHandler5.release();
        }
        this.f120586a = null;
        DplusCacheApi.getInstance().closeDBConnection(ContextUtil.getContext());
    }

    /* renamed from: a */
    public void m127068a(Bundle bundle) {
        String string;
        int i11;
        SHARE_MEDIA share_media = this.f120586a;
        if (share_media != null && (share_media == SHARE_MEDIA.WEIXIN || share_media == SHARE_MEDIA.QQ || share_media == SHARE_MEDIA.SINA)) {
            string = share_media.toString();
            i11 = 0;
        } else {
            string = "";
            i11 = -1;
        }
        bundle.putString(f120584b, string);
        bundle.putInt(f120585c, i11);
        this.f120586a = null;
    }

    /* renamed from: a */
    public void m127064a(Activity activity, Bundle bundle, UMAuthListener uMAuthListener) {
        SHARE_MEDIA share_mediaConvertToEmun;
        UMSSOHandler uMSSOHandlerM127060a;
        if (bundle == null || uMAuthListener == null) {
            return;
        }
        String string = bundle.getString(f120584b, null);
        if (bundle.getInt(f120585c, -1) != 0 || TextUtils.isEmpty(string) || (share_mediaConvertToEmun = SHARE_MEDIA.convertToEmun(string)) == null) {
            return;
        }
        if (share_mediaConvertToEmun == SHARE_MEDIA.QQ) {
            uMSSOHandlerM127060a = this.f120587d.get(share_mediaConvertToEmun);
            uMSSOHandlerM127060a.onCreate(activity, PlatformConfig.getPlatform(share_mediaConvertToEmun));
        } else {
            uMSSOHandlerM127060a = m127060a(share_mediaConvertToEmun);
        }
        if (uMSSOHandlerM127060a != null) {
            m127049a(share_mediaConvertToEmun, uMAuthListener, uMSSOHandlerM127060a, String.valueOf(System.currentTimeMillis()));
        }
    }

    /* renamed from: a */
    public void m127069a(UMShareConfig uMShareConfig) {
        if (this.f120587d.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<SHARE_MEDIA, UMSSOHandler>> it = this.f120587d.entrySet().iterator();
        while (it.hasNext()) {
            UMSSOHandler value = it.next().getValue();
            if (value != null) {
                value.setShareConfig(uMShareConfig);
            }
        }
    }
}
