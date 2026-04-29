package com.chaoxing.aivoiceui.p209ui.share;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.LabeledIntent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.FileProvider;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aicore.coze.C5709k;
import com.chaoxing.aicore.web.AiWebParams;
import com.chaoxing.aivoice.ShareTool;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.event.AiCheckEvent;
import com.chaoxing.aivoiceui.p209ui.share.ShareManager;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p006a5.C0092b;
import p1111y5.C41550f;
import p1111y5.C41553i;
import p1146z5.C41875b;
import p1147z6.C41879b;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ShareManager implements LifecycleOwner {

    /* renamed from: e */
    public static final String f18788e = "com.chaoxing.mobile";

    /* renamed from: f */
    public static final String f18789f = "com.chaoxing.mobileinhouse";

    /* renamed from: a */
    public final LifecycleRegistry f18790a;

    /* renamed from: b */
    public final C41553i f18791b;

    /* renamed from: c */
    public C41875b f18792c;

    /* renamed from: d */
    public AlertDialog f18793d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.share.ShareManager$a */
    public static /* synthetic */ class C6135a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18794a;

        static {
            int[] iArr = new int[ShareTool.SharePlatform.values().length];
            f18794a = iArr;
            try {
                iArr[ShareTool.SharePlatform.wechat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18794a[ShareTool.SharePlatform.qq.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18794a[ShareTool.SharePlatform.study.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18794a[ShareTool.SharePlatform.more.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m22023e(ShareManager shareManager, List list, Context context, C41875b c41875b) {
        shareManager.f18792c = c41875b;
        if (c41875b != null) {
            C5709k.m19148h().m19154g(c41875b.m169316c(), c41875b.m169314a(), C5709k.f16976e, ((AbstractC40454m) list.get(0)).m164488o());
        } else {
            shareManager.m22025i();
            C5664i.m18856j(context, C5947R.string.cxai_share_failed).m18869n(17, 0, 0).m18874s();
        }
    }

    /* renamed from: i */
    private void m22025i() {
        AlertDialog alertDialog = this.f18793d;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f18793d.dismiss();
    }

    /* renamed from: k */
    public static boolean m22026k(String str) {
        return TextUtils.equals(str, "com.chaoxing.mobile") || TextUtils.equals(str, f18789f);
    }

    /* renamed from: t */
    public static int m22028t(Context context, String str, File file) {
        Context applicationContext = context.getApplicationContext();
        Uri uriForFile = FileProvider.getUriForFile(applicationContext, applicationContext.getPackageName() + ".AiStarFileProvider", file);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uriForFile, "text/plain");
        intent.addFlags(64);
        List<ResolveInfo> listQueryIntentActivities = applicationContext.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities.isEmpty()) {
            return -1;
        }
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            if (m22026k(resolveInfo.activityInfo.packageName)) {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
                intent2.setDataAndType(uriForFile, "text/plain");
                intent2.putExtra(C41550f.f150943a, C41550f.f150944b);
                intent2.putExtra(C41550f.f150945c, str);
                intent2.addFlags(1);
                intent2.addFlags(268435456);
                ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                arrayList.add(new LabeledIntent(intent2, activityInfo2.packageName, activityInfo2.loadLabel(applicationContext.getPackageManager()), resolveInfo.icon));
            }
        }
        if (arrayList.isEmpty()) {
            return -1;
        }
        LabeledIntent[] labeledIntentArr = (LabeledIntent[]) arrayList.toArray(new LabeledIntent[0]);
        Intent intentCreateChooser = Intent.createChooser((Intent) arrayList.get(0), "分享");
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", labeledIntentArr);
        intentCreateChooser.putExtra(C41550f.f150943a, C41550f.f150944b);
        intentCreateChooser.putExtra(C41550f.f150945c, str);
        intentCreateChooser.addFlags(64);
        intentCreateChooser.addFlags(268435456);
        context.startActivity(intentCreateChooser);
        return 1;
    }

    /* renamed from: v */
    public static int m22029v(Context context, String str, String str2) throws UnsupportedEncodingException {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("chaoxingshareback://sharebacktype=13&title=" + URLEncoder.encode(str, "UTF-8") + "&content=" + URLEncoder.encode(str2, "UTF-8")));
            intent.addFlags(268435456);
            Intent intentCreateChooser = Intent.createChooser(intent, "选择分享应用");
            intentCreateChooser.addFlags(268435456);
            context.startActivity(intentCreateChooser);
            return 1;
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f18790a;
    }

    /* renamed from: h */
    public void m22031h() {
        this.f18790a.setCurrentState(Lifecycle.State.DESTROYED);
        m22035o();
    }

    /* renamed from: p */
    public final void m22036p(Context context, AiWebParams aiWebParams) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.SUBJECT", aiWebParams.getTitle());
            StringBuilder sb2 = new StringBuilder();
            if (!TextUtils.isEmpty(aiWebParams.getTitle())) {
                sb2.append(aiWebParams.getTitle());
                sb2.append("\n\n");
            }
            if (!TextUtils.isEmpty(aiWebParams.getContent())) {
                sb2.append(aiWebParams.getContent());
                sb2.append("\n\n");
            }
            if (!TextUtils.isEmpty(aiWebParams.getUrl())) {
                sb2.append(aiWebParams.getUrl());
            }
            intent.putExtra("android.intent.extra.TEXT", sb2.toString());
            Intent intentCreateChooser = Intent.createChooser(intent, "分享到");
            intentCreateChooser.addFlags(268435456);
            context.startActivity(intentCreateChooser);
        } catch (Exception e11) {
            e11.printStackTrace();
            C5664i.m18856j(context, C5947R.string.cxai_share_failed).m18869n(17, 0, 0).m18874s();
        }
    }

    /* renamed from: q */
    public final void m22037q(Context context, AiWebParams aiWebParams) throws UnsupportedEncodingException {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("chaoxingshareback://sharebacktype=13&title=" + URLEncoder.encode(aiWebParams.getTitle(), "UTF-8") + "&content=" + URLEncoder.encode(aiWebParams.getContent(), "UTF-8") + "&url=" + URLEncoder.encode(aiWebParams.getUrl(), "UTF-8")));
            intent.addFlags(268435456);
            Intent intentCreateChooser = Intent.createChooser(intent, "选择分享应用");
            intentCreateChooser.addFlags(268435456);
            context.startActivity(intentCreateChooser);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: r */
    public C41553i m22038r() {
        return this.f18791b;
    }

    /* renamed from: s */
    public final void m22039s(Context context) {
        if (this.f18793d == null) {
            this.f18793d = m22024g(context);
        }
        if (this.f18793d.isShowing()) {
            return;
        }
        this.f18793d.show();
    }

    /* renamed from: w */
    public void m22041w(Activity activity, AiWebParams aiWebParams, ShareTool.SharePlatform sharePlatform) throws UnsupportedEncodingException {
        int i11 = C6135a.f18794a[sharePlatform.ordinal()];
        if (i11 == 1) {
            C41879b.m169325b().mo91610B().mo20243c(activity, aiWebParams, ShareTool.SharePlatform.wechat);
            return;
        }
        if (i11 == 2) {
            C41879b.m169325b().mo91610B().mo20243c(activity, aiWebParams, ShareTool.SharePlatform.qq);
        } else if (i11 == 3) {
            m22037q(activity, aiWebParams);
        } else {
            if (i11 != 4) {
                return;
            }
            m22036p(activity, aiWebParams);
        }
    }

    public ShareManager() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f18790a = lifecycleRegistry;
        this.f18791b = new C41553i();
        lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
    }

    /* renamed from: a */
    public static /* synthetic */ void m22019a(ShareManager shareManager, Context context, File file) {
        shareManager.m22025i();
        if (file != null && file.isFile()) {
            ShareImagePreviewActivity.m22013f5(context, Uri.fromFile(file));
        } else {
            C5664i.m18856j(context, C5947R.string.cxai_image_create_failed).m18869n(17, 0, 0).m18874s();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m22020b(ShareManager shareManager, Activity activity, String str) {
        shareManager.m22025i();
        C41879b.m169325b().mo91610B().mo20242b(activity, str, ShareTool.SharePlatform.wechat);
    }

    /* renamed from: c */
    public static /* synthetic */ void m22021c(ShareManager shareManager, Activity activity, File file) {
        shareManager.m22025i();
        if (file != null && file.isFile()) {
            C41879b.m169325b().mo91610B().mo20241a(activity, file, ShareTool.SharePlatform.qq);
        } else {
            C5664i.m18856j(activity, C5947R.string.cxai_image_create_failed).m18869n(17, 0, 0).m18874s();
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m22022d(ShareManager shareManager, Context context, C41875b c41875b) {
        shareManager.m22025i();
        if (c41875b != null) {
            m22027l(context, c41875b.m169315b());
            shareManager.m22030f();
        } else {
            C5664i.m18856j(context, C5947R.string.cxai_share_failed).m18869n(17, 0, 0).m18874s();
        }
    }

    /* renamed from: g */
    public static AlertDialog m22024g(Context context) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context, C5947R.style.cxai_customer_dialog).setView(LayoutInflater.from(context).inflate(C5947R.layout.cxai_dialog_loading, (ViewGroup) null)).create();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            int iM18810a = (int) C5659d.m18810a(context, 100.0f);
            attributes.width = iM18810a;
            attributes.height = iM18810a;
            window.setAttributes(attributes);
        }
        return alertDialogCreate;
    }

    /* renamed from: l */
    public static void m22027l(Context context, File file) {
        Context applicationContext = context.getApplicationContext();
        Uri uriForFile = FileProvider.getUriForFile(applicationContext, applicationContext.getPackageName() + ".AiStarFileProvider", file);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        intent.setType("text/plain");
        intent.putExtra(C41550f.f150943a, C41550f.f150944b);
        intent.addFlags(64);
        Intent intentCreateChooser = Intent.createChooser(intent, "选择分享");
        intentCreateChooser.putExtra(C41550f.f150943a, C41550f.f150944b);
        intentCreateChooser.addFlags(64);
        intentCreateChooser.addFlags(268435456);
        context.startActivity(intentCreateChooser);
    }

    /* renamed from: f */
    public final void m22030f() {
        EventBus.getDefault().post(AiCheckEvent.m20257a());
    }

    /* renamed from: j */
    public void m22032j(final Context context, List<AbstractC40454m> list) {
        m22039s(context);
        this.f18791b.m168114b(context, list).observe(this, new Observer() { // from class: t8.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShareManager.m22019a(this.f146547a, context, (File) obj);
            }
        });
    }

    /* renamed from: m */
    public void m22033m(final Context context, List<AbstractC40454m> list) {
        m22039s(context);
        C41550f.m168101h(context, list).observe(this, new Observer() { // from class: t8.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShareManager.m22022d(this.f146542a, context, (C41875b) obj);
            }
        });
    }

    /* renamed from: n */
    public void m22034n(final Activity activity, List<AbstractC40454m> list) {
        m22039s(activity);
        this.f18791b.m168114b(activity, list).observe(this, new Observer() { // from class: t8.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShareManager.m22021c(this.f146549a, activity, (File) obj);
            }
        });
    }

    /* renamed from: o */
    public void m22035o() {
        m22025i();
        this.f18791b.m168116d();
    }

    /* renamed from: u */
    public void m22040u(final Context context, final List<AbstractC40454m> list) {
        m22039s(context);
        C41550f.m168101h(context, list).observe(this, new Observer() { // from class: t8.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShareManager.m22023e(this.f146544a, list, context, (C41875b) obj);
            }
        });
    }

    /* renamed from: x */
    public void m22042x(String str, String str2) {
        m22025i();
        C41875b c41875b = this.f18792c;
        if (c41875b != null && TextUtils.equals(c41875b.m169316c(), str)) {
            Application applicationM385g = C0092b.m378f().m385g();
            if (m22029v(applicationM385g, str2, this.f18792c.m169314a()) == 1) {
                m22030f();
            } else {
                C5664i.m18856j(applicationM385g, C5947R.string.cxai_please_download_study_app).m18869n(17, 0, 0).m18874s();
            }
        }
    }

    /* renamed from: y */
    public void m22043y(final Activity activity, List<AbstractC40454m> list) {
        m22039s(activity);
        C41550f.m168105l(list).observe(this, new Observer() { // from class: t8.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShareManager.m22020b(this.f146540a, activity, (String) obj);
            }
        });
    }
}
