package com.chaoxing.mobile.downloadspecial.p228ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ch.C3192b;
import com.baidu.platform.comapi.map.MapController;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.data.DataSelector;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadspecial.ChapterDecoration;
import com.chaoxing.mobile.downloadspecial.SelectSubChapterAdapter;
import com.chaoxing.mobile.downloadspecial.bean.SubjectChapterItem;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p545eh.C32816b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectSubChapterFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: A */
    public static final int f41695A = 0;

    /* renamed from: B */
    public static final int f41696B = 1;

    /* renamed from: C */
    public static final String f41697C = "from";

    /* renamed from: x */
    public static final String f41698x = "from_resource_search";

    /* renamed from: y */
    public static final int f41699y = 0;

    /* renamed from: z */
    public static final int f41700z = 1;

    /* renamed from: e */
    public Activity f41701e;

    /* renamed from: f */
    public TextView f41702f;

    /* renamed from: g */
    public RecyclerView f41703g;

    /* renamed from: h */
    public TextView f41704h;

    /* renamed from: i */
    public View f41705i;

    /* renamed from: j */
    public Button f41706j;

    /* renamed from: k */
    public SelectSubChapterAdapter f41707k;

    /* renamed from: l */
    public ChapterDecoration f41708l;

    /* renamed from: m */
    public ArrayList<SubjectChapterItem> f41709m = new ArrayList<>();

    /* renamed from: n */
    public ArrayList<SubjectChapterItem> f41710n = new ArrayList<>();

    /* renamed from: o */
    public int f41711o = 0;

    /* renamed from: p */
    public String f41712p;

    /* renamed from: q */
    public String f41713q;

    /* renamed from: r */
    public Button f41714r;

    /* renamed from: s */
    public int f41715s;

    /* renamed from: t */
    public int f41716t;

    /* renamed from: u */
    public String f41717u;

    /* renamed from: v */
    public DataSelector<Object> f41718v;

    /* renamed from: w */
    public boolean f41719w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.SelectSubChapterFragment$a */
    public class C12095a implements Observer<C32518b<List<SubjectChapterItem>>> {
        public C12095a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<List<SubjectChapterItem>> apiResponse) {
            if (apiResponse.m132375f()) {
                SelectSubChapterFragment.this.f41705i.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                SelectSubChapterFragment.this.f41705i.setVisibility(8);
                SelectSubChapterFragment.this.m46707C9(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                SelectSubChapterFragment.this.f41705i.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.SelectSubChapterFragment$b */
    public class C12096b implements SelectSubChapterAdapter.InterfaceC12071b {
        public C12096b() {
        }

        @Override // com.chaoxing.mobile.downloadspecial.SelectSubChapterAdapter.InterfaceC12071b
        /* renamed from: a */
        public void mo46556a(SubjectChapterItem chapterItem) {
            if (chapterItem == null) {
                return;
            }
            if (SelectSubChapterFragment.this.f41715s == 1) {
                Iterator it = SelectSubChapterFragment.this.f41709m.iterator();
                while (it.hasNext()) {
                    SelectSubChapterFragment.this.f41710n.remove((SubjectChapterItem) it.next());
                }
            }
            SelectSubChapterFragment.this.f41710n.remove(chapterItem);
            C21592x.m85366d().m85372g(SelectSubChapterFragment.this.m46714z9(chapterItem));
            SelectSubChapterFragment selectSubChapterFragment = SelectSubChapterFragment.this;
            selectSubChapterFragment.m46711I9(selectSubChapterFragment.m46714z9(chapterItem));
            SelectSubChapterFragment.this.m46706y9();
            SelectSubChapterFragment.this.f41707k.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.downloadspecial.SelectSubChapterAdapter.InterfaceC12071b
        /* renamed from: b */
        public void mo46557b(SubjectChapterItem chapterItem) {
            if (chapterItem == null) {
                return;
            }
            C21592x.m85366d().m85370e();
            if (SelectSubChapterFragment.this.m46688A9() >= SelectSubChapterFragment.this.f41716t) {
                C6518a.m23606k(SelectSubChapterFragment.this.getContext(), "最多只能选择" + SelectSubChapterFragment.this.f41716t + "个文件哦").m23623s();
                SelectSubChapterFragment.this.f41707k.notifyDataSetChanged();
                return;
            }
            SelectSubChapterFragment.this.f41710n.add(chapterItem);
            if (SelectSubChapterFragment.this.f41715s == 1) {
                Iterator it = SelectSubChapterFragment.this.f41709m.iterator();
                while (it.hasNext()) {
                    SubjectChapterItem subjectChapterItem = (SubjectChapterItem) it.next();
                    if (!SelectSubChapterFragment.this.f41710n.contains(subjectChapterItem)) {
                        SelectSubChapterFragment.this.f41710n.add(subjectChapterItem);
                    }
                }
            }
            C21592x.m85366d().m85367a(SelectSubChapterFragment.this.m46714z9(chapterItem));
            SelectSubChapterFragment selectSubChapterFragment = SelectSubChapterFragment.this;
            selectSubChapterFragment.m46712w9(selectSubChapterFragment.m46714z9(chapterItem));
            SelectSubChapterFragment.this.m46706y9();
            SelectSubChapterFragment.this.f41707k.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.downloadspecial.SelectSubChapterAdapter.InterfaceC12071b
        /* renamed from: c */
        public boolean mo46558c(SubjectChapterItem chapterItem) {
            return SelectSubChapterFragment.this.m46709F9(chapterItem);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.SelectSubChapterFragment$c */
    public class C12097c implements Comparator<Object> {
        public C12097c() {
        }

        @Override // java.util.Comparator
        public int compare(Object o12, Object o22) {
            return ((o12 instanceof Resource) && (o22 instanceof Resource) && Objects.equals(((Resource) o12).getKey(), ((Resource) o22).getKey())) ? 0 : 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.SelectSubChapterFragment$d */
    public class C12098d implements Comparator<Object> {
        public C12098d() {
        }

        @Override // java.util.Comparator
        public int compare(Object o12, Object o22) {
            return ((o12 instanceof Resource) && (o22 instanceof Resource) && Objects.equals(((Resource) o12).getKey(), ((Resource) o22).getKey())) ? 0 : 1;
        }
    }

    /* renamed from: B9 */
    private void m46689B9() {
        Intent intent = new Intent();
        intent.putExtra(f41698x, this.f41719w);
        this.f41701e.setResult(-1, intent);
        this.f41701e.finish();
    }

    /* renamed from: E9 */
    private void m46690E9() {
        this.f41706j.setOnClickListener(this);
        this.f41704h.setOnClickListener(this);
        this.f41707k.m46554q(new C12096b());
    }

    /* renamed from: H9 */
    public static SelectSubChapterFragment m46691H9(Bundle bundle) {
        SelectSubChapterFragment selectSubChapterFragment = new SelectSubChapterFragment();
        selectSubChapterFragment.setArguments(bundle);
        return selectSubChapterFragment;
    }

    /* renamed from: J9 */
    private void m46692J9() {
        if (this.f41710n.size() == this.f41709m.size() - this.f41711o) {
            this.f41710n.clear();
        } else {
            this.f41710n.clear();
            int i11 = this.f41715s;
            if (i11 == 0) {
                Iterator<SubjectChapterItem> it = this.f41709m.iterator();
                while (it.hasNext()) {
                    SubjectChapterItem next = it.next();
                    if (next.getLayer() == 2) {
                        this.f41710n.add(next);
                    }
                }
            } else if (i11 == 1) {
                this.f41710n.addAll(this.f41709m);
            }
        }
        m46706y9();
        this.f41707k.notifyDataSetChanged();
    }

    private void initView(View mRootView) {
        this.f41706j = (Button) mRootView.findViewById(C8207R.id.btnLeft);
        this.f41702f = (TextView) mRootView.findViewById(C8207R.id.tvTitle);
        this.f41703g = (RecyclerView) mRootView.findViewById(C8207R.id.listView);
        this.f41705i = mRootView.findViewById(C8207R.id.vsWait);
        TextView textView = (TextView) mRootView.findViewById(C8207R.id.btnLeft2);
        this.f41704h = textView;
        textView.setTextColor(getResources().getColor(C8207R.color.normal_blue));
        this.f41704h.setVisibility(8);
        Button button = (Button) mRootView.findViewById(C8207R.id.btnRight);
        this.f41714r = button;
        button.setOnClickListener(this);
        m46706y9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y9 */
    public void m46706y9() {
        if (this.f41710n.size() != this.f41709m.size() - this.f41711o || this.f41710n.size() == 0) {
            this.f41704h.setText(this.f41701e.getString(C8207R.string.downloadres_selectAll));
        } else {
            this.f41704h.setText(this.f41701e.getString(C8207R.string.downloadres_cancle_selectAll));
        }
        List<Resource> listM85370e = C21592x.m85366d().m85370e();
        DataSelector<Object> dataSelector = this.f41718v;
        int size = dataSelector == null ? listM85370e.size() : dataSelector.m31277j().size();
        if (listM85370e.isEmpty()) {
            this.f41714r.setText(getString(C8207R.string.comment_done));
            this.f41714r.setTextColor(getResources().getColor(C8207R.color.gray_color));
            return;
        }
        this.f41714r.setText(getString(C8207R.string.comment_done) + "(" + size + ")");
        this.f41714r.setTextColor(getResources().getColor(C8207R.color.normal_blue));
    }

    /* renamed from: C9 */
    public final void m46707C9(List<SubjectChapterItem> data) {
        if (data != null) {
            if (this.f41715s == 0) {
                Iterator<SubjectChapterItem> it = data.iterator();
                while (it.hasNext()) {
                    if (it.next().getLayer() == 1) {
                        this.f41711o++;
                    }
                }
            }
            this.f41709m.addAll(data);
            this.f41707k.notifyDataSetChanged();
        }
    }

    /* renamed from: F9 */
    public final boolean m46709F9(SubjectChapterItem chapterItem) {
        DataSelector<Object> dataSelector = this.f41718v;
        if (dataSelector != null) {
            for (Object obj : dataSelector.m31277j()) {
                if ((obj instanceof Resource) && C26117w.m106852d(((Resource) obj).getKey(), m46714z9(chapterItem).getKey())) {
                    return true;
                }
            }
            return false;
        }
        for (Resource resource : C21592x.m85366d().m85370e()) {
            if (Objects.equals(resource.getCataid(), "100000015") && Objects.equals(chapterItem.getResource().getKey(), resource.getKey())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: I9 */
    public final void m46711I9(Resource resource) {
        DataSelector<Object> dataSelector = this.f41718v;
        if (dataSelector != null) {
            dataSelector.m31281s(resource, new C12098d());
        }
    }

    /* renamed from: w9 */
    public final void m46712w9(Resource resource) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource);
        m46713x9(arrayList);
    }

    /* renamed from: x9 */
    public final void m46713x9(List<Resource> selectList) {
        if (this.f41718v != null) {
            Iterator<Resource> it = selectList.iterator();
            while (it.hasNext()) {
                this.f41718v.m31270b(it.next(), new C12097c());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A9 */
    public int m46688A9() {
        List<Resource> listM85370e = C21592x.m85366d().m85370e();
        DataSelector<Object> dataSelector = this.f41718v;
        if (dataSelector != null) {
            return dataSelector.m31277j().size();
        }
        return listM85370e.size();
    }

    /* renamed from: D9 */
    public final boolean m46708D9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f41715s = arguments.getInt("mode", 0);
        this.f41712p = arguments.getString(C3192b.f3927f);
        this.f41713q = arguments.getString(MapController.ITEM_LAYER_TAG);
        String string = arguments.getString(ResourceSelectorFragment.f79074C0);
        this.f41717u = string;
        if (!TextUtils.isEmpty(string)) {
            this.f41718v = DataSelector.m31253m(this.f41717u, Object.class);
        }
        this.f41716t = arguments.getInt(ResourceSelectorFragment.f79089Z);
        this.f41714r.setVisibility(0);
        this.f41714r.setText(getString(C8207R.string.comment_done));
        this.f41714r.setTextColor(getResources().getColor(C8207R.color.gray_color));
        String string2 = arguments.getString("title");
        if (TextUtils.isEmpty(string2)) {
            string2 = getString(C8207R.string.downloadres_chapterdownload_selectres_title);
        }
        this.f41702f.setText(string2);
        this.f41703g.setLayoutManager(new LinearLayoutManager(this.f41701e));
        ChapterDecoration chapterDecoration = new ChapterDecoration();
        this.f41708l = chapterDecoration;
        chapterDecoration.m46537a(this.f41701e.getResources().getColor(C8207R.color.gray_color));
        this.f41708l.m46538b(1);
        this.f41703g.addItemDecoration(this.f41708l);
        SelectSubChapterAdapter selectSubChapterAdapter = new SelectSubChapterAdapter(this.f41701e, this.f41709m);
        this.f41707k = selectSubChapterAdapter;
        this.f41703g.setAdapter(selectSubChapterAdapter);
        this.f41707k.m46555r(this.f41715s);
        m46706y9();
        return true;
    }

    /* renamed from: G9 */
    public final void m46710G9() {
        C32816b.m133490c().m133491b(this.f41712p).observe(this, new C12095a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f41701e = activity;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f41719w = arguments.getBoolean(f41698x);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            this.f41701e.finish();
        } else if (id2 == C8207R.id.btnLeft2) {
            m46692J9();
        } else if (id2 == C8207R.id.btnRight) {
            m46689B9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_select_subchapter, container, false);
        ViewGroup viewGroup = (ViewGroup) viewInflate.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(viewInflate);
        }
        initView(viewInflate);
        if (!m46708D9()) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        m46690E9();
        m46710G9();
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

    /* renamed from: z9 */
    public final Resource m46714z9(SubjectChapterItem childrenBean) {
        return childrenBean.getResource();
    }
}
