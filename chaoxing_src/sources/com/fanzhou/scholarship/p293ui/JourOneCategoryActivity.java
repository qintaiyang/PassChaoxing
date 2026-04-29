package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.document.JourCategoryInfo;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32308d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p556ew.C32910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class JourOneCategoryActivity extends DefaultActivity implements AbsListView.OnScrollListener, View.OnClickListener {

    /* renamed from: a */
    public GestureRelativeLayout f99239a;

    /* renamed from: b */
    public TextView f99240b;

    /* renamed from: c */
    public TextView f99241c;

    /* renamed from: d */
    public ListView f99242d;

    /* renamed from: e */
    public View f99243e;

    /* renamed from: f */
    public View f99244f;

    /* renamed from: g */
    public RelativeLayout f99245g;

    /* renamed from: h */
    public Button f99246h;

    /* renamed from: i */
    public C26018i f99247i;

    /* renamed from: j */
    public List<Map<String, Object>> f99248j;

    /* renamed from: k */
    public C25930d f99249k;

    /* renamed from: l */
    public HandlerC25931e f99250l;

    /* renamed from: m */
    public String f99251m;

    /* renamed from: n */
    public String f99252n;

    /* renamed from: r */
    public GestureDetector f99256r;

    /* renamed from: o */
    public int f99253o = 0;

    /* renamed from: p */
    public int f99254p = 1;

    /* renamed from: q */
    public boolean f99255q = false;

    /* renamed from: s */
    public boolean f99257s = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.JourOneCategoryActivity$a */
    public class C25927a extends GestureDetectorOnGestureListenerC26105k {
        public C25927a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            JourOneCategoryActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.JourOneCategoryActivity$b */
    public class ViewOnClickListenerC25928b implements View.OnClickListener {
        public ViewOnClickListenerC25928b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            JourOneCategoryActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.JourOneCategoryActivity$c */
    public class C25929c implements AdapterView.OnItemClickListener {
        public C25929c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (position >= JourOneCategoryActivity.this.f99248j.size()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            JourCategoryInfo jourCategoryInfo = (JourCategoryInfo) ((Map) JourOneCategoryActivity.this.f99248j.get(position)).get("categoryInfo");
            Intent intent = new Intent(JourOneCategoryActivity.this, (Class<?>) JourOneCategoryInfoActivity.class);
            intent.putExtra("jourCateInfo", jourCategoryInfo);
            intent.putExtra("language_chinese", JourOneCategoryActivity.this.f99257s);
            JourOneCategoryActivity.this.startActivity(intent);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.JourOneCategoryActivity$d */
    public class C25930d extends Thread {
        private boolean finished = false;
        private boolean more;

        public C25930d(boolean more) {
            this.more = more;
        }

        public boolean isFinished() {
            return this.finished;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (!this.more) {
                JourOneCategoryActivity.this.f99250l.obtainMessage(1).sendToTarget();
            }
            ArrayList arrayList = new ArrayList();
            JourOneCategoryActivity.this.f99253o = C32910b.m133820t(JourOneCategoryActivity.this.f99257s ? String.format(C32308d.f124774F, JourOneCategoryActivity.this.f99251m, Integer.valueOf(JourOneCategoryActivity.this.f99254p)) : String.format(C32308d.f124775G, JourOneCategoryActivity.this.f99251m, Integer.valueOf(JourOneCategoryActivity.this.f99254p)), arrayList);
            if (this.finished) {
                return;
            }
            if (this.more) {
                JourOneCategoryActivity.this.f99250l.obtainMessage(3, arrayList).sendToTarget();
            } else {
                JourOneCategoryActivity.this.f99250l.obtainMessage(0, arrayList).sendToTarget();
            }
        }

        public void setFinished(boolean finished) {
            this.finished = finished;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.JourOneCategoryActivity$e */
    public class HandlerC25931e extends Handler {
        public static final int CATEGORY_DATA_READY = 0;
        public static final int CATEGORY_DATA_RESET = 1;
        public static final int DATA_MORE = 2;
        public static final int DATA_MORE_OK = 3;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25931e() {
        }

        private void add2CategoryList(List<Map<String, Object>> tempList) {
            if (tempList != null) {
                JourOneCategoryActivity.this.f99248j.addAll(tempList);
                tempList.clear();
            }
            JourOneCategoryActivity.this.f99245g.setVisibility(8);
            if (JourOneCategoryActivity.this.f99253o <= JourOneCategoryActivity.this.f99248j.size()) {
                JourOneCategoryActivity.this.f99242d.removeFooterView(JourOneCategoryActivity.this.f99244f);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 == 3) {
                            add2CategoryList((List) msg.obj);
                            JourOneCategoryActivity.this.f99247i.notifyDataSetChanged();
                            JourOneCategoryActivity.this.f99255q = false;
                        }
                    } else if (JourOneCategoryActivity.this.f99248j.size() < JourOneCategoryActivity.this.f99253o) {
                        JourOneCategoryActivity.m105923c5(JourOneCategoryActivity.this);
                        JourOneCategoryActivity.this.m105931n5(true);
                    }
                } else {
                    JourOneCategoryActivity.this.f99243e.setVisibility(0);
                    JourOneCategoryActivity.this.f99248j.clear();
                    JourOneCategoryActivity.this.f99247i.notifyDataSetChanged();
                }
            } else {
                JourOneCategoryActivity.this.f99243e.setVisibility(8);
                add2CategoryList((List) msg.obj);
                JourOneCategoryActivity.this.f99247i.notifyDataSetChanged();
                if (JourOneCategoryActivity.this.f99253o == 0) {
                    C6518a.m23605j(JourOneCategoryActivity.this, C25727R.string.no_resource).m23623s();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (totalItemCount <= 1 || totalItemCount != firstVisibleItem + visibleItemCount || this.f99255q) {
            return;
        }
        this.f99255q = true;
        this.f99244f.setVisibility(0);
        this.f99245g.setVisibility(0);
        this.f99242d.setFooterDividersEnabled(true);
        this.f99250l.obtainMessage(2).sendToTarget();
    }

    /* renamed from: c5 */
    public static /* synthetic */ int m105923c5(JourOneCategoryActivity jourOneCategoryActivity) {
        int i11 = jourOneCategoryActivity.f99254p;
        jourOneCategoryActivity.f99254p = i11 + 1;
        return i11;
    }

    private void injectViews() {
        this.f99239a = (GestureRelativeLayout) findViewById(C25727R.id.grlContainer);
        findViewById(C25727R.id.tv_left).setOnClickListener(new ViewOnClickListenerC25928b());
        this.f99240b = (TextView) findViewById(C25727R.id.tvTitle);
        TextView textView = (TextView) findViewById(C25727R.id.tvLanguage);
        this.f99241c = textView;
        textView.setVisibility(0);
        this.f99242d = (ListView) findViewById(C25727R.id.lvContent);
        this.f99243e = findViewById(C25727R.id.pbWait);
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        this.f99244f = viewInflate;
        this.f99245g = (RelativeLayout) viewInflate.findViewById(C25727R.id.rlWaitMore);
        this.f99246h = (Button) this.f99244f.findViewById(C25727R.id.btnMore);
        this.f99242d.addFooterView(this.f99244f);
        this.f99246h.setVisibility(8);
        this.f99245g.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public void m105931n5(boolean more) {
        C25930d c25930d = this.f99249k;
        if (c25930d != null) {
            c25930d.setFinished(true);
        }
        C25930d c25930d2 = new C25930d(more);
        this.f99249k = c25930d2;
        c25930d2.start();
    }

    /* renamed from: q5 */
    public final void m105932q5() {
        boolean z11 = this.f99257s;
        this.f99257s = !z11;
        if (z11) {
            this.f99241c.setText("语言/外文");
        } else {
            this.f99241c.setText("语言/中文");
        }
        this.f99254p = 1;
        this.f99255q = false;
        if (this.f99245g.getVisibility() == 0) {
            this.f99245g.setVisibility(8);
        }
        m105931n5(false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C25727R.id.tvLanguage) {
            if (this.f99257s) {
                m105932q5();
            } else {
                m105932q5();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.channel_category);
        injectViews();
        this.f99250l = new HandlerC25931e();
        this.f99248j = new ArrayList();
        C26018i c26018i = new C26018i(this, this.f99248j);
        this.f99247i = c26018i;
        this.f99242d.setAdapter((ListAdapter) c26018i);
        this.f99242d.setOnScrollListener(this);
        this.f99242d.setOnItemClickListener(new C25929c());
        this.f99241c.setOnClickListener(this);
        GestureDetector gestureDetector = new GestureDetector(this, new C25927a(this));
        this.f99256r = gestureDetector;
        this.f99239a.setGestureDetector(gestureDetector);
        this.f99251m = getIntent().getStringExtra("cId");
        String stringExtra = getIntent().getStringExtra("title");
        this.f99252n = stringExtra;
        this.f99240b.setText(stringExtra);
        m105931n5(false);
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

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
