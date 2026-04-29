package com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class BaseFragment extends Fragment {

    /* renamed from: h */
    public static final String f58217h = "BaseFragment";

    /* renamed from: i */
    public static final String f58218i = "param1";

    /* renamed from: j */
    public static final String f58219j = "param2";

    /* renamed from: d */
    public String f58220d;

    /* renamed from: e */
    public String f58221e;

    /* renamed from: f */
    public Handler f58222f;

    /* renamed from: g */
    public InterfaceC16271b f58223g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.BaseFragment$a */
    public class HandlerC16270a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC16270a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            BaseFragment.this.m62980j9(msg);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.BaseFragment$b */
    public interface InterfaceC16271b {
        /* renamed from: o */
        void mo62693o(Uri uri);
    }

    /* renamed from: k9 */
    public static BaseFragment m62978k9(String param1, String param2) {
        BaseFragment baseFragment = new BaseFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f58218i, param1);
        bundle.putString(f58219j, param2);
        baseFragment.setArguments(bundle);
        return baseFragment;
    }

    /* renamed from: i9 */
    public Handler m62979i9() {
        if (this.f58222f == null) {
            this.f58222f = new HandlerC16270a();
        }
        return this.f58222f;
    }

    /* renamed from: j9 */
    public void m62980j9(Message message) {
        int i11 = message.what;
    }

    /* renamed from: l9 */
    public void m62981l9(Uri uri) {
        InterfaceC16271b interfaceC16271b = this.f58223g;
        if (interfaceC16271b != null) {
            interfaceC16271b.mo62693o(uri);
        }
    }

    /* renamed from: n9 */
    public void m62983n9(int what, Object obj) {
        Message message = new Message();
        message.what = what;
        message.obj = obj;
        m62979i9().sendMessage(message);
    }

    /* renamed from: m9 */
    public void m62982m9(int what) {
        m62979i9().sendEmptyMessage(what);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof InterfaceC16271b) {
            this.f58223g = (InterfaceC16271b) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnFragmentInteractionListener");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.e(f58217h, "onDestroy");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Log.e(f58217h, "onDestroyView");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f58223g = null;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Log.e(f58217h, "onPause");
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        Log.e(f58217h, "onResume");
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.e(f58217h, "onSaveInstanceState");
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        Log.e(f58217h, "onStart");
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Log.e(f58217h, "onStop");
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
