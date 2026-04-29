package com.fanzhou.scholarship.p293ui;

import android.app.ProgressDialog;
import android.content.Context;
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
import com.fanzhou.scholarship.document.C25893a;
import com.fanzhou.scholarship.document.JourCategoryInfo;
import com.fanzhou.scholarship.document.NPCategoryInfo;
import com.fanzhou.util.C26117w;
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
import p556ew.C32910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class OneCategoryInfoAcitvity extends DefaultActivity implements AbsListView.OnScrollListener, View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: C */
    public GestureDetector f99427C;

    /* renamed from: D */
    public ProgressDialog f99428D;

    /* renamed from: E */
    public int f99429E;

    /* renamed from: F */
    public C25836a f99430F;

    /* renamed from: a */
    public GestureRelativeLayout f99431a;

    /* renamed from: b */
    public ListView f99432b;

    /* renamed from: c */
    public TextView f99433c;

    /* renamed from: d */
    public TextView f99434d;

    /* renamed from: e */
    public TextView f99435e;

    /* renamed from: f */
    public TextView f99436f;

    /* renamed from: g */
    public RelativeLayout f99437g;

    /* renamed from: h */
    public Button f99438h;

    /* renamed from: i */
    public ImageView f99439i;

    /* renamed from: j */
    public ArrayList<Map<String, Object>> f99440j;

    /* renamed from: k */
    public View f99441k;

    /* renamed from: l */
    public HandlerC25970d f99442l;

    /* renamed from: m */
    public JourCategoryInfo f99443m;

    /* renamed from: n */
    public NPCategoryInfo f99444n;

    /* renamed from: o */
    public View f99445o;

    /* renamed from: p */
    public View f99446p;

    /* renamed from: q */
    public TextView f99447q;

    /* renamed from: r */
    public TextView f99448r;

    /* renamed from: s */
    public Button f99449s;

    /* renamed from: t */
    public RelativeLayout f99450t;

    /* renamed from: u */
    public C26022m f99451u;

    /* renamed from: v */
    public String f99452v;

    /* renamed from: w */
    public String f99453w;

    /* renamed from: z */
    public String f99456z;

    /* renamed from: x */
    public int f99454x = 8;

    /* renamed from: y */
    public boolean f99455y = false;

    /* renamed from: A */
    public int f99425A = 1;

    /* renamed from: B */
    public int f99426B = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.OneCategoryInfoAcitvity$a */
    public class C25967a extends GestureDetectorOnGestureListenerC26105k {
        public C25967a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            OneCategoryInfoAcitvity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.OneCategoryInfoAcitvity$b */
    public class ViewOnClickListenerC25968b implements View.OnClickListener {
        public ViewOnClickListenerC25968b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            OneCategoryInfoAcitvity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.OneCategoryInfoAcitvity$c */
    public class C25969c extends Thread {
        private boolean more;

        public C25969c(boolean more) {
            this.more = more;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (!this.more) {
                OneCategoryInfoAcitvity.this.f99442l.obtainMessage(1).sendToTarget();
            }
            ArrayList<Map<String, Object>> arrayList = new ArrayList<>();
            OneCategoryInfoAcitvity.this.mo106049f5(arrayList);
            if (this.more) {
                OneCategoryInfoAcitvity.this.f99442l.obtainMessage(4, arrayList).sendToTarget();
            } else {
                OneCategoryInfoAcitvity.this.f99442l.obtainMessage(2, arrayList).sendToTarget();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.OneCategoryInfoAcitvity$d */
    public class HandlerC25970d extends Handler {
        public static final int DATA_READY = 2;
        public static final int DATA_RESET = 1;
        public static final int MORE_DATA = 3;
        public static final int MORE_DATA_READY = 4;
        public static final int TRANSMIT_ERROR = 7;
        public static final int TRANSMIT_ERRORS = 8;
        public static final int TRANSMIT_OK = 6;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25970d() {
        }

        private void addData(ArrayList<Map<String, Object>> tempList) {
            if (tempList.size() > 0) {
                OneCategoryInfoAcitvity.this.f99440j.addAll(tempList);
                tempList.clear();
            }
            OneCategoryInfoAcitvity.this.f99450t.setVisibility(8);
            OneCategoryInfoAcitvity oneCategoryInfoAcitvity = OneCategoryInfoAcitvity.this;
            if (oneCategoryInfoAcitvity.f99426B <= oneCategoryInfoAcitvity.f99440j.size()) {
                OneCategoryInfoAcitvity.this.f99432b.removeFooterView(OneCategoryInfoAcitvity.this.f99445o);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            switch (msg.what) {
                case 1:
                    OneCategoryInfoAcitvity.this.f99441k.setVisibility(0);
                    OneCategoryInfoAcitvity.this.f99440j.clear();
                    break;
                case 2:
                    OneCategoryInfoAcitvity.this.f99441k.setVisibility(8);
                    addData((ArrayList) msg.obj);
                    if (OneCategoryInfoAcitvity.this.f99440j.size() > 0) {
                        OneCategoryInfoAcitvity.this.f99437g.setVisibility(0);
                        SearchResultInfo searchResultInfo = (SearchResultInfo) ((Map) OneCategoryInfoAcitvity.this.f99440j.get(0)).get("resultInfo");
                        OneCategoryInfoAcitvity.this.f99436f.setText(searchResultInfo.getYear() + C3734b.f7400h + searchResultInfo.getQiHao() + "   刊内文章");
                    }
                    OneCategoryInfoAcitvity.this.f99451u.notifyDataSetChanged();
                    OneCategoryInfoAcitvity oneCategoryInfoAcitvity = OneCategoryInfoAcitvity.this;
                    if (oneCategoryInfoAcitvity.f99426B == 0) {
                        C6518a.m23605j(oneCategoryInfoAcitvity, C25727R.string.no_resource).m23623s();
                        break;
                    }
                    break;
                case 3:
                    int size = OneCategoryInfoAcitvity.this.f99440j.size();
                    OneCategoryInfoAcitvity oneCategoryInfoAcitvity2 = OneCategoryInfoAcitvity.this;
                    if (size < oneCategoryInfoAcitvity2.f99426B) {
                        oneCategoryInfoAcitvity2.f99425A++;
                        oneCategoryInfoAcitvity2.m106066n5(true);
                        break;
                    }
                    break;
                case 4:
                    addData((ArrayList) msg.obj);
                    OneCategoryInfoAcitvity.this.f99451u.notifyDataSetChanged();
                    OneCategoryInfoAcitvity.this.f99455y = false;
                    break;
                case 6:
                    ProgressDialog progressDialog = OneCategoryInfoAcitvity.this.f99428D;
                    if (progressDialog != null && progressDialog.isShowing()) {
                        OneCategoryInfoAcitvity.this.f99428D.dismiss();
                    }
                    C6518a.m23606k(OneCategoryInfoAcitvity.this, (String) msg.obj).m23623s();
                    break;
                case 7:
                    ProgressDialog progressDialog2 = OneCategoryInfoAcitvity.this.f99428D;
                    if (progressDialog2 != null && progressDialog2.isShowing()) {
                        OneCategoryInfoAcitvity.this.f99428D.dismiss();
                    }
                    C6518a.m23606k(OneCategoryInfoAcitvity.this, (String) msg.obj).m23623s();
                    break;
                case 8:
                    ProgressDialog progressDialog3 = OneCategoryInfoAcitvity.this.f99428D;
                    if (progressDialog3 != null && progressDialog3.isShowing()) {
                        OneCategoryInfoAcitvity.this.f99428D.dismiss();
                    }
                    C6518a.m23606k(OneCategoryInfoAcitvity.this, (String) msg.obj).m23623s();
                    break;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (totalItemCount <= 2 || totalItemCount != firstVisibleItem + visibleItemCount || this.f99455y) {
            return;
        }
        this.f99455y = true;
        this.f99445o.setVisibility(0);
        this.f99450t.setVisibility(0);
        this.f99432b.setFooterDividersEnabled(true);
        this.f99442l.obtainMessage(3).sendToTarget();
    }

    /* renamed from: g5 */
    public int mo106050g5() {
        return ResourceChannelActivity.f99469U;
    }

    /* renamed from: h5 */
    public int m106065h5() {
        return this.f99429E - 1;
    }

    /* renamed from: i5 */
    public String mo106051i5() {
        return this.f99443m.getMagid();
    }

    public void injectViews() {
        this.f99431a = (GestureRelativeLayout) findViewById(C25727R.id.grlContainer);
        findViewById(C25727R.id.tv_left).setOnClickListener(new ViewOnClickListenerC25968b());
        this.f99447q = (TextView) findViewById(C25727R.id.tvTitle);
        this.f99432b = (ListView) findViewById(C25727R.id.lvContent);
        this.f99441k = findViewById(C25727R.id.pbWait);
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.jour_content_head, (ViewGroup) null);
        this.f99446p = viewInflate;
        this.f99433c = (TextView) viewInflate.findViewById(C25727R.id.jcName);
        this.f99434d = (TextView) this.f99446p.findViewById(C25727R.id.jcIssn);
        this.f99435e = (TextView) this.f99446p.findViewById(C25727R.id.jcPublishDate);
        this.f99439i = (ImageView) this.f99446p.findViewById(C25727R.id.jourCover);
        this.f99438h = (Button) this.f99446p.findViewById(C25727R.id.jcButton);
        this.f99436f = (TextView) this.f99446p.findViewById(C25727R.id.jcqihao);
        this.f99437g = (RelativeLayout) this.f99446p.findViewById(C25727R.id.view1);
        this.f99432b.addHeaderView(this.f99446p);
        View viewInflate2 = LayoutInflater.from(this).inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        this.f99445o = viewInflate2;
        this.f99450t = (RelativeLayout) viewInflate2.findViewById(C25727R.id.rlWaitMore);
        this.f99449s = (Button) this.f99445o.findViewById(C25727R.id.btnMore);
        this.f99432b.addFooterView(this.f99445o);
        this.f99449s.setVisibility(8);
        this.f99450t.setVisibility(8);
    }

    /* renamed from: j5 */
    public String mo106052j5() {
        return this.f99443m.getMagname();
    }

    /* renamed from: n5 */
    public void m106066n5(boolean more) {
        new C25969c(more).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x008e  */
    /* renamed from: t5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo106055t5() {
        Bitmap bitmapM105608m;
        this.f99452v = this.f99443m.getMagid();
        String magname = this.f99443m.getMagname();
        this.f99453w = magname;
        this.f99447q.setText(magname);
        this.f99433c.setText("刊名：" + this.f99453w);
        this.f99434d.setText("ISSN：" + this.f99443m.getIssn());
        this.f99435e.setText("出版周期：" + this.f99443m.getPeriod());
        String strM4701j = C3030c.m4701j(this.f99452v);
        if (!C26117w.m106865q(strM4701j)) {
            File file = new File(strM4701j);
            bitmapM105608m = file.exists() ? this.f99430F.m105608m(Uri.fromFile(file).toString()) : null;
        }
        if (bitmapM105608m != null) {
            this.f99439i.setImageBitmap(bitmapM105608m);
        } else {
            this.f99439i.setImageResource(C25727R.drawable.newspaper_cover_content);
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
            mo106053l5();
        } else if (arg0.equals(this.f99448r)) {
            C32307c.m131657h().m131662e(mo106051i5(), mo106052j5(), mo106050g5());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.channel_category);
        this.f99430F = C25836a.m105597h();
        injectViews();
        this.f99442l = new HandlerC25970d();
        this.f99440j = new ArrayList<>();
        this.f99443m = new JourCategoryInfo();
        this.f99444n = new NPCategoryInfo();
        C26022m c26022m = new C26022m(this, this.f99440j, C25727R.layout.search_results_journal_list_item);
        this.f99451u = c26022m;
        c26022m.m106261k(this.f99454x);
        this.f99432b.setAdapter((ListAdapter) this.f99451u);
        this.f99432b.setOnItemClickListener(this);
        this.f99432b.setOnScrollListener(this);
        this.f99438h.setOnClickListener(this);
        GestureDetector gestureDetector = new GestureDetector(this, new C25967a(this));
        this.f99427C = gestureDetector;
        this.f99431a.setGestureDetector(gestureDetector);
        ProgressDialog progressDialog = new ProgressDialog(this);
        this.f99428D = progressDialog;
        progressDialog.setCancelable(true);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
        NBSActionInstrumentation.onItemClickEnter(arg1, arg2);
        this.f99429E = arg2;
        if (arg2 == 0) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        ArrayList<Map<String, Object>> arrayList = this.f99440j;
        if (arrayList != null) {
            if (arg2 > arrayList.size()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            mo106048Q4((SearchResultInfo) this.f99440j.get(arg2 - 1).get("resultInfo"));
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

    /* renamed from: q5 */
    public void mo106054q5(String transferUrl, String email, String url) {
        boolean z11 = false;
        if (C6782k.m24737l(transferUrl)) {
            if (C6782k.m24737l(C32307c.m131657h().m131664g())) {
                C25893a c25893aM131659b = C32307c.m131657h().m131659b(email);
                if (c25893aM131659b.m105746a() == 0) {
                    this.f99442l.obtainMessage(8, c25893aM131659b.m105747b()).sendToTarget();
                    return;
                }
            }
            transferUrl = C32910b.m133813m(url, true);
            if (C6782k.m24737l(transferUrl)) {
                C6518a.m23605j(this, C25727R.string.no_resource).m23623s();
                return;
            }
            z11 = true;
        }
        if (!transferUrl.contains(C32308d.f124826p0)) {
            transferUrl = C32308d.f124826p0 + transferUrl.substring(transferUrl.indexOf("&") + 1);
        }
        C25893a c25893aM133802b = C32910b.m133802b(transferUrl);
        int iM105746a = c25893aM133802b.m105746a();
        if (iM105746a != 0 && iM105746a != 1) {
            this.f99442l.obtainMessage(8, c25893aM133802b.m105747b()).sendToTarget();
        } else {
            this.f99442l.obtainMessage(6, c25893aM133802b.m105747b()).sendToTarget();
        }
        if (z11 && !C6782k.m24737l(transferUrl)) {
            ((SearchResultInfo) this.f99440j.get(m106065h5()).get("resultInfo")).setFirsturl(transferUrl);
        }
    }

    /* renamed from: s5 */
    public void m106067s5(String transferUrl, String email, String url, String verifyCode) {
        boolean z11 = false;
        if (C6782k.m24737l(transferUrl)) {
            if (C6782k.m24737l(C32307c.m131657h().m131664g())) {
                C25893a c25893aM131659b = C32307c.m131657h().m131659b(email);
                if (c25893aM131659b.m105746a() == 0) {
                    this.f99442l.obtainMessage(8, c25893aM131659b.m105747b()).sendToTarget();
                    return;
                }
            }
            transferUrl = C32910b.m133813m(url, true);
            if (C6782k.m24737l(transferUrl)) {
                C6518a.m23605j(this, C25727R.string.no_resource).m23623s();
                return;
            }
            z11 = true;
        }
        if (!transferUrl.contains(C32308d.f124826p0)) {
            transferUrl = C32308d.f124826p0 + (transferUrl.substring(transferUrl.indexOf("&") + 1) + "&mf.verifycode=" + verifyCode);
        }
        C25893a c25893aM133802b = C32910b.m133802b(transferUrl);
        int iM105746a = c25893aM133802b.m105746a();
        if (iM105746a != 0 && iM105746a != 1) {
            this.f99442l.obtainMessage(8, c25893aM133802b.m105747b()).sendToTarget();
        } else {
            this.f99442l.obtainMessage(6, c25893aM133802b.m105747b()).sendToTarget();
        }
        if (z11 && !C6782k.m24737l(transferUrl)) {
            ((SearchResultInfo) this.f99440j.get(m106065h5()).get("resultInfo")).setFirsturl(transferUrl);
        }
    }

    /* renamed from: l5 */
    public void mo106053l5() {
    }

    /* renamed from: Q4 */
    public void mo106048Q4(SearchResultInfo searchResultInfo) {
    }

    /* renamed from: f5 */
    public void mo106049f5(ArrayList<Map<String, Object>> temList) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
