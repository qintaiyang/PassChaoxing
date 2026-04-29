package com.chaoxing.mobile.office;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.RemindCycleAdapter;
import com.chaoxing.mobile.office.bean.WeekBean;
import com.chaoxing.mobile.office.utils.C20149y1;
import com.chaoxing.mobile.util.C22766f;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WiFiReminderCycleActivity extends BaseActivity {

    /* renamed from: a */
    public RemindCycleAdapter f73071a;

    /* renamed from: b */
    public final List<WeekBean> f73072b = new ArrayList();

    /* renamed from: c */
    public final List<WeekBean> f73073c = new ArrayList();

    /* renamed from: d */
    public Button f73074d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiReminderCycleActivity$b */
    public static class C19823b implements Comparator<WeekBean> {
        public C19823b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(WeekBean o12, WeekBean o22) {
            return Double.compare(o12.getWeekFlag(), o22.getWeekFlag());
        }
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m78389W4(WiFiReminderCycleActivity wiFiReminderCycleActivity, int i11) {
        WeekBean weekBean = wiFiReminderCycleActivity.f73072b.get(i11);
        if (weekBean.getSelect() == 0) {
            wiFiReminderCycleActivity.m78395f5(weekBean);
            wiFiReminderCycleActivity.f73072b.get(i11).setSelect(1);
        } else {
            wiFiReminderCycleActivity.m78396g5(weekBean);
            wiFiReminderCycleActivity.f73072b.get(i11).setSelect(0);
        }
        wiFiReminderCycleActivity.f73071a.notifyDataSetChanged();
        wiFiReminderCycleActivity.m78397h5();
    }

    /* renamed from: c5 */
    private void m78390c5() {
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.recyclerView);
        m78393a5();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RemindCycleAdapter remindCycleAdapter = new RemindCycleAdapter(this.f73072b);
        this.f73071a = remindCycleAdapter;
        recyclerView.setAdapter(remindCycleAdapter);
    }

    /* renamed from: X4 */
    public final void m78392X4() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("selectList", (ArrayList) m78394b5());
        setResult(-1, intent);
        finish();
    }

    /* renamed from: b5 */
    public final List<WeekBean> m78394b5() {
        if (!C22766f.m91330a(this.f73073c)) {
            Collections.sort(this.f73073c, new C19823b());
        }
        return this.f73073c;
    }

    /* renamed from: f5 */
    public final void m78395f5(WeekBean weekBean) {
        if (!C22766f.m91330a(this.f73073c)) {
            for (int i11 = 0; i11 < this.f73073c.size(); i11++) {
                if (this.f73073c.get(i11).getWeekFlag() == weekBean.getWeekFlag()) {
                    return;
                }
            }
        }
        this.f73073c.add(weekBean);
    }

    /* renamed from: g5 */
    public final void m78396g5(WeekBean weekBean) {
        if (C22766f.m91330a(this.f73073c)) {
            return;
        }
        for (int i11 = 0; i11 < this.f73073c.size(); i11++) {
            if (this.f73073c.get(i11).getWeekFlag() == weekBean.getWeekFlag()) {
                this.f73073c.remove(i11);
                return;
            }
        }
    }

    /* renamed from: h5 */
    public final void m78397h5() {
        if (C22766f.m91330a(this.f73073c)) {
            this.f73074d.setTextColor(getResources().getColor(C25727R.color.gray_b3b3b3));
            this.f73074d.setClickable(false);
        } else {
            this.f73074d.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
            this.f73074d.setClickable(true);
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m78387T4(WiFiReminderCycleActivity wiFiReminderCycleActivity, View view) {
        wiFiReminderCycleActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        wiFiReminderCycleActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m78388U4(WiFiReminderCycleActivity wiFiReminderCycleActivity, View view) {
        wiFiReminderCycleActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        wiFiReminderCycleActivity.m78392X4();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e5 */
    private void m78391e5() {
        m78390c5();
        findViewById(C8207R.id.btnLeft).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.d3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiReminderCycleActivity.m78387T4(this.f73564a, view);
            }
        });
        ((TextView) findViewById(C8207R.id.tvTitle)).setText(getResources().getString(C8207R.string.wifi_add_remind));
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f73074d = button;
        button.setVisibility(0);
        this.f73074d.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        this.f73074d.setText(getResources().getString(C8207R.string.commen_done));
        this.f73074d.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.e3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiReminderCycleActivity.m78388U4(this.f73575a, view);
            }
        });
        this.f73071a.m78187o(new RemindCycleAdapter.InterfaceC19799c() { // from class: com.chaoxing.mobile.office.f3
            @Override // com.chaoxing.mobile.office.RemindCycleAdapter.InterfaceC19799c
            /* renamed from: a */
            public final void mo78191a(int i11) {
                WiFiReminderCycleActivity.m78389W4(this.f73581a, i11);
            }
        });
    }

    /* renamed from: a5 */
    public final void m78393a5() {
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("selectList");
        if (!C22766f.m91330a(parcelableArrayListExtra)) {
            this.f73073c.clear();
            this.f73073c.addAll(parcelableArrayListExtra);
        }
        this.f73072b.clear();
        this.f73072b.addAll(C20149y1.m79517a(this));
        if (!C22766f.m91330a(this.f73073c)) {
            for (int i11 = 0; i11 < this.f73073c.size(); i11++) {
                WeekBean weekBean = this.f73073c.get(i11);
                int i12 = 0;
                while (true) {
                    if (i12 < this.f73072b.size()) {
                        if (weekBean.getWeekFlag() == this.f73072b.get(i12).getWeekFlag()) {
                            this.f73072b.get(i12).setSelect(1);
                            break;
                        }
                        i12++;
                    }
                }
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_wifi_reminder_cycle);
        m78391e5();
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
