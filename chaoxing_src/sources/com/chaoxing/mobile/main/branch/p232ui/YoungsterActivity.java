package com.chaoxing.mobile.main.branch.p232ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.branch.DialogC16947k;
import com.chaoxing.mobile.main.branch.viewmodel.YoungsterViewModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class YoungsterActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public C16964c f60313a;

    /* renamed from: b */
    public YoungsterViewModel f60314b;

    /* renamed from: c */
    public DialogC16947k f60315c;

    /* renamed from: d */
    public CToolbar.InterfaceC8173c f60316d = new C16962a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.ui.YoungsterActivity$a */
    public class C16962a implements CToolbar.InterfaceC8173c {
        public C16962a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == YoungsterActivity.this.f60313a.f60319a.getLeftAction()) {
                YoungsterActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.ui.YoungsterActivity$b */
    public class ViewOnClickListenerC16963b implements View.OnClickListener {
        public ViewOnClickListenerC16963b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iM65613c = YoungsterActivity.this.f60315c.m65613c();
            YoungsterActivity.this.f60314b.m65685h(YoungsterActivity.this.getApplicationContext(), iM65613c);
            int iM65682e = YoungsterActivity.this.f60314b.m65682e(iM65613c);
            YoungsterActivity.this.f60313a.f60322d.setText(iM65682e + YoungsterActivity.this.getString(C8207R.string.minute));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.ui.YoungsterActivity$c */
    public static class C16964c {

        /* renamed from: a */
        public CToolbar f60319a;

        /* renamed from: b */
        public ImageView f60320b;

        /* renamed from: c */
        public TextView f60321c;

        /* renamed from: d */
        public TextView f60322d;

        /* renamed from: e */
        public Button f60323e;

        /* renamed from: f */
        public Group f60324f;

        /* renamed from: g */
        public View f60325g;

        public C16964c(Activity activity) {
            this.f60319a = (CToolbar) activity.findViewById(C8207R.id.toolbar);
            this.f60320b = (ImageView) activity.findViewById(C8207R.id.ivYoungster);
            this.f60321c = (TextView) activity.findViewById(C8207R.id.tvOpenStatus);
            this.f60322d = (TextView) activity.findViewById(C8207R.id.tvTime);
            this.f60323e = (Button) activity.findViewById(C8207R.id.btnQuitGroup);
            this.f60324f = (Group) activity.findViewById(C8207R.id.vGroupYoungsterNotOpen);
            this.f60325g = activity.findViewById(C8207R.id.vgSetTime);
        }
    }

    /* renamed from: X4 */
    private void m65667X4() {
        List<String> listM65680c = this.f60314b.m65680c();
        int iM65679b = this.f60314b.m65679b(getApplicationContext());
        DialogC16947k dialogC16947k = this.f60315c;
        if (dialogC16947k == null) {
            this.f60315c = new DialogC16947k.b(this).m65624h(getString(C8207R.string.setting_time)).m65625i(listM65680c).m65623g(iM65679b).m65627k(new ViewOnClickListenerC16963b()).m65622f();
        } else {
            dialogC16947k.m65615e(iM65679b);
        }
        this.f60315c.show();
    }

    private void initData() {
        int iM65678a = this.f60314b.m65678a(this);
        this.f60313a.f60322d.setText(iM65678a + "分钟");
    }

    private void initView() {
        C16964c c16964c = new C16964c(this);
        this.f60313a = c16964c;
        c16964c.f60319a = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f60313a.f60319a.setTitle(C8207R.string.setting_youngster_model);
        this.f60313a.f60319a.setOnActionClickListener(this.f60316d);
        this.f60313a.f60325g.setOnClickListener(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f60313a.f60325g) {
            m65667X4();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f60314b = (YoungsterViewModel) new ViewModelProvider(this).get(YoungsterViewModel.class);
        setContentView(C8207R.layout.activity_youngster);
        initView();
        initData();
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
