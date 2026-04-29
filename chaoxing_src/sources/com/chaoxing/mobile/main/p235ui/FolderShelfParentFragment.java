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
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.mobile.main.p235ui.SubscriptionFragment;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.FolderShelfFragment;
import com.fanzhou.C25727R;
import com.fanzhou.widget.FragmentTabHost;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FolderShelfParentFragment extends HubFragment implements FragmentTabHost.InterfaceC26127c {

    /* renamed from: i */
    public static final String f60723i = "action_broadcast_clean_children_fragment";

    /* renamed from: f */
    public SubscriptionFragment.InterfaceC17106j f60724f;

    /* renamed from: g */
    public FolderShelfFragment f60725g;

    /* renamed from: h */
    public CleanChildrenFragment f60726h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CleanChildrenFragment extends BroadcastReceiver {
        public CleanChildrenFragment() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!FolderShelfParentFragment.this.isAdded() || FolderShelfParentFragment.this.f60725g == null) {
                return;
            }
            FolderShelfParentFragment folderShelfParentFragment = FolderShelfParentFragment.this;
            folderShelfParentFragment.m66013q9(folderShelfParentFragment.f60725g);
        }
    }

    /* renamed from: o9 */
    public static void m66011o9(Context context) {
        if (context == null) {
            return;
        }
        LocalBroadcastManager.getInstance(context).sendBroadcast(new Intent("action_broadcast_clean_children_fragment"));
    }

    /* renamed from: p9 */
    public FolderShelfFragment m66012p9() {
        return this.f60725g;
    }

    /* renamed from: r9 */
    public final void m66014r9() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_broadcast_clean_children_fragment");
        this.f60726h = new CleanChildrenFragment();
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.f60726h, intentFilter);
    }

    /* renamed from: t9 */
    public void m66016t9(SubscriptionFragment.InterfaceC17106j onEditModeChangedListener) {
        this.f60724f = onEditModeChangedListener;
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: L5 */
    public void mo36086L5() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(FolderShelfFragment.class.getName());
        if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof ChildFragment)) {
            ((ChildFragment) fragmentFindFragmentByTag).mo24540y9();
        }
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        m66017u9();
        m66014r9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.f60726h != null) {
            LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.f60726h);
        }
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: q9 */
    public void m66013q9(Fragment parent) {
        getChildFragmentManager().beginTransaction().replace(C25727R.id.fl_container, parent, parent.getClass().getName()).commitAllowingStateLoss();
    }

    /* renamed from: s9 */
    public void m66015s9(boolean editMode) {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(SubscriptionFragment.class.getName());
        if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof SubscriptionFragment)) {
            ((SubscriptionFragment) fragmentFindFragmentByTag).m66277da(editMode);
        }
    }

    /* renamed from: u9 */
    public void m66017u9() {
        Resource resource;
        Bundle bundleExtra = getActivity().getIntent().getBundleExtra("data");
        if (bundleExtra != null) {
            resource = (Resource) bundleExtra.getParcelable("resource");
        } else {
            resource = null;
        }
        FolderShelfFragment folderShelfFragmentM84401Z9 = FolderShelfFragment.m84401Z9(ResourceClassBridge.m82692k(resource), null, null);
        this.f60725g = folderShelfFragmentM84401Z9;
        m22179j9(folderShelfFragmentM84401Z9);
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: h8 */
    public void mo36123h8() {
    }
}
