package com.chaoxing.mobile.fragment.abstractFragment;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fragment.LoadSateCallback;
import com.chaoxing.mobile.fragment.LoadStateFragment;
import com.fanzhou.C25727R;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.widget.PullToRefreshListView;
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
public abstract class AbstractRefreshListFragment<T extends Parcelable> extends Fragment implements TextView.OnEditorActionListener, AdapterView.OnItemClickListener, AbsListView.OnScrollListener, LoadStateFragment.InterfaceC13458a, InterfaceC26057a, PullToRefreshListView.InterfaceC26152c {

    /* renamed from: u */
    public static final int f46313u = 20;

    /* renamed from: v */
    public static final String f46314v = "AbstractRefreshListFragment";

    /* renamed from: i */
    public LoadSateCallback f46320i;

    /* renamed from: o */
    public View f46326o;

    /* renamed from: p */
    public BaseAdapter f46327p;

    /* renamed from: t */
    public ArrayList<T> f46331t;

    /* renamed from: d */
    public PullToRefreshListView f46315d = null;

    /* renamed from: e */
    public Activity f46316e = null;

    /* renamed from: f */
    public int f46317f = 1;

    /* renamed from: g */
    public int f46318g = 0;

    /* renamed from: h */
    public boolean f46319h = false;

    /* renamed from: j */
    public boolean f46321j = false;

    /* renamed from: k */
    public boolean f46322k = true;

    /* renamed from: l */
    public AtomicBoolean f46323l = new AtomicBoolean(false);

    /* renamed from: m */
    public boolean f46324m = false;

    /* renamed from: n */
    public ArrayList<T> f46325n = new ArrayList<>();

    /* renamed from: q */
    public final int f46328q = 1;

    /* renamed from: r */
    public final int f46329r = 2;

    /* renamed from: s */
    public Handler f46330s = new HandlerC13469b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshListFragment$a */
    public class RunnableC13468a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13468a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractRefreshListFragment.this.f46320i.loadFailed(AbstractRefreshListFragment.this.getString(C25727R.string.message_no_network) + "\n" + AbstractRefreshListFragment.this.getString(C8207R.string.retry_load), 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshListFragment$b */
    public class HandlerC13469b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC13469b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            String string;
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            int i11 = msg.what;
            if (i11 == 2) {
                AbstractRefreshListFragment.this.f46320i.loadSuccess(AbstractRefreshListFragment.this.getChildFragmentManager());
                AbstractRefreshListFragment.this.f46322k = true;
            } else if (i11 == 1) {
                if (!C33960f.m137136l(AbstractRefreshListFragment.this.f46316e)) {
                    AbstractRefreshListFragment.this.f46320i.loadFailed(AbstractRefreshListFragment.this.getString(C25727R.string.message_no_network) + "\n" + AbstractRefreshListFragment.this.getString(C8207R.string.retry_load), 0);
                } else {
                    Object obj = msg.obj;
                    if (obj != null) {
                        string = (String) obj;
                    } else {
                        string = AbstractRefreshListFragment.this.getString(C8207R.string.retry_load);
                    }
                    AbstractRefreshListFragment.this.f46320i.loadFailed(string, 0);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshListFragment$c */
    public class RunnableC13470c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Parcelable val$item;

        public RunnableC13470c(final Parcelable val$item) {
            this.val$item = val$item;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractRefreshListFragment.this.m51929n9(this.val$item);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshListFragment$d */
    public abstract class AbstractC13471d extends BaseAdapter {
        public AbstractC13471d() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return AbstractRefreshListFragment.this.f46325n.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return AbstractRefreshListFragment.this.f46325n.get(position);
        }
    }

    @Override // com.chaoxing.mobile.fragment.LoadStateFragment.InterfaceC13458a
    /* renamed from: l8 */
    public void mo51892l8() {
        this.f46318g = 0;
        this.f46317f = 1;
        this.f46324m = false;
        this.f46323l.set(false);
        this.f46320i.loading(null, m51932q9());
        m51933r9();
    }

    /* renamed from: n9 */
    public abstract void m51929n9(T item);

    /* renamed from: o9 */
    public abstract int m51930o9();

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId != 3 && actionId != 6 && actionId != 5 && event != null && event.getAction() == 1) {
            event.getKeyCode();
        }
        return true;
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPostExecute(Object obj) {
        ArrayList<T> arrayList;
        this.f46321j = false;
        m51937w9();
        if (this.f46317f == 1 && !this.f46323l.get() && !this.f46324m) {
            int i11 = (obj == null || (arrayList = this.f46331t) == null || arrayList.size() <= 0) ? 1 : 2;
            Message messageObtainMessage = this.f46330s.obtainMessage();
            messageObtainMessage.what = i11;
            ArrayList<T> arrayList2 = this.f46331t;
            if (arrayList2 != null && arrayList2.size() == 0) {
                messageObtainMessage.obj = m51931p9();
            }
            messageObtainMessage.sendToTarget();
        }
        if (obj != null) {
            int iM139992d = ((C35200b) obj).m139992d();
            this.f46318g = iM139992d;
            if (iM139992d > this.f46317f) {
                this.f46319h = true;
            } else {
                this.f46315d.removeFooterView(this.f46326o);
                this.f46319h = false;
            }
        }
        if (!C33960f.m137142r(this.f46316e) && !C33960f.m137136l(this.f46316e)) {
            C6518a.m23606k(this.f46316e, getString(C25727R.string.message_no_network)).m23623s();
        } else if (this.f46323l.get()) {
            this.f46325n.clear();
            m51935u9();
        }
        ArrayList<T> arrayList3 = this.f46331t;
        if (arrayList3 != null && arrayList3.size() > 0) {
            this.f46325n.addAll(this.f46331t);
            this.f46327p.notifyDataSetChanged();
        }
        this.f46331t = null;
        if (this.f46323l.get()) {
            this.f46315d.m107125i();
            this.f46323l.set(false);
        }
        m51936v9();
    }

    @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
    public void onRefresh() {
        this.f46324m = false;
        this.f46318g = 0;
        this.f46323l.set(true);
        this.f46317f = 1;
        m51933r9();
    }

    /* renamed from: p9 */
    public String m51931p9() {
        return null;
    }

    /* renamed from: q9 */
    public abstract int m51932q9();

    /* renamed from: r9 */
    public abstract void m51933r9();

    /* renamed from: t9 */
    public abstract AbstractRefreshListFragment<T>.AbstractC13471d m51934t9();

    /* renamed from: l9 */
    private void m51926l9() {
        if (this.f46315d.getFooterViewsCount() < 1) {
            this.f46315d.addFooterView(this.f46326o);
        }
    }

    /* renamed from: m9 */
    private void m51927m9() {
        if (this.f46322k) {
            this.f46320i = (LoadSateCallback) LoadStateFragment.m51889i9(this, getChildFragmentManager(), C8207R.id.loadStateContainer);
            this.f46322k = false;
        }
    }

    /* renamed from: s9 */
    private void m51928s9() {
        if (this.f46321j) {
            return;
        }
        if (!C33960f.m137136l(this.f46316e)) {
            C6518a.m23605j(this.f46316e, C25727R.string.message_no_network).m23623s();
        } else if (!this.f46319h) {
            m51937w9();
        } else {
            this.f46317f++;
            m51933r9();
        }
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPreExecute() {
        this.f46331t = new ArrayList<>();
        this.f46321j = true;
        if (this.f46324m) {
            this.f46326o.setVisibility(0);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        boolean z11 = this.f46325n.size() >= 20;
        if (view.getLastVisiblePosition() < (view.getCount() - this.f46315d.getFooterViewsCount()) - this.f46315d.getHeaderViewsCount() || !z11) {
            return;
        }
        this.f46324m = true;
        m51926l9();
        m51928s9();
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onUpdateProgress(Object obj) {
        ArrayList<T> arrayList;
        if (obj == null || (arrayList = this.f46331t) == null) {
            return;
        }
        Parcelable parcelable = (Parcelable) obj;
        arrayList.add(parcelable);
        this.f46316e.runOnUiThread(new RunnableC13470c(parcelable));
    }

    /* renamed from: w9 */
    public final void m51937w9() {
        if (this.f46324m) {
            this.f46326o.setVisibility(8);
            this.f46315d.removeFooterView(this.f46326o);
            this.f46324m = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (savedInstanceState != null && savedInstanceState.getParcelableArrayList("data") != null) {
            this.f46325n.addAll(savedInstanceState.getParcelableArrayList("data"));
            return;
        }
        m51927m9();
        if (C33960f.m137136l(this.f46316e)) {
            m51933r9();
        } else {
            this.f46315d.post(new RunnableC13468a());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f46316e = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(m51930o9(), container, false);
        PullToRefreshListView pullToRefreshListView = (PullToRefreshListView) viewInflate.findViewById(C8207R.id.pull_refresh_list);
        this.f46315d = pullToRefreshListView;
        View viewInflate2 = inflater.inflate(C25727R.layout.listview_footer_more, (ViewGroup) pullToRefreshListView, false);
        this.f46326o = viewInflate2;
        viewInflate2.setVisibility(8);
        this.f46315d.mo107119c();
        AbstractRefreshListFragment<T>.AbstractC13471d abstractC13471dM51934t9 = m51934t9();
        this.f46327p = abstractC13471dM51934t9;
        this.f46315d.setAdapter((BaseAdapter) abstractC13471dM51934t9);
        this.f46315d.setOnItemClickListener(this);
        this.f46315d.setOnScrollListener(this);
        this.f46315d.setOnRefreshListener(this);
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
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (this.f46325n.size() > 0) {
            C6335d.m22919d().mo22909i(f46314v, "onSaveInstanceState");
            outState.putParcelableArrayList("data", this.f46325n);
        }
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

    /* renamed from: u9 */
    public void m51935u9() {
    }

    /* renamed from: v9 */
    public void m51936v9() {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
    }
}
