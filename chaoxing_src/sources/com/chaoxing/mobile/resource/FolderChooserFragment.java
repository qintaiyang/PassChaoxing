package com.chaoxing.mobile.resource;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.FolderChooserAdapter;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.SwipeBackLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FolderChooserFragment extends BaseFragment {

    /* renamed from: u */
    public static final String f76456u = "folderKey";

    /* renamed from: v */
    public static final String f76457v = "placeholderFolderKey";

    /* renamed from: w */
    public static final String f76458w = "holdResourceList";

    /* renamed from: e */
    public SwipeBackLayout f76459e;

    /* renamed from: f */
    public CToolbar f76460f;

    /* renamed from: g */
    public SwipeRecyclerView f76461g;

    /* renamed from: h */
    public TextView f76462h;

    /* renamed from: i */
    public ListFooter f76463i;

    /* renamed from: j */
    public FolderChooserAdapter f76464j;

    /* renamed from: l */
    public String f76466l;

    /* renamed from: m */
    public String f76467m;

    /* renamed from: n */
    public ArrayList<Resource> f76468n;

    /* renamed from: o */
    public Resource f76469o;

    /* renamed from: k */
    public List<Resource> f76465k = new ArrayList();

    /* renamed from: p */
    public CToolbar.InterfaceC8173c f76470p = new C20823d();

    /* renamed from: q */
    public C21586v.z f76471q = new C20824e();

    /* renamed from: r */
    public Comparator<Resource> f76472r = new C20825f();

    /* renamed from: s */
    public InterfaceC37621c f76473s = new C20826g();

    /* renamed from: t */
    public FolderChooserAdapter.InterfaceC20819c f76474t = new C20827h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.FolderChooserFragment$a */
    public class C20820a implements SwipeBackLayout.InterfaceC26159c {
        public C20820a() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            FolderChooserFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.FolderChooserFragment$b */
    public class C20821b extends RecyclerView.OnScrollListener {
        public C20821b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            FolderChooserFragment.this.m82318t9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.FolderChooserFragment$c */
    public class C20822c extends ClickableSpan {
        public C20822c() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            ResourceFolderEditorActivity.m82755g5(FolderChooserFragment.this.getContext(), FolderChooserFragment.this.f76469o.getKey());
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.FolderChooserFragment$d */
    public class C20823d implements CToolbar.InterfaceC8173c {
        public C20823d() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == FolderChooserFragment.this.f76460f.getLeftAction()) {
                FolderChooserFragment.this.getActivity().onBackPressed();
            } else if (view == FolderChooserFragment.this.f76460f.getRightAction()) {
                ResourceFolderEditorActivity.m82755g5(FolderChooserFragment.this.getContext(), FolderChooserFragment.this.f76469o.getKey());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.FolderChooserFragment$e */
    public class C20824e implements C21586v.z {
        public C20824e() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.z
        /* renamed from: b */
        public void mo82324b() {
            if (FolderChooserFragment.this.isAdded()) {
                FolderChooserFragment folderChooserFragment = FolderChooserFragment.this;
                folderChooserFragment.m82319u9(folderChooserFragment.f76469o);
            }
        }

        @Override // com.chaoxing.mobile.resource.C21586v.z
        /* renamed from: a */
        public void mo82323a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.FolderChooserFragment$f */
    public class C20825f implements Comparator<Resource> {
        public C20825f() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Resource resource, Resource resource2) {
            return Integer.compare(resource2.getTopsign(), resource.getTopsign());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.FolderChooserFragment$g */
    public class C20826g implements InterfaceC37621c {
        public C20826g() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            Resource resourceM82304o = FolderChooserFragment.this.f76464j.m82304o(position);
            if (FolderChooserFragment.this.m82321q9(resourceM82304o)) {
                C6518a.m23606k(FolderChooserFragment.this.getContext(), "不能移动到此目录").m23623s();
            } else {
                C21248r.m83933d(resourceM82304o);
                FolderChooserFragment.this.getActivity().finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.FolderChooserFragment$h */
    public class C20827h implements FolderChooserAdapter.InterfaceC20819c {
        public C20827h() {
        }

        @Override // com.chaoxing.mobile.resource.FolderChooserAdapter.InterfaceC20819c
        /* renamed from: b */
        public boolean mo82308b(Resource folder) {
            return FolderChooserFragment.this.m82321q9(folder);
        }

        @Override // com.chaoxing.mobile.resource.FolderChooserAdapter.InterfaceC20819c
        /* renamed from: c */
        public void mo82309c(Resource folder) {
            Bundle bundle = new Bundle();
            bundle.putString("folderKey", folder.getKey());
            ((HubFragment) FolderChooserFragment.this.getParentFragment()).m22179j9(FolderChooserFragment.m82317s9(bundle));
        }

        @Override // com.chaoxing.mobile.resource.FolderChooserAdapter.InterfaceC20819c
        /* renamed from: a */
        public boolean mo82307a(Resource folder) {
            boolean z11;
            if (folder.getSubResource() != null && !folder.getSubResource().isEmpty()) {
                Iterator<Resource> it = folder.getSubResource().iterator();
                while (it.hasNext()) {
                    if (C26117w.m106852d(it.next().getCataid(), "100000017")) {
                        z11 = true;
                        break;
                    }
                }
                z11 = false;
            } else {
                z11 = false;
            }
            if (z11) {
                Iterator it2 = FolderChooserFragment.this.f76468n.iterator();
                while (it2.hasNext()) {
                    Resource resource = (Resource) it2.next();
                    if (C26117w.m106852d(resource.getCataid(), folder.getCataid()) && C26117w.m106852d(resource.getKey(), folder.getKey())) {
                        z11 = false;
                    }
                }
            }
            return z11;
        }
    }

    private void initView(View contentView) {
        CToolbar cToolbar = (CToolbar) contentView.findViewById(C8207R.id.toolbar);
        this.f76460f = cToolbar;
        cToolbar.setOnActionClickListener(this.f76470p);
        this.f76460f.getRightAction().setActionIcon(C8207R.drawable.create_folder);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) contentView.findViewById(C8207R.id.rv_folders);
        this.f76461g = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f76461g.setOnItemClickListener(this.f76473s);
        ListFooter listFooter = new ListFooter(getActivity());
        this.f76463i = listFooter;
        listFooter.setLoadEnable(false);
        this.f76461g.m131409b(this.f76463i);
        this.f76461g.addOnScrollListener(new C20821b());
        FolderChooserAdapter folderChooserAdapter = new FolderChooserAdapter(getContext(), this.f76465k);
        this.f76464j = folderChooserAdapter;
        folderChooserAdapter.m82306q(this.f76474t);
        this.f76461g.setAdapter(this.f76464j);
        TextView textView = (TextView) contentView.findViewById(C8207R.id.tv_new_folder);
        this.f76462h = textView;
        textView.setVisibility(8);
        SpannableString spannableString = new SpannableString("请先创建文件夹");
        spannableString.setSpan(new ForegroundColorSpan(-16737793), 2, 7, 33);
        spannableString.setSpan(new C20822c(), 2, 7, 18);
        this.f76462h.setMovementMethod(LinkMovementMethod.getInstance());
        this.f76462h.setText(spannableString);
    }

    /* renamed from: s9 */
    public static FolderChooserFragment m82317s9(Bundle args) {
        FolderChooserFragment folderChooserFragment = new FolderChooserFragment();
        folderChooserFragment.setArguments(args);
        return folderChooserFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t9 */
    public void m82318t9() {
        if (this.f76463i.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f76461g.getLayoutManager();
            if (this.f76461g.getAdapter().getItemCount() - 1 <= linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) {
                this.f76463i.setLoadEnable(false);
            } else {
                this.f76463i.setLoadEnable(true);
                this.f76463i.m107019e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m82319u9(Resource folder) {
        if (folder != null) {
            this.f76469o = C21586v.m85231G(getContext()).m85251D(folder.getCataid(), folder.getKey());
        }
        if (this.f76469o == null) {
            this.f76469o = C21586v.m85231G(getContext()).m85253H();
        }
        m82320v9();
        if (this.f76469o.getSubResource() == null) {
            this.f76469o.setSubResource(new ArrayList());
        }
        ArrayList arrayList = new ArrayList();
        for (Resource resource : this.f76469o.getSubResource()) {
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                arrayList.add(resource);
            }
        }
        Collections.sort(arrayList, this.f76472r);
        if (m82322r9()) {
            arrayList.add(0, C21586v.m85250x());
        }
        if (arrayList.size() == 1) {
            Resource resource2 = (Resource) arrayList.get(0);
            if (!C26117w.m106852d(resource2.getCataid(), "100000017") || m82321q9(resource2)) {
                this.f76462h.setVisibility(0);
                arrayList.clear();
            } else {
                this.f76462h.setVisibility(8);
            }
        } else {
            this.f76462h.setVisibility(8);
        }
        this.f76465k.clear();
        this.f76465k.addAll(arrayList);
        this.f76464j.notifyDataSetChanged();
        arrayList.clear();
    }

    /* renamed from: q9 */
    public final boolean m82321q9(Resource folder) {
        ArrayList<Resource> arrayList;
        if (C26117w.m106867s(this.f76467m) && ((arrayList = this.f76468n) == null || arrayList.isEmpty())) {
            return false;
        }
        Iterator<Resource> it = this.f76468n.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            Resource next = it.next();
            if (C26117w.m106852d(next.getCataid(), folder.getCataid()) && C26117w.m106852d(next.getKey(), folder.getKey())) {
                z11 = true;
            }
        }
        return z11 || (C26117w.m106867s(this.f76467m) && C26117w.m106867s(folder.getKey())) || (this.f76467m != null && C26117w.m106852d(folder.getKey(), this.f76467m));
    }

    /* renamed from: r9 */
    public final boolean m82322r9() {
        return this.f76466l == null;
    }

    /* renamed from: v9 */
    private void m82320v9() {
        if (m82322r9()) {
            this.f76460f.setTitle(C8207R.string.sub_addSub);
        } else {
            this.f76460f.setTitle(((FolderInfo) this.f76469o.getContents()).getFolderName());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        C21586v.m85231G(getContext()).m85288q(this.f76471q);
        if (this.f76466l == null) {
            Resource resourceM85253H = C21586v.m85231G(getContext()).m85253H();
            this.f76469o = resourceM85253H;
            if (resourceM85253H.getSubResource() == null || this.f76469o.getSubResource().isEmpty()) {
                C21586v.m85231G(getContext()).m85259N(getContext());
            }
        } else {
            this.f76469o = C21586v.m85231G(getContext()).m85251D("100000017", this.f76466l);
        }
        m82319u9(this.f76469o);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f76466l = arguments.getString("folderKey");
            this.f76467m = arguments.getString(f76457v);
            this.f76468n = arguments.getParcelableArrayList(f76458w);
        }
        if (this.f76468n == null) {
            this.f76468n = new ArrayList<>();
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_resource_folder_chooser, container, false);
        initView(viewInflate);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        this.f76459e = swipeBackLayout;
        swipeBackLayout.m107196u();
        this.f76459e.setOnSwipeBackListener(new C20820a());
        View viewM107188m = this.f76459e.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C21586v.m85231G(getContext()).m85273b0(this.f76471q);
        super.onDestroy();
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
