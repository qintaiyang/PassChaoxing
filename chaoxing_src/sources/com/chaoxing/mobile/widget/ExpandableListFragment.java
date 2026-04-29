package com.chaoxing.mobile.widget;

import android.R;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ExpandableListFragment extends Fragment implements ExpandableListView.OnGroupExpandListener, ExpandableListView.OnGroupCollapseListener, ExpandableListView.OnChildClickListener {

    /* renamed from: n */
    public static final int f86237n = 16711681;

    /* renamed from: o */
    public static final int f86238o = 16711682;

    /* renamed from: p */
    public static final int f86239p = 16711683;

    /* renamed from: q */
    public static final String f86240q = ExpandableListView.class.getSimpleName();

    /* renamed from: d */
    public final Handler f86241d = new Handler();

    /* renamed from: e */
    public final Runnable f86242e = new RunnableC23377a();

    /* renamed from: f */
    public ExpandableListAdapter f86243f;

    /* renamed from: g */
    public ExpandableListView f86244g;

    /* renamed from: h */
    public View f86245h;

    /* renamed from: i */
    public TextView f86246i;

    /* renamed from: j */
    public View f86247j;

    /* renamed from: k */
    public View f86248k;

    /* renamed from: l */
    public CharSequence f86249l;

    /* renamed from: m */
    public boolean f86250m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.ExpandableListFragment$a */
    public class RunnableC23377a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC23377a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ExpandableListView expandableListView = ExpandableListFragment.this.f86244g;
            expandableListView.focusableViewAvailable(expandableListView);
            ExpandableListFragment.this.m93733j9();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public boolean onChildClick(ExpandableListView parent, View v11, int groupPosition, int childPosition, long id2) {
        return false;
    }

    public void setListShown(boolean shown) {
        setListShown(shown, true);
    }

    public void setListShownNoAnimation(boolean shown) {
        setListShown(shown, false);
    }

    public final void ensureList() {
        if (this.f86244g != null) {
            return;
        }
        View view = getView();
        if (view == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (view instanceof ExpandableListView) {
            this.f86244g = (ExpandableListView) view;
        } else {
            TextView textView = (TextView) view.findViewById(16711681);
            this.f86246i = textView;
            if (textView == null) {
                this.f86245h = view.findViewById(R.id.empty);
            } else {
                textView.setVisibility(8);
            }
            this.f86247j = view.findViewById(16711682);
            this.f86248k = view.findViewById(16711683);
            View viewFindViewById = view.findViewById(R.id.list);
            if (!(viewFindViewById instanceof ExpandableListView)) {
                if (viewFindViewById != null) {
                    throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                }
                throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
            }
            ExpandableListView expandableListView = (ExpandableListView) viewFindViewById;
            this.f86244g = expandableListView;
            View view2 = this.f86245h;
            if (view2 != null) {
                expandableListView.setEmptyView(view2);
            } else {
                CharSequence charSequence = this.f86249l;
                if (charSequence != null) {
                    this.f86246i.setText(charSequence);
                    this.f86244g.setEmptyView(this.f86246i);
                }
            }
        }
        this.f86250m = true;
        this.f86244g.setOnGroupExpandListener(this);
        this.f86244g.setOnGroupCollapseListener(this);
        this.f86244g.setOnChildClickListener(this);
        ExpandableListAdapter expandableListAdapter = this.f86243f;
        if (expandableListAdapter != null) {
            this.f86243f = null;
            m93734k9(expandableListAdapter);
        } else if (this.f86247j != null) {
            setListShown(false, false);
        }
        this.f86241d.post(this.f86242e);
    }

    /* renamed from: i9 */
    public ExpandableListAdapter m93732i9() {
        return this.f86243f;
    }

    /* renamed from: k9 */
    public void m93734k9(ExpandableListAdapter adapter) {
        boolean z11 = this.f86243f != null;
        this.f86243f = adapter;
        ExpandableListView expandableListView = this.f86244g;
        if (expandableListView != null) {
            expandableListView.setAdapter(adapter);
            if (this.f86250m || z11) {
                return;
            }
            setListShown(true, getView().getWindowToken() != null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f86241d.removeCallbacks(this.f86242e);
        this.f86244g = null;
        this.f86250m = false;
        this.f86248k = null;
        this.f86247j = null;
        this.f86245h = null;
        this.f86246i = null;
        super.onDestroyView();
    }

    public final void setListShown(boolean shown, boolean animate) {
        ensureList();
        View view = this.f86247j;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.f86250m == shown) {
            return;
        }
        this.f86250m = shown;
        if (shown) {
            if (animate) {
                view.startAnimation(AnimationUtils.loadAnimation(getActivity(), R.anim.fade_out));
                this.f86248k.startAnimation(AnimationUtils.loadAnimation(getActivity(), R.anim.fade_in));
            } else {
                view.clearAnimation();
                this.f86248k.clearAnimation();
            }
            this.f86247j.setVisibility(8);
            this.f86248k.setVisibility(0);
            return;
        }
        if (animate) {
            view.startAnimation(AnimationUtils.loadAnimation(getActivity(), R.anim.fade_in));
            this.f86248k.startAnimation(AnimationUtils.loadAnimation(getActivity(), R.anim.fade_out));
        } else {
            view.clearAnimation();
            this.f86248k.clearAnimation();
        }
        this.f86247j.setVisibility(0);
        this.f86248k.setVisibility(8);
    }

    public ListView getListView() {
        ensureList();
        return this.f86244g;
    }

    public long getSelectedItemId() {
        ensureList();
        return this.f86244g.getSelectedItemId();
    }

    public int getSelectedItemPosition() {
        ensureList();
        return this.f86244g.getSelectedItemPosition();
    }

    /* renamed from: j9 */
    public void m93733j9() {
        int height;
        C6335d.m22919d().mo22909i(f86240q, "indicator right:" + (this.f86244g.getRight() - C6514d.m23592a(getActivity(), 75.0f)) + ", width:" + this.f86244g.getWidth());
        if (C6515e.m23596a(getActivity()).getWidth() < C6515e.m23596a(getActivity()).getHeight()) {
            height = C6515e.m23596a(getActivity()).getWidth();
        } else {
            height = C6515e.m23596a(getActivity()).getHeight();
        }
        this.f86244g.setIndicatorBounds((int) (height - C6514d.m23592a(getActivity(), 75.0f)), height);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        FragmentActivity activity = getActivity();
        FrameLayout frameLayout = new FrameLayout(activity);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(activity, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(getActivity());
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ExpandableListView expandableListView = new ExpandableListView(getActivity());
        expandableListView.setId(R.id.list);
        expandableListView.setDrawSelectorOnTop(false);
        frameLayout2.addView(expandableListView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return frameLayout;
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
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ensureList();
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    public void setEmptyText(CharSequence text) {
        ensureList();
        TextView textView = this.f86246i;
        if (textView != null) {
            textView.setText(text);
            if (this.f86249l == null) {
                this.f86244g.setEmptyView(this.f86246i);
            }
            this.f86249l = text;
            return;
        }
        throw new IllegalStateException("Can't be used with a custom content view");
    }

    public void setSelection(int position) {
        ensureList();
        this.f86244g.setSelection(position);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    public void onGroupCollapse(int groupPosition) {
    }

    public void onGroupExpand(int groupPosition) {
    }
}
