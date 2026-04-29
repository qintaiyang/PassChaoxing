package com.chaoxing.mobile.resource;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.resource.SubjectChapterSearchAdapter;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import o40.C38092b;
import org.json.JSONArray;
import org.json.JSONObject;
import p963tb.C40267b;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubjectChapterSearchFragment extends BaseFragment {

    /* renamed from: l */
    public static final int f77240l = 26113;

    /* renamed from: e */
    public RecyclerView f77241e;

    /* renamed from: f */
    public TextView f77242f;

    /* renamed from: g */
    public View f77243g;

    /* renamed from: h */
    public List<Chapter> f77244h = new ArrayList();

    /* renamed from: i */
    public List<Chapter> f77245i = new ArrayList();

    /* renamed from: j */
    public SubjectChapterSearchAdapter f77246j;

    /* renamed from: k */
    public String f77247k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectChapterSearchFragment$a */
    public class C21051a implements SubjectChapterSearchAdapter.InterfaceC21049b {
        public C21051a() {
        }

        @Override // com.chaoxing.mobile.resource.SubjectChapterSearchAdapter.InterfaceC21049b
        /* renamed from: a */
        public void mo83037a(Chapter chapter) throws UnsupportedEncodingException {
            SubjectChapterSearchFragment.this.m83043o9(chapter);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectChapterSearchFragment$b */
    public class C21052b implements InterfaceC39432g<List<Chapter>> {

        /* renamed from: a */
        public final /* synthetic */ String f77249a;

        public C21052b(final String val$searchKey) {
            this.f77249a = val$searchKey;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<Chapter> chapters) throws Exception {
            SubjectChapterSearchFragment.this.f77245i.clear();
            if (SubjectChapterSearchFragment.this.f77245i != null) {
                SubjectChapterSearchFragment.this.f77245i.addAll(chapters);
            }
            SubjectChapterSearchFragment.this.f77246j.m83036p(this.f77249a);
            SubjectChapterSearchFragment.this.f77246j.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectChapterSearchFragment$c */
    public class C21053c implements InterfaceC34336c0<List<Chapter>> {

        /* renamed from: a */
        public final /* synthetic */ String f77251a;

        public C21053c(final String val$searchKey) {
            this.f77251a = val$searchKey;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<List<Chapter>> emitter) throws Exception {
            ArrayList arrayList = new ArrayList();
            for (Chapter chapter : SubjectChapterSearchFragment.this.f77244h) {
                String name = chapter.getName();
                if (!C33960f.m137127c(name) && name.contains(this.f77251a)) {
                    arrayList.add(chapter);
                }
            }
            emitter.onNext(arrayList);
            emitter.onComplete();
        }
    }

    private void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C8207R.id.rv_chapter);
        this.f77241e = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f77242f = (TextView) view.findViewById(C8207R.id.tv_empty_list_tip);
        this.f77243g = view.findViewById(C8207R.id.loading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o9 */
    public void m83043o9(Chapter chapter) throws UnsupportedEncodingException {
        try {
            int iM83044p9 = m83044p9(chapter);
            String strM83045q9 = m83045q9(true);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("courseid", this.f77247k);
            jSONObject.put("knowledgeid", chapter.getId());
            jSONObject.put("cardid", iM83044p9);
            String string = jSONObject.toString();
            String strEncode = URLEncoder.encode(strM83045q9, "UTF-8");
            String strEncode2 = URLEncoder.encode(string, "UTF-8");
            C6934g.m25647g().m25677t(getActivity(), String.format(C40267b.f146632v + "ananas/editor-inner.html?conf=%s&params=%s&t=%s", strEncode, strEncode2, System.currentTimeMillis() + ""), getString(C8207R.string.course_chapter_edit_title), f77240l, string, strM83045q9);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: q9 */
    private String m83045q9(boolean nojob) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("image");
            jSONArray.put("camera");
            jSONArray.put("audio");
            jSONArray.put("video");
            jSONArray.put("cloud");
            jSONArray.put("file");
            jSONArray.put("work");
            jSONArray.put("qa");
            jSONArray.put("note");
            jSONArray.put("chapter");
            if (nojob) {
                jSONObject.put("nojob", nojob);
            }
            jSONObject.put("tools", jSONArray);
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: d */
    public void m83046d(String searchKey) {
        AbstractC34882z.create(new C21053c(searchKey)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new C21052b(searchKey));
    }

    /* renamed from: n9 */
    public final List<Chapter> m83047n9(List<Chapter> chapters) {
        ArrayList arrayList = new ArrayList();
        for (Chapter chapter : chapters) {
            if (chapter.getLayer() == 2) {
                arrayList.add(chapter);
            }
        }
        return arrayList;
    }

    /* renamed from: p9 */
    private int m83044p9(Chapter chapter) {
        CardData card = chapter.getCard();
        if (card == null || card.getData() == null || card.getData().isEmpty()) {
            return 0;
        }
        return card.getData().get(0).getId();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f77247k = getArguments().getString("subjectId");
        Object objM47321d = C12265d.m47318b().m47321d("subjectChapters");
        C12265d.m47318b().m47320c("subjectChapters");
        if (objM47321d == null) {
            getActivity().finish();
            return;
        }
        this.f77244h.addAll(m83047n9((List) objM47321d));
        SubjectChapterSearchAdapter subjectChapterSearchAdapter = new SubjectChapterSearchAdapter(getContext(), this.f77245i);
        this.f77246j = subjectChapterSearchAdapter;
        subjectChapterSearchAdapter.m83035o(new C21051a());
        this.f77241e.setAdapter(this.f77246j);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.layout_subject_chapter_search, (ViewGroup) null);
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
