package com.chaoxing.mobile.main.p235ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.core.ParentFragment;
import com.chaoxing.mobile.main.p235ui.SubscriptionFragment;
import com.chaoxing.mobile.resource.p246ui.MyAndFriendsSubDataFragment;
import com.fanzhou.widget.FragmentTabHost;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubscriptionParentFragment extends ParentFragment implements FragmentTabHost.InterfaceC26127c {

    /* renamed from: k */
    public static final String f61043k = "action_broadcast_clean_children_fragment";

    /* renamed from: h */
    public SubscriptionFragment.InterfaceC17106j f61044h;

    /* renamed from: i */
    public MyAndFriendsSubDataFragment f61045i;

    /* renamed from: j */
    public CleanChildrenFragment f61046j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CleanChildrenFragment extends BroadcastReceiver {
        public CleanChildrenFragment() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!SubscriptionParentFragment.this.isAdded() || SubscriptionParentFragment.this.f61045i == null) {
                return;
            }
            SubscriptionParentFragment subscriptionParentFragment = SubscriptionParentFragment.this;
            subscriptionParentFragment.m24559v9(subscriptionParentFragment.f61045i);
        }
    }

    /* renamed from: C9 */
    public static void m66291C9(Context context) {
        if (context == null) {
            return;
        }
        LocalBroadcastManager.getInstance(context).sendBroadcast(new Intent("action_broadcast_clean_children_fragment"));
    }

    /* renamed from: E9 */
    private void m66292E9() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_broadcast_clean_children_fragment");
        this.f61046j = new CleanChildrenFragment();
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.f61046j, intentFilter);
    }

    /* renamed from: D9 */
    public MyAndFriendsSubDataFragment m66293D9() {
        return this.f61045i;
    }

    /* renamed from: G9 */
    public void m66295G9(SubscriptionFragment.InterfaceC17106j onEditModeChangedListener) {
        this.f61044h = onEditModeChangedListener;
    }

    /* renamed from: F9 */
    public void m66294F9(boolean editMode) {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(SubscriptionFragment.class.getName());
        if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof SubscriptionFragment)) {
            ((SubscriptionFragment) fragmentFindFragmentByTag).m66277da(editMode);
        }
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: L5 */
    public void mo36086L5() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(MyAndFriendsSubDataFragment.class.getName());
        if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof ChildFragment)) {
            ((ChildFragment) fragmentFindFragmentByTag).mo24540y9();
        }
    }

    @Override // com.chaoxing.core.ParentFragment, com.chaoxing.core.DefaultFragment
    /* renamed from: n9 */
    public void mo24536n9() {
        Fragment fragmentFindFragmentByTag;
        super.mo24536n9();
        if (getChildFragmentManager().getBackStackEntryCount() == 1 && (fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(MyAndFriendsSubDataFragment.class.getName())) != null && (fragmentFindFragmentByTag instanceof ChildFragment)) {
            ((ChildFragment) fragmentFindFragmentByTag).mo24540y9();
        }
    }

    @Override // com.chaoxing.core.ParentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        m66292E9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.f61046j != null) {
            LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.f61046j);
        }
    }

    @Override // com.chaoxing.core.ParentFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.core.ParentFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.core.ParentFragment
    /* renamed from: y9 */
    public void mo24562y9() {
        MyAndFriendsSubDataFragment myAndFriendsSubDataFragmentM84534Db = MyAndFriendsSubDataFragment.m84534Db();
        this.f61045i = myAndFriendsSubDataFragmentM84534Db;
        mo24542Q4(myAndFriendsSubDataFragmentM84534Db, false);
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: h8 */
    public void mo36123h8() {
    }
}
