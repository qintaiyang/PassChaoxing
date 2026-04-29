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
import com.bumptech.glide.disklrucache.C5406b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.core.DefaultActivity;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.document.CateInfo;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lt.C37562f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p556ew.C32910b;
import p694jt.C35202d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CategoryActivity extends DefaultActivity implements AdapterView.OnItemClickListener, AbsListView.OnScrollListener {

    /* renamed from: b */
    public GestureRelativeLayout f99217b;

    /* renamed from: c */
    public TextView f99218c;

    /* renamed from: d */
    public ListView f99219d;

    /* renamed from: e */
    public View f99220e;

    /* renamed from: f */
    public List<CateInfo> f99221f;

    /* renamed from: g */
    public String f99222g;

    /* renamed from: h */
    public String f99223h;

    /* renamed from: i */
    public String f99224i;

    /* renamed from: j */
    public HandlerC25925c f99225j;

    /* renamed from: k */
    public C26014e f99226k;

    /* renamed from: l */
    public GestureDetector f99227l;

    /* renamed from: m */
    public C25926d f99228m;

    /* renamed from: n */
    public View f99229n;

    /* renamed from: o */
    public RelativeLayout f99230o;

    /* renamed from: p */
    public Button f99231p;

    /* renamed from: a */
    public String f99216a = CategoryActivity.class.getSimpleName();

    /* renamed from: q */
    public int f99232q = 1;

    /* renamed from: r */
    public int f99233r = 0;

    /* renamed from: s */
    public boolean f99234s = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.CategoryActivity$a */
    public class C25923a extends GestureDetectorOnGestureListenerC26105k {
        public C25923a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            CategoryActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.CategoryActivity$b */
    public class ViewOnClickListenerC25924b implements View.OnClickListener {
        public ViewOnClickListenerC25924b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CategoryActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.CategoryActivity$c */
    public class HandlerC25925c extends Handler {
        private static final int MORE_NEWSPAPER_READY = 4;
        private static final int NEWSPAPER_READY = 3;
        private static final int URL_READY = 0;
        private static final int URL_RESET = 1;
        private static final int VIDEO_READY = 2;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25925c() {
        }

        private void addData(List<CateInfo> tempList) {
            if (tempList != null) {
                CategoryActivity.this.f99221f.addAll(tempList);
                tempList.clear();
            }
        }

        private void addNewspaperData(List<CateInfo> npList) {
            if (npList != null) {
                CategoryActivity.this.f99221f.addAll(npList);
            }
        }

        private void addVideoData(ArrayList<C35202d> videoList) {
            if (videoList != null) {
                Iterator<C35202d> it = videoList.iterator();
                while (it.hasNext()) {
                    C35202d next = it.next();
                    CateInfo cateInfo = new CateInfo();
                    cateInfo.setcId(next.m140009b());
                    cateInfo.setName(next.m140010c());
                    CategoryActivity.this.f99221f.add(cateInfo);
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 4) {
                                CategoryActivity.this.f99230o.setVisibility(8);
                                addNewspaperData((List) msg.obj);
                                if (CategoryActivity.this.f99233r <= CategoryActivity.this.f99221f.size()) {
                                    CategoryActivity.this.f99219d.removeFooterView(CategoryActivity.this.f99229n);
                                }
                                CategoryActivity.this.f99226k.notifyDataSetChanged();
                                CategoryActivity.this.f99234s = false;
                            }
                        } else {
                            CategoryActivity.this.f99220e.setVisibility(8);
                            addNewspaperData((List) msg.obj);
                            CategoryActivity.this.f99226k.notifyDataSetChanged();
                        }
                    } else {
                        CategoryActivity.this.f99220e.setVisibility(8);
                        addVideoData((ArrayList) msg.obj);
                        CategoryActivity.this.f99226k.notifyDataSetChanged();
                    }
                } else {
                    CategoryActivity.this.f99220e.setVisibility(0);
                    CategoryActivity.this.f99221f.clear();
                    CategoryActivity.this.f99226k.notifyDataSetChanged();
                }
            } else {
                CategoryActivity.this.f99220e.setVisibility(8);
                addData((List) msg.obj);
                CategoryActivity.this.f99226k.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.CategoryActivity$d */
    public class C25926d extends Thread {
        private boolean more;

        public C25926d(boolean more) {
            this.more = more;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (!this.more) {
                CategoryActivity.this.f99225j.obtainMessage(1).sendToTarget();
            }
            if (CategoryActivity.this.f99223h == "video" || CategoryActivity.this.f99223h.equals("video")) {
                CategoryActivity categoryActivity = CategoryActivity.this;
                CategoryActivity.this.f99225j.obtainMessage(2, categoryActivity.m105912n5(categoryActivity.f99224i)).sendToTarget();
                return;
            }
            if (CategoryActivity.this.f99223h != "newspaper" && !CategoryActivity.this.f99223h.equals("newspaper")) {
                CategoryActivity.this.f99225j.obtainMessage(0, (CategoryActivity.this.f99223h == C6606a.f20459a || CategoryActivity.this.f99223h.equals(C6606a.f20459a)) ? C32910b.m133806f(CategoryActivity.this.f99224i) : (CategoryActivity.this.f99223h == C5406b.f15673o || CategoryActivity.this.f99223h.equals(C5406b.f15673o)) ? C32910b.m133819s(CategoryActivity.this.f99224i) : null).sendToTarget();
                return;
            }
            ArrayList arrayList = new ArrayList();
            CategoryActivity categoryActivity2 = CategoryActivity.this;
            categoryActivity2.f99233r = C32910b.m133787D(String.format(categoryActivity2.f99224i, Integer.valueOf(CategoryActivity.this.f99232q)), arrayList);
            if (this.more) {
                CategoryActivity.this.f99225j.obtainMessage(4, arrayList).sendToTarget();
            } else {
                CategoryActivity.this.f99225j.obtainMessage(3, arrayList).sendToTarget();
            }
        }
    }

    /* renamed from: l5 */
    public final ArrayList<C35202d> m105911l5(final String url) {
        C37562f c37562f;
        int iM154450f;
        try {
            C6335d.m22919d().mo22905d(this.f99216a, "get-CategoryName");
            c37562f = new C37562f();
            c37562f.m154449e(url);
            iM154450f = c37562f.m154450f();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (iM154450f != 0) {
            if (iM154450f == -1) {
                C6335d.m22919d().mo22905d(this.f99216a, "初始化失败！-get-CategoryName");
            } else if (iM154450f == 1) {
                C6335d.m22919d().mo22905d(this.f99216a, "下载失败！-get-CategoryName");
            } else if (iM154450f == 2) {
                C6335d.m22919d().mo22905d(this.f99216a, "数据长度为0-get-CategoryName");
            } else {
                C6335d.m22919d().mo22905d(this.f99216a, "解析失败！-get-CategoryName");
            }
            return null;
        }
        ArrayList<C35202d> arrayListM154448d = c37562f.m154448d();
        if (arrayListM154448d != null) {
            int size = arrayListM154448d.size();
            C6335d.m22919d().mo22905d(this.f99216a, "get-CategoryName serListCate length is:" + size);
            return arrayListM154448d;
        }
        return null;
    }

    private void initView() {
        this.f99217b = (GestureRelativeLayout) findViewById(C25727R.id.grlContainer);
        findViewById(C25727R.id.tv_left).setOnClickListener(new ViewOnClickListenerC25924b());
        this.f99218c = (TextView) findViewById(C25727R.id.tvTitle);
        this.f99219d = (ListView) findViewById(C25727R.id.lvContent);
        this.f99220e = findViewById(C25727R.id.pbWait);
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        this.f99229n = viewInflate;
        this.f99230o = (RelativeLayout) viewInflate.findViewById(C25727R.id.rlWaitMore);
        this.f99231p = (Button) this.f99229n.findViewById(C25727R.id.btnMore);
        this.f99219d.addFooterView(this.f99229n);
        this.f99231p.setVisibility(8);
        this.f99230o.setVisibility(8);
    }

    /* renamed from: n5 */
    public final ArrayList<C35202d> m105912n5(final String url) {
        ArrayList<C35202d> arrayList = new ArrayList<>();
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h != null) {
                JSONArray jSONArray = new JSONObject(new JSONObject(new JSONObject(strM106675h).optString("data")).optString("35")).getJSONArray("list");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        C35202d c35202d = new C35202d();
                        c35202d.m140017j(jSONObjectOptJSONObject.optString("classifyId"));
                        c35202d.m140018k(jSONObjectOptJSONObject.optString("classifyName"));
                        c35202d.m140016i(jSONObjectOptJSONObject.optString("classifyId"));
                        arrayList.add(c35202d);
                    }
                }
            }
            return arrayList;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        String str = this.f99223h;
        if ((str == "newspaper" || str.equals("newspaper")) && totalItemCount > 1 && totalItemCount == firstVisibleItem + visibleItemCount && !this.f99234s) {
            this.f99230o.setVisibility(0);
            this.f99234s = true;
            if (this.f99233r > this.f99221f.size()) {
                this.f99232q++;
                m105913q5(true);
            }
        }
    }

    /* renamed from: q5 */
    public final void m105913q5(boolean more) {
        C25926d c25926d = new C25926d(more);
        this.f99228m = c25926d;
        c25926d.start();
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

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.channel_category);
        initView();
        this.f99222g = getIntent().getStringExtra("title");
        this.f99223h = getIntent().getStringExtra("channel");
        this.f99224i = getIntent().getStringExtra("cateUrl");
        this.f99221f = new ArrayList();
        this.f99225j = new HandlerC25925c();
        C26014e c26014e = new C26014e(this, this.f99221f);
        this.f99226k = c26014e;
        this.f99219d.setAdapter((ListAdapter) c26014e);
        this.f99219d.setOnItemClickListener(this);
        this.f99219d.setOnScrollListener(this);
        GestureDetector gestureDetector = new GestureDetector(this, new C25923a(this));
        this.f99227l = gestureDetector;
        this.f99217b.setGestureDetector(gestureDetector);
        this.f99218c.setText(this.f99222g);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
        Intent intent;
        NBSActionInstrumentation.onItemClickEnter(arg1, arg2);
        if (arg2 >= this.f99221f.size()) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        CateInfo cateInfo = this.f99221f.get(arg2);
        String str = cateInfo.getcId();
        String str2 = this.f99223h;
        if (str2 != C6606a.f20459a && !str2.equals(C6606a.f20459a)) {
            String str3 = this.f99223h;
            if (str3 != C5406b.f15673o && !str3.equals(C5406b.f15673o)) {
                String str4 = this.f99223h;
                if (str4 != "video" && !str4.equals("video")) {
                    String str5 = this.f99223h;
                    if (str5 != "newspaper" && !str5.equals("newspaper")) {
                        intent = null;
                    } else {
                        Intent intent2 = new Intent(this, (Class<?>) NewspaperOneCategoryInfoActivity.class);
                        intent2.putExtra("npCategoryInfo", cateInfo);
                        startActivity(intent2);
                        NBSActionInstrumentation.onItemClickExit();
                        return;
                    }
                } else {
                    intent = new Intent(this, (Class<?>) SearchVideoActivity.class);
                    intent.putExtra("isBackToResource", false);
                }
            } else {
                intent = new Intent(this, (Class<?>) JourOneCategoryActivity.class);
                intent.putExtra("title", cateInfo.getName());
            }
        } else {
            intent = new Intent(this, (Class<?>) SearchCategoryActivity.class);
            intent.putExtra("isBackToResource", false);
        }
        if (intent != null) {
            intent.putExtra("title", cateInfo.getName());
            intent.putExtra("cId", str);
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
        if (this.f99221f.isEmpty()) {
            m105913q5(false);
        }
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
