package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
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
import com.chaoxing.mobile.group.bean.BaseTopChooseClassItem;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseGroupClassSearchFragment extends BaseFragment {

    /* renamed from: e */
    public List<BaseTopChooseClassItem> f50898e = new ArrayList();

    /* renamed from: f */
    public List<BaseTopChooseClassItem> f50899f = new ArrayList();

    /* renamed from: g */
    public RecyclerView f50900g;

    /* renamed from: h */
    public String f50901h;

    /* renamed from: i */
    public C14708b f50902i;

    /* renamed from: j */
    public View f50903j;

    /* renamed from: k */
    public View f50904k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupClassSearchFragment$a */
    public class RunnableC14707a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$kw;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupClassSearchFragment$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (CourseGroupClassSearchFragment.this.f50899f.isEmpty()) {
                    CourseGroupClassSearchFragment.this.f50904k.setVisibility(0);
                } else {
                    CourseGroupClassSearchFragment.this.f50904k.setVisibility(8);
                }
                CourseGroupClassSearchFragment.this.f50903j.setVisibility(8);
                CourseGroupClassSearchFragment.this.f50902i.notifyDataSetChanged();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC14707a(final String val$kw) {
            this.val$kw = val$kw;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CourseGroupClassSearchFragment.this.f50899f.clear();
            for (BaseTopChooseClassItem baseTopChooseClassItem : CourseGroupClassSearchFragment.this.f50898e) {
                if (baseTopChooseClassItem != null) {
                    String str = baseTopChooseClassItem.getbName();
                    if (!C26117w.m106867s(str) && str.contains(this.val$kw)) {
                        CourseGroupClassSearchFragment.this.f50899f.add(baseTopChooseClassItem);
                    }
                }
            }
            CourseGroupClassSearchFragment.this.f50900g.post(new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupClassSearchFragment$b */
    public class C14708b extends RecyclerView.Adapter<C14709c> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupClassSearchFragment$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ BaseTopChooseClassItem f50906a;

            public a(final BaseTopChooseClassItem val$item) {
                this.f50906a = val$item;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                Intent intent = new Intent();
                intent.putExtra("selectClass", this.f50906a);
                CourseGroupClassSearchFragment.this.getActivity().setResult(-1, intent);
                CourseGroupClassSearchFragment.this.getActivity().finish();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C14708b() {
        }

        public /* synthetic */ C14708b(CourseGroupClassSearchFragment courseGroupClassSearchFragment, RunnableC14707a runnableC14707a) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return CourseGroupClassSearchFragment.this.f50899f.size();
        }

        /* renamed from: n */
        public void m56687n(@NonNull C14709c holder, int position) {
            BaseTopChooseClassItem baseTopChooseClassItem = (BaseTopChooseClassItem) CourseGroupClassSearchFragment.this.f50899f.get(position);
            if (baseTopChooseClassItem == null || C26117w.m106867s(baseTopChooseClassItem.getbName())) {
                return;
            }
            SpannableString spannableString = new SpannableString(baseTopChooseClassItem.getbName());
            CourseGroupClassSearchFragment.this.m56681r9(baseTopChooseClassItem.getbName(), CourseGroupClassSearchFragment.this.f50901h, spannableString);
            holder.f50909b.setText(spannableString);
            holder.f50908a.setOnClickListener(new a(baseTopChooseClassItem));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public C14709c onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return CourseGroupClassSearchFragment.this.new C14709c(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_course_group_class_search, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            m56687n((C14709c) holder, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupClassSearchFragment$c */
    public class C14709c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f50908a;

        /* renamed from: b */
        public TextView f50909b;

        public C14709c(View itemView) {
            super(itemView);
            this.f50909b = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f50908a = itemView.findViewById(C8207R.id.llRootView);
        }
    }

    private void initView(View rootView) {
        this.f50900g = (RecyclerView) rootView.findViewById(C8207R.id.rvClassList);
        this.f50903j = rootView.findViewById(C8207R.id.mAdaptermAdapter);
        View viewFindViewById = rootView.findViewById(C8207R.id.tvEmptyMEssage);
        this.f50904k = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f50903j.setVisibility(8);
        this.f50900g.setLayoutManager(new LinearLayoutManager(getContext()));
        C14708b c14708b = new C14708b(this, null);
        this.f50902i = c14708b;
        this.f50900g.setAdapter(c14708b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r9 */
    public void m56681r9(String text, String lightText, SpannableString span) {
        if (text == null) {
            text = "";
        }
        if (C26117w.m106865q(lightText)) {
            return;
        }
        ArrayList<Integer> arrayList = new ArrayList();
        m56684u9(text, lightText, 0, arrayList);
        for (Integer num : arrayList) {
            span.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), num.intValue(), num.intValue() + lightText.length(), 33);
        }
    }

    /* renamed from: t9 */
    public static CourseGroupClassSearchFragment m56683t9(Bundle data) {
        CourseGroupClassSearchFragment courseGroupClassSearchFragment = new CourseGroupClassSearchFragment();
        courseGroupClassSearchFragment.setArguments(data);
        return courseGroupClassSearchFragment;
    }

    /* renamed from: u9 */
    private static List<Integer> m56684u9(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m56684u9(upperCase2, upperCase, iIndexOf + 1, result);
    }

    /* renamed from: w9 */
    public void m56686w9(String kw2) {
        this.f50901h = kw2;
        m56685v9(kw2);
    }

    /* renamed from: s9 */
    private boolean m56682s9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("classInfos");
        if (parcelableArrayList == null) {
            parcelableArrayList = new ArrayList();
        }
        this.f50898e.addAll(parcelableArrayList);
        return true;
    }

    /* renamed from: v9 */
    private void m56685v9(String kw2) {
        if (C26117w.m106867s(kw2)) {
            return;
        }
        this.f50903j.setVisibility(0);
        new Thread(new RunnableC14707a(kw2)).start();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_course_group_class_search, (ViewGroup) null);
        if (!m56682s9()) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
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
