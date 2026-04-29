package com.chaoxing.mobile.fragment.abstractFragment;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fragment.LoadSateCallback;
import com.chaoxing.mobile.fragment.LoadStateFragment;
import com.fanzhou.C25727R;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.widget.PullToRefreshBase;
import com.fanzhou.widget.PullToRefreshGridView;
import com.fanzhou.widget.PullToRefreshView;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class AbstractRefreshGridFragment<T> extends Fragment implements TextView.OnEditorActionListener, AdapterView.OnItemClickListener, AbsListView.OnScrollListener, LoadStateFragment.InterfaceC13458a, PullToRefreshView.InterfaceC26154b, PullToRefreshBase.InterfaceC26143b, InterfaceC26057a {

    /* renamed from: u */
    public static final int f46295u = 15;

    /* renamed from: i */
    public LoadSateCallback f46301i;

    /* renamed from: t */
    public ArrayList<T> f46312t;

    /* renamed from: d */
    public GridView f46296d = null;

    /* renamed from: e */
    public Activity f46297e = null;

    /* renamed from: f */
    public int f46298f = 1;

    /* renamed from: g */
    public int f46299g = 0;

    /* renamed from: h */
    public boolean f46300h = false;

    /* renamed from: j */
    public boolean f46302j = false;

    /* renamed from: k */
    public boolean f46303k = true;

    /* renamed from: l */
    public AtomicBoolean f46304l = new AtomicBoolean(false);

    /* renamed from: m */
    public View f46305m = null;

    /* renamed from: n */
    public boolean f46306n = false;

    /* renamed from: o */
    public PullToRefreshGridView f46307o = null;

    /* renamed from: p */
    public ArrayList<T> f46308p = new ArrayList<>();

    /* renamed from: q */
    public final int f46309q = 1;

    /* renamed from: r */
    public final int f46310r = 2;

    /* renamed from: s */
    public Handler f46311s = new HandlerC13466b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshGridFragment$a */
    public class RunnableC13465a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13465a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractRefreshGridFragment.this.f46301i.loadFailed(AbstractRefreshGridFragment.this.getString(C25727R.string.message_no_network) + "\n" + AbstractRefreshGridFragment.this.getString(C8207R.string.retry_load), 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshGridFragment$b */
    public class HandlerC13466b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC13466b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            int i11 = msg.what;
            if (i11 == 2) {
                AbstractRefreshGridFragment.this.f46301i.loadSuccess(AbstractRefreshGridFragment.this.getChildFragmentManager());
                AbstractRefreshGridFragment.this.f46303k = true;
            } else if (i11 == 1) {
                if (!C33960f.m137136l(AbstractRefreshGridFragment.this.f46297e)) {
                    AbstractRefreshGridFragment.this.f46301i.loadFailed(AbstractRefreshGridFragment.this.getString(C25727R.string.message_no_network) + "\n" + AbstractRefreshGridFragment.this.getString(C8207R.string.retry_load), 0);
                } else {
                    AbstractRefreshGridFragment.this.f46301i.loadFailed(AbstractRefreshGridFragment.this.getString(C8207R.string.retry_load), 0);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshGridFragment$c */
    public class RunnableC13467c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Object val$item;

        public RunnableC13467c(final Object val$item) {
            this.val$item = val$item;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractRefreshGridFragment.this.mo51919m9(this.val$item);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.chaoxing.mobile.fragment.LoadStateFragment.InterfaceC13458a
    /* renamed from: l8 */
    public void mo51892l8() {
        this.f46299g = 0;
        this.f46298f = 1;
        this.f46306n = false;
        this.f46304l.set(false);
        mo51921o9();
    }

    /* renamed from: m9 */
    public abstract void mo51919m9(T item);

    /* renamed from: n9 */
    public abstract int mo51920n9();

    public abstract void notifyDataSetChanged();

    /* renamed from: o9 */
    public abstract void mo51921o9();

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId != 3 && actionId != 6 && actionId != 5 && event != null && event.getAction() == 1) {
            event.getKeyCode();
        }
        return true;
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPostExecute(Object obj) {
        this.f46302j = false;
        if (this.f46306n) {
            this.f46305m.setVisibility(8);
            this.f46306n = false;
        }
        if (obj != null) {
            C35200b c35200b = (C35200b) obj;
            this.f46298f = c35200b.m139990b();
            int iM139992d = c35200b.m139992d();
            this.f46299g = iM139992d;
            if (iM139992d > this.f46298f) {
                this.f46300h = true;
            } else {
                this.f46300h = false;
            }
        }
        ArrayList<T> arrayList = this.f46312t;
        if (arrayList == null || arrayList.size() <= 0) {
            ArrayList<T> arrayList2 = this.f46312t;
            if (arrayList2 != null && arrayList2.size() == 0 && this.f46304l.get()) {
                C6518a.m23606k(this.f46297e, getString(C25727R.string.message_no_network)).m23623s();
            }
        } else {
            if (this.f46304l.get()) {
                this.f46308p.clear();
            }
            this.f46308p.addAll(this.f46312t);
            notifyDataSetChanged();
        }
        this.f46312t = null;
        boolean z11 = obj != null;
        if (this.f46298f == 1 && !this.f46306n && !this.f46304l.get()) {
            m51918l9();
            this.f46311s.obtainMessage(z11 ? 2 : 1).sendToTarget();
        }
        if (this.f46304l.get()) {
            this.f46307o.m107084l();
            this.f46304l.set(false);
        }
    }

    @Override // com.fanzhou.widget.PullToRefreshBase.InterfaceC26143b
    public void onRefresh() {
        this.f46306n = false;
        this.f46299g = 0;
        this.f46304l.set(true);
        this.f46298f = 1;
        mo51921o9();
    }

    @Override // com.fanzhou.widget.PullToRefreshView.InterfaceC26154b
    /* renamed from: u7 */
    public void mo51922u7(PullToRefreshView view) {
        this.f46306n = false;
        this.f46299g = 0;
        this.f46304l.set(true);
        this.f46298f = 1;
        mo51921o9();
    }

    /* renamed from: p9 */
    private void m51917p9() {
        if (!this.f46302j && this.f46300h && C33960f.m137136l(this.f46297e)) {
            this.f46298f++;
            mo51921o9();
        }
    }

    /* renamed from: l9 */
    public final void m51918l9() {
        if (this.f46303k) {
            this.f46301i = (LoadSateCallback) LoadStateFragment.m51889i9(this, getChildFragmentManager(), C8207R.id.loadStateContainer);
            this.f46303k = false;
        }
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPreExecute() {
        this.f46312t = new ArrayList<>();
        this.f46302j = true;
        if (this.f46306n) {
            this.f46305m.setVisibility(0);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1) {
            this.f46306n = true;
            m51917p9();
        }
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onUpdateProgress(Object obj) {
        ArrayList<T> arrayList;
        if (obj == null || (arrayList = this.f46312t) == null) {
            return;
        }
        arrayList.add(obj);
        this.f46297e.runOnUiThread(new RunnableC13467c(obj));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m51918l9();
        if (C33960f.m137136l(this.f46297e)) {
            mo51921o9();
        } else {
            getView().post(new RunnableC13465a());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f46297e = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(mo51920n9(), container, false);
        this.f46305m = viewInflate.findViewById(C8207R.id.rlWaitMore);
        this.f46307o = (PullToRefreshGridView) viewInflate.findViewById(C8207R.id.pull_refresh_grid);
        GridView gridView = (GridView) viewInflate.findViewById(C25727R.id.gridview);
        this.f46296d = gridView;
        gridView.setOnItemClickListener(this);
        this.f46307o.setOnScrollListener(this);
        this.f46307o.setOnRefreshListener(this);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
    }
}
