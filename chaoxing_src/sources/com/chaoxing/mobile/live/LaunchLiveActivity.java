package com.chaoxing.mobile.live;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import org.json.JSONException;
import org.json.JSONObject;
import p603gj.InterfaceC33361a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class LaunchLiveActivity extends BaseActivity {

    /* renamed from: h */
    public static final int f58516h = 65377;

    /* renamed from: i */
    public static final int f58517i = 52354;

    /* renamed from: j */
    public static final int f58518j = 3856;

    /* renamed from: a */
    public String f58519a;

    /* renamed from: b */
    public LiveParams f58520b;

    /* renamed from: c */
    public String f58521c;

    /* renamed from: d */
    public boolean f58522d;

    /* renamed from: e */
    public String f58523e;

    /* renamed from: f */
    public String f58524f;

    /* renamed from: g */
    public String f58525g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LaunchLiveActivity$a */
    public class ViewOnClickListenerC16387a implements View.OnClickListener {
        public ViewOnClickListenerC16387a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            LaunchLiveActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LaunchLiveActivity$b */
    public class DialogInterfaceOnClickListenerC16388b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC16388b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            LaunchLiveActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LaunchLiveActivity$c */
    public class DialogInterfaceOnClickListenerC16389c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC16389c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            LaunchLiveActivity.this.m63361c5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LaunchLiveActivity$d */
    public class C16390d implements C16753a.c {
        public C16390d() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            LaunchLiveActivity.this.m63371s5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LaunchLiveActivity$e */
    public class DialogInterfaceOnClickListenerC16391e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC16391e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            LaunchLiveActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LaunchLiveActivity$f */
    public class DialogInterfaceOnClickListenerC16392f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f58531a;

        /* renamed from: b */
        public final /* synthetic */ String f58532b;

        /* renamed from: c */
        public final /* synthetic */ LiveParams f58533c;

        /* renamed from: d */
        public final /* synthetic */ String f58534d;

        public DialogInterfaceOnClickListenerC16392f(final Context val$context, final String val$liveParamsStr, final LiveParams val$liveParams, final String val$subTitle) {
            this.f58531a = val$context;
            this.f58532b = val$liveParamsStr;
            this.f58533c = val$liveParams;
            this.f58534d = val$subTitle;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            LaunchLiveActivity.this.m63368l5(this.f58531a, this.f58532b, this.f58533c, this.f58534d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LaunchLiveActivity$g */
    public class DialogInterfaceOnClickListenerC16393g implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC16393g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            LaunchLiveActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LaunchLiveActivity$h */
    public class DialogInterfaceOnClickListenerC16394h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f58537a;

        /* renamed from: b */
        public final /* synthetic */ LiveParams f58538b;

        /* renamed from: c */
        public final /* synthetic */ String f58539c;

        public DialogInterfaceOnClickListenerC16394h(final Context val$context, final LiveParams val$liveParams, final String val$subTitle) {
            this.f58537a = val$context;
            this.f58538b = val$liveParams;
            this.f58539c = val$subTitle;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            LaunchLiveActivity.this.m63367j5(this.f58537a, this.f58538b, this.f58539c);
        }
    }

    /* renamed from: b5 */
    public final void m63360b5() {
        C16753a.m64942c(this, new C16390d());
    }

    /* renamed from: e5 */
    public final void m63362e5(Context context, LiveParams liveParams, String subTitle, int liveStatus) {
        if (liveStatus == 3856) {
            C6518a.m23605j(context, C8207R.string.live_status_error).m23623s();
            return;
        }
        if (liveStatus == 4) {
            m63367j5(context, liveParams, subTitle);
            return;
        }
        if (m63365h5(this.f58520b)) {
            if (!this.f58522d && C16621d3.m64609c()) {
                C6518a.m23605j(this, C8207R.string.vl_is_living).m23623s();
                return;
            } else if (this.f58522d) {
                m63371s5();
                return;
            } else {
                m63360b5();
                return;
            }
        }
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        if (classCastScreenManagerM101093h.m101129m() == 1) {
            classCastScreenManagerM101093h.m101115T(this, this.f58520b.getPullUrl().getRtmpPullUrl(), "", "", "", this.f58521c);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) LiveActivity.class);
        intent.putExtra("liveParams", liveParams);
        intent.putExtra("subTitle", subTitle);
        intent.putExtra("isStartFromFloatView", this.f58522d);
        startActivity(intent);
        finish();
    }

    /* renamed from: f5 */
    public final void m63363f5() {
        startActivityForResult(new Intent(this, (Class<?>) LiveProtocolActivity.class), f58516h);
    }

    /* renamed from: g5 */
    public final boolean m63364g5() {
        SharedPreferences sharedPreferences = getSharedPreferences("liveProtocol", 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("status_");
        sb2.append(AccountManager.m97946E().m97969F().getUid());
        return sharedPreferences.getInt(sb2.toString(), 0) == 1;
    }

    /* renamed from: h5 */
    public final boolean m63365h5(LiveParams params) {
        if (params == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(params.getPuid());
        sb2.append("");
        return C26117w.m106852d(sb2.toString(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i5 */
    public final void m63366i5(final Context context, final LiveParams params, final String title) {
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135217n(params.getStreamName(), params.getVdoid()).observe((LifecycleOwner) context, new Observer() { // from class: com.chaoxing.mobile.live.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LaunchLiveActivity.m63355T4(this.f59405a, context, params, title, (C32518b) obj);
            }
        });
    }

    /* renamed from: j5 */
    public final void m63367j5(Context context, LiveParams liveParams, String subTitle) {
        if (liveParams == null || liveParams.getDownUrl() == null || C26117w.m106865q(liveParams.getDownUrl().getM3u8Url())) {
            C6518a.m23606k(context, context.getResources().getString(C8207R.string.live_no_address)).m23623s();
            finish();
            return;
        }
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        if (classCastScreenManagerM101093h.m101129m() == 1) {
            classCastScreenManagerM101093h.m101115T(context, liveParams.getDownUrl().getM3u8Url(), "", "", "", subTitle);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ReplayActivity.class);
        intent.putExtra("liveParams", liveParams);
        intent.putExtra("subTitle", subTitle);
        intent.putExtra("isStartFromFloatView", this.f58522d);
        startActivity(intent);
        finish();
    }

    /* renamed from: n5 */
    public void m63369n5(final Context context, final String liveParamsStr, final LiveParams liveParams, final String subTitle) {
        if (this.f58522d) {
            m63368l5(context, liveParamsStr, liveParams, subTitle);
            return;
        }
        if (!C33960f.m137135k(context)) {
            m63368l5(context, liveParamsStr, liveParams, subTitle);
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(context);
        customerDialog.m24878u(C8207R.string.live_tip);
        customerDialog.m24883z(C8207R.string.not_wifi_tip);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC16391e());
        customerDialog.m24867L(C8207R.string.live_go_on, new DialogInterfaceOnClickListenerC16392f(context, liveParamsStr, liveParams, subTitle));
        customerDialog.show();
    }

    /* renamed from: q5 */
    public final void m63370q5(final Context context, final String showInvite, final String source, final String sourceKey) {
        this.f58523e = showInvite;
        this.f58524f = source;
        this.f58525g = sourceKey;
        if (!C33960f.m137135k(context)) {
            m63361c5();
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(context);
        customerDialog.m24878u(C8207R.string.live_tip);
        customerDialog.m24883z(C8207R.string.not_wifi_tip);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC16388b());
        customerDialog.m24867L(C8207R.string.live_go_on, new DialogInterfaceOnClickListenerC16389c());
        customerDialog.show();
    }

    /* renamed from: s5 */
    public final void m63371s5() {
        if (C26117w.m106865q(this.f58519a)) {
            if (!m63364g5()) {
                m63363f5();
                return;
            }
            Intent intent = new Intent(this, (Class<?>) LiveActivity.class);
            intent.putExtra(LiveActivity.f58543C, this.f58523e);
            intent.putExtra("source", this.f58524f);
            intent.putExtra(LiveActivity.f58545E, this.f58525g);
            startActivity(intent);
            finish();
            return;
        }
        if (m63365h5(this.f58520b)) {
            if (!m63364g5()) {
                m63363f5();
                return;
            }
            Intent intent2 = new Intent(this, (Class<?>) LiveActivity.class);
            intent2.putExtra("liveParams", this.f58520b);
            intent2.putExtra("subTitle", this.f58521c);
            intent2.putExtra("isStartFromFloatView", this.f58522d);
            startActivity(intent2);
            finish();
            return;
        }
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        if (classCastScreenManagerM101093h.m101129m() == 1) {
            classCastScreenManagerM101093h.m101115T(this, this.f58520b.getPullUrl().getOriginalPullUrl(), "", "", "", this.f58521c);
            return;
        }
        Intent intent3 = new Intent(this, (Class<?>) LiveActivity.class);
        intent3.putExtra("liveParams", this.f58520b);
        intent3.putExtra("subTitle", this.f58521c);
        intent3.putExtra("isStartFromFloatView", this.f58522d);
        startActivity(intent3);
        finish();
    }

    /* renamed from: t5 */
    public final void m63372t5(final Context context, final LiveParams liveParams, final String subTitle) {
        if (this.f58522d) {
            m63367j5(context, liveParams, subTitle);
            return;
        }
        if (!C33960f.m137135k(context)) {
            m63367j5(context, liveParams, subTitle);
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(context);
        customerDialog.m24878u(C8207R.string.live_tip);
        customerDialog.m24883z(C8207R.string.not_wifi_tip);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC16393g());
        customerDialog.m24867L(C8207R.string.live_go_on, new DialogInterfaceOnClickListenerC16394h(context, liveParams, subTitle));
        customerDialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T4 */
    public static /* synthetic */ void m63355T4(LaunchLiveActivity launchLiveActivity, Context context, LiveParams liveParams, String str, C32518b c32518b) {
        launchLiveActivity.getClass();
        if (c32518b != null) {
            if (c32518b.m132376g() && c32518b.f125855c != 0) {
                try {
                    String strOptString = new JSONObject((String) c32518b.f125855c).optString("livestatus");
                    if (!C26117w.m106865q(strOptString)) {
                        launchLiveActivity.m63362e5(context, liveParams, str, Integer.parseInt(strOptString));
                        return;
                    } else {
                        launchLiveActivity.m63362e5(context, liveParams, str, 3856);
                        return;
                    }
                } catch (JSONException e11) {
                    launchLiveActivity.m63362e5(context, liveParams, str, 3856);
                    e11.printStackTrace();
                    return;
                }
            }
            if (c32518b.m132373d()) {
                launchLiveActivity.m63362e5(context, liveParams, str, 3856);
            }
        }
    }

    /* renamed from: c5 */
    public final void m63361c5() {
        if (C16621d3.m64609c()) {
            C6518a.m23605j(this, C8207R.string.vl_is_voice_living).m23623s();
        } else {
            m63360b5();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: l5 */
    public final void m63368l5(Context context, String liveParamsStr, LiveParams liveParams, String subTitle) {
        m63366i5(context, liveParams, subTitle);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65377) {
            if (resultCode == -1) {
                m63371s5();
            } else {
                finish();
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_launch_live);
        C8121c.m31110c(this).m31129n(false);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("method");
        if (C26117w.m106867s(stringExtra)) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        this.f58519a = intent.getStringExtra("liveParamsStr");
        this.f58520b = (LiveParams) intent.getParcelableExtra("liveParams");
        this.f58521c = intent.getStringExtra("subTitle");
        this.f58522d = intent.getBooleanExtra("isStartFromFloatView", false);
        this.f58523e = intent.getStringExtra(LiveActivity.f58543C);
        this.f58524f = intent.getStringExtra("source");
        this.f58525g = intent.getStringExtra(LiveActivity.f58545E);
        if (C26117w.m106852d(stringExtra, "live")) {
            if (C26117w.m106865q(this.f58519a)) {
                m63370q5(this, this.f58523e, this.f58524f, this.f58525g);
            } else {
                m63369n5(this, this.f58519a, this.f58520b, this.f58521c);
            }
        } else if (C26117w.m106852d(stringExtra, "replay")) {
            m63372t5(this, this.f58520b, this.f58521c);
        } else {
            finish();
        }
        findViewById(C8207R.id.container).setOnClickListener(new ViewOnClickListenerC16387a());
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
