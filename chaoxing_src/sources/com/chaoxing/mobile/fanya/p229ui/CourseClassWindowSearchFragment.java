package com.chaoxing.mobile.fanya.p229ui;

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
import com.chaoxing.mobile.fanya.view.ClazzItem;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseClassWindowSearchFragment extends BaseFragment {

    /* renamed from: e */
    public List<ClazzItem> f43591e = new ArrayList();

    /* renamed from: f */
    public List<ClazzItem> f43592f = new ArrayList();

    /* renamed from: g */
    public SwipeRecyclerView f43593g;

    /* renamed from: h */
    public String f43594h;

    /* renamed from: i */
    public C12716c f43595i;

    /* renamed from: j */
    public View f43596j;

    /* renamed from: k */
    public View f43597k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClassWindowSearchFragment$a */
    public class C12714a implements InterfaceC37621c {
        public C12714a() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            ClazzItem clazzItem = (ClazzItem) CourseClassWindowSearchFragment.this.f43592f.get(adapterPosition);
            Intent intent = new Intent();
            intent.putExtra("selectClass", clazzItem);
            CourseClassWindowSearchFragment.this.getActivity().setResult(-1, intent);
            CourseClassWindowSearchFragment.this.getActivity().finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClassWindowSearchFragment$b */
    public class RunnableC12715b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$kw;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClassWindowSearchFragment$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (CourseClassWindowSearchFragment.this.f43592f.isEmpty()) {
                    CourseClassWindowSearchFragment.this.f43597k.setVisibility(0);
                } else {
                    CourseClassWindowSearchFragment.this.f43597k.setVisibility(8);
                }
                CourseClassWindowSearchFragment.this.f43596j.setVisibility(8);
                CourseClassWindowSearchFragment.this.f43595i.notifyDataSetChanged();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC12715b(final String val$kw) {
            this.val$kw = val$kw;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CourseClassWindowSearchFragment.this.f43592f.clear();
            for (ClazzItem clazzItem : CourseClassWindowSearchFragment.this.f43591e) {
                if (clazzItem != null) {
                    String title = clazzItem.getTitle();
                    if (!C26117w.m106867s(title) && title.contains(this.val$kw)) {
                        CourseClassWindowSearchFragment.this.f43592f.add(clazzItem);
                    }
                }
            }
            CourseClassWindowSearchFragment.this.f43593g.post(new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClassWindowSearchFragment$c */
    public class C12716c extends RecyclerView.Adapter<C12717d> {
        public C12716c() {
        }

        public /* synthetic */ C12716c(CourseClassWindowSearchFragment courseClassWindowSearchFragment, C12714a c12714a) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return CourseClassWindowSearchFragment.this.f43592f.size();
        }

        /* renamed from: n */
        public void m49284n(@NonNull C12717d holder, int position) {
            ClazzItem clazzItem = (ClazzItem) CourseClassWindowSearchFragment.this.f43592f.get(position);
            if (clazzItem == null || C26117w.m106867s(clazzItem.getTitle())) {
                return;
            }
            SpannableString spannableString = new SpannableString(clazzItem.getTitle());
            CourseClassWindowSearchFragment.this.m49281r9(clazzItem.getTitle(), CourseClassWindowSearchFragment.this.f43594h, spannableString);
            holder.f43600a.setText(spannableString);
            holder.f43601b.setText(clazzItem.getSubtitle());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public C12717d onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return CourseClassWindowSearchFragment.this.new C12717d(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.rv_item_list_class, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            m49284n((C12717d) holder, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClassWindowSearchFragment$d */
    public class C12717d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f43600a;

        /* renamed from: b */
        public TextView f43601b;

        public C12717d(View itemView) {
            super(itemView);
            this.f43600a = (TextView) itemView.findViewById(C8207R.id.tvTitle);
            this.f43601b = (TextView) itemView.findViewById(C8207R.id.tvSubtitle);
        }
    }

    private void initView(View rootView) {
        this.f43593g = (SwipeRecyclerView) rootView.findViewById(C8207R.id.rvClassList);
        this.f43596j = rootView.findViewById(C8207R.id.mAdaptermAdapter);
        View viewFindViewById = rootView.findViewById(C8207R.id.tvEmptyMEssage);
        this.f43597k = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f43596j.setVisibility(8);
        this.f43593g.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f43595i = new C12716c(this, null);
        this.f43593g.setOnItemClickListener(new C12714a());
        this.f43593g.setAdapter(this.f43595i);
    }

    /* renamed from: t9 */
    public static CourseClassWindowSearchFragment m49279t9(Bundle data) {
        CourseClassWindowSearchFragment courseClassWindowSearchFragment = new CourseClassWindowSearchFragment();
        courseClassWindowSearchFragment.setArguments(data);
        return courseClassWindowSearchFragment;
    }

    /* renamed from: u9 */
    public static List<Integer> m49280u9(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m49280u9(upperCase2, upperCase, iIndexOf + 1, result);
    }

    /* renamed from: r9 */
    public final void m49281r9(String text, String lightText, SpannableString span) {
        if (text == null) {
            text = "";
        }
        if (C26117w.m106865q(lightText)) {
            return;
        }
        ArrayList<Integer> arrayList = new ArrayList();
        m49280u9(text, lightText, 0, arrayList);
        for (Integer num : arrayList) {
            span.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), num.intValue(), num.intValue() + lightText.length(), 33);
        }
    }

    /* renamed from: w9 */
    public void m49283w9(String kw2) {
        this.f43594h = kw2;
        m49282v9(kw2);
    }

    /* renamed from: s9 */
    private boolean m49278s9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("classInfos");
        if (parcelableArrayList == null) {
            parcelableArrayList = new ArrayList();
        }
        this.f43591e.addAll(parcelableArrayList);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_course_class_window_search, (ViewGroup) null);
        if (!m49278s9()) {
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

    /* renamed from: v9 */
    public final void m49282v9(String kw2) {
        if (C26117w.m106867s(kw2)) {
            return;
        }
        this.f43596j.setVisibility(0);
        new Thread(new RunnableC12715b(kw2)).start();
    }
}
