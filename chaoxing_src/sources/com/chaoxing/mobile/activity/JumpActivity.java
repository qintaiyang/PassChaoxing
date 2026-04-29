package com.chaoxing.mobile.activity;

import ae.C0133a;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.account.ThirdPartyLoginActivity;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.clouddisk.p219ui.OtherCloudSaveActivity;
import com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.live.RequestLiveParamsActivity;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.meeting.C17143j;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.account.C22102h;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import hk.C33668q;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p010a9.C0115e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class JumpActivity extends BaseActivity {

    /* renamed from: a */
    public static boolean f26866a = false;

    /* renamed from: b */
    public static final String f26867b = "chaoxingshareback";

    /* renamed from: c */
    public static final String f26868c = "cxstudy";

    /* renamed from: d */
    public static final String f26869d = "file";

    /* renamed from: e */
    public static final String f26870e = "content";

    /* renamed from: f */
    public static final int f26871f = 26240;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.JumpActivity$a */
    public class C8219a implements InterfaceC24110v {
        public C8219a() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            JumpActivity.this.m31536g5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.JumpActivity$b */
    public class C8220b implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ Map f26873a;

        public C8220b(final Map val$finalQueryPairs) {
            this.f26873a = val$finalQueryPairs;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            String str = (String) this.f26873a.get("resInfo");
            if (C33960f.m137137m(str)) {
                Resource resource = (Resource) C0133a.m637b(str, Resource.class);
                C21234p c21234p = new C21234p();
                JumpActivity jumpActivity = JumpActivity.this;
                c21234p.m83857i(jumpActivity, jumpActivity, resource);
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        f26866a = false;
        super.onDestroy();
    }

    /* renamed from: f5 */
    public static boolean m31529f5() {
        return f26866a;
    }

    /* renamed from: W4 */
    public final Intent m31530W4(String uniqeId, String name) {
        CloudParams cloudParams = new CloudParams();
        CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
        cloudDiskFile1.setResid(uniqeId);
        cloudDiskFile1.setName(name);
        cloudParams.setCloudDiskFile(cloudDiskFile1);
        cloudParams.setFrom(13107);
        return ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39764h(this, cloudParams);
    }

    /* renamed from: b5 */
    public final Intent m31533b5() {
        Intent intent = new Intent(this, (Class<?>) MainTabActivity.class);
        intent.addFlags(272629760);
        return intent;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: e5 */
    public final C8253d m31535e5(Uri uri) {
        C8253d c8253d;
        Map<String, String> map = new HashMap<>();
        if (uri.getQueryParameterNames().isEmpty()) {
            map = m31537h5(uri.toString().substring(20));
        } else {
            for (String str : uri.getQueryParameterNames()) {
                map.put(str, uri.getQueryParameter(str));
            }
        }
        if (map == null || map.isEmpty()) {
            return null;
        }
        String str2 = map.get("direct_to_meet");
        if (!C26117w.m106867s(str2)) {
            String str3 = map.get("uuid");
            String str4 = map.get("courseid");
            String str5 = map.get("classId");
            C6335d.m22919d().m23008u().mo22909i("JumpActivity", "direct to meeting uuid:" + str3 + " direct_to_meet:" + str2 + " classid:" + str5 + " courseid:" + str4);
            Intent intent = new Intent(this, (Class<?>) LesssonOnlineActivitySw.class);
            intent.putExtra("uuid", str3);
            intent.putExtra("channel", str2);
            intent.putExtra("classid", str5);
            intent.putExtra("courseid", str4);
            C8253d c8253d2 = new C8253d();
            c8253d2.m31648d(intent);
            return c8253d2;
        }
        String str6 = map.get("sharebacktype");
        if (C26117w.m106865q(str6)) {
            return null;
        }
        c8253d = new C8253d();
        str6.getClass();
        switch (str6) {
            case "1":
            case "7":
                String str7 = map.get("url");
                if (!C26117w.m106865q(str7)) {
                    if (!str7.startsWith("http")) {
                        str7 = "http://" + str7;
                    }
                    WebViewerParams webViewerParams = new WebViewerParams();
                    webViewerParams.setTitle(map.get("title"));
                    webViewerParams.setUrl(str7);
                    webViewerParams.setUseClientTool(1);
                    Intent intent2 = new Intent(this, (Class<?>) WebAppViewerActivity.class);
                    intent2.putExtra("webViewerParams", webViewerParams);
                    c8253d.m31648d(intent2);
                }
                return c8253d;
            case "2":
                try {
                    String str8 = map.get("groupId");
                    String str9 = map.get("topicId");
                    String str10 = map.get("s_circleId");
                    String str11 = map.get("s_topicId");
                    if (!C26117w.m106865q(str8) && !C26117w.m106865q(str9)) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("from", 2);
                        bundle.putString("groupId", str8);
                        bundle.putString("s_topicId", str11);
                        bundle.putString("s_circleId", str10);
                        bundle.putLong("topicId", Long.parseLong(str9));
                        Intent intent3 = new Intent(this, (Class<?>) TopicBodyActivity.class);
                        intent3.putExtra("args", bundle);
                        c8253d.m31648d(intent3);
                        return c8253d;
                    }
                    return c8253d;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return c8253d;
                }
            case "3":
                String str12 = map.get("cid");
                String str13 = map.get("s_noteId");
                if (!C26117w.m106865q(str12)) {
                    Intent intent4 = new Intent(this, (Class<?>) ShowNoteActivity.class);
                    intent4.putExtra("noteId", str12);
                    intent4.putExtra("s_noteId", str13);
                    c8253d.m31648d(intent4);
                    return c8253d;
                }
                return c8253d;
            case "4":
                String str14 = map.get(C33668q.f128738h);
                String str15 = map.get("s_noticeId");
                if (!C26117w.m106865q(str14)) {
                    Intent intent5 = new Intent(this, (Class<?>) NoticeBodyActivity.class);
                    intent5.putExtra(C33668q.f128738h, Integer.parseInt(str14));
                    intent5.putExtra("s_noticeId", str15);
                    c8253d.m31648d(intent5);
                    return c8253d;
                }
                return c8253d;
            case "5":
                return c8253d;
            case "6":
                String str16 = map.get("groupId");
                if (!C26117w.m106865q(str16)) {
                    c8253d.m31648d(C14125v.m54293h(this, str16, null, null));
                    return c8253d;
                }
                return c8253d;
            case "8":
                String str17 = map.get(RequestLiveParamsActivity.f59278b);
                String str18 = map.get(RequestLiveParamsActivity.f59279c);
                if (!C26117w.m106865q(str17) && !C26117w.m106865q(str18)) {
                    Intent intent6 = new Intent(this, (Class<?>) RequestLiveParamsActivity.class);
                    intent6.putExtra(RequestLiveParamsActivity.f59278b, str17);
                    intent6.putExtra(RequestLiveParamsActivity.f59279c, str18);
                    c8253d.m31648d(intent6);
                    return c8253d;
                }
                return c8253d;
            case "9":
                String str19 = map.get("chatGroupId");
                if (C26117w.m106867s(str19)) {
                    return null;
                }
                Intent intent7 = new Intent(this, (Class<?>) ChattingActivity.class);
                intent7.putExtra("imGroupName", str19);
                c8253d.m31648d(intent7);
                return c8253d;
            case "10":
                c8253d.m31648d(C17143j.m66418d(this, map.get("id"), map.get("incode"), map.get("transmitUrl")));
                return c8253d;
            case "11":
                c8253d.m31648d(m31530W4(map.get("residOrObjectid"), map.get("name")));
                return c8253d;
            case "12":
                c8253d.m31647c(new C8220b(map));
                return c8253d;
            case "13":
                c8253d.m31648d(C18599q.m73231r(this, map.get("content"), map.get("title")));
                return c8253d;
            default:
                C6518a.m23606k(this, getResources().getString(C8207R.string.string_resource_unsupported_resource)).m23623s();
                return c8253d;
        }
    }

    /* renamed from: g5 */
    public final void m31536g5() {
        Intent intentM31646b;
        InterfaceC33958d interfaceC33958dM31645a;
        ArrayList arrayList = new ArrayList();
        if (!MainTabActivity.m66035j6()) {
            arrayList.add(m31533b5());
        }
        C8253d c8253dM31531X4 = m31531X4();
        if (c8253dM31531X4 == null) {
            c8253dM31531X4 = m31534c5();
        }
        if (c8253dM31531X4 != null) {
            intentM31646b = c8253dM31531X4.m31646b();
            interfaceC33958dM31645a = c8253dM31531X4.m31645a();
        } else {
            intentM31646b = null;
            interfaceC33958dM31645a = null;
        }
        if (intentM31646b != null) {
            intentM31646b.addFlags(268435456);
            arrayList.add(intentM31646b);
        }
        if (arrayList.isEmpty()) {
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            if (launchIntentForPackage != null) {
                startActivity(launchIntentForPackage);
            }
        } else {
            startActivities((Intent[]) arrayList.toArray(new Intent[arrayList.size()]));
        }
        if (interfaceC33958dM31645a != null) {
            C33968n.m137221b(interfaceC33958dM31645a);
        }
        finish();
    }

    /* renamed from: h5 */
    public final Map<String, String> m31537h5(String query) {
        int i11;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!C26117w.m106865q(query)) {
                String[] strArrSplit = query.contains("&") ? query.split("&") : new String[]{query};
                if (strArrSplit != null) {
                    for (String str : strArrSplit) {
                        int iIndexOf = str.indexOf("=");
                        String strSubstring = iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
                        String strDecode = (iIndexOf <= 0 || str.length() <= (i11 = iIndexOf + 1)) ? null : URLDecoder.decode(str.substring(i11), "UTF-8");
                        if (!C26117w.m106865q(strSubstring) && !C26117w.m106865q(strDecode)) {
                            linkedHashMap.put(strSubstring, strDecode);
                        }
                    }
                }
            }
            return linkedHashMap;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: i5 */
    public final Intent m31538i5(Uri uri) {
        if (uri == null) {
            return null;
        }
        Intent intent = new Intent(this, (Class<?>) OtherCloudSaveActivity.class);
        intent.setFlags(268435456);
        intent.putExtra("uri", uri);
        return intent;
    }

    /* renamed from: U4 */
    private void m31528U4() {
        try {
            if (C22102h.m88047a(getIntent().getData())) {
                if (AccountManager.m97946E().m98012c0()) {
                    C8104e.m30969l().m30978k();
                    Intent intent = new Intent(this, (Class<?>) ThirdPartyLoginActivity.class);
                    intent.addFlags(268435456);
                    intent.setData(getIntent().getData());
                    startActivities(new Intent[]{m31532a5(), intent});
                } else if (!MainTabActivity.m66035j6()) {
                    startActivity(m31533b5());
                }
                finish();
                return;
            }
            if (AccountManager.m97946E().m98012c0()) {
                AccountManager.m97946E().m98008Y0(this, new C8219a());
            } else {
                m31536g5();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            finish();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: X4 */
    public final C8253d m31531X4() {
        Uri data = getIntent().getData();
        if (data == null) {
            return null;
        }
        String string = data.toString();
        C6335d.m22917b().m22960c("third_content_uri_" + string);
        String scheme = data.getScheme();
        if (C26117w.m106865q(string) || C26117w.m106865q(scheme)) {
            return null;
        }
        if (C26117w.m106852d(scheme, f26867b)) {
            return m31535e5(data);
        }
        if (C26117w.m106852d(scheme, f26868c) || (!C26117w.m106852d(scheme, "file") && !C26117w.m106852d(scheme, "content"))) {
            return null;
        }
        Intent intentM31538i5 = m31538i5(data);
        C8253d c8253d = new C8253d();
        c8253d.m31648d(intentM31538i5);
        return c8253d;
    }

    /* renamed from: a5 */
    public final Intent m31532a5() {
        return AccountManager.m97946E().m97995S();
    }

    /* renamed from: c5 */
    public final C8253d m31534c5() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent == null) {
            return null;
        }
        String action = intent.getAction();
        String type = intent.getType();
        if ("android.intent.action.SEND".equals(action) && C26117w.m106852d("text/plain", type) && (stringExtra = intent.getStringExtra("android.intent.extra.TEXT")) != null) {
            List<String> listM578b = C0115e.m578b(stringExtra);
            if (listM578b != null && listM578b.size() > 0) {
                stringExtra = listM578b.get(0);
            }
            if (!C26117w.m106867s(stringExtra) && stringExtra.startsWith("http")) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(stringExtra);
                webViewerParams.setUseClientTool(1);
                webViewerParams.setToolbarType(2);
                C8253d c8253d = new C8253d();
                Intent intent2 = new Intent(this, (Class<?>) WebAppCommonViewer.class);
                intent2.addFlags(268435456);
                intent2.putExtra("webViewerParams", webViewerParams);
                c8253d.m31648d(intent2);
                return c8253d;
            }
        }
        return null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        f26866a = true;
        setContentView(C8207R.layout.activity_jump);
        m31528U4();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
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
}
