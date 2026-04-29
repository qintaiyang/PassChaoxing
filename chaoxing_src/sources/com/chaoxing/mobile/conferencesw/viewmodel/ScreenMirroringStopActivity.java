package com.chaoxing.mobile.conferencesw.viewmodel;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p1084xf.C41403v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ScreenMirroringStopActivity extends BaseActivity {

    /* renamed from: d */
    public static final String f38930d = "ScreenMirroringStopActivity";

    /* renamed from: a */
    public View f38931a;

    /* renamed from: b */
    public View f38932b;

    /* renamed from: c */
    public boolean f38933c = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.viewmodel.ScreenMirroringStopActivity$a */
    public class ViewOnClickListenerC11422a implements View.OnClickListener {
        public ViewOnClickListenerC11422a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            try {
                ScreenMirroringStopActivity.this.f38933c = true;
                ScreenMirroringStopActivity.this.finish();
            } catch (Exception unused) {
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.viewmodel.ScreenMirroringStopActivity$b */
    public class ViewOnClickListenerC11423b implements View.OnClickListener {
        public ViewOnClickListenerC11423b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ScreenMirroringStopActivity.this.m43863W4();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.viewmodel.ScreenMirroringStopActivity$c */
    public class DialogInterfaceOnClickListenerC11424c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11424c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.viewmodel.ScreenMirroringStopActivity$d */
    public class DialogInterfaceOnClickListenerC11425d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11425d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            try {
                LessonOnlineManager.m41732W3(ScreenMirroringStopActivity.this).m42067da();
                ScreenMirroringStopActivity.this.f38933c = false;
                ScreenMirroringStopActivity.this.finish();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W4 */
    public void m43863W4() {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31017B(getString(C8207R.string.ic_stop_screen) + "?");
        dialogC8106g.setCancelable(false);
        dialogC8106g.m31021F(C8207R.string.cancel, new DialogInterfaceOnClickListenerC11424c());
        dialogC8106g.m31026K(C8207R.string.text_end, new DialogInterfaceOnClickListenerC11425d()).show();
    }

    private void initView() {
        this.f38931a = findViewById(C8207R.id.iv_back);
        View viewFindViewById = findViewById(C8207R.id.iv_display);
        this.f38932b = viewFindViewById;
        if (viewFindViewById instanceof ImageView) {
            ImageView imageView = (ImageView) viewFindViewById;
            if (SocializeProtocolConstants.PROTOCOL_KEY_EN.equalsIgnoreCase(getResources().getConfiguration().locale.getLanguage())) {
                imageView.setImageResource(C8207R.drawable.stop_screen_mirr_en);
            } else {
                imageView.setImageResource(C8207R.drawable.stop_screen_mirr);
            }
        }
        this.f38931a.setOnClickListener(new ViewOnClickListenerC11422a());
        this.f38932b.setOnClickListener(new ViewOnClickListenerC11423b());
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        if (this.f38933c) {
            LessonOnlineManager.m41729V3().m42111i9();
        }
        super.finish();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onReceiverEvent(C41403v event) {
        if (event != null) {
            this.f38933c = false;
            finish();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_stop_screen_mirr);
        Window window = getWindow();
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        initView();
        EventBus.getDefault().register(this);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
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
        LessonOnlineManager.m41729V3().m41875G7(true);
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
        if (this.f38933c) {
            LessonOnlineManager.m41729V3().m42111i9();
        }
    }
}
