package com.chaoxing.mobile.activity;

import android.R;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.core.content.p017pm.ShortcutInfoCompat;
import androidx.core.content.p017pm.ShortcutManagerCompat;
import androidx.core.graphics.drawable.IconCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.account.ThirdPartyLoginActivity;
import com.chaoxing.mobile.activity.PromotionView;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.common.C10888j;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.messagecenter.MessageProfile;
import com.chaoxing.mobile.note.p238ui.CreateNoteActivity;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.mobile.push.C20722n;
import com.chaoxing.mobile.push.C20729q;
import com.chaoxing.mobile.push.PushNotificationActivity;
import com.chaoxing.mobile.study.account.C22102h;
import com.chaoxing.mobile.study.account.LoginMethodHelper;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.ShortcutActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.scan.JumpToScanActivity;
import com.fanzhou.util.C26117w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import jm.C35165e;
import jo.C35171a;
import p010a9.C0112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SplashActivity extends BaseActivity implements PromotionView.InterfaceC8242c {

    /* renamed from: a */
    public boolean f26945a;

    /* renamed from: b */
    public boolean f26946b;

    /* renamed from: c */
    public boolean f26947c;

    /* renamed from: e */
    public PromotionView f26949e;

    /* renamed from: f */
    public SplashViewModel f26950f;

    /* renamed from: d */
    public List<Runnable> f26948d = new ArrayList();

    /* renamed from: g */
    public InterfaceC8254e f26951g = new C8244a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.SplashActivity$a */
    public class C8244a implements InterfaceC8254e {
        public C8244a() {
        }

        @Override // com.chaoxing.mobile.activity.InterfaceC8254e
        /* renamed from: a */
        public void mo31481a() {
            SplashActivity.this.m31629y5();
        }

        @Override // com.chaoxing.mobile.activity.InterfaceC8254e
        /* renamed from: b */
        public void mo31482b() {
            SplashActivity.this.f26945a = false;
            SplashActivity.this.m31630z5();
        }

        @Override // com.chaoxing.mobile.activity.InterfaceC8254e
        /* renamed from: c */
        public void mo31483c() {
            SplashActivity.this.startActivity(SplashActivity.this.m31611l5());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.SplashActivity$b */
    public class RunnableC8245b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8245b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SplashActivity.this.m31616F5();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: z5 */
    public final void m31630z5() {
        C8255f.m31651c(this, null);
        m31618b5();
        m31619c5();
    }

    /* renamed from: A5 */
    private void m31602A5() {
        if (this.f26946b) {
            return;
        }
        this.f26946b = true;
        LoginMethodHelper.m87944a().m87948e(AccountManager.m97946E().m98012c0() ? LoginMethodHelper.LoginMethod.ManualLogin : LoginMethodHelper.LoginMethod.AutoLogin);
        if (C22102h.m88047a(getIntent().getData())) {
            if (AccountManager.m97946E().m98012c0()) {
                C8104e.m30969l().m30978k();
                Intent intent = new Intent(this, (Class<?>) ThirdPartyLoginActivity.class);
                intent.addFlags(268435456);
                intent.setData(getIntent().getData());
                startActivities(new Intent[]{m31610j5(), intent});
            } else if (!MainTabActivity.m66035j6()) {
                startActivity(m31611l5());
                AccountManager.m97946E().m97960A(false);
            }
            finish();
            return;
        }
        AccountManager.m97946E().m98041w();
        AccountManager.m97946E().m97960A(false);
        this.f26950f.m31632b();
        C35171a.m139765e(this).m139768g();
        if (Build.VERSION.SDK_INT >= 26) {
            C10888j.m41497b(getApplicationContext());
        }
        m31622i5();
        if (PrivacyPolicyHelper.m31548e(this)) {
            return;
        }
        AccountManager.m97946E().m98012c0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public Intent m31611l5() {
        Intent intent = new Intent(this, (Class<?>) MainTabActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(268435456);
        return intent;
    }

    /* renamed from: t5 */
    public static String m31612t5(int adType) {
        return adType == 0 ? "100000015" : adType == 1 ? "100000020" : adType == 2 ? "100000021" : "";
    }

    /* renamed from: C5 */
    public final void m31614C5() {
        try {
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("PrivacyPolicyDialog");
            if (fragmentFindFragmentByTag != null) {
                getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        PrivacyPolicyDialogFragment privacyPolicyDialogFragment = new PrivacyPolicyDialogFragment();
        privacyPolicyDialogFragment.setCancelable(false);
        privacyPolicyDialogFragment.show(getSupportFragmentManager(), "PrivacyPolicyDialog");
    }

    /* renamed from: E5 */
    public final void m31615E5(C8214Ad promotion) throws Resources.NotFoundException {
        Window window;
        if (Build.VERSION.SDK_INT >= 23 && (window = getWindow()) != null && window.getDecorView() != null) {
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 2);
        }
        this.f26949e.setData(promotion);
        this.f26949e.setVisibility(0);
        m31609g5(promotion);
    }

    /* renamed from: F5 */
    public final void m31616F5() {
        Intent[] intentArrM81999o;
        if (!this.f26947c) {
            this.f26948d.add(new Runnable() { // from class: com.chaoxing.mobile.activity.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26978a.m31616F5();
                }
            });
            return;
        }
        try {
            Intent intentM31626v5 = m31626v5();
            if (intentM31626v5 != null) {
                startActivities(new Intent[]{m31611l5(), intentM31626v5});
                finish();
                return;
            }
            Intent intentM31624q5 = m31624q5();
            if (intentM31624q5 != null) {
                startActivities(new Intent[]{m31611l5(), intentM31624q5});
                finish();
                return;
            }
            Intent intentM33268d0 = C8717g0.m33268d0(getIntent());
            if (intentM33268d0 != null) {
                startActivities(new Intent[]{m31611l5(), intentM33268d0});
                finish();
                return;
            }
            if (!C26117w.m106867s(getIntent().getStringExtra(RemoteMessageConst.MSGBODY)) && (intentArrM81999o = C20729q.m81990m().m81999o(this, getIntent())) != null && intentArrM81999o.length > 0) {
                Intent[] intentArr = new Intent[intentArrM81999o.length + 1];
                intentArr[0] = m31611l5();
                System.arraycopy(intentArrM81999o, 0, intentArr, 1, intentArrM81999o.length);
                startActivities(intentArr);
                finish();
                return;
            }
            C8214Ad c8214AdM31631a = this.f26950f.m31631a(this);
            if (c8214AdM31631a == null) {
                m31617G5();
            } else {
                if (c8214AdM31631a.getSplashImageList(this).isEmpty()) {
                    return;
                }
                m31615E5(c8214AdM31631a);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            m31617G5();
        }
    }

    /* renamed from: c5 */
    public final void m31619c5() {
        if (!this.f26946b) {
            m31602A5();
            return;
        }
        if (this.f26948d.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f26948d);
        this.f26948d.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            getWeakHandler().post((Runnable) it.next());
        }
    }

    /* renamed from: e5 */
    public final void m31620e5() {
        ShortcutInfoCompat shortcutInfoCompatBuild = new ShortcutInfoCompat.Builder(this, "shortcut-cx-scan").setShortLabel("扫一扫").setIcon(IconCompat.createWithResource(this, C8207R.drawable.ic_shortcut_scan)).setIntents(new Intent[]{m31628x5(), m31627w5("shortcut-cx-scan")}).build();
        ShortcutInfoCompat shortcutInfoCompatBuild2 = new ShortcutInfoCompat.Builder(this, "shortcut-cx-note").setShortLabel("写笔记").setIcon(IconCompat.createWithResource(this, C8207R.drawable.ic_shortcut_note)).setIntents(new Intent[]{m31628x5(), m31627w5("shortcut-cx-note")}).build();
        ShortcutManagerCompat.getDynamicShortcuts(this);
        ShortcutManagerCompat.removeAllDynamicShortcuts(this);
        ShortcutManagerCompat.addDynamicShortcuts(this, Arrays.asList(shortcutInfoCompatBuild, shortcutInfoCompatBuild2));
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return -16777216;
    }

    /* renamed from: s5 */
    public final Intent m31625s5(MessageProfile messageProfile) {
        if (messageProfile != null) {
            return C20722n.m81951r(this, messageProfile);
        }
        return null;
    }

    /* renamed from: w5 */
    public final Intent m31627w5(String pageId) {
        Intent intent = new Intent(this, (Class<?>) ShortcutActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.putExtra("shortcut_page_id", pageId);
        return intent;
    }

    @Override // com.chaoxing.mobile.activity.PromotionView.InterfaceC8242c
    /* renamed from: x2 */
    public void mo31599x2() {
        if (this.f26947c) {
            m31617G5();
        } else {
            this.f26948d.add(new Runnable() { // from class: com.chaoxing.mobile.activity.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26977a.mo31599x2();
                }
            });
        }
    }

    /* renamed from: x5 */
    public final Intent m31628x5() {
        Intent intent = new Intent(this, (Class<?>) SplashActivity.class);
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        return intent;
    }

    /* renamed from: y5 */
    public void m31629y5() {
        ActivityManager activityManager = (ActivityManager) getSystemService("activity");
        if (activityManager != null) {
            Iterator<ActivityManager.AppTask> it = activityManager.getAppTasks().iterator();
            while (it.hasNext()) {
                it.next().finishAndRemoveTask();
            }
        }
        System.exit(0);
    }

    /* renamed from: f5 */
    public static void m31608f5(C8214Ad promotion) {
        try {
            C35165e.m139685v(m31612t5(promotion.getAdType()), m31613u5(promotion));
        } catch (Exception unused) {
        }
    }

    /* renamed from: g5 */
    public static void m31609g5(C8214Ad promotion) {
        try {
            C35165e.m139686w(m31612t5(promotion.getAdType()), m31613u5(promotion));
        } catch (Exception unused) {
        }
    }

    /* renamed from: j5 */
    private Intent m31610j5() {
        return AccountManager.m97946E().m97995S();
    }

    /* renamed from: u5 */
    public static String m31613u5(C8214Ad promotion) {
        if (promotion.getAdType() == 0) {
            return promotion.getLinkKey();
        }
        if (promotion.getAdType() == 1) {
            return promotion.getTopicUuid();
        }
        if (promotion.getAdType() == 2) {
            return promotion.getNoteCid();
        }
        return "";
    }

    /* renamed from: G5 */
    public final void m31617G5() {
        if (AccountManager.m97946E().m98012c0()) {
            startActivities(new Intent[]{m31611l5(), m31610j5()});
        } else {
            startActivity(m31611l5());
        }
        finish();
    }

    /* renamed from: b5 */
    public final void m31618b5() {
        AccountManager.m97946E().m98007Y();
        getIntent();
        if (!JumpActivity.m31529f5() && !MainTabActivity.m66035j6()) {
            return;
        }
        Intent intentM31626v5 = m31626v5();
        if (intentM31626v5 != null) {
            startActivity(intentM31626v5);
        }
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final void m31621h5() {
        if (!PrivacyPolicyHelper.m31548e(this) && AccountManager.m97946E().m98012c0()) {
            this.f26945a = true;
            PrivacyPolicyHelper.m31545b(this, this.f26951g);
            m31614C5();
            return;
        }
        m31618b5();
    }

    /* renamed from: i5 */
    public final void m31622i5() {
        getWeakHandler().postDelayed(new RunnableC8245b(), 1000L);
    }

    /* renamed from: n5 */
    public final Intent m31623n5(C8214Ad promotion) {
        Intent intent = null;
        if (promotion.getAdType() == 0) {
            String link = promotion.getLink();
            String title = promotion.getTitle();
            if (C26117w.m106865q(link)) {
                return null;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(link);
            if (!C26117w.m106867s(title)) {
                webViewerParams.setTitle(title);
            }
            webViewerParams.setUseClientTool(1);
            Intent intent2 = new Intent(this, (Class<?>) WebAppViewerActivity.class);
            intent2.putExtra("webViewerParams", webViewerParams);
            return intent2;
        }
        if (promotion.getAdType() == 1) {
            String groupId = promotion.getGroupId();
            String topicId = promotion.getTopicId();
            try {
                if (C26117w.m106865q(groupId) || C26117w.m106865q(topicId) || AccountManager.m97946E().m98012c0()) {
                    return null;
                }
                Bundle bundle = new Bundle();
                bundle.putString("groupId", groupId);
                bundle.putLong("topicId", Long.parseLong(topicId));
                bundle.putInt("from", 2);
                Intent intent3 = new Intent(this, (Class<?>) TopicBodyActivity.class);
                try {
                    intent3.putExtra("args", bundle);
                    return intent3;
                } catch (Exception e11) {
                    e = e11;
                    intent = intent3;
                    e.printStackTrace();
                    return intent;
                }
            } catch (Exception e12) {
                e = e12;
            }
        } else {
            if (promotion.getAdType() != 2) {
                return null;
            }
            String noteUid = promotion.getNoteUid();
            String noteCid = promotion.getNoteCid();
            if (C26117w.m106865q(noteUid) || C26117w.m106865q(noteCid) || AccountManager.m97946E().m98012c0()) {
                return null;
            }
            Intent intent4 = new Intent(this, (Class<?>) ShowNoteActivity.class);
            intent4.putExtra("uId", noteUid);
            intent4.putExtra("noteId", noteCid);
            intent4.putExtra("edit", 1);
            return intent4;
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().getDecorView().setSystemUiVisibility(5888);
            if (C8104e.m30969l().m30986t()) {
                C8163b.m31316i(getWindow(), C8104e.m30969l().m30982p(), getResources().getColor(R.color.transparent), true);
            } else {
                C8163b.m31317j(getWindow(), getResources().getColor(R.color.transparent), true);
            }
        }
        setContentView(C8207R.layout.n_activity_splash);
        this.f26950f = (SplashViewModel) new ViewModelProvider(this).get(SplashViewModel.class);
        C8121c.m31110c(this).m31129n(false);
        if ((getIntent().getFlags() & 4194304) != 0) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        PromotionView promotionView = (PromotionView) findViewById(C8207R.id.promotion_view);
        this.f26949e = promotionView;
        promotionView.setPromotionCallback(this);
        m31621h5();
        m31620e5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f26947c = false;
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        this.f26947c = true;
        if (!this.f26945a) {
            m31619c5();
        }
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: q5 */
    public final Intent m31624q5() {
        if (getIntent().getBooleanExtra("isFromPush", false)) {
            if (getIntent().getBooleanExtra("isCustomMessage", false)) {
                return m31625s5((MessageProfile) getIntent().getSerializableExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE));
            }
            String stringExtra = getIntent().getStringExtra("title");
            String stringExtra2 = getIntent().getStringExtra("message");
            Intent intent = new Intent(this, (Class<?>) PushNotificationActivity.class);
            intent.putExtra("title", stringExtra);
            intent.putExtra("message", stringExtra2);
            return intent;
        }
        return null;
    }

    @Override // com.chaoxing.mobile.activity.PromotionView.InterfaceC8242c
    /* renamed from: s3 */
    public void mo31598s3(ImageView iv2, C8214Ad promotion) {
        Intent intentM31623n5 = m31623n5(promotion);
        if (intentM31623n5 != null) {
            if (AccountManager.m97946E().m98012c0()) {
                startActivities(new Intent[]{m31611l5(), m31610j5(), intentM31623n5});
                overridePendingTransition(0, 0);
            } else {
                startActivities(new Intent[]{m31611l5(), intentM31623n5});
                overridePendingTransition(0, 0);
            }
            m31608f5(promotion);
            finish();
            return;
        }
        m31617G5();
    }

    /* renamed from: v5 */
    public final Intent m31626v5() {
        String stringExtra = getIntent().getStringExtra("shortcut_page_id");
        if (C26117w.m106867s(stringExtra)) {
            return null;
        }
        if ("shortcut-cx-scan".equals(stringExtra)) {
            Intent intentM101082W4 = JumpToScanActivity.m101082W4(this, new ScanOptions.C6453b().m23463c(true).m23462b(true).m23461a());
            intentM101082W4.setAction("android.intent.action.VIEW");
            return intentM101082W4;
        }
        if (!"shortcut-cx-note".equals(stringExtra)) {
            return null;
        }
        Intent intent = new Intent(this, (Class<?>) CreateNoteActivity.class);
        intent.putExtra("useNewEditor", true);
        intent.putExtra("isSaveDraft", true);
        if (C18586d.m73064c(this) || C0112b.m563d()) {
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
        }
        intent.setAction("android.intent.action.VIEW");
        return intent;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
