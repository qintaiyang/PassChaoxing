package com.chaoxing.mobile.resource;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.resource.C21092c0;
import com.chaoxing.mobile.resource.SubjectListAdapter;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import ml.C37769f;
import p509d9.InterfaceC32467c;
import sv.C40097a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResSubjectSearchFragment extends BaseFragment implements InterfaceC32467c {

    /* renamed from: f */
    public SwipeRecyclerView f76761f;

    /* renamed from: g */
    public SubjectListAdapter f76762g;

    /* renamed from: i */
    public List<Resource> f76764i;

    /* renamed from: k */
    public String f76766k;

    /* renamed from: l */
    public TextView f76767l;

    /* renamed from: m */
    public View f76768m;

    /* renamed from: e */
    public Handler f76760e = new Handler();

    /* renamed from: h */
    public List<Resource> f76763h = new ArrayList();

    /* renamed from: j */
    public C21234p f76765j = new C21234p();

    /* renamed from: n */
    public InterfaceC37621c f76769n = new C20910c();

    /* renamed from: o */
    public C21092c0.k f76770o = new C20911d();

    /* renamed from: p */
    public C21092c0.j f76771p = new C20914g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectSearchFragment$a */
    public class C20908a implements SubjectListAdapter.InterfaceC21060b {
        public C20908a() {
        }

        @Override // com.chaoxing.mobile.resource.SubjectListAdapter.InterfaceC21060b
        /* renamed from: a */
        public void mo82596a(Resource folder) {
            ResSubjectActivity.m82497W4(ResSubjectSearchFragment.this.getActivity(), C40097a.c.f146144f, folder.getKey());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectSearchFragment$b */
    public class ViewOnTouchListenerC20909b implements View.OnTouchListener {
        public ViewOnTouchListenerC20909b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            ResSubjectSearchFragment.this.m82588u9();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectSearchFragment$c */
    public class C20910c implements InterfaceC37621c {
        public C20910c() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            if (position > ResSubjectSearchFragment.this.f76763h.size()) {
                return;
            }
            Resource resource = (Resource) ResSubjectSearchFragment.this.f76762g.getItem(position);
            if (C26117w.m106852d(resource.getCataid(), "100000001")) {
                ResSubjectSearchFragment.this.f76765j.m83857i(ResSubjectSearchFragment.this.getContext(), ResSubjectSearchFragment.this, resource);
            } else if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                ResSubjectActivity.m82497W4(ResSubjectSearchFragment.this.getActivity(), C40097a.c.f146144f, resource.getKey());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectSearchFragment$d */
    public class C20911d implements C21092c0.k {
        public C20911d() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.k
        /* renamed from: a */
        public void mo82575a(boolean refreshable) {
            if (ResSubjectSearchFragment.this.isAdded()) {
                ResSubjectSearchFragment.this.f76768m.setVisibility(8);
                ResSubjectSearchFragment.this.m82593A9();
                ResSubjectSearchFragment.this.f76762g.notifyDataSetChanged();
                if (ResSubjectSearchFragment.this.f76763h.isEmpty()) {
                    ResSubjectSearchFragment.this.f76767l.setVisibility(0);
                    ResSubjectSearchFragment.this.f76767l.setText("没有可以检索的专题");
                } else if (ResSubjectSearchFragment.this.f76766k != null) {
                    ResSubjectSearchFragment.this.m82595z9();
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.k
        public void onStart() {
            if (ResSubjectSearchFragment.this.isAdded()) {
                ResSubjectSearchFragment.this.f76768m.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectSearchFragment$e */
    public class RunnableC20912e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ResSubjectSearchFragment$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resultList;

            public a(final List val$resultList) {
                this.val$resultList = val$resultList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ResSubjectSearchFragment.this.f76764i.clear();
                ResSubjectSearchFragment.this.f76764i.addAll(this.val$resultList);
                ResSubjectSearchFragment.this.f76762g.notifyDataSetChanged();
                if (ResSubjectSearchFragment.this.f76764i.isEmpty()) {
                    ResSubjectSearchFragment.this.f76767l.setVisibility(0);
                } else {
                    ResSubjectSearchFragment.this.f76767l.setVisibility(8);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC20912e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String name;
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = ResSubjectSearchFragment.this.f76766k;
            ArrayList arrayList = new ArrayList();
            for (Resource resource : ResSubjectSearchFragment.this.f76763h) {
                if (!C26117w.m106852d(str, ResSubjectSearchFragment.this.f76766k)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                Object objM82675A = ResourceClassBridge.m82675A(resource);
                if (objM82675A instanceof AppInfo) {
                    name = ((AppInfo) objM82675A).getName();
                } else if (objM82675A instanceof FolderInfo) {
                    name = ((FolderInfo) objM82675A).getFolderName();
                } else {
                    continue;
                }
                StringBuilder sb2 = new StringBuilder("");
                if (!C26117w.m106865q(name)) {
                    sb2.append(name);
                }
                String string = sb2.toString();
                if (C26117w.m106865q(string)) {
                    if (!C26117w.m106852d(str, ResSubjectSearchFragment.this.f76766k)) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } else if (string.toUpperCase().contains(str.toUpperCase())) {
                    arrayList.add(resource);
                }
            }
            ResSubjectSearchFragment.this.f76760e.post(new a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectSearchFragment$f */
    public class C20913f implements C21092c0.m {
        public C20913f() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.m
        /* renamed from: a */
        public void mo82565a(Resource item, Result result) throws InterruptedException {
            if (ResSubjectSearchFragment.this.isAdded()) {
                ResSubjectSearchFragment.this.f76768m.setVisibility(8);
                if (result.getStatus() != 1) {
                    C6518a.m23606k(ResSubjectSearchFragment.this.getActivity(), result.getMessage()).m23623s();
                } else {
                    C37769f.m155342o(ResSubjectSearchFragment.this.getActivity()).m155347j(AccountManager.m97946E().m97969F().getUid(), item.getCataid(), item.getKey());
                    C21092c0.m83175u().m83192n(item);
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.m
        /* renamed from: b */
        public void mo82566b(Resource item) {
            ResSubjectSearchFragment.this.f76768m.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectSearchFragment$g */
    public class C20914g implements C21092c0.j {
        public C20914g() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: b */
        public void mo82570b(Resource item) {
            Iterator it = ResSubjectSearchFragment.this.f76763h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Resource resource = (Resource) it.next();
                if (C26117w.m106852d(item.getCataid(), resource.getCataid()) && C26117w.m106852d(item.getKey(), resource.getKey())) {
                    it.remove();
                    break;
                }
            }
            Iterator it2 = ResSubjectSearchFragment.this.f76764i.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Resource resource2 = (Resource) it2.next();
                if (C26117w.m106852d(item.getCataid(), resource2.getCataid()) && C26117w.m106852d(item.getKey(), resource2.getKey())) {
                    it2.remove();
                    break;
                }
            }
            ResSubjectSearchFragment.this.f76762g.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: e */
        public void mo82573e(List<Resource> deleteList) {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: f */
        public void mo82574f(Resource item) {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: c */
        public void mo82571c() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: a */
        public void mo82569a(Resource folder, List<Resource> movedList) {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: d */
        public void mo82572d(Resource folder, Resource item) {
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: t9 */
    public static ResSubjectSearchFragment m82587t9(Bundle args) {
        ResSubjectSearchFragment resSubjectSearchFragment = new ResSubjectSearchFragment();
        resSubjectSearchFragment.setArguments(args);
        return resSubjectSearchFragment;
    }

    /* renamed from: v9 */
    private void m82589v9() {
        this.f76764i = new ArrayList();
        SubjectListAdapter subjectListAdapter = new SubjectListAdapter(getContext(), this.f76764i);
        this.f76762g = subjectListAdapter;
        subjectListAdapter.m83077u(new C20908a());
        this.f76762g.m83074r(true);
        this.f76761f.setOnItemClickListener(this.f76769n);
        this.f76761f.setAdapter(this.f76762g);
        this.f76761f.setOnTouchListener(new ViewOnTouchListenerC20909b());
    }

    /* renamed from: w9 */
    private void m82590w9(View rootView) {
        View viewFindViewById = rootView.findViewById(C8207R.id.pbWait);
        this.f76768m = viewFindViewById;
        viewFindViewById.setVisibility(8);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) rootView.findViewById(C8207R.id.rvList);
        this.f76761f = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f76761f.setOnItemClickListener(this.f76769n);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvTip);
        this.f76767l = textView;
        textView.setVisibility(8);
    }

    /* renamed from: A9 */
    public final void m82593A9() {
        this.f76763h.clear();
        Resource resourceM83196t = C21092c0.m83175u().m83196t();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(resourceM83196t);
        while (arrayDeque.size() != 0) {
            Resource resource = (Resource) arrayDeque.poll();
            if (resource.getSubResource() != null) {
                for (Resource resource2 : resource.getSubResource()) {
                    this.f76763h.add(resource2);
                    if (C26117w.m106852d(resource2.getCataid(), "100000017")) {
                        arrayDeque.add(resource2);
                    }
                }
            }
        }
    }

    /* renamed from: B9 */
    public void m82594B9(String kw2) {
        this.f76766k = kw2;
        this.f76762g.m83075s(kw2);
        m82595z9();
    }

    /* renamed from: z9 */
    public void m82595z9() {
        List<Resource> list = this.f76763h;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f76767l.setVisibility(8);
        if (!C26117w.m106865q(this.f76766k)) {
            new Thread(new RunnableC20912e()).start();
        } else {
            this.f76764i.clear();
            this.f76762g.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m82588u9() {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(getActivity().getWindow().getDecorView().getRootView().getWindowToken(), 0);
    }

    /* renamed from: x9 */
    private void m82591x9() {
        C21092c0.m83175u().m83197v(getActivity(), false);
    }

    /* renamed from: y9 */
    private void m82592y9(Resource item) {
        C21092c0.m83175u().m83191m(getActivity(), item, new C20913f());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        C21092c0.m83175u().m83180E(this.f76770o);
        C21092c0.m83175u().m83186f(this.f76771p);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        m82588u9();
        getActivity().finish();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View view = getView();
        if (view == null) {
            view = inflater.inflate(C8207R.layout.subject_data_search, container, false);
            m82590w9(view);
            m82589v9();
            m82591x9();
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        if (getArguments() != null) {
            this.f76766k = getArguments().getString("searchkw");
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C21092c0.m83175u().m83176A(this.f76770o);
        C21092c0.m83175u().m83178C(this.f76771p);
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
