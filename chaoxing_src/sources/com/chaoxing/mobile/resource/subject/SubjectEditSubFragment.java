package com.chaoxing.mobile.resource.subject;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.C21092c0;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResSubjectEditorAdapter;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.SubjectFolderCreatorActivity;
import com.chaoxing.mobile.resource.SubjectListEditorActivity;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.SwipeBackLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import ml.C37769f;
import n30.InterfaceC37865b;
import n30.InterfaceC37867d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubjectEditSubFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: F */
    public static final int f78154F = 36896;

    /* renamed from: G */
    public static final int f78155G = 36897;

    /* renamed from: e */
    public CToolbar f78161e;

    /* renamed from: f */
    public SwipeRecyclerView f78162f;

    /* renamed from: g */
    public View f78163g;

    /* renamed from: h */
    public Button f78164h;

    /* renamed from: i */
    public Button f78165i;

    /* renamed from: j */
    public View f78166j;

    /* renamed from: k */
    public TextView f78167k;

    /* renamed from: l */
    public Activity f78168l;

    /* renamed from: m */
    public Resource f78169m;

    /* renamed from: o */
    public ResSubjectEditorAdapter f78171o;

    /* renamed from: p */
    public C37769f f78172p;

    /* renamed from: q */
    public int f78173q;

    /* renamed from: r */
    public String f78174r;

    /* renamed from: s */
    public int f78175s;

    /* renamed from: n */
    public List<Resource> f78170n = new ArrayList();

    /* renamed from: t */
    public List<Resource> f78176t = new ArrayList();

    /* renamed from: u */
    public boolean f78177u = false;

    /* renamed from: v */
    public CToolbar.InterfaceC8173c f78178v = new C21260k();

    /* renamed from: w */
    public C21092c0.k f78179w = new C21261l();

    /* renamed from: x */
    public C21092c0.j f78180x = new C21262m();

    /* renamed from: y */
    public InterfaceC37865b f78181y = new C21263n();

    /* renamed from: z */
    public InterfaceC37867d f78182z = new C21264o();

    /* renamed from: A */
    public ResSubjectEditorAdapter.InterfaceC20890f f78156A = new C21265p();

    /* renamed from: B */
    public ResSubjectEditorAdapter.InterfaceC20889e f78157B = new C21266q();

    /* renamed from: C */
    public ResSubjectEditorAdapter.InterfaceC20891g f78158C = new C21250a();

    /* renamed from: D */
    public InterfaceC37621c f78159D = new C21251b();

    /* renamed from: E */
    public C21092c0.i f78160E = new C21257h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$a */
    public class C21250a implements ResSubjectEditorAdapter.InterfaceC20891g {
        @Override // com.chaoxing.mobile.resource.ResSubjectEditorAdapter.InterfaceC20891g
        /* renamed from: b */
        public boolean mo82513b(FolderInfo folderInfo) {
            if (folderInfo == null) {
                return false;
            }
            return folderInfo.getCfid() == ((FolderInfo) SubjectEditSubFragment.this.f78169m.getContents()).getCfid();
        }

        public C21250a() {
        }

        @Override // com.chaoxing.mobile.resource.ResSubjectEditorAdapter.InterfaceC20891g
        /* renamed from: c */
        public void mo82514c(Resource resource) {
            SubjectEditSubFragment.this.m83988P9(resource);
        }

        @Override // com.chaoxing.mobile.resource.ResSubjectEditorAdapter.InterfaceC20891g
        /* renamed from: a */
        public boolean mo82512a(Resource resource) {
            if (C26117w.m106852d(resource.getCataid(), "100000017") && resource.getSubResource() != null && !resource.getSubResource().isEmpty()) {
                FolderInfo folderInfo = (FolderInfo) resource.getContents();
                if (mo82513b(folderInfo)) {
                    return false;
                }
                for (Resource resource2 : SubjectEditSubFragment.this.f78176t) {
                    if (C26117w.m106852d(resource2.getCataid(), "100000017") && ((FolderInfo) resource2.getContents()).getCfid() == folderInfo.getCfid()) {
                        return false;
                    }
                }
                Iterator<Resource> it = resource.getSubResource().iterator();
                while (it.hasNext()) {
                    if (C26117w.m106852d(it.next().getCataid(), "100000017")) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$b */
    public class C21251b implements InterfaceC37621c {
        public C21251b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            Resource resource = (Resource) SubjectEditSubFragment.this.f78170n.get(position);
            if (SubjectEditSubFragment.this.m83959Q9()) {
                ((CheckBox) itemView.findViewById(C8207R.id.cb_selector)).setChecked(!r2.isChecked());
            } else if (SubjectEditSubFragment.this.m83960R9()) {
                if (SubjectEditSubFragment.this.m83958N9(resource)) {
                    SubjectEditSubFragment.this.m83964X9(resource);
                } else {
                    C6518a.m23606k(SubjectEditSubFragment.this.f78168l, "不能移动到该目录").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$c */
    public class C21252c implements C21092c0.m {

        /* renamed from: a */
        public final /* synthetic */ Resource f78185a;

        public C21252c(final Resource val$folder) {
            this.f78185a = val$folder;
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.m
        /* renamed from: a */
        public void mo82565a(Resource item, Result result) throws InterruptedException {
            if (SubjectEditSubFragment.this.isAdded()) {
                if (result.getStatus() != 1) {
                    SubjectEditSubFragment.this.f78161e.getRightAction().setEnabled(true);
                    SubjectEditSubFragment.this.f78163g.setVisibility(8);
                    C6518a.m23606k(SubjectEditSubFragment.this.f78168l, result.getMessage()).m23623s();
                    return;
                }
                if (SubjectEditSubFragment.this.f78175s == 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(SubjectEditSubFragment.this.f78176t);
                    SubjectEditSubFragment.this.f78176t.clear();
                    SubjectEditSubFragment.this.f78172p.m155346i(AccountManager.m97946E().m97969F().getUid());
                    C21092c0.m83175u().m83188h(this.f78185a, arrayList);
                    C21092c0.m83175u().m83198w(SubjectEditSubFragment.this.f78168l);
                } else {
                    Resource resource = (Resource) SubjectEditSubFragment.this.f78176t.get(0);
                    resource.setCfid(C21081a0.m83141a(this.f78185a).getCfid());
                    resource.setOrder(C37769f.m155342o(SubjectEditSubFragment.this.f78168l).m155352p());
                    SubjectEditSubFragment.this.f78172p.m155354s(resource);
                    C21092c0.m83175u().m83200y(this.f78185a, resource);
                }
                SubjectEditSubFragment.this.f78168l.setResult(-1);
                SubjectEditSubFragment.this.f78168l.finish();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.m
        /* renamed from: b */
        public void mo82566b(Resource item) {
            SubjectEditSubFragment.this.f78161e.getRightAction().setEnabled(false);
            SubjectEditSubFragment.this.f78163g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$d */
    public class C21253d implements C21092c0.m {
        public C21253d() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.m
        /* renamed from: a */
        public void mo82565a(Resource item, Result result) throws InterruptedException {
            if (SubjectEditSubFragment.this.isAdded()) {
                if (result.getStatus() != 1) {
                    SubjectEditSubFragment.this.f78161e.getRightAction().setEnabled(true);
                    SubjectEditSubFragment.this.f78163g.setVisibility(8);
                    C6518a.m23606k(SubjectEditSubFragment.this.f78168l, result.getMessage()).m23623s();
                } else {
                    SubjectEditSubFragment.this.f78172p.m155346i(AccountManager.m97946E().m97969F().getUid());
                    C21092c0.m83175u().m83185J();
                    C21092c0.m83175u().m83198w(SubjectEditSubFragment.this.f78168l);
                    SubjectEditSubFragment.this.f78161e.getRightAction().setEnabled(true);
                    SubjectEditSubFragment.this.f78163g.setVisibility(8);
                    SubjectEditSubFragment.this.f78168l.finish();
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.m
        /* renamed from: b */
        public void mo82566b(Resource item) {
            SubjectEditSubFragment.this.f78161e.getRightAction().setEnabled(false);
            SubjectEditSubFragment.this.f78163g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$e */
    public class DialogInterfaceOnClickListenerC21254e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f78188a;

        public DialogInterfaceOnClickListenerC21254e(final CustomerDialog val$cd) {
            this.f78188a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f78188a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$f */
    public class DialogInterfaceOnClickListenerC21255f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21255f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            SubjectEditSubFragment.this.m83987O9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$g */
    public class C21256g implements C21092c0.m {
        public C21256g() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.m
        /* renamed from: a */
        public void mo82565a(Resource item, Result result) throws InterruptedException {
            if (SubjectEditSubFragment.this.isAdded()) {
                if (result.getStatus() != 1) {
                    SubjectEditSubFragment.this.f78161e.getRightAction().setEnabled(true);
                    SubjectEditSubFragment.this.f78163g.setVisibility(8);
                    C6518a.m23606k(SubjectEditSubFragment.this.f78168l, result.getMessage()).m23623s();
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(SubjectEditSubFragment.this.f78176t);
                    SubjectEditSubFragment.this.f78172p.m155346i(AccountManager.m97946E().m97969F().getUid());
                    C21092c0.m83175u().m83187g(arrayList);
                    C21092c0.m83175u().m83198w(SubjectEditSubFragment.this.f78168l);
                    C21586v.m85231G(SubjectEditSubFragment.this.f78168l).m85295z(SubjectEditSubFragment.this.f78168l, arrayList, null);
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.m
        /* renamed from: b */
        public void mo82566b(Resource item) {
            SubjectEditSubFragment.this.f78161e.getRightAction().setEnabled(false);
            SubjectEditSubFragment.this.f78163g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$h */
    public class C21257h implements C21092c0.i {
        public C21257h() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.i
        /* renamed from: a */
        public List<Resource> mo82567a() {
            return SubjectEditSubFragment.this.f78176t;
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.i
        /* renamed from: b */
        public Resource mo82568b() {
            return C21092c0.m83173p(SubjectEditSubFragment.this.f78169m);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$i */
    public class C21258i implements SwipeBackLayout.InterfaceC26159c {
        public C21258i() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            SubjectEditSubFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$j */
    public class C21259j extends RecyclerView.OnScrollListener {

        /* renamed from: a */
        public final /* synthetic */ ListFooter f78194a;

        public C21259j(final ListFooter val$mFooter) {
            this.f78194a = val$mFooter;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (this.f78194a.getStatus() == 2) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) SubjectEditSubFragment.this.f78162f.getLayoutManager();
                if (SubjectEditSubFragment.this.f78162f.getAdapter().getItemCount() - 1 <= linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) {
                    this.f78194a.setLoadEnable(false);
                } else {
                    this.f78194a.setLoadEnable(true);
                    this.f78194a.m107019e();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$k */
    public class C21260k implements CToolbar.InterfaceC8173c {
        public C21260k() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == SubjectEditSubFragment.this.f78161e.getLeftAction()) {
                SubjectEditSubFragment.this.f78168l.onBackPressed();
                return;
            }
            if (view == SubjectEditSubFragment.this.f78161e.getLeftAction2()) {
                SubjectEditSubFragment.this.m83967ba();
                return;
            }
            if (view == SubjectEditSubFragment.this.f78161e.getRightAction()) {
                if (!SubjectEditSubFragment.this.m83959Q9()) {
                    if (SubjectEditSubFragment.this.m83960R9()) {
                        SubjectEditSubFragment.this.m83991Y9();
                    }
                } else if (SubjectEditSubFragment.this.f78177u) {
                    SubjectEditSubFragment.this.m83968da();
                } else {
                    SubjectEditSubFragment.this.m83991Y9();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$l */
    public class C21261l implements C21092c0.k {
        public C21261l() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.k
        /* renamed from: a */
        public void mo82575a(boolean refreshable) {
            if (SubjectEditSubFragment.this.isAdded()) {
                SubjectEditSubFragment.this.f78163g.setVisibility(8);
                Resource resourceM83196t = C21092c0.m83175u().m83196t();
                if (SubjectEditSubFragment.this.f78169m == null) {
                    SubjectEditSubFragment.this.f78169m = resourceM83196t;
                }
                SubjectEditSubFragment subjectEditSubFragment = SubjectEditSubFragment.this;
                subjectEditSubFragment.m83965Z9(subjectEditSubFragment.f78169m);
            }
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.k
        public void onStart() {
            if (SubjectEditSubFragment.this.isAdded()) {
                SubjectEditSubFragment.this.f78163g.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$m */
    public class C21262m implements C21092c0.j {
        public C21262m() {
        }

        /* renamed from: g */
        public final void m83993g() {
            if (SubjectEditSubFragment.this.f78176t.isEmpty()) {
                SubjectEditSubFragment.this.f78164h.setBackgroundColor(0);
                SubjectEditSubFragment.this.f78164h.setTextColor(-6710887);
                SubjectEditSubFragment.this.f78165i.setBackgroundColor(0);
                SubjectEditSubFragment.this.f78165i.setTextColor(-6710887);
                return;
            }
            SubjectEditSubFragment.this.f78164h.setBackgroundColor(SubjectEditSubFragment.this.getResources().getColor(C8207R.color.color_commen_del));
            SubjectEditSubFragment.this.f78164h.setTextColor(-1);
            SubjectEditSubFragment.this.f78165i.setBackgroundColor(SubjectEditSubFragment.this.getResources().getColor(C8207R.color.color_commen_move));
            SubjectEditSubFragment.this.f78165i.setTextColor(-1);
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: a */
        public void mo82569a(Resource folder, List<Resource> movedList) {
            WebViewerUtil.m93623c().m93628g();
            SubjectEditSubFragment.this.f78161e.getRightAction().setEnabled(true);
            SubjectEditSubFragment.this.f78163g.setVisibility(8);
            if (SubjectEditSubFragment.this.m83959Q9()) {
                for (Resource resource : movedList) {
                    Iterator<Resource> it = SubjectEditSubFragment.this.f78169m.getSubResource().iterator();
                    while (it.hasNext()) {
                        Resource next = it.next();
                        if (C26117w.m106852d(resource.getCataid(), next.getCataid()) && C26117w.m106852d(resource.getKey(), next.getKey())) {
                            it.remove();
                        }
                    }
                }
                for (Resource resource2 : movedList) {
                    Iterator it2 = SubjectEditSubFragment.this.f78170n.iterator();
                    while (it2.hasNext()) {
                        Resource resource3 = (Resource) it2.next();
                        if (C26117w.m106852d(resource2.getCataid(), resource3.getCataid()) && C26117w.m106852d(resource2.getKey(), resource3.getKey())) {
                            it2.remove();
                        }
                    }
                }
                SubjectEditSubFragment.this.f78176t.clear();
                SubjectEditSubFragment.this.f78171o.notifyDataSetChanged();
                m83993g();
                SubjectEditSubFragment.this.m83986M9();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: c */
        public void mo82571c() {
            WebViewerUtil.m93623c().m93628g();
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: e */
        public void mo82573e(List<Resource> deleteList) {
            WebViewerUtil.m93623c().m93628g();
            SubjectEditSubFragment.this.f78161e.getRightAction().setEnabled(true);
            SubjectEditSubFragment.this.f78163g.setVisibility(8);
            if (SubjectEditSubFragment.this.m83959Q9()) {
                for (Resource resource : deleteList) {
                    Iterator<Resource> it = SubjectEditSubFragment.this.f78169m.getSubResource().iterator();
                    while (it.hasNext()) {
                        Resource next = it.next();
                        if (C26117w.m106852d(resource.getCataid(), next.getCataid()) && C26117w.m106852d(resource.getKey(), next.getKey())) {
                            it.remove();
                        }
                    }
                }
                for (Resource resource2 : deleteList) {
                    Iterator it2 = SubjectEditSubFragment.this.f78170n.iterator();
                    while (it2.hasNext()) {
                        Resource resource3 = (Resource) it2.next();
                        if (C26117w.m106852d(resource2.getCataid(), resource3.getCataid()) && C26117w.m106852d(resource2.getKey(), resource3.getKey())) {
                            it2.remove();
                        }
                    }
                }
                SubjectEditSubFragment.this.f78176t.clear();
                SubjectEditSubFragment.this.f78171o.notifyDataSetChanged();
                m83993g();
                SubjectEditSubFragment.this.m83986M9();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: b */
        public void mo82570b(Resource item) {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: f */
        public void mo82574f(Resource item) {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: d */
        public void mo82572d(Resource folder, Resource item) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$n */
    public class C21263n implements InterfaceC37865b {
        public C21263n() {
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: a */
        public boolean mo27100a(RecyclerView.ViewHolder srcHolder, RecyclerView.ViewHolder targetHolder) {
            int adapterPosition = srcHolder.getAdapterPosition();
            int adapterPosition2 = targetHolder.getAdapterPosition();
            if (adapterPosition == adapterPosition2) {
                return false;
            }
            if (((Resource) SubjectEditSubFragment.this.f78170n.get(adapterPosition)).getTopsign() != ((Resource) SubjectEditSubFragment.this.f78170n.get(adapterPosition2)).getTopsign()) {
                return false;
            }
            Collections.swap(SubjectEditSubFragment.this.f78170n, adapterPosition, adapterPosition2);
            SubjectEditSubFragment.this.f78171o.notifyItemMoved(adapterPosition, adapterPosition2);
            SubjectEditSubFragment.this.f78177u = true;
            return true;
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: b */
        public void mo27101b(RecyclerView.ViewHolder srcHolder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$o */
    public class C21264o implements InterfaceC37867d {

        /* renamed from: d */
        public int f78200d;

        @Override // n30.InterfaceC37867d
        /* renamed from: a */
        public void mo27102a(RecyclerView.ViewHolder viewHolder, int actionState) {
            if (actionState == 2) {
                this.f78200d = viewHolder.getAdapterPosition();
            } else if (actionState == 0) {
                if (this.f78200d == viewHolder.getAdapterPosition()) {
                    return;
                }
                SubjectEditSubFragment.this.m83992ca();
            }
        }

        public C21264o() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$p */
    public class C21265p implements ResSubjectEditorAdapter.InterfaceC20890f {
        public C21265p() {
        }

        @Override // com.chaoxing.mobile.resource.ResSubjectEditorAdapter.InterfaceC20890f
        /* renamed from: b */
        public void mo82511b(RecyclerView.ViewHolder viewHolder) {
            SubjectEditSubFragment.this.f78162f.m131427y(viewHolder);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.subject.SubjectEditSubFragment$q */
    public class C21266q implements ResSubjectEditorAdapter.InterfaceC20889e {
        public C21266q() {
        }

        @Override // com.chaoxing.mobile.resource.ResSubjectEditorAdapter.InterfaceC20889e
        /* renamed from: a */
        public boolean mo82508a(Resource item) {
            return SubjectEditSubFragment.this.m83958N9(item);
        }

        @Override // com.chaoxing.mobile.resource.ResSubjectEditorAdapter.InterfaceC20889e
        /* renamed from: b */
        public void mo82509b(boolean checked, Resource item) {
            if (checked) {
                SubjectEditSubFragment.this.f78176t.add(item);
            } else {
                SubjectEditSubFragment.this.f78176t.remove(item);
            }
            SubjectEditSubFragment.this.m83966aa();
            SubjectEditSubFragment.this.m83986M9();
        }

        @Override // com.chaoxing.mobile.resource.ResSubjectEditorAdapter.InterfaceC20889e
        /* renamed from: c */
        public boolean mo82510c(Resource item) {
            return SubjectEditSubFragment.this.m83961S9(item);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public boolean m83959Q9() {
        return this.f78173q == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public boolean m83960R9() {
        return this.f78173q == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public boolean m83961S9(Resource item) {
        for (Resource resource : this.f78176t) {
            if (C26117w.m106852d(item.getCataid(), resource.getCataid()) && C26117w.m106852d(item.getKey(), resource.getKey())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: T9 */
    private boolean m83962T9() {
        return this.f78176t.size() == this.f78170n.size() && !this.f78170n.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m83965Z9(Resource folder) {
        if (folder != null) {
            this.f78169m = C21092c0.m83175u().m83194r(folder.getCataid(), folder.getKey());
        }
        if (folder == null) {
            this.f78169m = C21092c0.m83175u().m83196t();
        }
        ArrayList<Resource> arrayList = new ArrayList();
        if (m83959Q9()) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (Resource resource : this.f78169m.getSubResource()) {
                if (resource.getTopsign() == 1) {
                    arrayList2.add(resource);
                } else if (resource.getTopsign() == 0) {
                    arrayList3.add(resource);
                }
            }
            arrayList.addAll(arrayList2);
            arrayList.addAll(arrayList3);
            arrayList2.clear();
            arrayList3.clear();
        } else if (m83960R9()) {
            FolderInfo folderInfo = (FolderInfo) this.f78169m.getContents();
            for (Resource resource2 : this.f78169m.getSubResource()) {
                if (C26117w.m106852d(resource2.getCataid(), "100000017") && resource2.getCfid() == folderInfo.getCfid()) {
                    arrayList.add(resource2);
                }
            }
        }
        this.f78170n.clear();
        long cfid = ((FolderInfo) this.f78169m.getContents()).getCfid();
        if (m83960R9()) {
            if (cfid == -1) {
                this.f78170n.add(C21092c0.m83172l());
            } else {
                this.f78170n.add(this.f78169m);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Resource resource3 : arrayList) {
            if (resource3.getTopsign() == 1) {
                arrayList4.add(resource3);
            }
        }
        for (Resource resource4 : arrayList) {
            if (resource4.getTopsign() != 1) {
                arrayList4.add(resource4);
            }
        }
        this.f78170n.addAll(arrayList4);
        this.f78171o.notifyDataSetChanged();
        arrayList.clear();
        if (m83959Q9()) {
            m83986M9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m83966aa() {
        if (this.f78176t.isEmpty()) {
            this.f78164h.setBackgroundColor(0);
            this.f78164h.setTextColor(-6710887);
            this.f78165i.setBackgroundColor(0);
            this.f78165i.setTextColor(-6710887);
            return;
        }
        this.f78164h.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
        this.f78164h.setTextColor(-1);
        this.f78165i.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_move));
        this.f78165i.setTextColor(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m83968da() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f78170n);
        C21092c0.m83175u().m83184I(this.f78168l, arrayList, new C21253d());
    }

    private void initView(View rootView) {
        CToolbar cToolbar = (CToolbar) rootView.findViewById(C8207R.id.toolbar);
        this.f78161e = cToolbar;
        cToolbar.setOnActionClickListener(this.f78178v);
        this.f78161e.getLeftAction2().setTextColor(Color.parseColor("#0099ff"));
        this.f78167k = (TextView) rootView.findViewById(C8207R.id.tv_operation_hint);
        if (m83959Q9()) {
            this.f78161e.setTitle(getString(C8207R.string.bookCollections_longclick));
            this.f78161e.getLeftAction2().setVisibility(0);
            m83992ca();
            this.f78161e.getRightAction().setVisibility(0);
            this.f78161e.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
            this.f78167k.setVisibility(0);
        } else if (m83960R9()) {
            this.f78161e.setTitle(getString(C8207R.string.common_move_to));
            this.f78161e.getLeftAction2().setVisibility(8);
            this.f78161e.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.create_folder, 0, 0, 0);
            this.f78161e.getRightAction().setVisibility(0);
            this.f78167k.setVisibility(8);
        }
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) rootView.findViewById(C8207R.id.lv_subject);
        this.f78162f = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this.f78168l));
        this.f78171o = new ResSubjectEditorAdapter(getContext(), this.f78170n);
        if (m83959Q9()) {
            this.f78162f.setOnItemMoveListener(this.f78181y);
            this.f78162f.setOnItemStateChangedListener(this.f78182z);
            this.f78171o.m82503s(this.f78156A);
            this.f78171o.m82506v(ResSubjectEditorAdapter.ShowMode.EDIT.ordinal());
            this.f78171o.m82502r(this.f78157B);
        } else if (m83960R9()) {
            this.f78171o.m82506v(ResSubjectEditorAdapter.ShowMode.MOVE.ordinal());
            this.f78171o.m82502r(this.f78157B);
            this.f78171o.m82504t(this.f78158C);
            ListFooter listFooter = new ListFooter(getActivity());
            listFooter.setLoadEnable(false);
            this.f78162f.m131409b(listFooter);
            this.f78162f.addOnScrollListener(new C21259j(listFooter));
        }
        this.f78162f.setOnItemClickListener(this.f78159D);
        this.f78162f.setAdapter(this.f78171o);
        this.f78166j = rootView.findViewById(C8207R.id.edit_toolbar);
        if (m83959Q9()) {
            this.f78166j.setVisibility(0);
        } else {
            this.f78166j.setVisibility(8);
        }
        Button button = (Button) rootView.findViewById(C8207R.id.btn_delete);
        this.f78164h = button;
        button.setOnClickListener(this);
        Button button2 = (Button) rootView.findViewById(C8207R.id.btn_move);
        this.f78165i = button2;
        button2.setOnClickListener(this);
        this.f78163g = rootView.findViewById(C8207R.id.loading);
    }

    /* renamed from: V9 */
    public final void m83989V9() {
        if (this.f78176t.isEmpty()) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f78168l);
        customerDialog.m24858C("真的要删除专题吗(>﹏<)");
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC21254e(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC21255f());
        customerDialog.show();
    }

    /* renamed from: W9 */
    public final void m83990W9() {
        if (this.f78176t.isEmpty()) {
            return;
        }
        C21092c0.m83175u().m83179D(this.f78160E);
        Intent intent = new Intent(this.f78168l, (Class<?>) SubjectListEditorActivity.class);
        intent.putExtra("operation", 1);
        startActivity(intent);
    }

    /* renamed from: Y9 */
    public final void m83991Y9() {
        Resource resource = this.f78169m;
        SubjectFolderCreatorActivity.m83061q5(this.f78168l, resource != null ? ((FolderInfo) resource.getContents()).getCfid() : -1L, f78154F);
    }

    /* renamed from: ca */
    public final void m83992ca() {
        if (this.f78177u) {
            this.f78161e.getRightAction().setText(getString(C8207R.string.grouplist_PresstoMoveFinish));
            this.f78161e.getRightAction().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            this.f78161e.getRightAction().setText("");
            this.f78161e.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.create_folder, 0, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public boolean m83958N9(Resource item) {
        FolderInfo folderInfo = (FolderInfo) item.getContents();
        for (Resource resource : this.f78176t) {
            if (folderInfo.getCfid() == resource.getCfid()) {
                return false;
            }
            if (C26117w.m106852d(resource.getCataid(), "100000017") && ((FolderInfo) resource.getContents()).getCfid() == folderInfo.getCfid()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: U9 */
    private void m83963U9() {
        C21092c0.m83175u().m83197v(this.f78168l, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m83964X9(final Resource folder) {
        C21092c0.m83175u().m83199x(this.f78168l, folder, this.f78176t, new C21252c(folder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ba */
    public void m83967ba() {
        if (m83962T9()) {
            this.f78176t.clear();
        } else {
            this.f78176t.clear();
            this.f78176t.addAll(this.f78170n);
        }
        this.f78171o.notifyDataSetChanged();
        m83986M9();
        m83966aa();
    }

    /* renamed from: M9 */
    public final void m83986M9() {
        if (m83962T9()) {
            this.f78161e.getLeftAction2().setText(getString(C8207R.string.bookCollections_canselSelectAll));
            return;
        }
        this.f78161e.getLeftAction2().setText(getString(C8207R.string.bookCollections_SelectAll));
        if (this.f78170n.isEmpty()) {
            this.f78161e.getLeftAction2().setTextColor(Color.parseColor("#999999"));
            this.f78161e.getLeftAction2().setEnabled(false);
        } else {
            this.f78161e.getLeftAction2().setTextColor(Color.parseColor("#0099ff"));
            this.f78161e.getLeftAction2().setEnabled(true);
        }
    }

    /* renamed from: O9 */
    public final void m83987O9() {
        C21092c0.m83175u().m83193o(this.f78168l, this.f78176t, new C21256g());
    }

    /* renamed from: P9 */
    public final void m83988P9(Resource resource) {
        if (!C26117w.m106852d(resource.getCataid(), "100000017")) {
            return;
        }
        this.f78169m = resource;
        C21092c0.m83175u().m83179D(this.f78160E);
        SubjectEditSubFragment subjectEditSubFragment = new SubjectEditSubFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("operation", this.f78173q);
        bundle.putInt("moveMethod", this.f78175s);
        bundle.putString("folderKey", resource.getKey());
        subjectEditSubFragment.setArguments(bundle);
        ((HubFragment) getParentFragment()).m22179j9(subjectEditSubFragment);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (m83959Q9()) {
            m83963U9();
        } else if (m83960R9()) {
            if (this.f78169m == null) {
                this.f78169m = C21092c0.m83175u().m83195s().mo82568b();
            }
            m83965Z9(this.f78169m);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f78168l = getActivity();
        this.f78172p = new C37769f(this.f78168l);
        C21092c0.m83175u().m83180E(this.f78179w);
        C21092c0.m83175u().m83186f(this.f78180x);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (CommonUtils.isFastClick()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = view.getId();
        if (id2 == C8207R.id.btn_delete) {
            m83989V9();
        } else if (id2 == C8207R.id.btn_move) {
            m83990W9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.activity_subject_list_editor, (ViewGroup) null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f78173q = arguments.getInt("operation");
            this.f78174r = arguments.getString("folderKey");
            this.f78175s = arguments.getInt("moveMethod");
        }
        if (!C26117w.m106865q(this.f78174r)) {
            this.f78169m = C21092c0.m83175u().m83194r("100000017", this.f78174r);
        }
        if (m83960R9()) {
            this.f78176t.addAll(C21092c0.m83175u().m83195s().mo82567a());
        }
        initView(viewInflate);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        swipeBackLayout.m107196u();
        swipeBackLayout.setOnSwipeBackListener(new C21258i());
        View viewM107188m = swipeBackLayout.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        C21092c0.m83175u().m83176A(this.f78179w);
        C21092c0.m83175u().m83178C(this.f78180x);
        C21092c0.m83175u().m83190k();
        super.onDestroyView();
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
