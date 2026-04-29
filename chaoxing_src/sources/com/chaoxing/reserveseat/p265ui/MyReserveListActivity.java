package com.chaoxing.reserveseat.p265ui;

import android.app.Activity;
import android.app.LoaderManager;
import android.content.Intent;
import android.content.Loader;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.reserveseat.C23985R;
import com.chaoxing.reserveseat.model.ReserveInfo;
import com.chaoxing.reserveseat.model.ReserveList;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p825or.C38282b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MyReserveListActivity extends DefaultActivity implements View.OnClickListener {

    /* renamed from: s */
    public static final int f90465s = 65297;

    /* renamed from: t */
    public static final int f90466t = 65298;

    /* renamed from: u */
    public static final int f90467u = 65299;

    /* renamed from: a */
    public TextView f90468a;

    /* renamed from: b */
    public Button f90469b;

    /* renamed from: c */
    public View f90470c;

    /* renamed from: d */
    public TextView f90471d;

    /* renamed from: e */
    public TextView f90472e;

    /* renamed from: f */
    public TextView f90473f;

    /* renamed from: g */
    public TextView f90474g;

    /* renamed from: h */
    public ListView f90475h;

    /* renamed from: i */
    public View f90476i;

    /* renamed from: j */
    public TextView f90477j;

    /* renamed from: k */
    public ListFooter f90478k;

    /* renamed from: l */
    public Activity f90479l;

    /* renamed from: m */
    public LoaderManager f90480m;

    /* renamed from: n */
    public ReserveInfo f90481n;

    /* renamed from: o */
    public List<ReserveInfo> f90482o;

    /* renamed from: p */
    public MyFinishReserveAdapter f90483p;

    /* renamed from: q */
    public int f90484q = 1;

    /* renamed from: r */
    public boolean f90485r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.MyReserveListActivity$a */
    public class C24005a implements AbsListView.OnScrollListener {
        public C24005a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
            if (MyReserveListActivity.this.f90478k.getStatus() == 2) {
                if (i13 <= i12) {
                    MyReserveListActivity.this.f90478k.setLoadEnable(false);
                } else {
                    MyReserveListActivity.this.f90478k.setLoadEnable(true);
                    MyReserveListActivity.this.f90478k.m107019e();
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
            if (i11 == 0 && MyReserveListActivity.this.f90475h.getLastVisiblePosition() == MyReserveListActivity.this.f90475h.getCount() - 1) {
                MyReserveListActivity.this.f90478k.m107024j();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.MyReserveListActivity$b */
    public class C24006b implements ListFooter.InterfaceC26135b {
        public C24006b() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            MyReserveListActivity.this.m97886s5(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.MyReserveListActivity$c */
    public class C24007c implements LoaderManager.LoaderCallbacks<Result> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.reserveseat.ui.MyReserveListActivity$c$a */
        public class a implements DataLoader.OnCompleteListener {
            public a() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int i11, Result result) {
                DataParser.parseMsgObject(MyReserveListActivity.this.f90479l, result, ReserveList.class);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.reserveseat.ui.MyReserveListActivity$c$b */
        public class b implements DataLoader.OnCompleteListener {
            public b() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int i11, Result result) {
                DataParser.parseResultStatus(MyReserveListActivity.this.f90479l, result);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.reserveseat.ui.MyReserveListActivity$c$c */
        public class c implements DataLoader.OnCompleteListener {
            public c() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int i11, Result result) {
                DataParser.parseResultStatus(MyReserveListActivity.this.f90479l, result);
            }
        }

        public C24007c() {
        }

        public /* synthetic */ C24007c(MyReserveListActivity myReserveListActivity, C24005a c24005a) {
            this();
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) {
            MyReserveListActivity.this.f90480m.destroyLoader(loader.getId());
            MyReserveListActivity.this.f90476i.setVisibility(8);
            switch (loader.getId()) {
                case 65297:
                    MyReserveListActivity.this.m97887t5(result);
                    break;
                case 65298:
                    MyReserveListActivity.this.m97880g5(result);
                    break;
                case 65299:
                    MyReserveListActivity.this.m97881h5(result);
                    break;
            }
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int i11, Bundle bundle) {
            switch (i11) {
                case 65297:
                    DataLoader dataLoader = new DataLoader(MyReserveListActivity.this.f90479l, bundle);
                    dataLoader.setOnCompleteListener(new a());
                    return dataLoader;
                case 65298:
                    DataLoader dataLoader2 = new DataLoader(MyReserveListActivity.this.f90479l, bundle);
                    dataLoader2.setOnCompleteListener(new b());
                    return dataLoader2;
                case 65299:
                    DataLoader dataLoader3 = new DataLoader(MyReserveListActivity.this.f90479l, bundle);
                    dataLoader3.setOnCompleteListener(new c());
                    return dataLoader3;
                default:
                    return null;
            }
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    private void initView() {
        this.f90468a = (TextView) findViewById(C23985R.id.tvTitle);
        this.f90469b = (Button) findViewById(C25727R.id.btnLeft);
        this.f90475h = (ListView) findViewById(C23985R.id.rvFinishReserve);
        m97878q5();
        m97885n5();
        this.f90475h.setOnScrollListener(new C24005a());
        this.f90476i = findViewById(C23985R.id.pbLoading);
        this.f90477j = (TextView) findViewById(C25727R.id.tvLoading);
        this.f90468a.setText(C23985R.string.myAppointment);
        this.f90482o = new ArrayList();
        MyFinishReserveAdapter myFinishReserveAdapter = new MyFinishReserveAdapter(this.f90479l, this.f90482o);
        this.f90483p = myFinishReserveAdapter;
        this.f90475h.setAdapter((ListAdapter) myFinishReserveAdapter);
        this.f90469b.setOnClickListener(this);
        this.f90474g.setOnClickListener(this);
    }

    /* renamed from: q5 */
    private void m97878q5() {
        View viewInflate = LayoutInflater.from(this.f90479l).inflate(C23985R.layout.head_myreserveinfo, (ViewGroup) null);
        this.f90470c = viewInflate.findViewById(C23985R.id.rlCurReserve);
        this.f90471d = (TextView) viewInflate.findViewById(C23985R.id.tvReserveTime);
        this.f90472e = (TextView) viewInflate.findViewById(C23985R.id.tvReserveAddress);
        this.f90473f = (TextView) viewInflate.findViewById(C23985R.id.tvReserveSeatCode);
        this.f90474g = (TextView) viewInflate.findViewById(C23985R.id.tvCancelReserve);
        this.f90475h.addHeaderView(viewInflate);
    }

    /* renamed from: f5 */
    public final void m97879f5() {
        this.f90480m.destroyLoader(65298);
        if (this.f90481n == null) {
            return;
        }
        this.f90476i.setBackgroundColor(0);
        this.f90476i.setVisibility(0);
        this.f90477j.setText(C23985R.string.tip_reserve_canceling);
        String strM158006a = C38282b.m158006a(this.f90481n.getAid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM158006a);
        this.f90480m.initLoader(65298, bundle, new C24007c(this, null));
    }

    @Override // android.app.Activity
    public void finish() {
        if (this.f90485r) {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isCancelReserve", this.f90485r);
            intent.putExtra("args", bundle);
            this.f90479l.setResult(-1, intent);
        }
        super.finish();
    }

    /* renamed from: i5 */
    public final void m97882i5() {
        this.f90480m.destroyLoader(65299);
        if (this.f90481n == null) {
            return;
        }
        this.f90476i.setBackgroundColor(0);
        this.f90476i.setVisibility(0);
        this.f90477j.setText(C23985R.string.tip_reserve_canceling);
        String strM158007b = C38282b.m158007b(this.f90481n.getAid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM158007b);
        this.f90480m.initLoader(65299, bundle, new C24007c(this, null));
    }

    /* renamed from: j5 */
    public final void m97883j5(List<ReserveInfo> list) {
        if (list == null || list.isEmpty()) {
            this.f90470c.setVisibility(8);
            return;
        }
        ReserveInfo reserveInfo = list.get(0);
        this.f90471d.setText(C24017a.m97927c(reserveInfo.getStime(), reserveInfo.getEtime()));
        this.f90472e.setText(C24017a.m97925a(reserveInfo));
        this.f90473f.setText(reserveInfo.getSnumber() + "");
        String string = getString(C23985R.string.my_reserve_cancel);
        if (reserveInfo.getSigntime() > 0) {
            string = getString(C23985R.string.state_end_early);
        }
        this.f90474g.setText(string);
        this.f90481n = reserveInfo;
    }

    /* renamed from: l5 */
    public final void m97884l5(List<ReserveInfo> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f90482o.addAll(list);
        this.f90483p.notifyDataSetChanged();
    }

    /* renamed from: n5 */
    public final void m97885n5() {
        ListFooter listFooter = new ListFooter(this.f90479l);
        this.f90478k = listFooter;
        listFooter.setOnLoadMoreListener(new C24006b());
        this.f90478k.setLoadEnable(false);
        this.f90475h.addFooterView(this.f90478k);
    }

    /* renamed from: s5 */
    public final void m97886s5(boolean z11) {
        this.f90480m.destroyLoader(65297);
        if (z11) {
            this.f90476i.setBackgroundColor(-1);
            this.f90476i.setVisibility(0);
        }
        String strM158014i = C38282b.m158014i(this.f90484q);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM158014i);
        this.f90480m.initLoader(65297, bundle, new C24007c(this, null));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g5 */
    public final void m97880g5(Result result) {
        if (result.getStatus() == 1) {
            this.f90481n.setSigntime(0L);
            this.f90481n.setEndstate(2);
            this.f90482o.add(0, this.f90481n);
            this.f90483p.notifyDataSetChanged();
            this.f90470c.setVisibility(8);
            this.f90481n = null;
            this.f90485r = true;
            return;
        }
        m97888u5(result.getMessage());
    }

    /* renamed from: h5 */
    public final void m97881h5(Result result) {
        if (result.getStatus() == 1) {
            this.f90481n.setSigntime(0L);
            this.f90481n.setEndstate(4);
            this.f90482o.add(0, this.f90481n);
            this.f90483p.notifyDataSetChanged();
            this.f90470c.setVisibility(8);
            this.f90481n = null;
            this.f90485r = true;
            return;
        }
        m97888u5(result.getMessage());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f90469b) {
            this.f90479l.finish();
        } else if (view == this.f90474g) {
            if (this.f90481n.getSigntime() > 0) {
                m97882i5();
            } else {
                m97879f5();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23985R.layout.activity_myreserve_info);
        this.f90479l = this;
        this.f90480m = getLoaderManager();
        initView();
        this.f90478k.setLoadEnable(true);
        m97886s5(true);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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

    /* renamed from: t5 */
    public final void m97887t5(Result result) {
        if (result.getStatus() == 1) {
            ReserveList reserveList = (ReserveList) result.getData();
            if (reserveList != null) {
                m97883j5(reserveList.getUnFinishApm());
                m97884l5(reserveList.getFinishedApm());
                if (reserveList.getFinishedApm() != null && !reserveList.getFinishedApm().isEmpty()) {
                    this.f90478k.m107021g();
                } else {
                    this.f90478k.setLoadEnable(true);
                    this.f90478k.m107019e();
                }
            } else {
                this.f90478k.setLoadEnable(true);
                this.f90478k.m107019e();
            }
            this.f90484q++;
            return;
        }
        this.f90478k.m107021g();
        m97888u5(result.getMessage());
    }

    /* renamed from: u5 */
    public final void m97888u5(String str) {
        if (C26117w.m106865q(str)) {
            str = "获取数据失败了，稍候再试吧";
        }
        C6518a.m23606k(this.f90479l, str).m23623s();
    }
}
