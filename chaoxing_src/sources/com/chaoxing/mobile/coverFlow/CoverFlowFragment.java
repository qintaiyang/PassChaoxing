package com.chaoxing.mobile.coverFlow;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class CoverFlowFragment extends Fragment implements AdapterView.OnItemClickListener, View.OnTouchListener {

    /* renamed from: d */
    public View f41334d;

    /* renamed from: e */
    public FancyCoverFlow f41335e;

    /* renamed from: g */
    public int f41337g;

    /* renamed from: h */
    public String f41338h;

    /* renamed from: j */
    public Timer f41340j;

    /* renamed from: k */
    public C12021b f41341k;

    /* renamed from: l */
    public InterfaceC12022c f41342l;

    /* renamed from: f */
    public boolean f41336f = false;

    /* renamed from: i */
    public final int f41339i = 5000;

    /* renamed from: m */
    @SuppressLint({"HandlerLeak"})
    public Handler f41343m = new HandlerC12020a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.coverFlow.CoverFlowFragment$a */
    public class HandlerC12020a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC12020a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            if (message.what == 0) {
                CoverFlowFragment.this.mo46342i9();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.coverFlow.CoverFlowFragment$b */
    public class C12021b extends TimerTask {
        private boolean isTaskCanced;

        @Override // java.util.TimerTask
        public boolean cancel() {
            this.isTaskCanced = true;
            return super.cancel();
        }

        public C12021b() {
            setTaskCanced(false);
        }

        public boolean isTaskCanced() {
            return this.isTaskCanced;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            CoverFlowFragment coverFlowFragment = CoverFlowFragment.this;
            if (coverFlowFragment.f41336f) {
                return;
            }
            coverFlowFragment.f41343m.obtainMessage(0).sendToTarget();
        }

        public void setTaskCanced(boolean isTaskCanced) {
            this.isTaskCanced = isTaskCanced;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.coverFlow.CoverFlowFragment$c */
    public interface InterfaceC12022c {
        /* renamed from: T */
        void mo43984T();

        /* renamed from: X1 */
        void mo43985X1(Object obj);
    }

    /* renamed from: i9 */
    public abstract void mo46342i9();

    /* renamed from: j9 */
    public final void m46343j9() {
        this.f41335e.setUnselectedAlpha(1.0f);
        this.f41335e.setUnselectedSaturation(0.0f);
        this.f41335e.setUnselectedScale(0.6f);
        this.f41335e.setMaxRotation(45);
        this.f41335e.setScaleDownGravity(0.5f);
        this.f41335e.setOnItemClickListener(this);
        this.f41335e.setOnTouchListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m46343j9();
        this.f41340j = new Timer();
        C12021b c12021b = new C12021b();
        this.f41341k = c12021b;
        this.f41340j.schedule(c12021b, 5000L, 5000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f41342l = (InterfaceC12022c) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_coverflow, (ViewGroup) null);
        this.f41334d = viewInflate;
        this.f41335e = (FancyCoverFlow) viewInflate.findViewById(C8207R.id.fancyCoverFlow);
        View view = this.f41334d;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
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

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View arg0, MotionEvent arg1) {
        int action = arg1.getAction();
        if (action == 0) {
            this.f41336f = true;
            if (!this.f41341k.isTaskCanced) {
                this.f41341k.cancel();
            }
        } else if (action == 1) {
            this.f41336f = false;
            if (this.f41341k.isTaskCanced) {
                C12021b c12021b = new C12021b();
                this.f41341k = c12021b;
                this.f41340j.schedule(c12021b, 5000L, 5000L);
            }
        }
        return false;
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
}
