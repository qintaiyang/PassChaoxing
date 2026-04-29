package com.chaoxing.mobile.study.account;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.account.NationalCodeAdapter;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NationalCodeSearchFragment extends BaseFragment {

    /* renamed from: e */
    public RecyclerView f81469e;

    /* renamed from: f */
    public TextView f81470f;

    /* renamed from: i */
    public NationalCodeAdapter f81473i;

    /* renamed from: j */
    public boolean f81474j;

    /* renamed from: g */
    public ArrayList<NationalCode> f81471g = new ArrayList<>();

    /* renamed from: h */
    public ArrayList<NationalCode> f81472h = new ArrayList<>();

    /* renamed from: k */
    public Handler f81475k = new Handler();

    /* renamed from: l */
    public NationalCodeAdapter.InterfaceC22068d f81476l = new C22069a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.NationalCodeSearchFragment$a */
    public class C22069a implements NationalCodeAdapter.InterfaceC22068d {
        public C22069a() {
        }

        @Override // com.chaoxing.mobile.study.account.NationalCodeAdapter.InterfaceC22068d
        /* renamed from: a */
        public void mo87966a(NationalCode code) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("nationalCode", code);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            NationalCodeSearchFragment.this.getActivity().setResult(-1, intent);
            NationalCodeSearchFragment.this.getActivity().finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.NationalCodeSearchFragment$b */
    public class C22070b extends Thread {
        final /* synthetic */ List val$nationalCodes;
        final /* synthetic */ String val$searchKey;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.account.NationalCodeSearchFragment$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resultCodes;

            public a(final List val$resultCodes) {
                this.val$resultCodes = val$resultCodes;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NationalCodeSearchFragment.this.f81472h.clear();
                NationalCodeSearchFragment.this.f81472h.addAll(this.val$resultCodes);
                NationalCodeSearchFragment.this.f81473i.notifyDataSetChanged();
                if (NationalCodeSearchFragment.this.f81472h.isEmpty()) {
                    NationalCodeSearchFragment.this.f81470f.setVisibility(0);
                } else {
                    NationalCodeSearchFragment.this.f81470f.setVisibility(8);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C22070b(final String val$searchKey, final List val$nationalCodes) {
            this.val$searchKey = val$searchKey;
            this.val$nationalCodes = val$nationalCodes;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String upperCase = this.val$searchKey.toUpperCase();
            ArrayList arrayList = new ArrayList();
            for (NationalCode nationalCode : this.val$nationalCodes) {
                String strReplace = (nationalCode.getZh() == null ? "" : nationalCode.getZh()).replace(" ", "");
                String strReplace2 = (nationalCode.getInitials() == null ? "" : nationalCode.getInitials().toUpperCase()).replace(" ", "");
                String strReplace3 = (nationalCode.getEn() == null ? "" : nationalCode.getEn().toUpperCase()).replace(" ", "");
                String strReplace4 = (nationalCode.getPinyin() == null ? "" : nationalCode.getPinyin().toUpperCase()).replace(" ", "");
                if ((nationalCode.getCode() != null ? nationalCode.getCode() : "").contains(upperCase)) {
                    arrayList.add(nationalCode);
                } else if (NationalCodeSearchFragment.this.f81474j && (strReplace.contains(upperCase) || strReplace2.contains(upperCase) || strReplace4.contains(upperCase))) {
                    arrayList.add(nationalCode);
                } else if (!NationalCodeSearchFragment.this.f81474j && strReplace3.contains(upperCase)) {
                    arrayList.add(nationalCode);
                }
            }
            NationalCodeSearchFragment.this.f81475k.post(new a(arrayList));
        }
    }

    private void initView(View rootView) {
        RecyclerView recyclerView = (RecyclerView) rootView.findViewById(C8207R.id.rv_code_search);
        this.f81469e = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        boolean zM88041a = C22098d.m88041a(getContext());
        this.f81474j = zM88041a;
        NationalCodeAdapter nationalCodeAdapter = new NationalCodeAdapter(this.f81472h, zM88041a);
        this.f81473i = nationalCodeAdapter;
        nationalCodeAdapter.m87969p(this.f81476l);
        this.f81469e.setAdapter(this.f81473i);
        this.f81470f = (TextView) rootView.findViewById(C8207R.id.tvTip);
    }

    /* renamed from: d */
    public void m87975d(String searchKey) {
        ArrayList<NationalCode> arrayList = this.f81471g;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (C26117w.m106865q(searchKey)) {
            this.f81472h.clear();
            this.f81473i.notifyDataSetChanged();
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f81471g);
            new C22070b(searchKey, arrayList2).start();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        ArrayList parcelableArrayList = getArguments().getParcelableArrayList("nationalCodes");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            this.f81471g.addAll(parcelableArrayList);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_national_code_search, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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
}
