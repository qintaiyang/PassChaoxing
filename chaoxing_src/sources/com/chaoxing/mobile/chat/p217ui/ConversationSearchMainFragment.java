package com.chaoxing.mobile.chat.p217ui;

import am.C0164d;
import am.InterfaceC0165e;
import am.InterfaceC0166f;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SearchForChoiceModelFragment;
import p740le.C37443h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationSearchMainFragment extends SearchForChoiceModelFragment {

    /* renamed from: u */
    public String f31650u;

    @Override // com.chaoxing.mobile.app.SearchForChoiceModelFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        m31707z9(true);
        this.f27023e = 60;
        m36401D9();
        super.onCreate(savedInstanceState);
    }

    /* renamed from: C9 */
    private String m36400C9(int range) {
        return range == 61 ? getString(C8207R.string.pcenter_contents_contants) : range == 62 ? getString(C8207R.string.pcenter_wechat_groupchatname) : range == 63 ? getString(C8207R.string.message_chat_history) : range == 64 ? getString(C8207R.string.in_box) : getString(C8207R.string.comment_serarch);
    }

    @Override // com.chaoxing.mobile.app.SearchForChoiceModelFragment
    /* renamed from: r9 */
    public String mo31702r9() {
        return !TextUtils.isEmpty(this.f31650u) ? this.f31650u : m36400C9(this.f27023e);
    }

    @Override // com.chaoxing.mobile.app.SearchForChoiceModelFragment
    /* renamed from: t9 */
    public InterfaceC0165e mo31703t9() {
        return this.f27023e == 60 ? new ConversationListFragment() : new ConversationSearchFragment();
    }

    @Override // com.chaoxing.mobile.app.SearchForChoiceModelFragment
    /* renamed from: x9 */
    public void mo31705x9(String keyword) {
        InterfaceC0165e interfaceC0165e = this.f27033o;
        if (interfaceC0165e instanceof InterfaceC0166f) {
            ((InterfaceC0166f) interfaceC0165e).mo928I1(keyword.trim(), this.f27023e);
        } else if (interfaceC0165e != null) {
            interfaceC0165e.mo925N8(keyword.trim());
        }
    }

    /* renamed from: D9 */
    private void m36401D9() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f27023e = arguments.getInt(C0164d.f693a, 60);
            this.f31650u = arguments.getString(C0164d.f695b);
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C37443h.m153810a(this.f27026h);
    }
}
