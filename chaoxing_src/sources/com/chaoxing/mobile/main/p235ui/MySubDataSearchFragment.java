package com.chaoxing.mobile.main.p235ui;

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
import com.chaoxing.core.ChildFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.p246ui.SearchMySubDataFragment;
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
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MySubDataSearchFragment extends ChildFragment implements View.OnClickListener, TextView.OnEditorActionListener, SearchHistoryFragment.InterfaceC21900c, SearchMySubDataFragment.InterfaceC21548m {

    /* renamed from: h */
    public Button f60960h;

    /* renamed from: i */
    public EditText f60961i;

    /* renamed from: j */
    public View f60962j;

    /* renamed from: k */
    public ImageView f60963k;

    /* renamed from: l */
    public C2994b f60964l;

    /* renamed from: m */
    public List<C0163c> f60965m;

    /* renamed from: n */
    public int f60966n = 14;

    /* renamed from: o */
    public SearchHistoryFragment f60967o;

    /* renamed from: p */
    public SearchMySubDataFragment f60968p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MySubDataSearchFragment$a */
    public class C17087a implements TextWatcher {
        public C17087a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            MySubDataSearchFragment.this.m66224I9(s11.toString().trim());
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (C26117w.m106867s(s11.toString())) {
                MySubDataSearchFragment.this.f60963k.setVisibility(8);
            } else {
                MySubDataSearchFragment.this.f60963k.setVisibility(0);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MySubDataSearchFragment$b */
    public class ViewOnClickListenerC17088b implements View.OnClickListener {
        public ViewOnClickListenerC17088b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MySubDataSearchFragment.this.f60961i.setText("");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m66220E9(this.f60961i);
            String string = this.f60961i.getText().toString();
            if (!C26117w.m106865q(string)) {
                mo66009d(string);
            }
        }
        return true;
    }

    /* renamed from: F9 */
    private void m66221F9(View rootView) {
        View viewFindViewById = rootView.findViewById(C8207R.id.titleBar);
        this.f60962j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        Button button = (Button) rootView.findViewById(C8207R.id.btnBack);
        this.f60960h = button;
        button.setOnClickListener(this);
        EditText editText = (EditText) rootView.findViewById(C8207R.id.edit_keyword);
        this.f60961i = editText;
        editText.setHint(C8207R.string.knowledge_search);
        this.f60961i.setOnEditorActionListener(this);
        this.f60961i.addTextChangedListener(new C17087a());
        ImageView imageView = (ImageView) rootView.findViewById(C8207R.id.iv_clear);
        this.f60963k = imageView;
        imageView.setVisibility(8);
        this.f60963k.setOnClickListener(new ViewOnClickListenerC17088b());
    }

    /* renamed from: G9 */
    private void m66222G9() {
        if (this.f60967o == null) {
            this.f60965m = new ArrayList();
            C2994b c2994bM4529l = C2994b.m4529l(getActivity());
            this.f60964l = c2994bM4529l;
            List<C0163c> listM4534k = c2994bM4529l.m4534k(this.f60966n);
            if (listM4534k != null) {
                this.f60965m.addAll(listM4534k);
            }
            this.f60967o = new SearchHistoryFragment();
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putInt(C0164d.f693a, this.f60966n);
            this.f60967o.setArguments(arguments);
            this.f60967o.m87448q9(this);
        }
        if (this.f60967o.isAdded()) {
            return;
        }
        getActivity().getSupportFragmentManager().beginTransaction().replace(C8207R.id.fragment_search, this.f60967o).commitAllowingStateLoss();
    }

    /* renamed from: H9 */
    public static MySubDataSearchFragment m66223H9(Bundle args) {
        MySubDataSearchFragment mySubDataSearchFragment = new MySubDataSearchFragment();
        mySubDataSearchFragment.setArguments(args);
        return mySubDataSearchFragment;
    }

    /* renamed from: I9 */
    public void m66224I9(String kw2) {
        if (this.f60968p == null) {
            SearchMySubDataFragment searchMySubDataFragment = (SearchMySubDataFragment) SearchMySubDataFragment.m84997ea(getArguments());
            this.f60968p = searchMySubDataFragment;
            searchMySubDataFragment.m85009oa(this);
        }
        if (!this.f60968p.isAdded()) {
            getActivity().getSupportFragmentManager().beginTransaction().replace(C8207R.id.fragment_search, this.f60968p).commitAllowingStateLoss();
        }
        if (!C26117w.m106865q(kw2)) {
            this.f60968p.m85011ra(kw2);
            this.f60968p.m85008na();
        } else {
            this.f60968p.m85011ra(kw2);
            this.f60968p.m85008na();
            m66222G9();
        }
    }

    /* renamed from: M7 */
    public void m66225M7(String keyWord) {
        int iM66219D9 = m66219D9(keyWord, this.f60965m);
        if (iM66219D9 <= -1 || iM66219D9 >= this.f60965m.size()) {
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(keyWord);
            c0163c.m924j(this.f60966n);
            this.f60965m.add(0, c0163c);
            this.f60964l.m4536n(c0163c);
        } else {
            C0163c c0163c2 = this.f60965m.get(iM66219D9);
            if (c0163c2 != null) {
                c0163c2.m920f(c0163c2.m915a() + 1);
                c0163c2.m923i(System.currentTimeMillis());
                this.f60964l.m4538p(c0163c2);
            }
        }
        this.f60967o.m87450u9();
    }

    @Override // com.chaoxing.core.DefaultFragment
    /* renamed from: i9 */
    public boolean mo24544i9() {
        SearchMySubDataFragment searchMySubDataFragment = this.f60968p;
        return searchMySubDataFragment != null ? searchMySubDataFragment.mo24544i9() : super.mo24544i9();
    }

    @Override // com.chaoxing.core.ChildFragment, com.chaoxing.core.DefaultFragment
    /* renamed from: n9 */
    public void mo24536n9() {
        m66220E9(this.f60961i);
        SearchMySubDataFragment searchMySubDataFragment = this.f60968p;
        if (searchMySubDataFragment != null) {
            searchMySubDataFragment.m85007la();
        } else {
            super.mo24536n9();
        }
    }

    /* renamed from: D9 */
    private static int m66219D9(String keyword, List<C0163c> searchHistoryList) {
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

    /* renamed from: E9 */
    private void m66220E9(View v11) {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
    }

    @Override // com.chaoxing.mobile.search.p249ui.SearchHistoryFragment.InterfaceC21900c
    /* renamed from: d */
    public void mo66009d(String kw2) {
        m66225M7(kw2);
        this.f60961i.setText(kw2);
        this.f60961i.setSelection(kw2.length());
        m66220E9(this.f60961i);
    }

    @Override // com.chaoxing.mobile.resource.p246ui.SearchMySubDataFragment.InterfaceC21548m
    /* renamed from: e1 */
    public void mo66226e1(String kw2) {
        m66225M7(kw2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnBack) {
            m66220E9(this.f60961i);
            mo24536n9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_search, (ViewGroup) null);
        m66221F9(viewInflate);
        m66222G9();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f60961i.setText((String) arguments.get("key"));
            EditText editText = this.f60961i;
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
