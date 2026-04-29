package com.fanzhou.scholarship.p293ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.core.DefaultActivity;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.widget.C26045b;
import com.fanzhou.scholarship.widget.CalendarGrid;
import com.fanzhou.scholarship.widget.CalendarView;
import com.fanzhou.scholarship.widget.InterfaceC26048e;
import com.fanzhou.scholarship.widget.WheelView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32308d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p556ew.C32910b;
import sv.C40097a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class NPCalendarActivity extends DefaultActivity implements CalendarGrid.InterfaceC26028d, CalendarView.InterfaceC26033c, InterfaceC26048e, CalendarView.InterfaceC26034d, View.OnClickListener {

    /* renamed from: a */
    public CalendarView f99386a;

    /* renamed from: b */
    public View f99387b;

    /* renamed from: c */
    public WheelView f99388c;

    /* renamed from: d */
    public WheelView f99389d;

    /* renamed from: e */
    public Button f99390e;

    /* renamed from: f */
    public Button f99391f;

    /* renamed from: g */
    public String f99392g;

    /* renamed from: h */
    public String f99393h;

    /* renamed from: i */
    public TextView f99394i;

    /* renamed from: j */
    public HandlerC25961g f99395j;

    /* renamed from: k */
    public C26017h f99396k;

    /* renamed from: l */
    public C26017h f99397l;

    /* renamed from: m */
    public Map<Integer, C26017h> f99398m;

    /* renamed from: n */
    public Animation f99399n;

    /* renamed from: o */
    public Animation f99400o;

    /* renamed from: p */
    public int f99401p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.NPCalendarActivity$a */
    public class ViewOnClickListenerC25955a implements View.OnClickListener {
        public ViewOnClickListenerC25955a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NPCalendarActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.NPCalendarActivity$b */
    public class C25956b extends Thread {
        public C25956b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList();
            C32910b.m133791H(String.format(C32308d.f124794Z, NPCalendarActivity.this.f99392g), arrayList);
            Collections.sort(arrayList);
            NPCalendarActivity.this.f99395j.obtainMessage(0, 0, 0, arrayList).sendToTarget();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.NPCalendarActivity$c */
    public class C25957c extends Thread {
        final /* synthetic */ int val$direction;
        final /* synthetic */ boolean val$forWheel;
        final /* synthetic */ int val$year;

        public C25957c(final int val$year, final boolean val$forWheel, final int val$direction) {
            this.val$year = val$year;
            this.val$forWheel = val$forWheel;
            this.val$direction = val$direction;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList();
            C32910b.m133790G(String.format(C32308d.f124794Z, NPCalendarActivity.this.f99392g) + "&year=" + this.val$year, arrayList);
            Collections.sort(arrayList);
            if (this.val$forWheel) {
                NPCalendarActivity.this.f99395j.obtainMessage(3, this.val$year, this.val$direction, arrayList).sendToTarget();
            } else {
                NPCalendarActivity.this.f99395j.obtainMessage(1, this.val$year, this.val$direction, arrayList).sendToTarget();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.NPCalendarActivity$d */
    public class C25958d extends Thread {
        final /* synthetic */ int val$month;
        final /* synthetic */ int val$year;

        public C25958d(final int val$year, final int val$month) {
            this.val$year = val$year;
            this.val$month = val$month;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList();
            C32910b.m133789F(String.format(C32308d.f124794Z, NPCalendarActivity.this.f99392g) + "&year=" + this.val$year + "&month=" + (this.val$month + 1), arrayList);
            Collections.sort(arrayList);
            NPCalendarActivity.this.f99395j.obtainMessage(2, this.val$year, this.val$month, arrayList).sendToTarget();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.NPCalendarActivity$e */
    public class AnimationAnimationListenerC25959e implements Animation.AnimationListener {
        public AnimationAnimationListenerC25959e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.NPCalendarActivity$f */
    public class AnimationAnimationListenerC25960f implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f99404a;

        public AnimationAnimationListenerC25960f(final View val$view) {
            this.f99404a = val$view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f99404a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.NPCalendarActivity$g */
    public class HandlerC25961g extends Handler {
        public static final int DAY_DATA_READY = 2;
        public static final int MONTH_DATA_READY = 1;
        public static final int MONTH_DATA_READY_WHEEL = 3;
        public static final int YEAR_DATA_READY = 0;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25961g() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = (ArrayList) msg.obj;
            int i11 = msg.arg1;
            int i12 = msg.what;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 == 3) {
                            NPCalendarActivity.this.m106029n5(msg.arg2, i11, arrayList);
                            C26017h c26017h = new C26017h(arrayList, 2);
                            c26017h.m106240d(1);
                            NPCalendarActivity.this.f99398m.put(Integer.valueOf(i11), c26017h);
                            if (i11 == NPCalendarActivity.this.f99401p) {
                                NPCalendarActivity.this.f99389d.setAdapter(c26017h);
                                NPCalendarActivity.this.f99389d.setCurrentItem(0);
                            }
                        }
                    } else {
                        int i13 = msg.arg2;
                        if (arrayList != null && arrayList.size() != 0) {
                            NPCalendarActivity.this.f99386a.m106309t(i11, i13, arrayList);
                            NPCalendarActivity.this.f99386a.m106294e(i11, i13);
                        } else {
                            NPCalendarActivity.this.f99386a.m106295f(i11, i13);
                        }
                    }
                } else {
                    NPCalendarActivity.this.m106029n5(msg.arg2, i11, arrayList);
                    C26017h c26017h2 = new C26017h(arrayList, 2);
                    c26017h2.m106240d(1);
                    NPCalendarActivity.this.f99398m.put(Integer.valueOf(i11), c26017h2);
                }
            } else {
                NPCalendarActivity.this.f99386a.m106304o(arrayList);
                if (arrayList.size() != 0) {
                    int iIntValue = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
                    NPCalendarActivity.this.f99401p = iIntValue;
                    NPCalendarActivity.this.m106026j5(iIntValue, -1, true);
                    NPCalendarActivity.this.f99396k = new C26017h(arrayList, 4);
                    NPCalendarActivity.this.f99388c.setAdapter(NPCalendarActivity.this.f99396k);
                    NPCalendarActivity.this.f99388c.setCurrentItem(0);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private void injectViews() {
        findViewById(C25727R.id.tv_left).setOnClickListener(new ViewOnClickListenerC25955a());
        this.f99386a = (CalendarView) findViewById(C25727R.id.cvNpCalendar);
        this.f99394i = (TextView) findViewById(C25727R.id.tvTitle);
        View viewFindViewById = findViewById(C25727R.id.setCalendarYearMonth);
        this.f99387b = viewFindViewById;
        this.f99388c = (WheelView) viewFindViewById.findViewById(C25727R.id.yearWheelView);
        this.f99389d = (WheelView) this.f99387b.findViewById(C25727R.id.monthWheelView);
        this.f99390e = (Button) this.f99387b.findViewById(C25727R.id.btnOk);
        this.f99391f = (Button) this.f99387b.findViewById(C25727R.id.btnCancel);
    }

    @Override // com.fanzhou.scholarship.widget.InterfaceC26048e
    /* renamed from: X0 */
    public void mo105969X0(WheelView wheel) throws NumberFormatException {
        int i11 = Integer.parseInt(this.f99396k.getItem(wheel.getCurrentItem()));
        this.f99401p = i11;
        C26017h c26017h = this.f99398m.get(Integer.valueOf(i11));
        if (c26017h == null) {
            this.f99389d.setAdapter(this.f99397l);
            m106026j5(this.f99401p, -1, true);
        } else {
            this.f99389d.setAdapter(c26017h);
            this.f99389d.setCurrentItem(0);
        }
    }

    @Override // com.fanzhou.scholarship.widget.CalendarView.InterfaceC26033c
    /* renamed from: c2 */
    public void mo106022c2(int year, int direction) {
        if (this.f99386a.m106300k(year)) {
            return;
        }
        m106026j5(year, direction, false);
    }

    @Override // com.fanzhou.scholarship.widget.CalendarView.InterfaceC26034d
    /* renamed from: e1 */
    public void mo106023e1() {
        m106031q5(this.f99387b);
    }

    @Override // com.fanzhou.scholarship.widget.CalendarGrid.InterfaceC26028d
    /* renamed from: e2 */
    public void mo106024e2(C26045b cell) {
        this.f99386a.invalidate();
        String str = String.format(C32308d.f124796a0, this.f99392g, Integer.valueOf(cell.m106423f()), Integer.valueOf(cell.m106422e() + 1), Integer.valueOf(cell.m106421d()));
        String str2 = cell.m106423f() + C3734b.f7400h + (cell.m106422e() + 1) + C3734b.f7400h + cell.m106421d();
        Intent intent = new Intent(this, (Class<?>) SearchNewspaperActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(C40097a.c.f146145g, str);
        bundle.putString("title", this.f99393h + ">" + str2);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: i5 */
    public final void m106025i5(final int year, final int month) {
        new C25958d(year, month).start();
    }

    /* renamed from: j5 */
    public final void m106026j5(final int year, final int direction, final boolean forWheel) {
        new C25957c(year, forWheel, direction).start();
    }

    /* renamed from: l5 */
    public final void m106027l5() {
        new C25956b().start();
    }

    @Override // com.fanzhou.scholarship.widget.CalendarView.InterfaceC26033c
    /* renamed from: m3 */
    public void mo106028m3() {
        if (this.f99386a.m106301l()) {
            return;
        }
        m106027l5();
    }

    /* renamed from: n5 */
    public final void m106029n5(int direction, int year, ArrayList<Integer> dataList) {
        if (dataList == null || dataList.size() == 0) {
            return;
        }
        this.f99386a.m106308s(year, dataList);
        if (direction == -1) {
            m106025i5(year, dataList.get(dataList.size() - 1).intValue());
        } else if (direction == 1) {
            m106025i5(year, dataList.get(0).intValue());
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f99387b.getVisibility() == 0) {
            m106032s5(this.f99387b);
        } else {
            finish();
        }
    }

    /* renamed from: q5 */
    public final void m106031q5(View view) {
        this.f99399n.setAnimationListener(new AnimationAnimationListenerC25959e());
        view.setVisibility(0);
        view.startAnimation(this.f99399n);
    }

    private void initData() {
        m106027l5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C25727R.id.btnOk) {
            this.f99386a.m106306q((this.f99388c.getAdapter().mo106226a() - this.f99388c.getCurrentItem()) - 1, (this.f99389d.getAdapter().mo106226a() - this.f99389d.getCurrentItem()) - 1);
            m106032s5(this.f99387b);
        } else if (v11.getId() == C25727R.id.btnCancel) {
            m106032s5(this.f99387b);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.np_calendar);
        this.f99395j = new HandlerC25961g();
        this.f99398m = new HashMap();
        this.f99399n = AnimationUtils.loadAnimation(this, C25727R.anim.slide_in_bottom);
        this.f99400o = AnimationUtils.loadAnimation(this, C25727R.anim.slide_out_bottom);
        injectViews();
        Intent intent = getIntent();
        this.f99392g = intent.getStringExtra("npId");
        String stringExtra = intent.getStringExtra("title");
        this.f99393h = stringExtra;
        this.f99394i.setText(stringExtra);
        this.f99386a.setOnCellTouchListener(this);
        this.f99386a.setOnNoDataListener(this);
        this.f99386a.setOnYearMonthClickListener(this);
        this.f99390e.setOnClickListener(this);
        this.f99391f.setOnClickListener(this);
        this.f99388c.setTextSize(30);
        this.f99389d.setTextSize(30);
        this.f99388c.setLabel("年");
        this.f99389d.setLabel("月");
        this.f99388c.m106372p(this);
        this.f99397l = new C26017h(new ArrayList(), 2);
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

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent event) {
        return super.onTouchEvent(event);
    }

    @Override // com.fanzhou.scholarship.widget.CalendarView.InterfaceC26033c
    /* renamed from: q4 */
    public void mo106030q4(int year, int month) {
        m106025i5(year, month);
    }

    /* renamed from: s5 */
    public final void m106032s5(final View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        this.f99400o.setAnimationListener(new AnimationAnimationListenerC25960f(view));
        view.startAnimation(this.f99400o);
    }

    @Override // com.fanzhou.scholarship.widget.InterfaceC26048e
    /* renamed from: V2 */
    public void mo105968V2(WheelView wheel) {
    }
}
