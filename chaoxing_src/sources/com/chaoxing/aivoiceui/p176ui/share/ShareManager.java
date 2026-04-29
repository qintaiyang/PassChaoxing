package com.chaoxing.aivoiceui.p176ui.share;

import a5.b;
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
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicommon.utils.C5138i;
import com.chaoxing.aicore.coze.C5183k;
import com.chaoxing.aicore.web.AiWebParams;
import com.chaoxing.aivoice.ShareTool;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.event.AiCheckEvent;
import com.chaoxing.aivoiceui.p176ui.share.ShareManager;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p179d1.C5684o;
import p363u5.AbstractC7384m;
import p403y5.C7819f;
import p403y5.C7822i;
import p413z5.C7907b;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ShareManager implements LifecycleOwner {

    /* renamed from: e */
    public static final String f17061e = "com.chaoxing.mobile";

    /* renamed from: f */
    public static final String f17062f = "com.chaoxing.mobileinhouse";

    /* renamed from: a */
    public final LifecycleRegistry f17063a;

    /* renamed from: b */
    public final C7822i f17064b;

    /* renamed from: c */
    public C7907b f17065c;

    /* renamed from: d */
    public AlertDialog f17066d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.share.ShareManager$a */
    public static /* synthetic */ class C5609a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17067a;

        static {
            int[] iArr = new int[ShareTool.SharePlatform.values().length];
            f17067a = iArr;
            try {
                iArr[ShareTool.SharePlatform.wechat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17067a[ShareTool.SharePlatform.qq.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17067a[ShareTool.SharePlatform.study.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17067a[ShareTool.SharePlatform.more.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m18784e(ShareManager shareManager, List list, Context context, C7907b c7907b) {
        shareManager.f17065c = c7907b;
        if (c7907b != null) {
            C5183k.m15888h().m15894g(c7907b.m26128c(), c7907b.m26126a(), C5183k.f15249e, ((AbstractC7384m) list.get(0)).m24710o());
        } else {
            shareManager.m18786i();
            C5138i.m15596j(context, C5421R.string.cxai_share_failed).m15609n(17, 0, 0).m15614s();
        }
    }

    /* renamed from: i */
    private void m18786i() {
        AlertDialog alertDialog = this.f17066d;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f17066d.dismiss();
    }

    /* renamed from: k */
    public static boolean m18787k(String str) {
        return TextUtils.equals(str, f17061e) || TextUtils.equals(str, f17062f);
    }

    /* renamed from: t */
    public static int m18789t(Context context, String str, File file) {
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
            if (m18787k(resolveInfo.activityInfo.packageName)) {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
                intent2.setDataAndType(uriForFile, "text/plain");
                intent2.putExtra(C7819f.f24265a, C7819f.f24266b);
                intent2.putExtra(C7819f.f24267c, str);
                intent2.addFlags(1);
                intent2.addFlags(C5684o.f17438p);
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
        intentCreateChooser.putExtra(C7819f.f24265a, C7819f.f24266b);
        intentCreateChooser.putExtra(C7819f.f24267c, str);
        intentCreateChooser.addFlags(64);
        intentCreateChooser.addFlags(C5684o.f17438p);
        context.startActivity(intentCreateChooser);
        return 1;
    }

    /* renamed from: v */
    public static int m18790v(Context context, String str, String str2) throws UnsupportedEncodingException {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("chaoxingshareback://sharebacktype=13&title=" + URLEncoder.encode(str, "UTF-8") + "&content=" + URLEncoder.encode(str2, "UTF-8")));
            intent.addFlags(C5684o.f17438p);
            Intent intentCreateChooser = Intent.createChooser(intent, "选择分享应用");
            intentCreateChooser.addFlags(C5684o.f17438p);
            context.startActivity(intentCreateChooser);
            return 1;
        } catch (Exception e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f17063a;
    }

    /* renamed from: h */
    public void m18792h() {
        this.f17063a.setCurrentState(Lifecycle.State.DESTROYED);
        m18796o();
    }

    /* renamed from: p */
    public final void m18797p(Context context, AiWebParams aiWebParams) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.SUBJECT", aiWebParams.getTitle());
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(aiWebParams.getTitle())) {
                sb.append(aiWebParams.getTitle());
                sb.append("\n\n");
            }
            if (!TextUtils.isEmpty(aiWebParams.getContent())) {
                sb.append(aiWebParams.getContent());
                sb.append("\n\n");
            }
            if (!TextUtils.isEmpty(aiWebParams.getUrl())) {
                sb.append(aiWebParams.getUrl());
            }
            intent.putExtra("android.intent.extra.TEXT", sb.toString());
            Intent intentCreateChooser = Intent.createChooser(intent, "分享到");
            intentCreateChooser.addFlags(C5684o.f17438p);
            context.startActivity(intentCreateChooser);
        } catch (Exception e10) {
            e10.printStackTrace();
            C5138i.m15596j(context, C5421R.string.cxai_share_failed).m15609n(17, 0, 0).m15614s();
        }
    }

    /* renamed from: q */
    public final void m18798q(Context context, AiWebParams aiWebParams) throws UnsupportedEncodingException {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("chaoxingshareback://sharebacktype=13&title=" + URLEncoder.encode(aiWebParams.getTitle(), "UTF-8") + "&content=" + URLEncoder.encode(aiWebParams.getContent(), "UTF-8") + "&url=" + URLEncoder.encode(aiWebParams.getUrl(), "UTF-8")));
            intent.addFlags(C5684o.f17438p);
            Intent intentCreateChooser = Intent.createChooser(intent, "选择分享应用");
            intentCreateChooser.addFlags(C5684o.f17438p);
            context.startActivity(intentCreateChooser);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: r */
    public C7822i m18799r() {
        return this.f17064b;
    }

    /* renamed from: s */
    public final void m18800s(Context context) {
        if (this.f17066d == null) {
            this.f17066d = m18785g(context);
        }
        if (this.f17066d.isShowing()) {
            return;
        }
        this.f17066d.show();
    }

    /* renamed from: w */
    public void m18802w(Activity activity, AiWebParams aiWebParams, ShareTool.SharePlatform sharePlatform) throws UnsupportedEncodingException {
        int i9 = C5609a.f17067a[sharePlatform.ordinal()];
        if (i9 == 1) {
            C7910b.m26178b().mo26134B().mo16984c(activity, aiWebParams, ShareTool.SharePlatform.wechat);
            return;
        }
        if (i9 == 2) {
            C7910b.m26178b().mo26134B().mo16984c(activity, aiWebParams, ShareTool.SharePlatform.qq);
        } else if (i9 == 3) {
            m18798q(activity, aiWebParams);
        } else {
            if (i9 != 4) {
                return;
            }
            m18797p(activity, aiWebParams);
        }
    }

    public ShareManager() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f17063a = lifecycleRegistry;
        this.f17064b = new C7822i();
        lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
    }

    /* renamed from: a */
    public static /* synthetic */ void m18780a(ShareManager shareManager, Context context, File file) {
        shareManager.m18786i();
        if (file != null && file.isFile()) {
            ShareImagePreviewActivity.m18774f5(context, Uri.fromFile(file));
        } else {
            C5138i.m15596j(context, C5421R.string.cxai_image_create_failed).m15609n(17, 0, 0).m15614s();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m18781b(ShareManager shareManager, Activity activity, String str) {
        shareManager.m18786i();
        C7910b.m26178b().mo26134B().mo16983b(activity, str, ShareTool.SharePlatform.wechat);
    }

    /* renamed from: c */
    public static /* synthetic */ void m18782c(ShareManager shareManager, Activity activity, File file) {
        shareManager.m18786i();
        if (file != null && file.isFile()) {
            C7910b.m26178b().mo26134B().mo16982a(activity, file, ShareTool.SharePlatform.qq);
        } else {
            C5138i.m15596j(activity, C5421R.string.cxai_image_create_failed).m15609n(17, 0, 0).m15614s();
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m18783d(ShareManager shareManager, Context context, C7907b c7907b) {
        shareManager.m18786i();
        if (c7907b != null) {
            m18788l(context, c7907b.m26127b());
            shareManager.m18791f();
        } else {
            C5138i.m15596j(context, C5421R.string.cxai_share_failed).m15609n(17, 0, 0).m15614s();
        }
    }

    /* renamed from: g */
    public static AlertDialog m18785g(Context context) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context, C5421R.style.cxai_customer_dialog).setView(LayoutInflater.from(context).inflate(C5421R.layout.cxai_dialog_loading, (ViewGroup) null)).create();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            int iM15540a = (int) C5133d.m15540a(context, 100.0f);
            attributes.width = iM15540a;
            attributes.height = iM15540a;
            window.setAttributes(attributes);
        }
        return alertDialogCreate;
    }

    /* renamed from: l */
    public static void m18788l(Context context, File file) {
        Context applicationContext = context.getApplicationContext();
        Uri uriForFile = FileProvider.getUriForFile(applicationContext, applicationContext.getPackageName() + ".AiStarFileProvider", file);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        intent.setType("text/plain");
        intent.putExtra(C7819f.f24265a, C7819f.f24266b);
        intent.addFlags(64);
        Intent intentCreateChooser = Intent.createChooser(intent, "选择分享");
        intentCreateChooser.putExtra(C7819f.f24265a, C7819f.f24266b);
        intentCreateChooser.addFlags(64);
        intentCreateChooser.addFlags(C5684o.f17438p);
        context.startActivity(intentCreateChooser);
    }

    /* renamed from: f */
    public final void m18791f() {
        EventBus.getDefault().post(AiCheckEvent.m16998a());
    }

    /* renamed from: j */
    public void m18793j(final Context context, List<AbstractC7384m> list) {
        m18800s(context);
        this.f17064b.m25831b(context, list).observe(this, new Observer() { // from class: t8.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShareManager.m18780a(this.f22832a, context, (File) obj);
            }
        });
    }

    /* renamed from: m */
    public void m18794m(final Context context, List<AbstractC7384m> list) {
        m18800s(context);
        C7819f.m25818h(context, list).observe(this, new Observer() { // from class: t8.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShareManager.m18783d(this.f22827a, context, (C7907b) obj);
            }
        });
    }

    /* renamed from: n */
    public void m18795n(final Activity activity, List<AbstractC7384m> list) {
        m18800s(activity);
        this.f17064b.m25831b(activity, list).observe(this, new Observer() { // from class: t8.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShareManager.m18782c(this.f22834a, activity, (File) obj);
            }
        });
    }

    /* renamed from: o */
    public void m18796o() {
        m18786i();
        this.f17064b.m25833d();
    }

    /* renamed from: u */
    public void m18801u(final Context context, final List<AbstractC7384m> list) {
        m18800s(context);
        C7819f.m25818h(context, list).observe(this, new Observer() { // from class: t8.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShareManager.m18784e(this.f22829a, list, context, (C7907b) obj);
            }
        });
    }

    /* renamed from: x */
    public void m18803x(String str, String str2) {
        m18786i();
        C7907b c7907b = this.f17065c;
        if (c7907b != null && TextUtils.equals(c7907b.m26128c(), str)) {
            Application applicationG = b.f().g();
            if (m18790v(applicationG, str2, this.f17065c.m26126a()) == 1) {
                m18791f();
            } else {
                C5138i.m15596j(applicationG, C5421R.string.cxai_please_download_study_app).m15609n(17, 0, 0).m15614s();
            }
        }
    }

    /* renamed from: y */
    public void m18804y(final Activity activity, List<AbstractC7384m> list) {
        m18800s(activity);
        C7819f.m25822l(list).observe(this, new Observer() { // from class: t8.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShareManager.m18781b(this.f22825a, activity, (String) obj);
            }
        });
    }
}
