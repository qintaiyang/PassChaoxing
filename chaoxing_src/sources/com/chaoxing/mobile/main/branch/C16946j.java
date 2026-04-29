package com.chaoxing.mobile.main.branch;

import android.R;
import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Handler;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.forward.C13454r;
import com.chaoxing.mobile.forward.ForwardHeader;
import com.chaoxing.mobile.main.branch.ViewOnClickListenerC16948l;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMWeb;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.branch.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16946j {

    /* renamed from: a */
    public ViewOnClickListenerC16948l f60260a;

    /* renamed from: b */
    public Activity f60261b;

    /* renamed from: c */
    public C13454r f60262c;

    /* renamed from: d */
    public Handler f60263d = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.j$a */
    public class a implements ViewOnClickListenerC16948l.d {

        /* renamed from: a */
        public final /* synthetic */ String f60264a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.main.branch.j$a$a, reason: collision with other inner class name */
        public class RunnableC42110a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42110a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C16946j.this.f60261b.isFinishing()) {
                    C16946j.this.f60260a.m65630c();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final String val$inviteCode) {
            this.f60264a = val$inviteCode;
        }

        @Override // com.chaoxing.mobile.main.branch.ViewOnClickListenerC16948l.d
        /* renamed from: a */
        public void mo65610a(String item) throws UnsupportedEncodingException {
            if (C26117w.m106852d(item, C16946j.this.f60261b.getString(C8207R.string.share_weixin))) {
                C16946j.this.m65602l(this.f60264a);
            } else if (C26117w.m106852d(item, C16946j.this.f60261b.getString(C8207R.string.share_weixin_friedn))) {
                C16946j.this.m65603m(this.f60264a);
            } else if (C26117w.m106852d(item, C16946j.this.f60261b.getString(C8207R.string.share_qq))) {
                C16946j.this.m65601k(this.f60264a);
            } else if (C26117w.m106852d(item, C16946j.this.f60261b.getString(C8207R.string.share_browser))) {
                C16946j.this.m65607q();
            } else if (C26117w.m106852d(item, C16946j.this.f60261b.getString(C8207R.string.share_copylink))) {
                C16946j c16946j = C16946j.this;
                c16946j.m65600j(c16946j.m65604n(this.f60264a));
            }
            C16946j.this.f60263d.postDelayed(new RunnableC42110a(), 30L);
        }
    }

    /* renamed from: n */
    public final String m65604n(String inviteCode) throws UnsupportedEncodingException {
        try {
            inviteCode = URLEncoder.encode(inviteCode, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        return String.format("https://app.chaoxing.com?qrcode=%s&uid=%s", inviteCode, AccountManager.m97946E().m97969F().getUid());
    }

    /* renamed from: o */
    public LinkedHashMap<String, Integer> m65605o() {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(this.f60261b.getString(C8207R.string.share_weixin), Integer.valueOf(C8207R.drawable.ic_forward_weixin));
        linkedHashMap.put(this.f60261b.getString(C8207R.string.share_weixin_friedn), Integer.valueOf(C8207R.drawable.ic_forward_wx_friends));
        linkedHashMap.put(this.f60261b.getString(C8207R.string.share_qq), Integer.valueOf(C8207R.drawable.ic_forward_qq));
        linkedHashMap.put(this.f60261b.getString(C8207R.string.share_copylink), Integer.valueOf(C8207R.drawable.share_copy_link));
        return linkedHashMap;
    }

    /* renamed from: q */
    public final void m65607q() {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(m65604n("")));
        Activity activity = this.f60261b;
        activity.startActivity(Intent.createChooser(intent, activity.getString(C8207R.string.choose_browser)));
    }

    /* renamed from: r */
    public void m65608r() throws Resources.NotFoundException {
        m65609s("0");
    }

    public C16946j(Activity activity) {
        this.f60261b = activity;
        this.f60262c = new C13454r(activity);
    }

    /* renamed from: j */
    public final void m65600j(String content) {
        if (C26117w.m106867s(content)) {
            Activity activity = this.f60261b;
            C6518a.m23606k(activity, activity.getString(C8207R.string.copy_content_null)).m23623s();
        } else {
            C32778a.m133243c(this.f60261b).m133251i(ClipData.newPlainText(null, content));
            Activity activity2 = this.f60261b;
            C6518a.m23606k(activity2, activity2.getString(C8207R.string.copy_success)).m23623s();
        }
    }

    /* renamed from: k */
    public final void m65601k(String inviteCode) throws UnsupportedEncodingException {
        UMWeb uMWebM65606p = m65606p(inviteCode);
        if (uMWebM65606p == null) {
            Activity activity = this.f60261b;
            C6518a.m23606k(activity, activity.getString(C8207R.string.share_fail)).m23623s();
        } else {
            this.f60262c.m51881e(this.f60261b, uMWebM65606p, null);
        }
    }

    /* renamed from: l */
    public final void m65602l(String inviteCode) throws UnsupportedEncodingException {
        UMWeb uMWebM65606p = m65606p(inviteCode);
        if (uMWebM65606p == null) {
            Activity activity = this.f60261b;
            C6518a.m23606k(activity, activity.getString(C8207R.string.share_fail)).m23623s();
        } else {
            this.f60262c.m51883g(this.f60261b, uMWebM65606p, null);
        }
    }

    /* renamed from: m */
    public final void m65603m(String inviteCode) throws UnsupportedEncodingException {
        UMWeb uMWebM65606p = m65606p(inviteCode);
        if (uMWebM65606p == null) {
            Activity activity = this.f60261b;
            C6518a.m23606k(activity, activity.getString(C8207R.string.share_fail)).m23623s();
        } else {
            this.f60262c.m51884h(this.f60261b, uMWebM65606p, null);
        }
    }

    /* renamed from: p */
    public final UMWeb m65606p(String inviteCode) throws UnsupportedEncodingException {
        String strM65604n = m65604n(inviteCode);
        if (C26117w.m106865q(strM65604n)) {
            return null;
        }
        UMWeb uMWeb = new UMWeb(ForwardHeader.m51624P(strM65604n, -1));
        uMWeb.setTitle(this.f60261b.getString(C8207R.string.share_app_title));
        uMWeb.setDescription(this.f60261b.getString(C8207R.string.share_app_content));
        uMWeb.setThumb(new UMImage(this.f60261b, C8207R.drawable.ic_share_logo));
        return uMWeb;
    }

    /* renamed from: s */
    public void m65609s(final String inviteCode) throws Resources.NotFoundException {
        LinkedHashMap<String, Integer> linkedHashMapM65605o = m65605o();
        if (linkedHashMapM65605o != null && !linkedHashMapM65605o.isEmpty()) {
            ViewOnClickListenerC16948l viewOnClickListenerC16948l = new ViewOnClickListenerC16948l(false, true);
            this.f60260a = viewOnClickListenerC16948l;
            viewOnClickListenerC16948l.m65631d(new a(inviteCode));
            this.f60260a.m65633f(this.f60261b, this.f60261b.getWindow().getDecorView().findViewById(R.id.content), linkedHashMapM65605o);
        }
    }
}
