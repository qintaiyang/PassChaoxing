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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.DataFolderTeamResponse;
import com.chaoxing.mobile.fanya.p229ui.SelectTeacherAdapter;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectTeacherFragment extends BaseFragment {

    /* renamed from: e */
    public TextView f44572e;

    /* renamed from: f */
    public Button f44573f;

    /* renamed from: g */
    public Button f44574g;

    /* renamed from: h */
    public Button f44575h;

    /* renamed from: i */
    public RecyclerView f44576i;

    /* renamed from: j */
    public View f44577j;

    /* renamed from: l */
    public SelectTeacherAdapter f44579l;

    /* renamed from: k */
    public ArrayList<DataFolderTeamResponse.TeacherTeam> f44578k = new ArrayList<>();

    /* renamed from: m */
    public boolean f44580m = false;

    /* renamed from: n */
    public boolean f44581n = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelectTeacherFragment$a */
    public class C12979a implements SelectTeacherAdapter.InterfaceC12977b {
        public C12979a() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.SelectTeacherAdapter.InterfaceC12977b
        /* renamed from: a */
        public void mo50130a(int position, DataFolderTeamResponse.TeacherTeam teacherData) {
            if (!teacherData.isFolderCreator()) {
                teacherData.setSelected(!teacherData.isSelected());
            }
            SelectTeacherFragment.this.f44579l.notifyDataSetChanged();
            SelectTeacherFragment.this.m50142q9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelectTeacherFragment$b */
    public class ViewOnClickListenerC12980b implements View.OnClickListener {
        public ViewOnClickListenerC12980b() {
        }

        public /* synthetic */ ViewOnClickListenerC12980b(SelectTeacherFragment selectTeacherFragment, C12979a c12979a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == SelectTeacherFragment.this.f44573f) {
                SelectTeacherFragment.this.getActivity().finish();
            } else if (v11 == SelectTeacherFragment.this.f44574g) {
                Iterator it = SelectTeacherFragment.this.f44578k.iterator();
                while (it.hasNext()) {
                    DataFolderTeamResponse.TeacherTeam teacherTeam = (DataFolderTeamResponse.TeacherTeam) it.next();
                    if (SelectTeacherFragment.this.f44580m) {
                        if (!teacherTeam.isFolderCreator()) {
                            teacherTeam.setSelected(false);
                        }
                    } else {
                        teacherTeam.setSelected(true);
                    }
                }
                SelectTeacherFragment.this.f44579l.notifyDataSetChanged();
                SelectTeacherFragment.this.m50142q9();
            } else if (v11 == SelectTeacherFragment.this.f44575h) {
                Intent intent = new Intent();
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("teaDataList", SelectTeacherFragment.this.f44578k);
                intent.putExtras(bundle);
                SelectTeacherFragment.this.getActivity().setResult(-1, intent);
                SelectTeacherFragment.this.getActivity().finish();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    private void initView(View rootView) {
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f44572e = textView;
        textView.setText(C8207R.string.select_teacher);
        this.f44573f = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f44574g = (Button) rootView.findViewById(C25727R.id.bt_All);
        this.f44575h = (Button) rootView.findViewById(C8207R.id.btnRight);
        RecyclerView recyclerView = (RecyclerView) rootView.findViewById(C8207R.id.rvClassList);
        this.f44576i = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f44573f.setVisibility(0);
        this.f44574g.setVisibility(0);
        this.f44575h.setVisibility(0);
        this.f44575h.setTextColor(Color.parseColor("#0099ff"));
        C12979a c12979a = null;
        this.f44573f.setOnClickListener(new ViewOnClickListenerC12980b(this, c12979a));
        this.f44574g.setOnClickListener(new ViewOnClickListenerC12980b(this, c12979a));
        this.f44575h.setOnClickListener(new ViewOnClickListenerC12980b(this, c12979a));
        View viewFindViewById = rootView.findViewById(C8207R.id.viewLoading);
        this.f44577j = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q9 */
    public void m50142q9() {
        int i11;
        if (this.f44581n) {
            this.f44574g.setVisibility(8);
        } else {
            this.f44574g.setVisibility(0);
        }
        ArrayList<DataFolderTeamResponse.TeacherTeam> arrayList = this.f44578k;
        if (arrayList != null) {
            Iterator<DataFolderTeamResponse.TeacherTeam> it = arrayList.iterator();
            i11 = 0;
            while (it.hasNext()) {
                if (it.next().isSelected()) {
                    i11++;
                }
            }
        } else {
            i11 = 0;
        }
        if (i11 <= 0 || i11 != this.f44578k.size()) {
            this.f44574g.setText(C8207R.string.grouplist_SelectAll);
            this.f44580m = false;
        } else {
            this.f44574g.setText(C8207R.string.grouplist_CancelAll);
            this.f44580m = true;
        }
        if (i11 <= 0) {
            this.f44575h.setText(C8207R.string.btn_ok);
            return;
        }
        this.f44575h.setText(getString(C8207R.string.btn_ok) + "(" + i11 + ")");
    }

    /* renamed from: r9 */
    private void m50143r9() {
        SelectTeacherAdapter selectTeacherAdapter = new SelectTeacherAdapter(getContext(), this.f44578k);
        this.f44579l = selectTeacherAdapter;
        selectTeacherAdapter.m50129o(new C12979a());
        this.f44576i.setAdapter(this.f44579l);
        m50142q9();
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
        this.f44581n = arguments.getBoolean("singleChoose");
        this.f44580m = arguments.getBoolean("selectedAll", false);
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("teaDataList");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            this.f44578k.addAll(parcelableArrayList);
        }
        m50143r9();
    }
}
