package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.core.DefaultActivity;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.document.JourCatalogInfo;
import com.fanzhou.scholarship.widget.InterfaceC26048e;
import com.fanzhou.scholarship.widget.WheelView;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32307c;
import cw.C32308d;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import p1100xv.C41488a;
import p556ew.C32910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class JourYearActivity extends DefaultActivity {

    /* renamed from: b */
    public LinearLayout f99296b;

    /* renamed from: c */
    public TextView f99297c;

    /* renamed from: d */
    public ProgressBar f99298d;

    /* renamed from: e */
    public ArrayList<View> f99299e;

    /* renamed from: f */
    public C25945i f99300f;

    /* renamed from: g */
    public HandlerC25946j f99301g;

    /* renamed from: h */
    public WheelView f99302h;

    /* renamed from: i */
    public ViewPager f99303i;

    /* renamed from: j */
    public ArrayList<ImageView> f99304j;

    /* renamed from: k */
    public ArrayList<C26019j> f99305k;

    /* renamed from: l */
    public C26010a f99306l;

    /* renamed from: m */
    public ArrayList<JourCatalogInfo> f99307m;

    /* renamed from: o */
    public ArrayList<JourCatalogInfo> f99309o;

    /* renamed from: q */
    public MyPagerAdapter f99311q;

    /* renamed from: r */
    public View f99312r;

    /* renamed from: s */
    public GridView f99313s;

    /* renamed from: t */
    public GestureDetector f99314t;

    /* renamed from: a */
    public String f99295a = "http://";

    /* renamed from: n */
    public String f99308n = "";

    /* renamed from: p */
    public int f99310p = 12;

    /* renamed from: u */
    public boolean f99315u = true;

    /* renamed from: v */
    public boolean f99316v = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.JourYearActivity$a */
    public class C25937a extends GestureDetectorOnGestureListenerC26105k {
        public C25937a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            JourYearActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.JourYearActivity$b */
    public class C25938b implements InterfaceC26048e {
        public C25938b() {
        }

        @Override // com.fanzhou.scholarship.widget.InterfaceC26048e
        /* renamed from: X0 */
        public void mo105969X0(WheelView wheel) {
            JourYearActivity.this.f99301g.obtainMessage(9, JourYearActivity.this.f99295a + C32308d.f124801d + "/" + JourYearActivity.this.f99309o.get(wheel.getCurrentItem()).getUrl()).sendToTarget();
        }

        @Override // com.fanzhou.scholarship.widget.InterfaceC26048e
        /* renamed from: V2 */
        public void mo105968V2(WheelView wheel) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.JourYearActivity$c */
    public class C25939c implements ViewPager.OnPageChangeListener {
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int arg0) {
            for (int i11 = 0; i11 < JourYearActivity.this.f99304j.size(); i11++) {
                if (i11 == arg0) {
                    JourYearActivity.this.f99304j.get(i11).setImageResource(C25727R.drawable.guide_dot_white);
                } else {
                    JourYearActivity.this.f99304j.get(i11).setImageResource(C25727R.drawable.guide_dot_black);
                }
            }
            if (arg0 == 0) {
                JourYearActivity.this.f99315u = true;
            } else {
                JourYearActivity.this.f99315u = false;
            }
        }

        public C25939c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int arg0) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int arg0, float arg1, int arg2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.JourYearActivity$d */
    public class ViewOnTouchListenerC25940d implements View.OnTouchListener {
        public ViewOnTouchListenerC25940d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (!JourYearActivity.this.f99315u) {
                return false;
            }
            JourYearActivity.this.f99314t.onTouchEvent(event);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.JourYearActivity$e */
    public class C25941e implements AdapterView.OnItemClickListener {
        public C25941e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) throws UnsupportedEncodingException {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            JourYearActivity.this.m105966q5((JourCatalogInfo) parent.getItemAtPosition(position));
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.JourYearActivity$f */
    public class C25942f implements AdapterView.OnItemLongClickListener {
        public C25942f() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) throws UnsupportedEncodingException {
            JourYearActivity.this.m105966q5((JourCatalogInfo) parent.getItemAtPosition(position));
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.JourYearActivity$g */
    public class ViewOnClickListenerC25943g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f99323a;

        public ViewOnClickListenerC25943g(final int val$index) {
            this.f99323a = val$index;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            JourYearActivity.this.f99303i.setCurrentItem(this.f99323a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.JourYearActivity$h */
    public class ViewOnClickListenerC25944h implements View.OnClickListener {
        public ViewOnClickListenerC25944h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            JourYearActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.JourYearActivity$i */
    public class C25945i extends Thread {
        private String name;
        private String type;
        private String url;

        public C25945i(String url, String name, String type) {
            this.url = url;
            this.type = type;
            this.name = name;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            new ArrayList();
            ArrayList<JourCatalogInfo> arrayListM133818r = C32910b.m133818r(this.url);
            if (arrayListM133818r.size() <= 0) {
                JourYearActivity.this.f99301g.obtainMessage(3).sendToTarget();
            } else if (this.type.equals("catalog")) {
                JourYearActivity.this.f99301g.obtainMessage(2, arrayListM133818r).sendToTarget();
            } else {
                JourYearActivity.this.f99301g.obtainMessage(10, arrayListM133818r).sendToTarget();
            }
        }

        public C25945i(String url) {
            this.name = "";
            this.type = "";
            this.url = url;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.JourYearActivity$j */
    public class HandlerC25946j extends Handler {
        public static final int CATALOGNUMBER_DATA_READY = 5;
        public static final int CATALOGNUMBER_DATA_REST = 6;
        public static final int CATALOG_DATA_READY = 2;
        public static final int CATALOG_DATA_REST = 3;
        public static final int CATALOG_QIHAO_OK = 10;
        public static final int CATALOG_QIHAO_READER = 9;
        public static final int CATEGORY_DATA_READY = 0;
        public static final int CATEGORY_DATA_RESET = 1;
        public static final int COVER_READY = 4;
        public static final int DATA_MORE = 7;
        public static final int DATA_MORE_OK = 8;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25946j() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 9) {
                        if (i11 == 10) {
                            JourYearActivity.this.f99298d.setVisibility(8);
                            JourYearActivity jourYearActivity = JourYearActivity.this;
                            jourYearActivity.f99307m = (ArrayList) msg.obj;
                            jourYearActivity.m105965n5();
                        }
                    } else {
                        JourYearActivity.this.f99298d.setVisibility(0);
                        JourYearActivity.this.m105961h5((String) msg.obj);
                    }
                } else {
                    JourYearActivity.this.f99298d.setVisibility(0);
                    JourYearActivity.this.f99309o.clear();
                }
            } else {
                JourYearActivity.this.f99298d.setVisibility(8);
                JourYearActivity jourYearActivity2 = JourYearActivity.this;
                jourYearActivity2.f99309o = (ArrayList) msg.obj;
                jourYearActivity2.f99302h.setCyclic(false);
                JourYearActivity jourYearActivity3 = JourYearActivity.this;
                ArrayList<JourCatalogInfo> arrayList = jourYearActivity3.f99309o;
                jourYearActivity3.f99306l = new C26010a(arrayList, arrayList.size());
                JourYearActivity.this.f99302h.setAdapter(JourYearActivity.this.f99306l);
                JourYearActivity.this.f99302h.setCurrentItem(0);
                JourYearActivity.this.f99301g.obtainMessage(9, JourYearActivity.this.f99295a + C32308d.f124801d + "/" + JourYearActivity.this.f99309o.get(0).getUrl()).sendToTarget();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private void injectViews() {
        findViewById(C25727R.id.tv_left).setOnClickListener(new ViewOnClickListenerC25944h());
        this.f99297c = (TextView) findViewById(C25727R.id.tvTitle);
        this.f99298d = (ProgressBar) findViewById(C25727R.id.pbCateWait);
        this.f99303i = (ViewPager) findViewById(C25727R.id.catapage);
        this.f99296b = (LinearLayout) findViewById(C25727R.id.llIndicators);
    }

    /* renamed from: h5 */
    public final void m105961h5(String url) {
        C25945i c25945i = new C25945i(url);
        this.f99300f = c25945i;
        c25945i.start();
    }

    /* renamed from: i5 */
    public final void m105962i5(String url, String name, String type) {
        C25945i c25945i = new C25945i(url, name, type);
        this.f99300f = c25945i;
        c25945i.start();
    }

    /* renamed from: j5 */
    public void m105963j5() {
        this.f99304j.clear();
        this.f99296b.removeAllViews();
        for (int i11 = 0; i11 < this.f99299e.size(); i11++) {
            ImageView imageView = new ImageView(this);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(30, 20));
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setVisibility(0);
            this.f99304j.add(imageView);
            this.f99296b.addView(imageView);
            if (i11 == 0) {
                imageView.setImageResource(C25727R.drawable.guide_dot_white);
            } else {
                imageView.setImageResource(C25727R.drawable.guide_dot_black);
            }
            imageView.setOnClickListener(new ViewOnClickListenerC25943g(i11));
        }
        if (this.f99296b.getChildCount() > 0) {
            this.f99296b.setVisibility(0);
        } else {
            this.f99296b.setVisibility(8);
        }
    }

    /* renamed from: l5 */
    public void m105964l5() {
        ArrayList arrayList;
        this.f99299e.clear();
        this.f99305k.clear();
        int i11 = 0;
        while (i11 < this.f99307m.size()) {
            if (this.f99310p + i11 < this.f99307m.size()) {
                arrayList = new ArrayList(this.f99307m.subList(i11, this.f99310p + i11));
            } else {
                ArrayList<JourCatalogInfo> arrayList2 = this.f99307m;
                arrayList = new ArrayList(arrayList2.subList(i11, arrayList2.size()));
            }
            GridView gridView = this.f99313s;
            if (gridView != null) {
                gridView.removeAllViewsInLayout();
            }
            View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.hotbook_page_item, (ViewGroup) null);
            this.f99312r = viewInflate;
            this.f99313s = (GridView) viewInflate.findViewById(C25727R.id.gvHotBooks);
            C26019j c26019j = new C26019j(this, arrayList, C25727R.layout.magezine_qihao_item);
            this.f99313s.setAdapter((ListAdapter) c26019j);
            this.f99313s.setOnItemClickListener(new C25941e());
            this.f99313s.setOnItemLongClickListener(new C25942f());
            this.f99305k.add(c26019j);
            this.f99299e.add(this.f99312r);
            i11 += this.f99310p;
        }
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent event) {
        if (this.f99315u) {
            this.f99314t.onTouchEvent(event);
        }
        return super.onTouchEvent(event);
    }

    /* renamed from: s5 */
    public void m105967s5(String url, String name) {
        this.f99301g.obtainMessage(3).sendToTarget();
        m105962i5(url, name, "catalog");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: n5 */
    public void m105965n5() throws Resources.NotFoundException {
        m105964l5();
        m105963j5();
        MyPagerAdapter myPagerAdapter = new MyPagerAdapter(this.f99299e);
        this.f99311q = myPagerAdapter;
        this.f99303i.setAdapter(myPagerAdapter);
        this.f99311q.notifyDataSetChanged();
        Iterator<C26019j> it = this.f99305k.iterator();
        while (it.hasNext()) {
            it.next().notifyDataSetChanged();
        }
        this.f99303i.setCurrentItem(0);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
        super.onBackPressed();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.jour_catalog);
        injectViews();
        this.f99309o = new ArrayList<>();
        this.f99307m = new ArrayList<>();
        this.f99299e = new ArrayList<>();
        this.f99305k = new ArrayList<>();
        this.f99304j = new ArrayList<>();
        this.f99302h = (WheelView) findViewById(C25727R.id.city);
        this.f99301g = new HandlerC25946j();
        this.f99314t = new GestureDetector(this, new C25937a(this));
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("magid");
        String stringExtra2 = intent.getStringExtra("title");
        this.f99316v = intent.getBooleanExtra("language_chinese", true);
        String str = String.format(C32308d.f124778J, stringExtra);
        if (!str.equals("")) {
            m105967s5(str, stringExtra2);
            this.f99297c.setText(stringExtra2);
        }
        this.f99302h.m106372p(new C25938b());
        this.f99303i.setOnPageChangeListener(new C25939c());
        this.f99303i.setCurrentItem(0);
        this.f99303i.setOnTouchListener(new ViewOnTouchListenerC25940d());
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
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

    /* renamed from: q5 */
    public void m105966q5(JourCatalogInfo jourCatalogInfo) throws UnsupportedEncodingException {
        String str;
        String strReplace = jourCatalogInfo.getUrl().replace("&Pages=1", "");
        if (this.f99316v) {
            str = this.f99295a + C32308d.f124801d + "/" + strReplace + "&unitid=" + C32307c.m131657h().m131666j() + "&Pages=";
        } else {
            String strM167905e = C41488a.m167905e(strReplace, "jourid", "");
            String strM167905e2 = C41488a.m167905e(strReplace, "year", "");
            String name = jourCatalogInfo.getName();
            try {
                name = URLEncoder.encode(name, "utf-8");
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
            str = String.format(C32308d.f124783O, strM167905e, strM167905e2, name);
        }
        Intent intent = new Intent(this, (Class<?>) SearchJournalCategoryActivity.class);
        intent.putExtra("isBackToResource", false);
        intent.putExtra("url", str);
        intent.putExtra("title", ((Object) this.f99297c.getText()) + " > " + jourCatalogInfo.getName());
        intent.putExtra("language_chinese", this.f99316v);
        startActivity(intent);
    }
}
