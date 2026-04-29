package com.chaoxing.mobile.conferencesw;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.OnlineCourseMember4ChooseAdapter;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.util.C26103i;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import hk.C33665n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ChooseLessonMemberFragment extends BaseFragment implements View.OnClickListener, TextView.OnEditorActionListener, TextWatcher, OnlineCourseMember4ChooseAdapter.InterfaceC11185b, OnlineCourseMember4ChooseAdapter.InterfaceC11184a {

    /* renamed from: e */
    public SwipeRecyclerView f36973e;

    /* renamed from: f */
    public View f36974f;

    /* renamed from: g */
    public TextView f36975g;

    /* renamed from: h */
    public ImageView f36976h;

    /* renamed from: i */
    public OnlineCourseMember4ChooseAdapter f36977i;

    /* renamed from: j */
    public SearchBar f36978j;

    /* renamed from: k */
    public RelativeLayout f36979k;

    /* renamed from: l */
    public EditText f36980l;

    /* renamed from: m */
    public TextView f36981m;

    /* renamed from: n */
    public ImageView f36982n;

    /* renamed from: p */
    public TextView f36984p;

    /* renamed from: q */
    public TextView f36985q;

    /* renamed from: r */
    public TextView f36986r;

    /* renamed from: s */
    public TextView f36987s;

    /* renamed from: t */
    public View f36988t;

    /* renamed from: u */
    public TextView f36989u;

    /* renamed from: o */
    public boolean f36983o = false;

    /* renamed from: v */
    public List<UserStatusData> f36990v = new ArrayList();

    /* renamed from: k9 */
    public final void m41566k9() {
        this.f36983o = false;
        this.f36978j.setVisibility(0);
        this.f36979k.setVisibility(8);
        this.f36980l.setText("");
        this.f36977i.m42806A(Boolean.valueOf(this.f36983o));
        C8162a.m31301a(this.f36980l);
        this.f36980l.clearFocus();
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId != 6 && actionId != 2 && actionId != 0 && actionId != 5 && actionId != 3 && actionId != 4) {
            return false;
        }
        String string = this.f36980l.getText().toString();
        OnlineCourseMember4ChooseAdapter onlineCourseMember4ChooseAdapter = this.f36977i;
        if (onlineCourseMember4ChooseAdapter != null) {
            onlineCourseMember4ChooseAdapter.m42814x(string);
        }
        C8162a.m31301a(this.f36980l);
        return false;
    }

    private void initView(View view) {
        this.f36974f = view.findViewById(C8207R.id.rl_bottom);
        this.f36988t = view.findViewById(C8207R.id.viewLoading);
        this.f36974f.setVisibility(8);
        this.f36973e = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_speeker);
        this.f36975g = (TextView) view.findViewById(C8207R.id.rb_members);
        this.f36985q = (TextView) view.findViewById(C8207R.id.tv_finish);
        this.f36986r = (TextView) view.findViewById(C8207R.id.tvCancel);
        TextView textView = (TextView) view.findViewById(C8207R.id.cb_select_all);
        this.f36989u = textView;
        textView.setOnClickListener(this);
        this.f36987s = (TextView) view.findViewById(C8207R.id.tvOk);
        this.f36985q.setVisibility(0);
        SearchBar searchBar = (SearchBar) view.findViewById(C8207R.id.searchBar);
        this.f36978j = searchBar;
        searchBar.setOnClickListener(this);
        this.f36978j.setVisibility(0);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.search_bar);
        this.f36979k = relativeLayout;
        relativeLayout.setVisibility(8);
        this.f36980l = (EditText) view.findViewById(C8207R.id.et_keyword);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.iv_clear);
        this.f36982n = imageView;
        imageView.setVisibility(8);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tv_action);
        this.f36981m = textView2;
        textView2.setOnClickListener(this);
        this.f36980l.setOnEditorActionListener(this);
        this.f36980l.addTextChangedListener(this);
        TextView textView3 = (TextView) view.findViewById(C8207R.id.tvNoSearchData);
        this.f36984p = textView3;
        textView3.setVisibility(8);
        this.f36976h = (ImageView) view.findViewById(C8207R.id.iv_back);
        this.f36986r.setOnClickListener(this);
        this.f36987s.setOnClickListener(this);
        this.f36976h.setOnClickListener(this);
        this.f36982n.setOnClickListener(this);
        this.f36985q.setOnClickListener(this);
    }

    /* renamed from: l9 */
    private boolean m41563l9() {
        return this.f36990v.size() == this.f36977i.getItemCount();
    }

    /* renamed from: j9 */
    public boolean m41565j9() {
        if (!this.f36983o) {
            return true;
        }
        m41566k9();
        return false;
    }

    /* renamed from: n9 */
    public void m41567n9() {
        List<UserStatusData> list = this.f36990v;
        if (list == null || list.isEmpty()) {
            this.f36985q.setTextColor(Color.parseColor("#999999"));
        } else {
            this.f36985q.setTextColor(Color.parseColor("#0099ff"));
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.OnlineCourseMember4ChooseAdapter.InterfaceC11184a
    /* renamed from: v6 */
    public void mo41570v6(UserStatusData statusData) {
        if (this.f36990v.contains(statusData)) {
            this.f36990v.remove(statusData);
        } else {
            this.f36990v.add(statusData);
        }
        OnlineCourseMember4ChooseAdapter onlineCourseMember4ChooseAdapter = this.f36977i;
        if (onlineCourseMember4ChooseAdapter != null) {
            onlineCourseMember4ChooseAdapter.notifyDataSetChanged();
        }
        m41568o9();
        m41567n9();
    }

    /* renamed from: m9 */
    private void m41564m9() {
        if (m41563l9()) {
            this.f36990v.clear();
        } else {
            this.f36990v.clear();
            this.f36990v.addAll(this.f36977i.m42810t());
        }
        m41568o9();
        m41567n9();
        this.f36977i.notifyDataSetChanged();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        String string = s11.toString();
        OnlineCourseMember4ChooseAdapter onlineCourseMember4ChooseAdapter = this.f36977i;
        if (onlineCourseMember4ChooseAdapter != null) {
            onlineCourseMember4ChooseAdapter.m42814x(string);
        }
        if (TextUtils.isEmpty(string)) {
            this.f36982n.setVisibility(8);
        } else {
            this.f36982n.setVisibility(0);
        }
    }

    /* renamed from: o9 */
    public final void m41568o9() {
        if (m41563l9()) {
            this.f36989u.setText("取消全选");
        } else {
            this.f36989u.setText("全选");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        int i11;
        super.onActivityCreated(savedInstanceState);
        if (getArguments() != null) {
            ArrayList<String> stringArrayList = getArguments().getStringArrayList("selPuids");
            i11 = getArguments().getInt("isSelectedAll");
            if (stringArrayList != null && !stringArrayList.isEmpty() && i11 == 0) {
                Iterator<String> it = stringArrayList.iterator();
                while (it.hasNext()) {
                    UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(C26103i.m106649t(it.next()));
                    if (userStatusDataM43570I != null) {
                        this.f36990v.add(userStatusDataM43570I);
                    }
                }
            }
        } else {
            i11 = 0;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        OnlineCourseMember4ChooseAdapter onlineCourseMember4ChooseAdapter = new OnlineCourseMember4ChooseAdapter(getContext());
        this.f36977i = onlineCourseMember4ChooseAdapter;
        if (i11 == 1) {
            this.f36990v.addAll(onlineCourseMember4ChooseAdapter.m42810t());
        }
        m41568o9();
        this.f36977i.m42816z(this);
        this.f36977i.m42813w(true);
        this.f36977i.m42815y(this);
        this.f36977i.m42807B(this.f36990v);
        this.f36973e.setLayoutManager(linearLayoutManager);
        this.f36973e.setAdapter(this.f36977i);
        this.f36973e.setHasFixedSize(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f36976h) {
            getActivity().finish();
        } else {
            SearchBar searchBar = this.f36978j;
            if (view == searchBar) {
                this.f36983o = true;
                searchBar.setVisibility(8);
                this.f36979k.setVisibility(0);
                this.f36977i.m42806A(Boolean.valueOf(this.f36983o));
                this.f36980l.requestFocus();
                C8162a.m31305e(this.f36980l);
                this.f36974f.setVisibility(8);
            } else if (view == this.f36981m) {
                m41566k9();
            } else if (view == this.f36982n) {
                this.f36980l.requestFocus();
                this.f36980l.setText("");
                this.f36980l.setSelection(0);
                this.f36982n.setVisibility(8);
            } else if (view != this.f36986r && view != this.f36987s) {
                if (view == this.f36985q) {
                    List<UserStatusData> list = this.f36990v;
                    if (list != null && !list.isEmpty()) {
                        Intent intent = new Intent();
                        SelPersonInfo selPersonInfo = new SelPersonInfo();
                        ArrayList arrayList = new ArrayList();
                        for (UserStatusData userStatusData : this.f36990v) {
                            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                            contactPersonInfo.setPuid(userStatusData.mUid + "");
                            if (userStatusData.getLessonMember() != null) {
                                contactPersonInfo.setName(userStatusData.getLessonMember().getName());
                                contactPersonInfo.setUname(userStatusData.getLessonMember().getUsername());
                                contactPersonInfo.setPic(userStatusData.getLessonMember().getPic());
                            }
                            arrayList.add(contactPersonInfo);
                        }
                        selPersonInfo.addPersonList(arrayList);
                        intent.putExtra(C33665n.f128666z, selPersonInfo);
                        intent.putExtra("isSelectedAll", m41563l9() ? 1 : 0);
                        getActivity().setResult(-1, intent);
                        getActivity().finish();
                    } else {
                        getActivity().finish();
                    }
                } else if (view == this.f36989u) {
                    m41564m9();
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_lesson_member_for_choose, container, false);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        C8162a.m31301a(this.f36980l);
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

    @Override // com.chaoxing.mobile.conferencesw.OnlineCourseMember4ChooseAdapter.InterfaceC11185b
    /* renamed from: s1 */
    public void mo41569s1(boolean isTrue) {
        if (!C26119y.m106919e0(getActivity()) && isAdded()) {
            if (isTrue) {
                this.f36984p.setVisibility(0);
            } else {
                this.f36984p.setVisibility(8);
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
    }
}
