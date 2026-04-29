package com.chaoxing.mobile.personalinfo.dynamic;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.recyclerview.widget.LoadMoreFooterView;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.personalinfo.dynamic.module.Subject;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import p1119yd.C41628a;
import p679ja.InterfaceC35112a;
import p915ra.AbstractC39494a;
import p915ra.C39495b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubjectListFragment extends BaseFragment {

    /* renamed from: m */
    public static final String f74965m = "params";

    /* renamed from: e */
    public RecyclerView f74966e;

    /* renamed from: f */
    public SubjectAdapter f74967f;

    /* renamed from: g */
    public AbstractC39494a f74968g;

    /* renamed from: h */
    public LoadMoreFooterView f74969h;

    /* renamed from: i */
    public View f74970i;

    /* renamed from: j */
    public SubjectListViewModel f74971j;

    /* renamed from: k */
    public InterfaceC35112a f74972k = new C20327a();

    /* renamed from: l */
    public LoadMoreFooterView.InterfaceC6446c f74973l = new C20328b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C20326a();
        public String puid;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.SubjectListFragment$Params$a */
        public class C20326a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        private Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.puid = in2.readString();
        }

        public static Params create(String puid) {
            Params params = new Params();
            params.puid = puid;
            return params;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.puid);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.SubjectListFragment$a */
    public class C20327a implements InterfaceC35112a {
        public C20327a() {
        }

        @Override // p679ja.InterfaceC35112a
        /* renamed from: a */
        public void mo80488a(RecyclerView.ViewHolder viewHolder) {
            int adapterPosition = viewHolder.getAdapterPosition();
            if (SubjectListFragment.this.f74968g.mo80459d(adapterPosition) == -1) {
                SubjectListFragment.this.f74971j.m80495f(SubjectListFragment.this, (Subject) SubjectListFragment.this.f74968g.mo80456a(adapterPosition));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.SubjectListFragment$b */
    public class C20328b implements LoadMoreFooterView.InterfaceC6446c {
        public C20328b() {
        }

        @Override // com.chaoxing.android.recyclerview.widget.LoadMoreFooterView.InterfaceC6446c
        /* renamed from: b */
        public void mo23437b() {
            SubjectListFragment.this.m80483p9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.SubjectListFragment$c */
    public class C20329c implements Observer<C32518b<DataModel<List<Subject>>>> {
        public C20329c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<List<Subject>>> apiResponse) {
            int i11 = 8;
            if (apiResponse.m132375f()) {
                View view = SubjectListFragment.this.f74970i;
                if (SubjectListFragment.this.f74971j.m80492c().isEmpty()) {
                    i11 = 0;
                }
                view.setVisibility(i11);
                return;
            }
            if (apiResponse.m132376g()) {
                SubjectListFragment.this.f74970i.setVisibility(8);
                DataModel<List<Subject>> dataModel = apiResponse.f125855c;
                if (dataModel.getResult() != 1) {
                    SubjectListFragment.this.m80484r9(dataModel.getMsg());
                    return;
                }
                List<Subject> data = dataModel.getData();
                if (data == null) {
                    data = new ArrayList<>();
                }
                SubjectListFragment.this.m80485s9(data, dataModel.getTotalCount());
                return;
            }
            if (apiResponse.m132373d()) {
                SubjectListFragment.this.f74970i.setVisibility(8);
                SubjectListFragment.this.m80484r9(C41628a.m168537a(apiResponse.f125856d));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.SubjectListFragment$d */
    public class C20330d extends AbstractC39494a {

        /* renamed from: a */
        public C39495b f74977a;

        public C20330d() {
            this.f74977a = new C39495b(-3, null);
        }

        @Override // p915ra.AbstractC39494a
        /* renamed from: c */
        public int mo80458c(int itemType) {
            return itemType == -3 ? 1 : 0;
        }

        @Override // p915ra.AbstractC39494a
        @NonNull
        /* renamed from: a */
        public <T> T mo80456a(int i11) {
            return i11 < SubjectListFragment.this.f74971j.m80492c().size() ? (T) SubjectListFragment.this.f74971j.m80492c().get(i11) : (T) this.f74977a;
        }

        @Override // p915ra.AbstractC39494a
        /* renamed from: b */
        public int mo80457b() {
            return SubjectListFragment.this.f74971j.m80492c().size() + 1;
        }

        @Override // p915ra.AbstractC39494a
        /* renamed from: d */
        public int mo80459d(int position) {
            return position < SubjectListFragment.this.f74971j.m80492c().size() ? -1 : -3;
        }

        public /* synthetic */ C20330d(SubjectListFragment subjectListFragment, C20327a c20327a) {
            this();
        }
    }

    /* renamed from: q9 */
    public static SubjectListFragment m80482q9(Params params) {
        SubjectListFragment subjectListFragment = new SubjectListFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        subjectListFragment.setArguments(bundle);
        return subjectListFragment;
    }

    /* renamed from: p9 */
    public final void m80483p9() {
        this.f74971j.m80494e().observe(getViewLifecycleOwner(), new C20329c());
    }

    /* renamed from: r9 */
    public final void m80484r9(String message) {
        this.f74969h.m23434h(false);
    }

    /* renamed from: s9 */
    public final void m80485s9(List<Subject> subjectList, int totalCount) {
        int iMo80457b = this.f74968g.mo80457b() - this.f74968g.mo80458c(-3);
        this.f74971j.m80490a(subjectList);
        int iMo80457b2 = (this.f74968g.mo80457b() - this.f74968g.mo80458c(-3)) - iMo80457b;
        this.f74971j.m80497h(totalCount);
        this.f74969h.m23434h(false).m23433g(this.f74971j.m80493d());
        if (iMo80457b2 > 0) {
            this.f74967f.notifyItemRangeInserted(iMo80457b, iMo80457b2);
        } else {
            this.f74967f.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Params params;
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            params = (Params) arguments.getParcelable("params");
        } else {
            params = null;
        }
        SubjectListViewModel subjectListViewModel = (SubjectListViewModel) new ViewModelProvider(this).get(SubjectListViewModel.class);
        this.f74971j = subjectListViewModel;
        subjectListViewModel.m80496g(params);
        m80483p9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.personal_info_fragment_subject_list, container, false);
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

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.f74966e = (RecyclerView) view.findViewById(C8207R.id.rv_subjects);
        this.f74966e.setLayoutManager(new LinearLayoutManager(getContext()));
        C20330d c20330d = new C20330d(this, null);
        this.f74968g = c20330d;
        SubjectAdapter subjectAdapter = new SubjectAdapter(c20330d);
        this.f74967f = subjectAdapter;
        subjectAdapter.m80474q(this.f74972k);
        LoadMoreFooterView loadMoreFooterView = new LoadMoreFooterView(this.f74966e);
        this.f74969h = loadMoreFooterView;
        loadMoreFooterView.setOnLoadMoreListener(this.f74973l);
        this.f74969h.m23433g(this.f74971j.m80493d());
        this.f74967f.m80473p(this.f74969h);
        this.f74966e.setAdapter(this.f74967f);
        View viewFindViewById = view.findViewById(C8207R.id.loading_view);
        this.f74970i = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }
}
