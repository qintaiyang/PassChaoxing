package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.p229ui.SelectClassAdapter;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectClassFragment extends BaseFragment {

    /* renamed from: e */
    public TextView f44547e;

    /* renamed from: f */
    public Button f44548f;

    /* renamed from: g */
    public Button f44549g;

    /* renamed from: h */
    public Button f44550h;

    /* renamed from: i */
    public RecyclerView f44551i;

    /* renamed from: j */
    public View f44552j;

    /* renamed from: k */
    public String f44553k;

    /* renamed from: n */
    public SelectClassAdapter f44556n;

    /* renamed from: l */
    public ArrayList<Clazz> f44554l = new ArrayList<>();

    /* renamed from: m */
    public ArrayList<Clazz> f44555m = new ArrayList<>();

    /* renamed from: o */
    public boolean f44557o = false;

    /* renamed from: p */
    public boolean f44558p = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelectClassFragment$a */
    public class C12973a implements Observer<Course> {
        public C12973a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            SelectClassFragment.this.f44552j.setVisibility(8);
            if (course != null) {
                SelectClassFragment.this.f44554l.addAll(course.clazzList);
                if (SelectClassFragment.this.f44557o) {
                    SelectClassFragment.this.f44555m.clear();
                    SelectClassFragment.this.f44555m.addAll(SelectClassFragment.this.f44554l);
                }
            }
            SelectClassFragment.this.f44556n.notifyDataSetChanged();
            SelectClassFragment.this.m50123v9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelectClassFragment$b */
    public class C12974b implements SelectClassAdapter.InterfaceC12972b {
        public C12974b() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.SelectClassAdapter.InterfaceC12972b
        /* renamed from: a */
        public void mo50110a(int position, Clazz clazz) {
            Clazz clazzM50125w9 = SelectClassFragment.this.m50125w9(clazz);
            if (clazzM50125w9 == null) {
                if (SelectClassFragment.this.f44558p) {
                    SelectClassFragment.this.f44555m.clear();
                }
                SelectClassFragment.this.f44555m.add(clazz);
            } else {
                SelectClassFragment.this.f44555m.remove(clazzM50125w9);
            }
            SelectClassFragment.this.f44556n.notifyDataSetChanged();
            SelectClassFragment.this.m50123v9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelectClassFragment$c */
    public class ViewOnClickListenerC12975c implements View.OnClickListener {
        public ViewOnClickListenerC12975c() {
        }

        public /* synthetic */ ViewOnClickListenerC12975c(SelectClassFragment selectClassFragment, C12973a c12973a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == SelectClassFragment.this.f44548f) {
                SelectClassFragment.this.getActivity().finish();
            } else if (v11 == SelectClassFragment.this.f44549g) {
                if (SelectClassFragment.this.f44557o) {
                    SelectClassFragment.this.f44555m.clear();
                } else {
                    SelectClassFragment.this.f44555m.clear();
                    SelectClassFragment.this.f44555m.addAll(SelectClassFragment.this.f44554l);
                }
                SelectClassFragment.this.f44556n.notifyDataSetChanged();
                SelectClassFragment.this.m50123v9();
                SelectClassFragment.this.f44557o = !r4.f44557o;
            } else if (v11 == SelectClassFragment.this.f44550h) {
                Intent intent = new Intent();
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("selectedClazz", SelectClassFragment.this.f44555m);
                intent.putExtras(bundle);
                SelectClassFragment.this.getActivity().setResult(-1, intent);
                SelectClassFragment.this.getActivity().finish();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    private void initView(View rootView) {
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f44547e = textView;
        textView.setText(C8207R.string.select_class);
        this.f44548f = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f44549g = (Button) rootView.findViewById(C25727R.id.bt_All);
        this.f44550h = (Button) rootView.findViewById(C8207R.id.btnRight);
        RecyclerView recyclerView = (RecyclerView) rootView.findViewById(C8207R.id.rvClassList);
        this.f44551i = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f44548f.setVisibility(0);
        this.f44549g.setVisibility(0);
        this.f44550h.setVisibility(0);
        this.f44550h.setTextColor(Color.parseColor("#0099ff"));
        C12973a c12973a = null;
        this.f44548f.setOnClickListener(new ViewOnClickListenerC12975c(this, c12973a));
        this.f44549g.setOnClickListener(new ViewOnClickListenerC12975c(this, c12973a));
        this.f44550h.setOnClickListener(new ViewOnClickListenerC12975c(this, c12973a));
        View viewFindViewById = rootView.findViewById(C8207R.id.viewLoading);
        this.f44552j = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v9 */
    public void m50123v9() {
        if (this.f44558p) {
            this.f44549g.setVisibility(8);
        } else {
            this.f44549g.setVisibility(0);
        }
        ArrayList<Clazz> arrayList = this.f44555m;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size <= 0 || size != this.f44554l.size()) {
            this.f44549g.setText(C8207R.string.grouplist_SelectAll);
        } else {
            this.f44549g.setText(C8207R.string.grouplist_CancelAll);
        }
        if (size <= 0) {
            this.f44550h.setText(C8207R.string.btn_ok);
            return;
        }
        this.f44550h.setText(getString(C8207R.string.btn_ok) + "(" + size + ")");
    }

    /* renamed from: x9 */
    private void m50124x9() {
        SelectClassAdapter selectClassAdapter = new SelectClassAdapter(getContext(), this.f44554l, this.f44555m);
        this.f44556n = selectClassAdapter;
        selectClassAdapter.m50105p(new C12974b());
        this.f44556n.m50106q(this.f44558p);
        this.f44551i.setAdapter(this.f44556n);
        m50123v9();
    }

    /* renamed from: w9 */
    public final Clazz m50125w9(Clazz clazz) {
        Iterator<Clazz> it = this.f44555m.iterator();
        while (it.hasNext()) {
            Clazz next = it.next();
            if (clazz.f23564id.equals(next.f23564id)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: y9 */
    public final void m50126y9() {
        this.f44552j.setVisibility(0);
        C6932e.m25629k(getContext(), this.f44553k, this, new C12973a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.layout_select_class, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f44554l.clear();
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
        Bundle arguments = getArguments();
        this.f44553k = arguments.getString("courseId");
        this.f44558p = arguments.getBoolean("singleChoose");
        this.f44557o = arguments.getBoolean("selectedAll", false);
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("selectedClazz");
        ArrayList parcelableArrayList2 = arguments.getParcelableArrayList("clazzList");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            this.f44555m.addAll(parcelableArrayList);
        }
        if (parcelableArrayList2 != null && !parcelableArrayList2.isEmpty()) {
            this.f44554l.addAll(parcelableArrayList2);
        } else {
            m50126y9();
        }
        if (this.f44554l == null) {
            return;
        }
        m50124x9();
    }
}
