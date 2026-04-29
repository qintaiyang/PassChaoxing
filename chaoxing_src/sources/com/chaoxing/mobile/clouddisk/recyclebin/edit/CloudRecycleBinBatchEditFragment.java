package com.chaoxing.mobile.clouddisk.recyclebin.edit;

import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.viewmodel.CloudRecycleBinViewModel;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainSwipeRecyclerView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudRecycleBinBatchEditFragment extends BaseFragment implements InterfaceC37621c, CToolbar.InterfaceC8173c, View.OnClickListener {

    /* renamed from: e */
    public CToolbar f35098e;

    /* renamed from: f */
    public MainSwipeRecyclerView f35099f;

    /* renamed from: g */
    public TextView f35100g;

    /* renamed from: h */
    public TextView f35101h;

    /* renamed from: i */
    public View f35102i;

    /* renamed from: j */
    public CloudBatchEditAdapter f35103j;

    /* renamed from: k */
    public CloudRecycleBinViewModel f35104k;

    /* renamed from: l */
    public final Observer<CloudBaseResponse> f35105l = new C10395b();

    /* renamed from: m */
    public final CloudBatchEditAdapter.InterfaceC10277f f35106m = new C10398e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.edit.CloudRecycleBinBatchEditFragment$a */
    public class C10394a implements Observer<List<CloudDiskFile1>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<CloudDiskFile1> list) {
            if (C33960f.m137141q(list)) {
                CloudRecycleBinBatchEditFragment.this.f35103j.m39252y(list);
                CloudRecycleBinBatchEditFragment.this.f35103j.notifyDataSetChanged();
            }
        }

        public C10394a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.edit.CloudRecycleBinBatchEditFragment$b */
    public class C10395b implements Observer<CloudBaseResponse> {
        public C10395b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CloudBaseResponse response) {
            if (response != null) {
                C6518a.m23606k(CloudRecycleBinBatchEditFragment.this.getContext(), response.getMsg()).m23623s();
                if (response.getResult()) {
                    CloudRecycleBinBatchEditFragment.this.m39635q9(true);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.edit.CloudRecycleBinBatchEditFragment$c */
    public class DialogInterfaceOnClickListenerC10396c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10396c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.edit.CloudRecycleBinBatchEditFragment$d */
    public class DialogInterfaceOnClickListenerC10397d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10397d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CloudRecycleBinBatchEditFragment.this.m39634o9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.edit.CloudRecycleBinBatchEditFragment$e */
    public class C10398e implements CloudBatchEditAdapter.InterfaceC10277f {
        public C10398e() {
        }

        @Override // com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter.InterfaceC10277f
        /* renamed from: a */
        public boolean mo39254a(CloudDiskFile1 item) {
            return CloudRecycleBinBatchEditFragment.this.f35104k.m41314o().contains(item);
        }

        @Override // com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter.InterfaceC10277f
        /* renamed from: c */
        public void mo39256c(boolean select, CloudDiskFile1 item) {
            CloudRecycleBinBatchEditFragment.this.f35104k.m41323y(select, item);
            CloudRecycleBinBatchEditFragment.this.m39641w9();
        }

        @Override // com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter.InterfaceC10277f
        /* renamed from: b */
        public void mo39255b(RecyclerView.ViewHolder holder) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o9 */
    public void m39634o9() {
        this.f35104k.m41309j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q9 */
    public void m39635q9(boolean refresh) {
        this.f35104k.m41317r(refresh);
    }

    /* renamed from: s9 */
    public static CloudRecycleBinBatchEditFragment m39637s9() {
        return new CloudRecycleBinBatchEditFragment();
    }

    /* renamed from: t9 */
    private void m39638t9() {
        this.f35104k.m41313n().observe(getViewLifecycleOwner(), this.f35105l);
        this.f35104k.m41318s().observe(getViewLifecycleOwner(), new C10394a());
    }

    /* renamed from: u9 */
    private void m39639u9() {
        this.f35099f.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f35099f.setAutoLoadMore(false);
        this.f35099f.setOnItemClickListener(this);
        CloudBatchEditAdapter cloudBatchEditAdapter = new CloudBatchEditAdapter(getContext());
        this.f35103j = cloudBatchEditAdapter;
        cloudBatchEditAdapter.m39252y(this.f35104k.m41315p());
        this.f35103j.m39239M(false);
        this.f35103j.m39230D(this.f35106m);
        this.f35099f.setAdapter(this.f35103j);
    }

    /* renamed from: v9 */
    private void m39640v9() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getResources().getString(C8207R.string.cloud_delete));
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC10396c());
        customerDialog.m24869N(getResources().getString(C25727R.string.delete), new DialogInterfaceOnClickListenerC10397d());
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w9 */
    public void m39641w9() {
        if (this.f35104k.m41322x()) {
            this.f35098e.getLeftAction2().setText(getString(C25727R.string.public_cancel_select_all));
        } else {
            this.f35098e.getLeftAction2().setText(getString(C25727R.string.public_select_all));
        }
        this.f35098e.getLeftAction2().setTextColor(Color.parseColor(WheelView.f45509w));
        this.f35098e.getLeftAction2().setVisibility(0);
        if (this.f35104k.m41314o().size() <= 0) {
            this.f35102i.setVisibility(8);
        } else if (this.f35102i.getVisibility() == 8) {
            this.f35102i.setVisibility(0);
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f35098e = (CToolbar) view.findViewById(C8207R.id.toolbar);
        View viewFindViewById = view.findViewById(C8207R.id.ll_batch_edit);
        this.f35102i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f35099f = (MainSwipeRecyclerView) view.findViewById(C8207R.id.rv_cloud);
        this.f35100g = (TextView) view.findViewById(C8207R.id.tv_batch_delete);
        this.f35101h = (TextView) view.findViewById(C8207R.id.tv_batch_rollback);
        this.f35098e.setOnActionClickListener(this);
        this.f35100g.setOnClickListener(this);
        this.f35101h.setOnClickListener(this);
    }

    /* renamed from: p9 */
    public final void m39642p9() {
        this.f35104k.m41310k();
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar toolbar, View actionView) {
        if (actionView == toolbar.getLeftAction()) {
            getActivity().onBackPressed();
            return;
        }
        if (actionView == toolbar.getLeftAction2()) {
            if (this.f35104k.m41322x()) {
                this.f35104k.m41314o().clear();
            } else {
                this.f35104k.m41314o().clear();
                this.f35104k.m41314o().addAll(this.f35104k.m41315p());
            }
            this.f35103j.notifyDataSetChanged();
            m39641w9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f35098e.setTitle(C8207R.string.common_batch_edit);
        m39639u9();
        m39638t9();
        m39636r9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (C33960f.m137133i()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11 == this.f35100g) {
            m39640v9();
        } else if (v11 == this.f35101h) {
            m39642p9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f35104k = (CloudRecycleBinViewModel) new ViewModelProvider(getActivity()).get(CloudRecycleBinViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_cloud_recycle_bin_batch_edit, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f35104k.m41314o().clear();
        this.f35104k.m41321w().postValue(null);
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

    /* renamed from: r9 */
    private void m39636r9() {
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
    }
}
