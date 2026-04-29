package com.chaoxing.mobile.chat.p217ui;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.HubFragment;
import com.fanzhou.widget.FragmentTabHost;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationParentFragment extends HubFragment implements FragmentTabHost.InterfaceC26127c {

    /* renamed from: f */
    public ConversationListFragment f31516f;

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: L5 */
    public void mo36086L5() {
        ConversationListFragment conversationListFragment = this.f31516f;
        if (conversationListFragment == null || !conversationListFragment.isAdded()) {
            return;
        }
        this.f31516f.m36111Ya(true);
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: h8 */
    public void mo36123h8() {
        ConversationListFragment conversationListFragment = this.f31516f;
        if (conversationListFragment == null || !conversationListFragment.isAdded()) {
            return;
        }
        this.f31516f.m36111Ya(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        ConversationListFragment conversationListFragmentM36035Va = ConversationListFragment.m36035Va(null);
        this.f31516f = conversationListFragmentM36035Va;
        m22180k9(conversationListFragmentM36035Va, false, true);
    }
}
