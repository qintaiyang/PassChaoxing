package com.chaoxing.mobile.forward;

import android.app.Activity;
import android.app.ProgressDialog;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMWeb;
import p010a9.C0112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.forward.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13454r {

    /* renamed from: a */
    public static final String f46247a = "ShareDispatcher";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.r$a */
    public interface a {
        /* renamed from: a */
        void mo51419a(SHARE_MEDIA platform, int result);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.r$b */
    public class b implements UMShareListener {

        /* renamed from: a */
        public a f46248a;

        /* renamed from: b */
        public Activity f46249b;

        public b(Activity activity, a shareCallback) {
            this.f46248a = shareCallback;
            this.f46249b = activity;
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onCancel(SHARE_MEDIA platform) {
            a aVar = this.f46248a;
            if (aVar != null) {
                aVar.mo51419a(platform, 0);
            }
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onResult(SHARE_MEDIA platform) {
            Activity activity = this.f46249b;
            C6518a.m23606k(activity, activity.getString(C8207R.string.forward_message_share_success)).m23623s();
            a aVar = this.f46248a;
            if (aVar != null) {
                aVar.mo51419a(platform, -1);
            }
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onError(SHARE_MEDIA platform, Throwable t11) {
            C6335d.m22919d().m23008u().mo22907e(C13454r.f46247a, platform + " = onError = " + t11);
            Activity activity = this.f46249b;
            C6518a.m23606k(activity, activity.getString(C8207R.string.forward_message_share_failed)).m23623s();
            a aVar = this.f46248a;
            if (aVar != null) {
                aVar.mo51419a(platform, 0);
            }
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onStart(SHARE_MEDIA platform) {
        }
    }

    /* renamed from: a */
    public void m51877a(Activity activity, UMImage image, a shareCallback) {
        new ProgressDialog(activity).setMessage("跳转分享中...");
        new ShareAction(activity).withMedia(image).setPlatform(SHARE_MEDIA.QQ).setCallback(new b(activity, shareCallback)).share();
    }

    /* renamed from: b */
    public void m51878b(Activity activity, UMImage image, a shareCallback) {
        new ProgressDialog(activity).setMessage("跳转分享中...");
        new ShareAction(activity).withMedia(image).setPlatform(SHARE_MEDIA.QZONE).setCallback(new b(activity, shareCallback)).share();
    }

    /* renamed from: c */
    public void m51879c(Activity activity, UMImage image, a shareCallback) {
        new ProgressDialog(activity).setMessage("跳转分享中...");
        new ShareAction(activity).withMedia(image).setPlatform(SHARE_MEDIA.WEIXIN).setCallback(new b(activity, shareCallback)).share();
    }

    /* renamed from: d */
    public void m51880d(Activity activity, UMImage image, a shareCallback) {
        new ProgressDialog(activity).setMessage("跳转分享中...");
        new ShareAction(activity).withMedia(image).setPlatform(SHARE_MEDIA.WEIXIN_CIRCLE).setCallback(new b(activity, shareCallback)).share();
    }

    /* renamed from: e */
    public void m51881e(Activity activity, UMWeb web, a shareCallback) {
        new ProgressDialog(activity).setMessage("跳转分享中...");
        new ShareAction(activity).withMedia(web).setPlatform(SHARE_MEDIA.QQ).setCallback(new b(activity, shareCallback)).share();
    }

    /* renamed from: f */
    public void m51882f(Activity activity, UMWeb web, a shareCallback) {
        new ProgressDialog(activity).setMessage("跳转分享中...");
        new ShareAction(activity).withMedia(web).setPlatform(SHARE_MEDIA.QZONE).setCallback(new b(activity, shareCallback)).share();
    }

    /* renamed from: g */
    public void m51883g(Activity activity, UMWeb web, a shareCallback) {
        new ProgressDialog(activity).setMessage("跳转分享中...");
        new ShareAction(activity).withMedia(web).setPlatform(SHARE_MEDIA.WEIXIN).setCallback(new b(activity, shareCallback)).share();
    }

    /* renamed from: h */
    public void m51884h(Activity activity, UMWeb web, a shareCallback) {
        new ProgressDialog(activity).setMessage("跳转分享中...");
        new ShareAction(activity).withMedia(web).setPlatform(SHARE_MEDIA.WEIXIN_CIRCLE).setCallback(new b(activity, shareCallback)).share();
    }

    public C13454r(Activity activity) {
        C0112b.m563d();
    }
}
