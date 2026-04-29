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
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AlertDialog;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.LiveActivity;
import com.chaoxing.mobile.live.LiveChatFragment;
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
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class LiveActivity extends BaseActivity {

    /* renamed from: A */
    public static final String f58541A = "isStartFromFloatView";

    /* renamed from: B */
    public static final String f58542B = "type";

    /* renamed from: C */
    public static final String f58543C = "showInvite";

    /* renamed from: D */
    public static final String f58544D = "source";

    /* renamed from: E */
    public static final String f58545E = "sourceKey";

    /* renamed from: F */
    public static final String f58546F = "showUserCount";

    /* renamed from: G */
    public static final int f58547G = -2;

    /* renamed from: x */
    public static final String f58548x = "LiveActivity";

    /* renamed from: y */
    public static final String f58549y = "liveParams";

    /* renamed from: z */
    public static final String f58550z = "subTitle";

    /* renamed from: a */
    public LiveParams f58551a;

    /* renamed from: b */
    public String f58552b;

    /* renamed from: c */
    public boolean f58553c;

    /* renamed from: d */
    public String f58554d;

    /* renamed from: e */
    public String f58555e;

    /* renamed from: f */
    public String f58556f;

    /* renamed from: g */
    public LiveController f58557g;

    /* renamed from: h */
    public FrameLayout f58558h;

    /* renamed from: i */
    public WebAppViewerFragment f58559i;

    /* renamed from: j */
    public WebAppViewerFragment f58560j;

    /* renamed from: k */
    public LiveChatFragment f58561k;

    /* renamed from: l */
    public C16397c f58562l;

    /* renamed from: m */
    public boolean f58563m;

    /* renamed from: n */
    public boolean f58564n;

    /* renamed from: o */
    public boolean f58565o;

    /* renamed from: p */
    public boolean f58566p;

    /* renamed from: r */
    public boolean f58568r;

    /* renamed from: s */
    public boolean f58569s;

    /* renamed from: t */
    public C38876c f58570t;

    /* renamed from: u */
    public C16398d f58571u;

    /* renamed from: w */
    public boolean f58573w;

    /* renamed from: q */
    public boolean f58567q = true;

    /* renamed from: v */
    public boolean f58572v = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveActivity$a */
    public class C16395a implements InterfaceC16671n3 {
        public C16395a() {
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16671n3
        /* renamed from: a */
        public void mo63410a(LiveParams liveParams, String subTitle) throws IllegalStateException {
            if (C33328b.m135101a(LiveActivity.this)) {
                Intent intent = new Intent(LiveActivity.this, (Class<?>) LiveService.class);
                intent.putExtra("flag", "live");
                intent.putExtra("liveParams", liveParams);
                intent.putExtra("subTitle", subTitle);
                LiveActivity.this.startService(intent);
                LiveActivity.this.finish();
                return;
            }
            if (C16651j3.m64712f(LiveActivity.this)) {
                new AlertDialog.Builder(LiveActivity.this).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.l
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        LiveActivity.C16395a c16395a = this.f59420a;
                        LiveActivity.this.startActivity(C33328b.m135102b(LiveActivity.this));
                    }
                }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.m
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        C16651j3.m64720n(LiveActivity.this, false);
                    }
                }).setCancelable(false).show();
                return;
            }
            LiveActivity liveActivity = LiveActivity.this;
            if (liveActivity.m63405K5(liveActivity, liveParams)) {
                if (LiveActivity.this.f58557g.getLiveStreamer() != null) {
                    LiveActivity.this.f58557g.getLiveStreamer().m64411i0();
                }
            } else if (LiveActivity.this.f58557g.getLivePlayer() != null) {
                LiveActivity.this.f58557g.getLivePlayer().m63907j0();
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16671n3
        /* renamed from: b */
        public void mo63411b(LiveParams liveParams, WindowStyle style, int width, int height) {
            LiveActivity.this.m63399C5(liveParams);
            if (style == WindowStyle.NORMAL) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) LiveActivity.this.f58558h.getLayoutParams();
                marginLayoutParams.topMargin = height;
                LiveActivity.this.f58558h.setLayoutParams(marginLayoutParams);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16671n3
        /* renamed from: c */
        public void mo63412c(boolean _isForceHToV, boolean _isHToVForced, boolean _isForceVToH, boolean _isVToHForced) {
            LiveActivity.this.f58563m = _isForceHToV;
            LiveActivity.this.f58564n = _isHToVForced;
            LiveActivity.this.f58565o = _isForceVToH;
            LiveActivity.this.f58566p = _isVToHForced;
            LiveActivity.this.f58572v = true;
            if (!LiveActivity.this.f58563m) {
                LiveActivity.this.setRequestedOrientation(0);
            } else {
                LiveActivity.this.setRequestedOrientation(1);
                LiveActivity.this.f58558h.setVisibility(0);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16671n3
        /* renamed from: d */
        public void mo63413d(LiveParams params) {
            LiveActivity.this.finish();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16671n3
        /* renamed from: f */
        public void mo63415f() {
            TextureView svPlayer = LiveActivity.this.f58557g.getLivePlayer().getSvPlayer();
            float width = svPlayer.getWidth();
            float height = svPlayer.getHeight();
            if (width == 0.0f || height == 0.0f) {
                return;
            }
            View view = (View) svPlayer.getParent();
            float width2 = view.getWidth();
            float height2 = view.getHeight();
            float rotation = (svPlayer.getRotation() + 90.0f) % 360.0f;
            svPlayer.setRotation(rotation);
            float fMin = (rotation == 90.0f || rotation == 270.0f) ? Math.min(width2 / height, height2 / width) : Math.min(width2 / width, height2 / height);
            svPlayer.setScaleX(fMin);
            svPlayer.setScaleY(fMin);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16671n3
        /* renamed from: g */
        public void mo63416g(LiveParams params) {
            LiveActivity.this.finish();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16671n3
        /* renamed from: h */
        public void mo63417h(LiveParams liveParams, WindowStyle style, int width, int height) {
            LiveActivity.this.m63399C5(liveParams);
            if (style == WindowStyle.NORMAL) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) LiveActivity.this.f58558h.getLayoutParams();
                marginLayoutParams.topMargin = height;
                LiveActivity.this.f58558h.setLayoutParams(marginLayoutParams);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16671n3
        /* renamed from: i */
        public void mo63418i() {
            if (LiveActivity.this.f58562l != null) {
                if (LiveActivity.this.f58567q) {
                    LiveActivity.this.f58563m = false;
                }
                LiveActivity.this.f58562l.m63420a(LiveActivity.this.f58567q ? 270 : 0, true);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16671n3
        /* renamed from: e */
        public void mo63414e(LiveParams params) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveActivity$b */
    public class C16396b implements LiveChatFragment.InterfaceC16453f {

        /* renamed from: a */
        public final /* synthetic */ LiveParams f58575a;

        public C16396b(final LiveParams val$liveParams) {
            this.f58575a = val$liveParams;
        }

        @Override // com.chaoxing.mobile.live.LiveChatFragment.InterfaceC16453f
        /* renamed from: a */
        public String mo63419a() {
            return LiveActivity.this.f58557g.m63748l(this.f58575a) ? LiveActivity.this.f58557g.getLiveStreamer().getDanmakuTimeBySecond() : LiveActivity.this.f58557g.getLivePlayer().getDanmakuTimeBySecond();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveActivity$c */
    public class C16397c extends OrientationEventListener {
        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int orientation) {
            m63420a(orientation, false);
        }

        public C16397c(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void m63420a(int orientation, boolean fromUser) {
            if (!LiveActivity.this.f58572v && !fromUser) {
                if (LiveActivity.this.f58573w || Math.abs(orientation % 365) < 45) {
                    return;
                }
                C6518a.m23606k(LiveActivity.this, "您当前已锁定屏幕方向，请解除后旋转屏幕").m23618n(17, 0, 0).m23619o(0.0f, 0.0f).m23623s();
                LiveActivity.this.f58573w = true;
                return;
            }
            LiveActivity liveActivity = LiveActivity.this;
            liveActivity.f58572v = liveActivity.m63400E5();
            if ((orientation >= 0 && orientation < 45) || orientation > 315) {
                LiveActivity.this.f58563m = false;
                LiveActivity.this.f58564n = false;
                LiveActivity.this.f58568r = false;
                LiveActivity.this.f58569s = false;
                if (LiveActivity.this.f58565o) {
                    LiveActivity.this.f58558h.setVisibility(8);
                    LiveActivity.this.setRequestedOrientation(0);
                    LiveActivity.this.f58565o = false;
                    LiveActivity.this.f58566p = true;
                    LiveActivity.this.f58567q = false;
                    LiveActivity.this.f58557g.setScreenOrientation(1);
                    return;
                }
                if (LiveActivity.this.f58566p || LiveActivity.this.f58567q) {
                    return;
                }
                LiveActivity.this.f58567q = true;
                LiveActivity.this.setRequestedOrientation(1);
                LiveActivity.this.f58558h.setVisibility(0);
                LiveActivity.this.f58557g.setScreenOrientation(0);
                return;
            }
            if (orientation > 225 && orientation < 315) {
                LiveActivity.this.f58565o = false;
                LiveActivity.this.f58566p = false;
                LiveActivity.this.f58567q = false;
                LiveActivity.this.f58569s = false;
                if (LiveActivity.this.f58563m) {
                    LiveActivity.this.setRequestedOrientation(1);
                    LiveActivity.this.f58558h.setVisibility(0);
                    LiveActivity.this.f58563m = false;
                    LiveActivity.this.f58564n = true;
                    LiveActivity.this.f58568r = false;
                    LiveActivity.this.f58557g.setScreenOrientation(0);
                    return;
                }
                if (LiveActivity.this.f58564n || LiveActivity.this.f58568r) {
                    return;
                }
                LiveActivity.this.f58568r = true;
                LiveActivity.this.f58558h.setVisibility(8);
                LiveActivity.this.setRequestedOrientation(0);
                LiveActivity.this.f58557g.setScreenOrientation(1);
                return;
            }
            if (orientation <= 45 || orientation >= 135) {
                return;
            }
            LiveActivity.this.f58565o = false;
            LiveActivity.this.f58566p = false;
            LiveActivity.this.f58567q = false;
            LiveActivity.this.f58568r = false;
            if (LiveActivity.this.f58563m) {
                LiveActivity.this.setRequestedOrientation(1);
                LiveActivity.this.f58558h.setVisibility(0);
                LiveActivity.this.f58563m = false;
                LiveActivity.this.f58564n = true;
                LiveActivity.this.f58569s = false;
                LiveActivity.this.f58557g.setScreenOrientation(0);
                return;
            }
            if (LiveActivity.this.f58564n || LiveActivity.this.f58569s) {
                return;
            }
            LiveActivity.this.f58569s = true;
            LiveActivity.this.f58558h.setVisibility(8);
            LiveActivity.this.setRequestedOrientation(8);
            LiveActivity.this.f58557g.setScreenOrientation(1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveActivity$d */
    public class C16398d extends ContentObserver {

        /* renamed from: a */
        public ContentResolver f58578a;

        public C16398d(Handler handler) {
            super(handler);
            this.f58578a = LiveActivity.this.getContentResolver();
        }

        /* renamed from: a */
        public void m63421a() {
            try {
                this.f58578a.registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), false, this);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: b */
        public void m63422b() {
            this.f58578a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            super.onChange(selfChange);
            LiveActivity liveActivity = LiveActivity.this;
            liveActivity.f58572v = liveActivity.m63400E5();
        }
    }

    /* renamed from: E5 */
    public final boolean m63400E5() {
        try {
            return Settings.System.getInt(getContentResolver(), "accelerometer_rotation") == 1;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    private void initView() {
        this.f58557g = (LiveController) findViewById(C8207R.id.live_controller);
        this.f58558h = (FrameLayout) findViewById(C8207R.id.chat_container);
        this.f58557g.setOnLiveCallback(new C16395a());
    }

    /* renamed from: C5 */
    public final void m63399C5(final LiveParams liveParams) {
        try {
            if (this.f58560j == null && this.f58559i == null && this.f58561k == null && !m63404J5()) {
                int chatRoomId = liveParams != null ? liveParams.getChatRoomId() : Integer.MIN_VALUE;
                int i11 = 1;
                if (liveParams != null && liveParams.getIsYunShi() == 1) {
                    WebViewerParams webViewerParams = new WebViewerParams();
                    webViewerParams.setUseClientTool(0);
                    webViewerParams.setUrl(m63402G5(liveParams));
                    webViewerParams.setTitle(getResources().getString(C8207R.string.live));
                    WebAppViewerFragment webAppViewerFragmentM93488qa = WebAppViewerFragment.m93488qa(webViewerParams);
                    this.f58560j = webAppViewerFragmentM93488qa;
                    webAppViewerFragmentM93488qa.m93559hb(false);
                    getSupportFragmentManager().beginTransaction().add(C8207R.id.chat_container, this.f58560j).commit();
                    return;
                }
                if (chatRoomId != -2 && chatRoomId != -1 && chatRoomId != Integer.MIN_VALUE) {
                    this.f58561k = new LiveChatFragment();
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("liveParams", liveParams);
                    if (!m63405K5(this, liveParams)) {
                        i11 = 2;
                    }
                    bundle.putInt("type", i11);
                    this.f58561k.setArguments(bundle);
                    getSupportFragmentManager().beginTransaction().add(C8207R.id.chat_container, this.f58561k).commit();
                    this.f58561k.m63596E9(new C16396b(liveParams));
                    return;
                }
                WebViewerParams webViewerParams2 = new WebViewerParams();
                webViewerParams2.setUseClientTool(0);
                webViewerParams2.setUrl(C21883s.m86744Jd(liveParams.getStreamName(), AccountManager.m97946E().m97969F().getPuid(), liveParams.getVdoid()));
                webViewerParams2.setTitle(getResources().getString(C8207R.string.live));
                WebAppViewerFragment webAppViewerFragmentM93488qa2 = WebAppViewerFragment.m93488qa(webViewerParams2);
                this.f58559i = webAppViewerFragmentM93488qa2;
                webAppViewerFragmentM93488qa2.m93559hb(false);
                getSupportFragmentManager().beginTransaction().add(C8207R.id.chat_container, this.f58559i).commit();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: F5 */
    public final String m63401F5() {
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

    /* renamed from: G5 */
    public final String m63402G5(LiveParams liveParams) {
        String viewerUrl = liveParams.getViewerUrl();
        if (C26117w.m106865q(viewerUrl)) {
            return "";
        }
        try {
            String query = new URL(viewerUrl).getQuery();
            if (C26117w.m106865q(query)) {
                return viewerUrl + "?info=" + m63401F5();
            }
            StringBuilder sb2 = new StringBuilder();
            boolean z11 = false;
            for (String str : query.split("&")) {
                if (str.indexOf("info=") == 0) {
                    sb2.append("info=");
                    sb2.append(m63401F5());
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
            return viewerUrl + "&info=" + m63401F5();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: I5 */
    public final void m63403I5() {
        C16397c c16397c = new C16397c(this);
        this.f58562l = c16397c;
        c16397c.enable();
    }

    /* renamed from: J5 */
    public final boolean m63404J5() {
        LiveParams liveParams = this.f58551a;
        return liveParams != null && "39".equals(liveParams.getSource());
    }

    /* renamed from: L5 */
    public void m63406L5() {
        LiveParams liveParams = this.f58551a;
        if (liveParams != null && !m63405K5(this, liveParams)) {
            m63407O5();
            return;
        }
        final ArrayList arrayList = new ArrayList(2);
        this.f58570t.m158744r("android.permission.CAMERA", "android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.live.k
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                LiveActivity.m63375T4(this.f59414a, arrayList, (C38875b) obj);
            }
        });
    }

    /* renamed from: O5 */
    public final void m63407O5() {
        LiveParams liveParams = this.f58551a;
        if (liveParams == null) {
            this.f58557g.m63754r(this.f58554d, this.f58555e, this.f58556f);
            return;
        }
        try {
            this.f58557g.m63753q(liveParams, this.f58552b, this.f58553c);
        } catch (LiveException e11) {
            C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            this.f58557g.m63750n();
        } catch (LiveException e11) {
            C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
        }
        this.f58562l.disable();
        C16612c.m64598e(this);
        super.onDestroy();
    }

    /* renamed from: H5 */
    private void m63374H5() {
        Intent intent = getIntent();
        this.f58551a = (LiveParams) intent.getParcelableExtra("liveParams");
        this.f58552b = intent.getStringExtra("subTitle");
        this.f58553c = intent.getBooleanExtra("isStartFromFloatView", false);
        this.f58554d = intent.getStringExtra(f58543C);
        this.f58555e = intent.getStringExtra("source");
        this.f58556f = intent.getStringExtra(f58545E);
        this.f58570t = new C38876c(this);
        this.f58571u = new C16398d(new Handler());
        this.f58572v = m63400E5();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m63375T4(LiveActivity liveActivity, List list, C38875b c38875b) {
        liveActivity.getClass();
        list.add(Boolean.valueOf(c38875b.f141759b));
        if (list.size() == 2) {
            if (((Boolean) list.get(0)).booleanValue() && ((Boolean) list.get(1)).booleanValue()) {
                liveActivity.m63407O5();
            } else {
                if ("android.permission.CAMERA".equals(c38875b.f141758a)) {
                    C6518a.m23605j(liveActivity, C8207R.string.public_permission_camera).m23623s();
                }
                if ("android.permission.RECORD_AUDIO".equals(c38875b.f141758a)) {
                    C6518a.m23605j(liveActivity, C8207R.string.public_permission_record_audio).m23623s();
                }
            }
            list.clear();
        }
    }

    /* renamed from: K5 */
    public final boolean m63405K5(Context context, LiveParams params) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (params != null) {
            if (C26117w.m106852d(params.getPuid() + "", puid)) {
                return true;
            }
            return false;
        }
        return false;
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!m63404J5()) {
            try {
                if (this.f58557g.m63749m()) {
                    return;
                }
            } catch (LiveException e11) {
                C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
            }
            super.onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == 1) {
            if (this.f58557g.getLiveStreamer() != null) {
                this.f58557g.getLiveStreamer().m64402Z0();
            }
            if (this.f58557g.getLivePlayer() != null) {
                this.f58557g.getLivePlayer().m63894W0();
                return;
            }
            return;
        }
        if (this.f58557g.getLiveStreamer() != null) {
            this.f58557g.getLiveStreamer().setLandScape(this.f58569s);
        }
        if (this.f58557g.getLivePlayer() != null) {
            this.f58557g.getLivePlayer().m63892U0();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_live);
        C8121c.m31110c(this).m31129n(false);
        m63374H5();
        initView();
        m63403I5();
        m63406L5();
        if (m63404J5()) {
            C8121c.m31110c(this).m31129n(false);
        }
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
        this.f58571u.m63422b();
        try {
            this.f58557g.m63751o();
        } catch (LiveException e11) {
            C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
        }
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
        this.f58571u.m63421a();
        try {
            this.f58557g.m63752p();
        } catch (LiveException e11) {
            C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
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
}
