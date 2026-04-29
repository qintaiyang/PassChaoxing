package com.chaoxing.mobile.live;

import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AlertDialog;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.LiveChatFragment;
import com.chaoxing.mobile.live.ReplayActivity;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ga.C33328b;
import java.net.URL;
import org.json.JSONObject;
import p20.C38876c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ReplayActivity extends BaseActivity {

    /* renamed from: u */
    public static final String f59246u = "liveParams";

    /* renamed from: v */
    public static final String f59247v = "subTitle";

    /* renamed from: w */
    public static final String f59248w = "isStartFromFloatView";

    /* renamed from: x */
    public static final String f59249x = "type";

    /* renamed from: y */
    public static final int f59250y = -2;

    /* renamed from: a */
    public LiveParams f59251a;

    /* renamed from: b */
    public String f59252b;

    /* renamed from: c */
    public boolean f59253c;

    /* renamed from: d */
    public int f59254d;

    /* renamed from: e */
    public ReplayController f59255e;

    /* renamed from: f */
    public FrameLayout f59256f;

    /* renamed from: g */
    public WebAppViewerFragment f59257g;

    /* renamed from: h */
    public WebAppViewerFragment f59258h;

    /* renamed from: i */
    public LiveChatFragment f59259i;

    /* renamed from: j */
    public C16592c f59260j;

    /* renamed from: k */
    public boolean f59261k;

    /* renamed from: l */
    public boolean f59262l;

    /* renamed from: m */
    public boolean f59263m;

    /* renamed from: n */
    public boolean f59264n;

    /* renamed from: o */
    public boolean f59265o;

    /* renamed from: p */
    public boolean f59266p;

    /* renamed from: q */
    public boolean f59267q;

    /* renamed from: r */
    public C38876c f59268r;

    /* renamed from: s */
    public C16593d f59269s;

    /* renamed from: t */
    public boolean f59270t = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.ReplayActivity$a */
    public class C16590a implements LiveChatFragment.InterfaceC16453f {
        public C16590a() {
        }

        @Override // com.chaoxing.mobile.live.LiveChatFragment.InterfaceC16453f
        /* renamed from: a */
        public String mo63419a() {
            return ReplayActivity.this.f59255e.getReplay().getDanMuTime();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.ReplayActivity$b */
    public class C16591b implements InterfaceC16706u3 {
        @Override // com.chaoxing.mobile.live.InterfaceC16706u3
        /* renamed from: b */
        public void mo64539b(LiveParams liveParams, WindowStyle style, int width, int height) {
            if (liveParams != null && liveParams.getIsYunShi() == 1) {
                if (ReplayActivity.this.f59258h != null && ReplayActivity.this.f59258h.isAdded() && style == WindowStyle.NORMAL) {
                    ReplayActivity.this.f59258h.m93559hb(false);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ReplayActivity.this.f59256f.getLayoutParams();
                    marginLayoutParams.topMargin = height;
                    ReplayActivity.this.f59256f.setLayoutParams(marginLayoutParams);
                    return;
                }
                return;
            }
            if (ReplayActivity.this.f59254d != -2 && ReplayActivity.this.f59254d != -1 && ReplayActivity.this.f59254d != Integer.MIN_VALUE) {
                if (ReplayActivity.this.f59259i == null || ReplayActivity.this.f59256f == null || style != WindowStyle.NORMAL) {
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ReplayActivity.this.f59256f.getLayoutParams();
                marginLayoutParams2.topMargin = height;
                ReplayActivity.this.f59256f.setLayoutParams(marginLayoutParams2);
                return;
            }
            if (ReplayActivity.this.f59257g == null || ReplayActivity.this.f59256f == null || !ReplayActivity.this.f59257g.isAdded() || style != WindowStyle.NORMAL) {
                return;
            }
            ReplayActivity.this.f59257g.m93559hb(false);
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ReplayActivity.this.f59256f.getLayoutParams();
            marginLayoutParams3.topMargin = height;
            ReplayActivity.this.f59256f.setLayoutParams(marginLayoutParams3);
        }

        public C16591b() {
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16706u3
        /* renamed from: a */
        public void mo64538a(LiveParams liveParams, String subTitle) throws IllegalStateException {
            if (C33328b.m135101a(ReplayActivity.this)) {
                Intent intent = new Intent(ReplayActivity.this, (Class<?>) LiveService.class);
                intent.putExtra("flag", "replay");
                intent.putExtra("liveParams", liveParams);
                intent.putExtra("subTitle", subTitle);
                ReplayActivity.this.startService(intent);
                ReplayActivity.this.finish();
                return;
            }
            if (C16651j3.m64712f(ReplayActivity.this)) {
                new AlertDialog.Builder(ReplayActivity.this).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.y3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        ReplayActivity.C16591b c16591b = this.f59620a;
                        ReplayActivity.this.startActivity(C33328b.m135102b(ReplayActivity.this));
                    }
                }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.z3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        C16651j3.m64720n(ReplayActivity.this, false);
                    }
                }).setCancelable(false).show();
            } else if (ReplayActivity.this.f59255e.getReplay() != null) {
                ReplayActivity.this.f59255e.getReplay().m64160G0();
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16706u3
        /* renamed from: c */
        public void mo64540c(boolean _isForceHToV, boolean _isHToVForced, boolean _isForceVToH, boolean _isVToHForced) {
            ReplayActivity.this.f59261k = _isForceHToV;
            ReplayActivity.this.f59262l = _isHToVForced;
            ReplayActivity.this.f59263m = _isForceVToH;
            ReplayActivity.this.f59264n = _isVToHForced;
            ReplayActivity.this.f59270t = true;
            if (ReplayActivity.this.f59261k) {
                ReplayActivity.this.setRequestedOrientation(1);
            } else {
                ReplayActivity.this.setRequestedOrientation(0);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16706u3
        /* renamed from: d */
        public void mo64541d(LiveParams params) {
            ReplayActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.ReplayActivity$c */
    public class C16592c extends OrientationEventListener {
        public C16592c(Context context) {
            super(context);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int orientation) {
            if (ReplayActivity.this.f59270t) {
                ReplayActivity replayActivity = ReplayActivity.this;
                replayActivity.f59270t = replayActivity.m64535z5();
                if ((orientation >= 0 && orientation < 45) || orientation > 315) {
                    ReplayActivity.this.f59261k = false;
                    ReplayActivity.this.f59262l = false;
                    ReplayActivity.this.f59266p = false;
                    ReplayActivity.this.f59267q = false;
                    if (ReplayActivity.this.f59263m) {
                        ReplayActivity.this.f59256f.setVisibility(8);
                        ReplayActivity.this.setRequestedOrientation(0);
                        ReplayActivity.this.f59263m = false;
                        ReplayActivity.this.f59264n = true;
                        ReplayActivity.this.f59265o = false;
                        return;
                    }
                    if (ReplayActivity.this.f59264n || ReplayActivity.this.f59265o) {
                        return;
                    }
                    ReplayActivity.this.f59265o = true;
                    ReplayActivity.this.setRequestedOrientation(1);
                    ReplayActivity.this.f59256f.setVisibility(0);
                    return;
                }
                if (orientation > 225 && orientation < 315) {
                    ReplayActivity.this.f59263m = false;
                    ReplayActivity.this.f59264n = false;
                    ReplayActivity.this.f59265o = false;
                    ReplayActivity.this.f59267q = false;
                    if (ReplayActivity.this.f59261k) {
                        ReplayActivity.this.setRequestedOrientation(1);
                        ReplayActivity.this.f59256f.setVisibility(0);
                        ReplayActivity.this.f59261k = false;
                        ReplayActivity.this.f59262l = true;
                        ReplayActivity.this.f59266p = false;
                        return;
                    }
                    if (ReplayActivity.this.f59262l || ReplayActivity.this.f59266p) {
                        return;
                    }
                    ReplayActivity.this.f59266p = true;
                    ReplayActivity.this.f59256f.setVisibility(8);
                    ReplayActivity.this.setRequestedOrientation(0);
                    return;
                }
                if (orientation <= 45 || orientation >= 135) {
                    return;
                }
                ReplayActivity.this.f59263m = false;
                ReplayActivity.this.f59264n = false;
                ReplayActivity.this.f59265o = false;
                ReplayActivity.this.f59266p = false;
                if (ReplayActivity.this.f59261k) {
                    ReplayActivity.this.setRequestedOrientation(1);
                    ReplayActivity.this.f59256f.setVisibility(0);
                    ReplayActivity.this.f59261k = false;
                    ReplayActivity.this.f59262l = true;
                    ReplayActivity.this.f59267q = false;
                    return;
                }
                if (ReplayActivity.this.f59262l || ReplayActivity.this.f59267q) {
                    return;
                }
                ReplayActivity.this.f59267q = true;
                ReplayActivity.this.f59256f.setVisibility(8);
                ReplayActivity.this.setRequestedOrientation(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.ReplayActivity$d */
    public class C16593d extends ContentObserver {

        /* renamed from: a */
        public ContentResolver f59274a;

        public C16593d(Handler handler) {
            super(handler);
            this.f59274a = ReplayActivity.this.getContentResolver();
        }

        /* renamed from: a */
        public void m64542a() {
            try {
                this.f59274a.registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), false, this);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: b */
        public void m64543b() {
            this.f59274a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            super.onChange(selfChange);
            ReplayActivity replayActivity = ReplayActivity.this;
            replayActivity.f59270t = replayActivity.m64535z5();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public boolean m64535z5() {
        try {
            return Settings.System.getInt(getContentResolver(), "accelerometer_rotation") == 1;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: A5 */
    private String m64507A5() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", AccountManager.m97946E().m97969F().getUid());
            jSONObject.put("name", AccountManager.m97946E().m97969F().getName());
            jSONObject.put("avatar", AccountManager.m97946E().m97969F().getPic());
            return Base64.encodeToString(jSONObject.toString().getBytes("utf-8"), 0);
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: C5 */
    private String m64508C5(LiveParams liveParams) {
        String viewerUrl = liveParams.getViewerUrl();
        if (C26117w.m106865q(viewerUrl)) {
            return "";
        }
        try {
            String query = new URL(viewerUrl).getQuery();
            if (C26117w.m106865q(query)) {
                return viewerUrl + "?info=" + m64507A5();
            }
            StringBuilder sb2 = new StringBuilder();
            boolean z11 = false;
            for (String str : query.split("&")) {
                if (str.indexOf("info=") == 0) {
                    sb2.append("info=");
                    sb2.append(m64507A5());
                    sb2.append("&");
                    z11 = true;
                } else {
                    sb2.append(str);
                    sb2.append("&");
                }
            }
            if (z11) {
                return viewerUrl.split("\\?")[0] + "?" + sb2.substring(0, sb2.length() - 1);
            }
            return viewerUrl + "&info=" + m64507A5();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: F5 */
    private void m64510F5() {
        C16592c c16592c = new C16592c(this);
        this.f59260j = c16592c;
        c16592c.enable();
    }

    /* renamed from: G5 */
    private void m64511G5() {
        try {
            this.f59255e.m64549j(this.f59251a, this.f59252b, this.f59253c);
        } catch (LiveException e11) {
            C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
        }
    }

    private void initView() {
        this.f59255e = (ReplayController) findViewById(C8207R.id.replay_controller);
        this.f59256f = (FrameLayout) findViewById(C8207R.id.chat_container);
        if (this.f59251a.getIsYunShi() == 1) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUseClientTool(0);
            webViewerParams.setUrl(m64508C5(this.f59251a));
            webViewerParams.setTitle(getResources().getString(C8207R.string.live_replay));
            this.f59258h = WebAppViewerFragment.m93488qa(webViewerParams);
            getSupportFragmentManager().beginTransaction().add(C8207R.id.chat_container, this.f59258h).commit();
        } else {
            int i11 = this.f59254d;
            if (i11 == -2 || i11 == -1 || i11 == Integer.MIN_VALUE) {
                WebViewerParams webViewerParams2 = new WebViewerParams();
                webViewerParams2.setUseClientTool(0);
                webViewerParams2.setUrl(C21883s.m86744Jd(this.f59251a.getStreamName(), AccountManager.m97946E().m97969F().getPuid(), this.f59251a.getVdoid()));
                webViewerParams2.setTitle(getResources().getString(C8207R.string.live_replay));
                this.f59257g = WebAppViewerFragment.m93488qa(webViewerParams2);
                getSupportFragmentManager().beginTransaction().add(C8207R.id.chat_container, this.f59257g).commit();
            } else {
                this.f59259i = new LiveChatFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelable("liveParams", this.f59251a);
                bundle.putInt("type", 3);
                this.f59259i.setArguments(bundle);
                getSupportFragmentManager().beginTransaction().add(C8207R.id.chat_container, this.f59259i).commit();
                this.f59259i.m63596E9(new C16590a());
            }
        }
        this.f59255e.setOnReplayCallback(new C16591b());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f59255e.m64545e()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f59255e.m64546f();
        this.f59260j.disable();
        C16612c.m64598e(this);
        super.onDestroy();
    }

    /* renamed from: E5 */
    private void m64509E5() {
        this.f59251a = (LiveParams) getIntent().getParcelableExtra("liveParams");
        this.f59252b = getIntent().getStringExtra("subTitle");
        this.f59253c = getIntent().getBooleanExtra("isStartFromFloatView", false);
        this.f59254d = this.f59251a.getChatRoomId();
        this.f59269s = new C16593d(new Handler());
        this.f59270t = m64535z5();
        this.f59268r = new C38876c(this);
        C8121c.m31110c(this).m31129n(false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return getResources().getColor(C8207R.color.black);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == 1) {
            if (this.f59255e.getReplay() != null) {
                this.f59255e.getReplay().m64157B1();
            }
        } else if (this.f59255e.getReplay() != null) {
            this.f59255e.getReplay().m64180z1();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_replay);
        m64509E5();
        initView();
        m64510F5();
        m64511G5();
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
        this.f59269s.m64543b();
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalStateException {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        this.f59269s.m64542a();
        this.f59255e.m64548h();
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
