package com.chaoxing.mobile.fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@SuppressLint({"ValidFragment"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LoadStateFragment extends Fragment implements View.OnClickListener, LoadSateCallback {

    /* renamed from: l */
    public static final String f46264l = "LoadStateFragment";

    /* renamed from: m */
    public static final String f46265m = "key_state_loading";

    /* renamed from: n */
    public static final String f46266n = "key_state_whitecolor";

    /* renamed from: d */
    public ImageView f46267d;

    /* renamed from: e */
    public TextView f46268e;

    /* renamed from: f */
    public RelativeLayout f46269f;

    /* renamed from: g */
    public InterfaceC13458a f46270g;

    /* renamed from: h */
    public View f46271h;

    /* renamed from: i */
    public View f46272i;

    /* renamed from: j */
    public TextView f46273j;

    /* renamed from: k */
    public String f46274k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fragment.LoadStateFragment$a */
    public interface InterfaceC13458a {
        /* renamed from: l8 */
        void mo51892l8();
    }

    public LoadStateFragment() {
    }

    /* renamed from: i9 */
    public static Fragment m51889i9(InterfaceC13458a listener, FragmentManager fm2, int containerId) {
        return m51890j9(listener, fm2, containerId, 0);
    }

    public LoadStateFragment(InterfaceC13458a listener) {
        this.f46270g = listener;
    }

    /* renamed from: j9 */
    public static Fragment m51890j9(InterfaceC13458a listener, FragmentManager fm2, int containerId, int stateLoadingResource) {
        String str = f46264l;
        Fragment fragmentFindFragmentByTag = fm2.findFragmentByTag(str);
        Bundle bundle = new Bundle();
        bundle.putInt(f46265m, stateLoadingResource);
        if (fragmentFindFragmentByTag != null) {
            C6335d.m22919d().mo22909i(str, "newInstanceAndCommit replace");
            fm2.beginTransaction().replace(containerId, fragmentFindFragmentByTag, str).commitAllowingStateLoss();
            return fragmentFindFragmentByTag;
        }
        LoadStateFragment loadStateFragment = new LoadStateFragment(listener);
        loadStateFragment.setArguments(bundle);
        C6335d.m22919d().mo22909i(str, "newInstanceAndCommit add");
        fm2.beginTransaction().add(containerId, loadStateFragment, str).commitAllowingStateLoss();
        return loadStateFragment;
    }

    /* renamed from: k9 */
    public static Fragment m51891k9(InterfaceC13458a listener, FragmentManager fm2, int containerId, int stateLoadingResource, int stateRssWhiteColor) {
        String str = f46264l;
        Fragment fragmentFindFragmentByTag = fm2.findFragmentByTag(str);
        Bundle bundle = new Bundle();
        bundle.putInt(f46265m, stateLoadingResource);
        bundle.putInt(f46266n, stateRssWhiteColor);
        if (fragmentFindFragmentByTag != null) {
            C6335d.m22919d().mo22909i(str, "newInstanceAndCommit replace");
            fm2.beginTransaction().replace(containerId, fragmentFindFragmentByTag, str).commitAllowingStateLoss();
            return fragmentFindFragmentByTag;
        }
        LoadStateFragment loadStateFragment = new LoadStateFragment(listener);
        loadStateFragment.setArguments(bundle);
        C6335d.m22919d().mo22909i(str, "newInstanceAndCommit add");
        fm2.beginTransaction().add(containerId, loadStateFragment, str).commitAllowingStateLoss();
        return loadStateFragment;
    }

    @Override // com.chaoxing.mobile.fragment.LoadSateCallback
    public void loadFailed(String loadFailedText, int loadFailedImageResource) {
        if (loadFailedText != null) {
            this.f46268e.setText(loadFailedText);
        } else {
            this.f46268e.setText(C8207R.string.retry_load);
        }
        this.f46271h.setVisibility(0);
        this.f46272i.setVisibility(8);
        if (loadFailedImageResource == 0) {
            this.f46267d.setImageResource(C25727R.drawable.state_loading_fail);
        } else {
            this.f46267d.setImageResource(loadFailedImageResource);
        }
        this.f46269f.setEnabled(true);
    }

    @Override // com.chaoxing.mobile.fragment.LoadSateCallback
    public void loading(String loadingText, int loadingImageResource) {
        if (loadingText != null) {
            this.f46268e.setText(loadingText);
            this.f46273j.setText(loadingText);
        } else {
            String str = this.f46274k;
            if (str != null) {
                this.f46273j.setText(str);
                this.f46268e.setText(this.f46274k);
            } else {
                this.f46268e.setText(C8207R.string.isLoading);
            }
        }
        if (loadingImageResource == 0) {
            this.f46267d.setImageResource(C25727R.drawable.state_loading_fail);
            this.f46271h.setVisibility(8);
            this.f46272i.setVisibility(0);
        } else {
            this.f46267d.setImageResource(loadingImageResource);
        }
        this.f46269f.setEnabled(false);
    }

    @Override // com.chaoxing.mobile.fragment.LoadSateCallback
    public void setLoadingText(String loadingText) {
        this.f46274k = loadingText;
        TextView textView = this.f46273j;
        if (textView != null) {
            textView.setText(loadingText);
        }
    }

    @Override // com.chaoxing.mobile.fragment.LoadSateCallback
    public void loadSuccess(FragmentManager fm2) {
        fm2.beginTransaction().remove(this).commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getArguments().getInt(f46265m) != 0) {
            this.f46272i.setVisibility(8);
            this.f46271h.setVisibility(0);
            this.f46267d.setImageResource(getArguments().getInt(f46265m));
        }
        if (getArguments().getInt(f46266n) == 0) {
            this.f46269f.setBackgroundResource(C8207R.color.white);
        }
        this.f46269f.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        String str = this.f46274k;
        if (str != null) {
            this.f46268e.setText(str);
            this.f46273j.setText(this.f46274k);
        } else {
            this.f46268e.setText(C8207R.string.isLoading);
            this.f46273j.setText(C8207R.string.isLoading);
        }
        InterfaceC13458a interfaceC13458a = this.f46270g;
        if (interfaceC13458a != null) {
            interfaceC13458a.mo51892l8();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_load_state, container, false);
        this.f46269f = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlPbWait);
        this.f46271h = viewInflate.findViewById(C8207R.id.loadContainer);
        this.f46272i = viewInflate.findViewById(C8207R.id.pbWait);
        this.f46273j = (TextView) viewInflate.findViewById(C8207R.id.tvLoading);
        this.f46267d = (ImageView) viewInflate.findViewById(C8207R.id.ivLoad);
        this.f46268e = (TextView) viewInflate.findViewById(C8207R.id.tvLoad);
        String str = this.f46274k;
        if (str != null) {
            this.f46273j.setText(str);
        }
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
}
