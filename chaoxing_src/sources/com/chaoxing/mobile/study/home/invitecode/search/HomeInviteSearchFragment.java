package com.chaoxing.mobile.study.home.invitecode.search;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import org.greenrobot.eventbus.EventBus;
import p816oj.C38151a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HomeInviteSearchFragment extends BaseInviteSearchFragment {

    /* renamed from: m */
    public int f81714m = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.search.HomeInviteSearchFragment$a */
    public class C22173a implements InviteCodeHelper.InterfaceC22151l {

        /* renamed from: a */
        public final /* synthetic */ InviteCode f81715a;

        public C22173a(final InviteCode val$inviteCode) {
            this.f81715a = val$inviteCode;
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22151l
        /* renamed from: a */
        public void mo88215a(boolean isCancel, String msg) {
            HomeInviteSearchFragment.this.m88273l9();
            if (!TextUtils.isEmpty(msg)) {
                C6518a.m23606k(HomeInviteSearchFragment.this.getContext(), msg).m23623s();
            }
            if (isCancel) {
                HomeInviteSearchFragment.this.getActivity().finish();
            }
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22151l
        /* renamed from: b */
        public void mo88216b(String msg) {
            HomeInviteSearchFragment.this.m88273l9();
            if (TextUtils.isEmpty(msg)) {
                return;
            }
            C6518a.m23606k(HomeInviteSearchFragment.this.getContext(), msg).m23623s();
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22151l
        /* renamed from: f */
        public void mo88217f() {
            HomeInviteSearchFragment.this.m88275r9();
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22151l
        public void onSuccess() {
            HomeInviteSearchFragment.this.m88273l9();
            if (HomeInviteSearchFragment.this.f81714m == 2) {
                C38151a c38151a = new C38151a(2);
                c38151a.f140942b = this.f81715a;
                EventBus.getDefault().post(c38151a);
            } else {
                EventBus.getDefault().post(new C38151a(1));
            }
            HomeInviteSearchFragment.this.getActivity().finish();
        }
    }

    /* renamed from: u9 */
    public static HomeInviteSearchFragment m88287u9(int from) {
        HomeInviteSearchFragment homeInviteSearchFragment = new HomeInviteSearchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("from", from);
        homeInviteSearchFragment.setArguments(bundle);
        return homeInviteSearchFragment;
    }

    @Override // com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment
    /* renamed from: p9 */
    public void mo88270p9(InviteCode inviteCode) {
        this.f81699e.m88290b();
        InviteCodeHelper.m88175J((AppCompatActivity) getActivity(), inviteCode, this.f81714m == 0, new C22173a(inviteCode));
    }

    @Override // com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment
    /* renamed from: k9 */
    public void mo88267k9() {
        getActivity().finish();
    }

    @Override // com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment
    /* renamed from: n9 */
    public void mo88268n9() {
        if (getArguments() != null) {
            this.f81714m = getArguments().getInt("from");
        }
        this.f81704j.clear();
        InviteCodeData inviteCodeDataM88235p = InviteCodeManager.m88225n().m88235p(getContext());
        if (inviteCodeDataM88235p != null && inviteCodeDataM88235p.getList() != null) {
            this.f81704j.addAll(inviteCodeDataM88235p.getList());
        }
    }

    @Override // com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment
    /* renamed from: o9 */
    public void mo88269o9() {
    }
}
