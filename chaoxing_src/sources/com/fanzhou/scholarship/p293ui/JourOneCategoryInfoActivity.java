package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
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
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.scholarship.document.JourCategoryInfo;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32307c;
import cw.C32308d;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import p1135yv.InterfaceC41779f;
import p556ew.C32910b;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class JourOneCategoryInfoActivity extends DefaultActivity implements AbsListView.OnScrollListener, View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: B */
    public GestureDetector f99262B;

    /* renamed from: D */
    public C25836a f99264D;

    /* renamed from: a */
    public GestureRelativeLayout f99265a;

    /* renamed from: b */
    public ListView f99266b;

    /* renamed from: c */
    public TextView f99267c;

    /* renamed from: d */
    public TextView f99268d;

    /* renamed from: e */
    public TextView f99269e;

    /* renamed from: f */
    public TextView f99270f;

    /* renamed from: g */
    public RelativeLayout f99271g;

    /* renamed from: h */
    public Button f99272h;

    /* renamed from: i */
    public ImageView f99273i;

    /* renamed from: j */
    public ArrayList<Map<String, Object>> f99274j;

    /* renamed from: k */
    public View f99275k;

    /* renamed from: l */
    public HandlerC25936e f99276l;

    /* renamed from: m */
    public JourCategoryInfo f99277m;

    /* renamed from: n */
    public View f99278n;

    /* renamed from: o */
    public View f99279o;

    /* renamed from: p */
    public TextView f99280p;

    /* renamed from: q */
    public TextView f99281q;

    /* renamed from: r */
    public Button f99282r;

    /* renamed from: s */
    public RelativeLayout f99283s;

    /* renamed from: t */
    public C26022m f99284t;

    /* renamed from: u */
    public String f99285u;

    /* renamed from: v */
    public String f99286v;

    /* renamed from: w */
    public String f99287w;

    /* renamed from: x */
    public int f99288x = 8;

    /* renamed from: y */
    public boolean f99289y = false;

    /* renamed from: z */
    public int f99290z = 1;

    /* renamed from: A */
    public int f99261A = 0;

    /* renamed from: C */
    public boolean f99263C = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.JourOneCategoryInfoActivity$a */
    public class C25932a extends GestureDetectorOnGestureListenerC26105k {
        public C25932a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            JourOneCategoryInfoActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.JourOneCategoryInfoActivity$b */
    public class C25933b implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ String f99292a;

        public C25933b(final String val$path) {
            this.f99292a = val$path;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) throws Throwable {
            if (loadedImage == null) {
                return;
            }
            JourOneCategoryInfoActivity.this.f99273i.setImageBitmap(loadedImage);
            C26119y.m106937n0(loadedImage, this.f99292a, 100);
        }

        @Override // p1135yv.InterfaceC41779f
        public void onCancelled(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onStarted(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onFailed(String imageUri, View view, LoadingException loadingException) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.JourOneCategoryInfoActivity$c */
    public class ViewOnClickListenerC25934c implements View.OnClickListener {
        public ViewOnClickListenerC25934c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            JourOneCategoryInfoActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.JourOneCategoryInfoActivity$d */
    public class C25935d extends Thread {
        private boolean more;

        public C25935d(boolean more) {
            this.more = more;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (!this.more) {
                JourOneCategoryInfoActivity.this.f99276l.obtainMessage(1).sendToTarget();
            }
            String str = JourOneCategoryInfoActivity.this.f99263C ? String.format(C32308d.f124776H, JourOneCategoryInfoActivity.this.f99285u, Integer.valueOf(JourOneCategoryInfoActivity.this.f99290z), Integer.valueOf(C32307c.m131657h().m131666j())) : String.format(C32308d.f124777I, JourOneCategoryInfoActivity.this.f99285u, Integer.valueOf(JourOneCategoryInfoActivity.this.f99290z));
            ArrayList arrayList = new ArrayList();
            JourOneCategoryInfoActivity.this.f99261A = C32910b.m133795L(str, arrayList);
            if (this.more) {
                JourOneCategoryInfoActivity.this.f99276l.obtainMessage(4, arrayList).sendToTarget();
            } else {
                JourOneCategoryInfoActivity.this.f99276l.obtainMessage(2, arrayList).sendToTarget();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.JourOneCategoryInfoActivity$e */
    public class HandlerC25936e extends Handler {
        public static final int DATA_READY = 2;
        public static final int DATA_RESET = 1;
        public static final int MORE_DATA = 3;
        public static final int MORE_DATA_READY = 4;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25936e() {
        }

        private void addData(ArrayList<Map<String, Object>> tempList) {
            if (tempList.size() > 0) {
                JourOneCategoryInfoActivity.this.f99274j.addAll(tempList);
                tempList.clear();
            }
            JourOneCategoryInfoActivity.this.f99283s.setVisibility(8);
            JourOneCategoryInfoActivity jourOneCategoryInfoActivity = JourOneCategoryInfoActivity.this;
            if (jourOneCategoryInfoActivity.f99261A <= jourOneCategoryInfoActivity.f99274j.size()) {
                JourOneCategoryInfoActivity.this.f99266b.removeFooterView(JourOneCategoryInfoActivity.this.f99278n);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 == 4) {
                            addData((ArrayList) msg.obj);
                            JourOneCategoryInfoActivity.this.f99284t.notifyDataSetChanged();
                            JourOneCategoryInfoActivity.this.f99289y = false;
                        }
                    } else {
                        int size = JourOneCategoryInfoActivity.this.f99274j.size();
                        JourOneCategoryInfoActivity jourOneCategoryInfoActivity = JourOneCategoryInfoActivity.this;
                        if (size < jourOneCategoryInfoActivity.f99261A) {
                            JourOneCategoryInfoActivity.m105942f5(jourOneCategoryInfoActivity);
                            JourOneCategoryInfoActivity.this.m105948n5(true);
                        }
                    }
                } else {
                    JourOneCategoryInfoActivity.this.f99275k.setVisibility(8);
                    addData((ArrayList) msg.obj);
                    if (JourOneCategoryInfoActivity.this.f99274j.size() > 0) {
                        JourOneCategoryInfoActivity.this.f99271g.setVisibility(0);
                        SearchResultInfo searchResultInfo = (SearchResultInfo) ((Map) JourOneCategoryInfoActivity.this.f99274j.get(0)).get("resultInfo");
                        JourOneCategoryInfoActivity.this.f99270f.setText(searchResultInfo.getYear() + C3734b.f7400h + searchResultInfo.getQiHao() + "   刊内文章");
                    }
                    JourOneCategoryInfoActivity.this.f99284t.notifyDataSetChanged();
                    JourOneCategoryInfoActivity jourOneCategoryInfoActivity2 = JourOneCategoryInfoActivity.this;
                    if (jourOneCategoryInfoActivity2.f99261A == 0) {
                        C6518a.m23605j(jourOneCategoryInfoActivity2, C25727R.string.no_resource).m23623s();
                    }
                }
            } else {
                JourOneCategoryInfoActivity.this.f99275k.setVisibility(0);
                JourOneCategoryInfoActivity.this.f99274j.clear();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (totalItemCount <= 2 || totalItemCount != firstVisibleItem + visibleItemCount || this.f99289y) {
            return;
        }
        this.f99289y = true;
        this.f99278n.setVisibility(0);
        this.f99283s.setVisibility(0);
        this.f99266b.setFooterDividersEnabled(true);
        this.f99276l.obtainMessage(3).sendToTarget();
    }

    /* renamed from: f5 */
    public static /* synthetic */ int m105942f5(JourOneCategoryInfoActivity jourOneCategoryInfoActivity) {
        int i11 = jourOneCategoryInfoActivity.f99290z;
        jourOneCategoryInfoActivity.f99290z = i11 + 1;
        return i11;
    }

    public void injectViews() {
        this.f99265a = (GestureRelativeLayout) findViewById(C25727R.id.grlContainer);
        findViewById(C25727R.id.tv_left).setOnClickListener(new ViewOnClickListenerC25934c());
        this.f99280p = (TextView) findViewById(C25727R.id.tvTitle);
        this.f99266b = (ListView) findViewById(C25727R.id.lvContent);
        this.f99275k = findViewById(C25727R.id.pbWait);
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.jour_content_head, (ViewGroup) null);
        this.f99279o = viewInflate;
        this.f99267c = (TextView) viewInflate.findViewById(C25727R.id.jcName);
        this.f99268d = (TextView) this.f99279o.findViewById(C25727R.id.jcIssn);
        this.f99269e = (TextView) this.f99279o.findViewById(C25727R.id.jcPublishDate);
        this.f99273i = (ImageView) this.f99279o.findViewById(C25727R.id.jourCover);
        this.f99272h = (Button) this.f99279o.findViewById(C25727R.id.jcButton);
        this.f99270f = (TextView) this.f99279o.findViewById(C25727R.id.jcqihao);
        this.f99271g = (RelativeLayout) this.f99279o.findViewById(C25727R.id.view1);
        this.f99266b.addHeaderView(this.f99279o);
        View viewInflate2 = LayoutInflater.from(this).inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        this.f99278n = viewInflate2;
        this.f99283s = (RelativeLayout) viewInflate2.findViewById(C25727R.id.rlWaitMore);
        this.f99282r = (Button) this.f99278n.findViewById(C25727R.id.btnMore);
        this.f99266b.addFooterView(this.f99278n);
        this.f99282r.setVisibility(8);
        this.f99283s.setVisibility(8);
    }

    /* renamed from: n5 */
    public void m105948n5(boolean more) {
        new C25935d(more).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x009e  */
    /* renamed from: q5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m105949q5(JourCategoryInfo jourCateInfo2) {
        Bitmap bitmapM105608m;
        this.f99285u = this.f99277m.getMagid();
        String magname = this.f99277m.getMagname();
        this.f99286v = magname;
        this.f99280p.setText(magname);
        this.f99267c.setText("刊名：" + this.f99286v);
        this.f99268d.setText("ISSN：" + this.f99277m.getIssn());
        this.f99269e.setText("出版周期：" + this.f99277m.getPeriod());
        this.f99287w = this.f99277m.getImgLink();
        if (C6782k.m24737l(this.f99285u)) {
            return;
        }
        String strM4701j = C3030c.m4701j(this.f99285u);
        if (!C26117w.m106865q(strM4701j)) {
            File file = new File(strM4701j);
            bitmapM105608m = file.exists() ? this.f99264D.m105608m(Uri.fromFile(file).toString()) : null;
        }
        if (bitmapM105608m != null) {
            this.f99273i.setImageBitmap(bitmapM105608m);
        } else {
            this.f99264D.m105607l(this.f99287w, new C25933b(strM4701j));
        }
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
    public void onClick(View arg0) {
        NBSActionInstrumentation.onClickEventEnter(arg0);
        if (arg0.getId() == C25727R.id.jcButton) {
            Intent intent = new Intent(this, (Class<?>) JourYearActivity.class);
            intent.putExtra("magid", this.f99285u);
            intent.putExtra("title", this.f99286v);
            intent.putExtra("language_chinese", this.f99263C);
            startActivity(intent);
        } else if (arg0.equals(this.f99281q)) {
            C32307c.m131657h().m131662e(this.f99285u, this.f99286v, ResourceChannelActivity.f99468T);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.channel_category);
        this.f99264D = C25836a.m105597h();
        injectViews();
        this.f99276l = new HandlerC25936e();
        this.f99274j = new ArrayList<>();
        this.f99277m = new JourCategoryInfo();
        C26022m c26022m = new C26022m(this, this.f99274j, C25727R.layout.search_results_journal_list_item);
        this.f99284t = c26022m;
        c26022m.m106261k(this.f99288x);
        this.f99266b.setAdapter((ListAdapter) this.f99284t);
        this.f99266b.setOnItemClickListener(this);
        this.f99266b.setOnScrollListener(this);
        this.f99272h.setOnClickListener(this);
        GestureDetector gestureDetector = new GestureDetector(this, new C25932a(this));
        this.f99262B = gestureDetector;
        this.f99265a.setGestureDetector(gestureDetector);
        this.f99277m = (JourCategoryInfo) getIntent().getParcelableExtra("jourCateInfo");
        this.f99263C = getIntent().getBooleanExtra("language_chinese", true);
        m105949q5(this.f99277m);
        m105948n5(false);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
        NBSActionInstrumentation.onItemClickEnter(arg1, arg2);
        if (arg2 == 0) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        ArrayList<Map<String, Object>> arrayList = this.f99274j;
        if (arrayList != null) {
            if (arg2 > arrayList.size()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            SearchResultInfo searchResultInfo = (SearchResultInfo) this.f99274j.get(arg2 - 1).get("resultInfo");
            String from = searchResultInfo.getFrom();
            Intent intent = new Intent(this, (Class<?>) JournalDetailActivity.class);
            intent.putExtra("searchResultInfo", searchResultInfo);
            intent.putExtra(C40304w.f146842v, from);
            intent.putExtra(JournalDetailActivity.f99328c, this.f99263C);
            startActivity(intent);
        }
        NBSActionInstrumentation.onItemClickExit();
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
