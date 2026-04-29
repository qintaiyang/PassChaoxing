package com.chaoxing.mobile.downloadcenter.p227ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.DownloadCenterEditorAdapter;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.downloadspecial.ChapterDecoration;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DownloadCenterEditorFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener {

    /* renamed from: e */
    public Activity f41464e;

    /* renamed from: f */
    public Button f41465f;

    /* renamed from: g */
    public Button f41466g;

    /* renamed from: h */
    public TextView f41467h;

    /* renamed from: i */
    public View f41468i;

    /* renamed from: j */
    public TextView f41469j;

    /* renamed from: l */
    public DownloadCenterEditorAdapter f41471l;

    /* renamed from: m */
    public RecyclerView f41472m;

    /* renamed from: n */
    public ChapterDecoration f41473n;

    /* renamed from: p */
    public View f41475p;

    /* renamed from: k */
    public ArrayList<DownloadTask> f41470k = new ArrayList<>();

    /* renamed from: o */
    public ArrayList<DownloadTask> f41474o = new ArrayList<>();

    /* renamed from: q */
    public boolean f41476q = false;

    /* renamed from: r */
    public ArrayList<DownloadTask> f41477r = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterEditorFragment$a */
    public class C12051a implements DownloadCenterEditorAdapter.InterfaceC12041d {
        @Override // com.chaoxing.mobile.downloadcenter.DownloadCenterEditorAdapter.InterfaceC12041d
        /* renamed from: a */
        public void mo46403a(DownloadTask task) {
            for (int i11 = 0; i11 < DownloadCenterEditorFragment.this.f41474o.size(); i11++) {
                if (((DownloadTask) DownloadCenterEditorFragment.this.f41474o.get(i11)).getId().equals(task.getId())) {
                    DownloadCenterEditorFragment.this.f41474o.remove(i11);
                }
            }
            DownloadCenterEditorFragment.this.m46469p9();
            DownloadCenterEditorFragment.this.m46470s9();
        }

        @Override // com.chaoxing.mobile.downloadcenter.DownloadCenterEditorAdapter.InterfaceC12041d
        /* renamed from: c */
        public boolean mo46405c(DownloadTask task) {
            for (int i11 = 0; i11 < DownloadCenterEditorFragment.this.f41474o.size(); i11++) {
                if (((DownloadTask) DownloadCenterEditorFragment.this.f41474o.get(i11)).getId().equals(task.getId())) {
                    return true;
                }
            }
            return false;
        }

        public C12051a() {
        }

        @Override // com.chaoxing.mobile.downloadcenter.DownloadCenterEditorAdapter.InterfaceC12041d
        /* renamed from: b */
        public void mo46404b(DownloadTask task) {
            if (DownloadCenterEditorFragment.this.f41474o.contains(task)) {
                return;
            }
            DownloadCenterEditorFragment.this.f41474o.add(task);
            DownloadCenterEditorFragment.this.m46469p9();
            DownloadCenterEditorFragment.this.m46470s9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterEditorFragment$b */
    public class DialogInterfaceOnClickListenerC12052b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f41479a;

        public DialogInterfaceOnClickListenerC12052b(final CustomerDialog val$cd) {
            this.f41479a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f41479a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterEditorFragment$c */
    public class DialogInterfaceOnClickListenerC12053c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12053c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            DownloadCenterEditorFragment.this.m46468o9();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    private void initView(View rootView) {
        View viewFindViewById = rootView.findViewById(C8207R.id.viewTitleBar);
        this.f41465f = (Button) viewFindViewById.findViewById(C8207R.id.btnLeft);
        Button button = (Button) viewFindViewById.findViewById(C8207R.id.btnLeft2);
        this.f41466g = button;
        button.setVisibility(0);
        this.f41466g.setText(getString(C8207R.string.downloadres_selectAll));
        this.f41466g.setTextColor(Color.parseColor(WheelView.f45509w));
        TextView textView = (TextView) viewFindViewById.findViewById(C8207R.id.tvTitle);
        this.f41467h = textView;
        textView.setText(getString(C8207R.string.myfriend_multipartEdit));
        View viewFindViewById2 = rootView.findViewById(C8207R.id.rlBottomOpt);
        this.f41468i = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f41469j = (TextView) rootView.findViewById(C8207R.id.tvDel);
        this.f41472m = (RecyclerView) rootView.findViewById(C8207R.id.rvLists);
        View viewFindViewById3 = rootView.findViewById(C8207R.id.emptyView);
        this.f41475p = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        this.f41472m.setLayoutManager(new LinearLayoutManager(this.f41464e));
        ChapterDecoration chapterDecoration = new ChapterDecoration();
        this.f41473n = chapterDecoration;
        chapterDecoration.m46537a(this.f41464e.getResources().getColor(C8207R.color.gray_color));
        this.f41473n.m46538b(1);
        this.f41472m.addItemDecoration(this.f41473n);
    }

    /* renamed from: m9 */
    private void m46464m9() {
        this.f41466g.setOnClickListener(this);
        this.f41465f.setOnClickListener(this);
        this.f41469j.setOnClickListener(this);
        this.f41471l.m46401r(new C12051a());
    }

    /* renamed from: n9 */
    public static DownloadCenterEditorFragment m46465n9(Bundle data) {
        DownloadCenterEditorFragment downloadCenterEditorFragment = new DownloadCenterEditorFragment();
        downloadCenterEditorFragment.setArguments(data);
        return downloadCenterEditorFragment;
    }

    /* renamed from: q9 */
    private void m46466q9() {
        if (this.f41474o.size() != this.f41470k.size()) {
            this.f41474o.clear();
            this.f41474o.addAll(this.f41470k);
        } else {
            this.f41474o.clear();
        }
        m46469p9();
        m46470s9();
        this.f41471l.notifyDataSetChanged();
    }

    /* renamed from: r9 */
    private void m46467r9() {
        CustomerDialog customerDialog = new CustomerDialog(this.f41464e);
        customerDialog.m24858C(getString(C8207R.string.something_xuexitong_isdelete));
        customerDialog.m24864I(getString(C8207R.string.something_xuexitong_cancle), new DialogInterfaceOnClickListenerC12052b(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.something_xuexitong_ok), new DialogInterfaceOnClickListenerC12053c());
        customerDialog.show();
    }

    /* renamed from: o9 */
    public final void m46468o9() {
        this.f41477r.addAll(this.f41474o);
        for (int i11 = 0; i11 < this.f41474o.size(); i11++) {
            this.f41470k.remove(this.f41474o.get(i11));
        }
        this.f41474o.clear();
        m46469p9();
        m46470s9();
        this.f41471l.notifyDataSetChanged();
        if (this.f41470k.isEmpty()) {
            this.f41475p.setVisibility(0);
            this.f41466g.setVisibility(8);
        }
        this.f41476q = true;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (!this.f41476q) {
            getActivity().finish();
            return false;
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("select", this.f41477r);
        intent.putExtras(bundle);
        getActivity().setResult(-1, intent);
        getActivity().finish();
        return false;
    }

    /* renamed from: p9 */
    public void m46469p9() {
        if (this.f41474o.size() != this.f41470k.size() || this.f41470k.isEmpty()) {
            this.f41466g.setText(getString(C8207R.string.downloadres_selectAll));
        } else {
            this.f41466g.setText(getString(C8207R.string.downloadres_cancle_selectAll));
        }
    }

    /* renamed from: s9 */
    public void m46470s9() {
        if (this.f41474o.isEmpty()) {
            this.f41468i.setVisibility(8);
        } else {
            this.f41468i.setVisibility(0);
        }
    }

    /* renamed from: l9 */
    private void m46463l9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("lists");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            this.f41470k.addAll(parcelableArrayList);
            DownloadCenterEditorAdapter downloadCenterEditorAdapter = new DownloadCenterEditorAdapter(this.f41464e, this.f41470k);
            this.f41471l = downloadCenterEditorAdapter;
            this.f41472m.setAdapter(downloadCenterEditorAdapter);
            return;
        }
        this.f41475p.setVisibility(0);
        this.f41466g.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f41464e = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft2) {
            m46466q9();
        } else if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.tvDel) {
            m46467r9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_downloadcenter_editor, (ViewGroup) null);
        initView(viewInflate);
        m46463l9();
        m46464m9();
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
