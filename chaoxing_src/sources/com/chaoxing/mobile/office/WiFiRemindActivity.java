package com.chaoxing.mobile.office;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.RemindListAdapter;
import com.chaoxing.mobile.office.apiresponse.PunchReminderInfo;
import com.chaoxing.mobile.office.apiresponse.PunchReminderResponse;
import com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.viewmodel.RemindModel;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.reader.util.C23881f;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WiFiRemindActivity extends BaseActivity {

    /* renamed from: l */
    public static final int f73056l = 0;

    /* renamed from: m */
    public static final int f73057m = 1;

    /* renamed from: n */
    public static final String f73058n = "remindInfo";

    /* renamed from: a */
    public Button f73059a;

    /* renamed from: b */
    public SwipeRecyclerView f73060b;

    /* renamed from: c */
    public RemindListAdapter f73061c;

    /* renamed from: d */
    public TextView f73062d;

    /* renamed from: f */
    public RemindModel f73064f;

    /* renamed from: g */
    public View f73065g;

    /* renamed from: i */
    public boolean f73067i;

    /* renamed from: e */
    public final List<PunchReminderInfo> f73063e = new ArrayList();

    /* renamed from: h */
    public int f73066h = -1;

    /* renamed from: j */
    public final InterfaceC37623e f73068j = new InterfaceC37623e() { // from class: com.chaoxing.mobile.office.b3
        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public final void mo23861a7(C37625g c37625g, int i11) {
            WiFiRemindActivity.m78361T4(this.f73493a, c37625g, i11);
        }
    };

    /* renamed from: k */
    public final InterfaceC37626h f73069k = new InterfaceC37626h() { // from class: com.chaoxing.mobile.office.c3
        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public final void mo23860a(C37624f c37624f, C37624f c37624f2, int i11) {
            WiFiRemindActivity.m78367c5(this.f73508a, c37624f, c37624f2, i11);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiRemindActivity$a */
    public class C19821a implements RemindListAdapter.InterfaceC19802c {
        public C19821a() {
        }

        @Override // com.chaoxing.mobile.office.RemindListAdapter.InterfaceC19802c
        /* renamed from: a */
        public void mo78200a(int position) {
            if (C22766f.m91330a(WiFiRemindActivity.this.f73063e)) {
                return;
            }
            WiFiRemindActivity.this.f73066h = position;
            WiFiRemindActivity.this.f73067i = false;
            WiFiRemindActivity wiFiRemindActivity = WiFiRemindActivity.this;
            wiFiRemindActivity.m78384t5((PunchReminderInfo) wiFiRemindActivity.f73063e.get(position));
        }

        @Override // com.chaoxing.mobile.office.RemindListAdapter.InterfaceC19802c
        /* renamed from: b */
        public void mo78201b(int i11, boolean z11) {
            if (C22766f.m91330a(WiFiRemindActivity.this.f73063e)) {
                return;
            }
            WiFiRemindActivity.this.f73067i = false;
            PunchReminderInfo punchReminderInfo = (PunchReminderInfo) WiFiRemindActivity.this.f73063e.get(i11);
            punchReminderInfo.setOpenStatus(z11 ? 1 : 0);
            WiFiRemindActivity.this.f73063e.set(i11, punchReminderInfo);
            WiFiRemindActivity.this.f73064f.m79610f(C41243d.m166798a().m107913D(WiFiRemindActivity.this.f73063e));
            WiFiRemindActivity.this.m78385v5();
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m78361T4(WiFiRemindActivity wiFiRemindActivity, C37625g c37625g, int i11) {
        PunchReminderInfo punchReminderInfo = wiFiRemindActivity.f73063e.get(i11);
        if (c37625g.m154651c() == 0) {
            wiFiRemindActivity.f73066h = i11;
            wiFiRemindActivity.m78384t5(punchReminderInfo);
        } else if (c37625g.m154651c() == 1) {
            wiFiRemindActivity.f73063e.remove(i11);
            wiFiRemindActivity.m78385v5();
            wiFiRemindActivity.f73067i = false;
            wiFiRemindActivity.f73064f.m79610f(C41243d.m166798a().m107913D(wiFiRemindActivity.f73063e));
        }
        c37625g.m154649a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a5 */
    public static /* synthetic */ void m78365a5(WiFiRemindActivity wiFiRemindActivity, C32518b c32518b) {
        T t11;
        wiFiRemindActivity.f73065g.setVisibility(8);
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && C20086d1.m79259b(((PunchReminderResponse) t11).getData())) {
            List<PunchReminderInfo> noticeConfig = ((PunchReminderResponse) c32518b.f125855c).getData().getNoticeConfig();
            if (!C22766f.m91330a(noticeConfig)) {
                wiFiRemindActivity.f73063e.addAll(noticeConfig);
            }
        }
        wiFiRemindActivity.m78385v5();
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m78366b5(WiFiRemindActivity wiFiRemindActivity) throws Resources.NotFoundException {
        wiFiRemindActivity.f73061c.notifyDataSetChanged();
        wiFiRemindActivity.m78380C5();
    }

    /* renamed from: w5 */
    private void m78376w5() {
        this.f73062d.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.w2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiRemindActivity.m78364X4(this.f74013a, view);
            }
        });
        findViewById(C8207R.id.btnLeft).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.x2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiRemindActivity.m78362U4(this.f74616a, view);
            }
        });
        this.f73059a.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.y2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiRemindActivity.m78368e5(this.f74620a, view);
            }
        });
        this.f73061c.m78194p(new C19821a());
        this.f73064f.m79608d().observe(this, new Observer() { // from class: com.chaoxing.mobile.office.z2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                WiFiRemindActivity.m78363W4(this.f74625a, (C32518b) obj);
            }
        });
        this.f73064f.m79607c().observe(this, new Observer() { // from class: com.chaoxing.mobile.office.a3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiRemindActivity.m78365a5(this.f73101a, (C32518b) obj);
            }
        });
    }

    /* renamed from: x5 */
    private void m78377x5() {
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.remindRecyclerView);
        this.f73060b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(m78375u5()));
        this.f73060b.setSwipeMenuCreator(this.f73069k);
        this.f73060b.setOnItemMenuClickListener(this.f73068j);
        RemindListAdapter remindListAdapter = new RemindListAdapter(this.f73063e);
        this.f73061c = remindListAdapter;
        this.f73060b.setAdapter(remindListAdapter);
    }

    /* renamed from: y5 */
    private void m78378y5() {
        this.f73065g = findViewById(C8207R.id.loading_view);
        this.f73064f = (RemindModel) new ViewModelProvider(this).get(RemindModel.class);
        ((TextView) findViewById(C8207R.id.tvTitle)).setText(getResources().getString(C8207R.string.wifi_remind_settings));
        this.f73062d = (TextView) findViewById(C8207R.id.emptyTv);
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f73059a = button;
        button.setVisibility(0);
        this.f73059a.setText(getResources().getString(C8207R.string.comment_add));
        this.f73059a.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        m78377x5();
    }

    /* renamed from: A5 */
    public final void m78379A5() {
        this.f73065g.setVisibility(0);
        this.f73064f.m79609e();
    }

    /* renamed from: C5 */
    public final void m78380C5() throws Resources.NotFoundException {
        if (this.f73061c.getItemCount() > 0) {
            this.f73060b.setVisibility(0);
            this.f73062d.setVisibility(8);
            return;
        }
        String string = getResources().getString(C8207R.string.wifi_remind_empty_hint);
        String string2 = getResources().getString(C8207R.string.wifi_settings_add);
        SpannableString spannableString = new SpannableString(string);
        int iIndexOf = string.indexOf(string2);
        spannableString.setSpan(new ForegroundColorSpan(-16737793), iIndexOf, string2.length() + iIndexOf, 33);
        this.f73062d.setText(spannableString);
        this.f73060b.setVisibility(8);
        this.f73062d.setVisibility(0);
    }

    /* renamed from: n5 */
    public final void m78381n5() {
        startActivityForResult(new Intent(m78375u5(), (Class<?>) WiFiOperationReminderActivity.class), 0);
    }

    /* renamed from: q5 */
    public void m78382q5(C37624f menu) {
        C37627i c37627i = new C37627i(m78375u5());
        c37627i.m154664m(Color.parseColor("#fb362d"));
        c37627i.m154677z(C23881f.m97044c(m78375u5(), 60));
        c37627i.m154666o(-1);
        c37627i.m154674w(16);
        c37627i.m154666o(-1);
        c37627i.m154672u(-1);
        c37627i.m154670s(getResources().getString(C25727R.string.common_delete));
        menu.m154641a(c37627i);
    }

    /* renamed from: s5 */
    public void m78383s5(C37624f menu) {
        C37627i c37627i = new C37627i(m78375u5());
        c37627i.m154664m(Color.parseColor("#f7a923"));
        c37627i.m154677z(C23881f.m97044c(m78375u5(), 60));
        c37627i.m154666o(-1);
        c37627i.m154674w(16);
        c37627i.m154666o(-1);
        c37627i.m154672u(-1);
        c37627i.m154670s(getResources().getString(C8207R.string.common_edit));
        menu.m154641a(c37627i);
    }

    /* renamed from: t5 */
    public final void m78384t5(PunchReminderInfo reminderInfo) {
        Intent intent = new Intent(m78375u5(), (Class<?>) WiFiOperationReminderActivity.class);
        intent.putExtra("remindInfo", reminderInfo);
        startActivityForResult(intent, 1);
    }

    /* renamed from: z5 */
    public final boolean m78386z5(PunchReminderInfo reminderInfo) {
        if (C22766f.m91330a(this.f73063e)) {
            return false;
        }
        Iterator<PunchReminderInfo> it = this.f73063e.iterator();
        while (it.hasNext()) {
            if (it.next().equals(reminderInfo)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m78362U4(WiFiRemindActivity wiFiRemindActivity, View view) {
        wiFiRemindActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        wiFiRemindActivity.finish();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: W4 */
    public static /* synthetic */ void m78363W4(WiFiRemindActivity wiFiRemindActivity, C32518b c32518b) throws Resources.NotFoundException {
        wiFiRemindActivity.getClass();
        if (c32518b.m132376g()) {
            WiFiBaseResponse wiFiBaseResponse = (WiFiBaseResponse) c32518b.f125855c;
            if (C20086d1.m79259b(wiFiBaseResponse) && wiFiRemindActivity.f73067i) {
                if (wiFiBaseResponse.isSuccess()) {
                    C6518a.m23606k(wiFiRemindActivity.m78375u5(), wiFiRemindActivity.getResources().getString(C8207R.string.add_success)).m23623s();
                    return;
                }
                String msg = ((WiFiBaseResponse) c32518b.f125855c).getMsg();
                if (C26115u.m106829l(msg)) {
                    msg = wiFiRemindActivity.getResources().getString(C8207R.string.add_fail);
                }
                C6518a.m23606k(wiFiRemindActivity.m78375u5(), msg).m23623s();
                return;
            }
            return;
        }
        if (c32518b.m132373d() && wiFiRemindActivity.f73067i) {
            String string = wiFiRemindActivity.getResources().getString(C8207R.string.add_fail);
            if (C20086d1.m79259b(c32518b.f125855c) && !C26115u.m106829l(((WiFiBaseResponse) c32518b.f125855c).getMsg())) {
                string = ((WiFiBaseResponse) c32518b.f125855c).getMsg();
            }
            C6518a.m23606k(wiFiRemindActivity.m78375u5(), string).m23623s();
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m78364X4(WiFiRemindActivity wiFiRemindActivity, View view) {
        wiFiRemindActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        wiFiRemindActivity.m78381n5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m78367c5(WiFiRemindActivity wiFiRemindActivity, C37624f c37624f, C37624f c37624f2, int i11) {
        wiFiRemindActivity.m78383s5(c37624f2);
        wiFiRemindActivity.m78382q5(c37624f2);
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m78368e5(WiFiRemindActivity wiFiRemindActivity, View view) {
        wiFiRemindActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        wiFiRemindActivity.m78381n5();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 0 && resultCode == -1) {
            PunchReminderInfo punchReminderInfo = (PunchReminderInfo) data.getParcelableExtra("remindInfo");
            if (C20086d1.m79259b(punchReminderInfo) && !m78386z5(punchReminderInfo)) {
                this.f73063e.add(punchReminderInfo);
                this.f73064f.m79610f(C41243d.m166798a().m107913D(this.f73063e));
                this.f73067i = true;
            }
        } else if (requestCode == 1 && resultCode == -1) {
            PunchReminderInfo punchReminderInfo2 = (PunchReminderInfo) data.getParcelableExtra("remindInfo");
            if ((C20086d1.m79259b(punchReminderInfo2) && this.f73066h >= 0) || this.f73066h <= this.f73063e.size() - 1) {
                this.f73063e.set(this.f73066h, punchReminderInfo2);
                this.f73064f.m79610f(C41243d.m166798a().m107913D(this.f73063e));
                this.f73067i = false;
            }
        }
        m78385v5();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_wifi_remind);
        m78378y5();
        m78376w5();
        m78379A5();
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

    /* renamed from: v5 */
    public final void m78385v5() {
        getWeakHandler().post(new Runnable() { // from class: com.chaoxing.mobile.office.v2
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                WiFiRemindActivity.m78366b5(this.f73984a);
            }
        });
    }

    /* renamed from: u5 */
    private Context m78375u5() {
        return this;
    }
}
