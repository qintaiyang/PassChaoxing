package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ExpandableListView;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.DefaultActivity;
import com.fanzhou.C25727R;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32308d;
import java.util.ArrayList;
import java.util.List;
import p556ew.C32910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BookNationwideCollected extends DefaultActivity {

    /* renamed from: l */
    public static String f99167l = C32308d.f124832s0;

    /* renamed from: m */
    public static final int f99168m = 1;

    /* renamed from: n */
    public static final int f99169n = 2;

    /* renamed from: a */
    public String f99170a;

    /* renamed from: b */
    public TextView f99171b;

    /* renamed from: c */
    public Button f99172c;

    /* renamed from: d */
    public ExpandableListView f99173d;

    /* renamed from: e */
    public View f99174e;

    /* renamed from: f */
    public ArrayList<String> f99175f;

    /* renamed from: g */
    public ArrayList<List<String>> f99176g;

    /* renamed from: h */
    public C26011b f99177h;

    /* renamed from: i */
    public C25917d f99178i;

    /* renamed from: j */
    public GestureDetector f99179j;

    /* renamed from: k */
    public Handler f99180k = new HandlerC25914a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.BookNationwideCollected$a */
    public class HandlerC25914a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25914a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 == 2) {
                    BookNationwideCollected.this.f99174e.setVisibility(8);
                    int i12 = msg.arg1;
                    if (i12 == 1 && msg.arg2 == 1) {
                        BookNationwideCollected.this.m105873e5((ArrayList) msg.obj);
                    } else if (i12 == 2 && msg.arg2 == 2) {
                        BookNationwideCollected.this.m105872c5((ArrayList) msg.obj);
                    }
                    BookNationwideCollected.this.f99177h.notifyDataSetChanged();
                }
            } else {
                BookNationwideCollected.this.f99174e.setVisibility(0);
                BookNationwideCollected.this.f99177h.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.BookNationwideCollected$b */
    public class C25915b extends GestureDetectorOnGestureListenerC26105k {
        public C25915b(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            BookNationwideCollected.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.BookNationwideCollected$c */
    public class ViewOnClickListenerC25916c implements View.OnClickListener {
        public ViewOnClickListenerC25916c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BookNationwideCollected.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.BookNationwideCollected$d */
    public class C25917d extends Thread {
        public C25917d() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            BookNationwideCollected.this.f99180k.obtainMessage(1).sendToTarget();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            C32910b.m133793J(arrayList, arrayList2, BookNationwideCollected.f99167l + BookNationwideCollected.this.f99170a);
            C6335d.m22919d().mo22909i("Book", "groupList.size()=" + arrayList.size() + " , childList.size()=" + arrayList2.size());
            BookNationwideCollected.this.f99180k.obtainMessage(2, 1, 1, arrayList).sendToTarget();
            BookNationwideCollected.this.f99180k.obtainMessage(2, 2, 2, arrayList2).sendToTarget();
        }
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C25727R.id.tvTitle);
        this.f99171b = textView;
        textView.setText("全国馆藏");
        Button button = (Button) findViewById(C25727R.id.btnBack);
        this.f99172c = button;
        button.setOnClickListener(new ViewOnClickListenerC25916c());
        this.f99173d = (ExpandableListView) findViewById(C25727R.id.exlvProvince);
        this.f99174e = findViewById(C25727R.id.pbWait);
    }

    /* renamed from: f5 */
    public final void m105874f5() {
        C25917d c25917d = new C25917d();
        this.f99178i = c25917d;
        c25917d.start();
    }

    /* renamed from: c5 */
    public final void m105872c5(ArrayList<List<String>> tempChild) {
        if (tempChild.size() > 0) {
            this.f99176g.addAll(tempChild);
            tempChild.clear();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        NBSGestureInstrument.dispatchTouchEvent(ev2);
        if (this.f99179j.onTouchEvent(ev2)) {
            return true;
        }
        return super.dispatchTouchEvent(ev2);
    }

    /* renamed from: e5 */
    public final void m105873e5(ArrayList<String> tempGroup) {
        if (tempGroup.size() > 0) {
            this.f99175f.addAll(tempGroup);
            tempGroup.clear();
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
        super.onBackPressed();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.book_detail_collected);
        initView();
        this.f99170a = getIntent().getStringExtra("dxNumber");
        this.f99179j = new GestureDetector(this, new C25915b(this));
        this.f99175f = new ArrayList<>();
        this.f99176g = new ArrayList<>();
        C26011b c26011b = new C26011b(this, this.f99175f, this.f99176g);
        this.f99177h = c26011b;
        this.f99173d.setAdapter(c26011b);
        m105874f5();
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
}
