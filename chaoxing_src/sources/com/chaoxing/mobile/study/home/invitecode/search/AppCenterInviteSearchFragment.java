package com.chaoxing.mobile.study.home.invitecode.search;

import android.content.Intent;
import bo.C3006e;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AppCenterInviteSearchFragment extends BaseInviteSearchFragment {
    /* renamed from: t9 */
    public static AppCenterInviteSearchFragment m88266t9() {
        return new AppCenterInviteSearchFragment();
    }

    @Override // com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment
    /* renamed from: n9 */
    public void mo88268n9() {
        this.f81704j.clear();
        List<InviteCode> listM4541b = C3006e.m4541b(C3006e.f3239b);
        if (listM4541b != null) {
            this.f81704j.addAll(listM4541b);
        }
    }

    @Override // com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        C3006e.m4540a(C3006e.f3239b);
        super.onDestroyView();
    }

    @Override // com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment
    /* renamed from: p9 */
    public void mo88270p9(InviteCode inviteCode) {
        Intent intent = new Intent();
        intent.putExtra("invite_code", inviteCode);
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    @Override // com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment
    /* renamed from: k9 */
    public void mo88267k9() {
        getActivity().finish();
    }

    @Override // com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment
    /* renamed from: o9 */
    public void mo88269o9() {
    }
}
