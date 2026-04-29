package com.chaoxing.mobile.resource;

import am.C0163c;
import am.C0164d;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import bm.C2994b;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.SearchMyCourseFragment;
import com.chaoxing.mobile.search.p249ui.SearchHistoryFragment;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyCourseSearchFragment extends BaseFragment implements View.OnClickListener, TextView.OnEditorActionListener, SearchHistoryFragment.InterfaceC21900c, SearchMyCourseFragment.InterfaceC21027m {

    /* renamed from: e */
    public Button f76485e;

    /* renamed from: f */
    public EditText f76486f;

    /* renamed from: g */
    public C2994b f76487g;

    /* renamed from: h */
    public List<C0163c> f76488h;

    /* renamed from: i */
    public int f76489i = 28;

    /* renamed from: j */
    public SearchHistoryFragment f76490j;

    /* renamed from: k */
    public SearchMyCourseFragment f76491k;

    /* renamed from: l */
    public View f76492l;

    /* renamed from: m */
    public View f76493m;

    /* renamed from: n */
    public Button f76494n;

    /* renamed from: o */
    public TextView f76495o;

    /* renamed from: p */
    public ImageView f76496p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.MyCourseSearchFragment$a */
    public class C20830a implements TextWatcher {
        public C20830a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            MyCourseSearchFragment.this.m82339p9(s11.toString().trim());
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (C26117w.m106865q(s11.toString())) {
                MyCourseSearchFragment.this.f76496p.setVisibility(8);
            } else {
                MyCourseSearchFragment.this.f76496p.setVisibility(0);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m82333l9(this.f76486f);
            String string = this.f76486f.getText().toString();
            if (!C26117w.m106865q(string)) {
                mo66009d(string);
            }
        }
        return true;
    }

    /* renamed from: m9 */
    private void m82334m9(View rootView) {
        this.f76492l = rootView.findViewById(C8207R.id.headerView);
        View viewFindViewById = rootView.findViewById(C8207R.id.titleBar);
        this.f76493m = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f76495o = (TextView) this.f76493m.findViewById(C8207R.id.tvTitle);
        this.f76485e = (Button) rootView.findViewById(C8207R.id.btnBack);
        Button button = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f76494n = button;
        button.setOnClickListener(this);
        this.f76485e.setOnClickListener(this);
        ImageView imageView = (ImageView) rootView.findViewById(C8207R.id.iv_clear);
        this.f76496p = imageView;
        imageView.setOnClickListener(this);
        EditText editText = (EditText) rootView.findViewById(C8207R.id.edit_keyword);
        this.f76486f = editText;
        editText.setHint(C8207R.string.knowledge_search);
        this.f76486f.setOnEditorActionListener(this);
        this.f76486f.addTextChangedListener(new C20830a());
    }

    /* renamed from: o9 */
    public static MyCourseSearchFragment m82335o9(Bundle args) {
        MyCourseSearchFragment myCourseSearchFragment = new MyCourseSearchFragment();
        myCourseSearchFragment.setArguments(args);
        return myCourseSearchFragment;
    }

    /* renamed from: M7 */
    public void m82336M7(String keyWord) {
        int iM82332k9 = m82332k9(keyWord, this.f76488h);
        if (iM82332k9 <= -1 || iM82332k9 >= this.f76488h.size()) {
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(keyWord);
            c0163c.m924j(this.f76489i);
            this.f76488h.add(0, c0163c);
            this.f76487g.m4536n(c0163c);
        } else {
            C0163c c0163c2 = this.f76488h.get(iM82332k9);
            if (c0163c2 != null) {
                c0163c2.m920f(c0163c2.m915a() + 1);
                c0163c2.m923i(System.currentTimeMillis());
                this.f76487g.m4538p(c0163c2);
            }
        }
        this.f76490j.m87450u9();
    }

    /* renamed from: n9 */
    public final void m82338n9() {
        if (this.f76490j == null) {
            this.f76488h = new ArrayList();
            C2994b c2994bM4529l = C2994b.m4529l(getActivity());
            this.f76487g = c2994bM4529l;
            List<C0163c> listM4534k = c2994bM4529l.m4534k(this.f76489i);
            if (listM4534k != null) {
                this.f76488h.addAll(listM4534k);
            }
            this.f76490j = new SearchHistoryFragment();
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putInt(C0164d.f693a, this.f76489i);
            this.f76490j.setArguments(arguments);
            this.f76490j.m87448q9(this);
        }
        if (this.f76490j.isAdded()) {
            return;
        }
        getActivity().getSupportFragmentManager().beginTransaction().replace(C8207R.id.fragment_search, this.f76490j).commitAllowingStateLoss();
    }

    /* renamed from: p9 */
    public void m82339p9(String kw2) {
        if (this.f76491k == null) {
            SearchMyCourseFragment searchMyCourseFragmentM82920G9 = SearchMyCourseFragment.m82920G9(getArguments());
            this.f76491k = searchMyCourseFragmentM82920G9;
            searchMyCourseFragmentM82920G9.m82951U9(this);
        }
        if (!this.f76491k.isAdded()) {
            getActivity().getSupportFragmentManager().beginTransaction().replace(C8207R.id.fragment_search, this.f76491k).commitAllowingStateLoss();
        }
        if (!C26117w.m106865q(kw2)) {
            this.f76491k.m82953W9(kw2);
            this.f76491k.m82950T9();
        } else {
            this.f76491k.m82953W9(kw2);
            this.f76491k.m82950T9();
            m82338n9();
        }
    }

    /* renamed from: k9 */
    private static int m82332k9(String keyword, List<C0163c> searchHistoryList) {
        Iterator<C0163c> it = searchHistoryList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().m916b().equals(keyword)) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: l9 */
    private void m82333l9(View v11) {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
    }

    @Override // com.chaoxing.mobile.search.p249ui.SearchHistoryFragment.InterfaceC21900c
    /* renamed from: d */
    public void mo66009d(String kw2) {
        m82336M7(kw2);
        this.f76486f.setText(kw2);
        this.f76486f.setSelection(kw2.length());
        m82333l9(this.f76486f);
    }

    @Override // com.chaoxing.mobile.resource.SearchMyCourseFragment.InterfaceC21027m
    /* renamed from: e1 */
    public void mo82337e1(String kw2) {
        m82336M7(kw2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnBack || id2 == C8207R.id.btnLeft) {
            m82333l9(this.f76486f);
            getActivity().onBackPressed();
        } else if (id2 == C8207R.id.iv_clear) {
            this.f76486f.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_search, (ViewGroup) null);
        Bundle arguments = getArguments();
        m82334m9(viewInflate);
        m82338n9();
        if (arguments != null) {
            String str = (String) arguments.get("key");
            int i11 = arguments.getInt("showToolBar", 0);
            int i12 = arguments.getInt("showSearchView", 0);
            if (i11 == 1) {
                this.f76493m.setVisibility(0);
                this.f76495o.setText("我的课程");
            } else {
                this.f76493m.setVisibility(8);
            }
            if (i12 == 1) {
                this.f76492l.setVisibility(8);
            } else {
                this.f76492l.setVisibility(0);
            }
            this.f76486f.setText(str);
            EditText editText = this.f76486f;
            editText.setSelection(editText.length());
        }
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
