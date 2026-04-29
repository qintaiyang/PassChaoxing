package com.chaoxing.mobile.app;

import am.C0163c;
import am.C0164d;
import am.InterfaceC0162b;
import am.InterfaceC0165e;
import am.InterfaceC0166f;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.app.SearchForChoiceModelFragment;
import com.chaoxing.mobile.app.SearchHistoryFragment;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.util.C22777k0;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Iterator;
import java.util.List;
import p740le.C37443h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SearchForChoiceModelFragment extends BaseFragment implements TextView.OnEditorActionListener, TextWatcher, SearchHistoryFragment.InterfaceC8270d, SearchHistoryFragment.InterfaceC8269c, InterfaceC0162b, InterfaceC10884f {

    /* renamed from: s */
    public static final String f27021s = "keyword";

    /* renamed from: t */
    public static final int f27022t = 63897;

    /* renamed from: e */
    public int f27023e;

    /* renamed from: f */
    public String f27024f;

    /* renamed from: g */
    public Button f27025g;

    /* renamed from: h */
    public EditText f27026h;

    /* renamed from: i */
    public Button f27027i;

    /* renamed from: j */
    public ImageView f27028j;

    /* renamed from: k */
    public View f27029k;

    /* renamed from: l */
    public View f27030l;

    /* renamed from: m */
    public Button f27031m;

    /* renamed from: n */
    public SearchHistoryFragment f27032n;

    /* renamed from: o */
    public InterfaceC0165e f27033o;

    /* renamed from: p */
    public Fragment f27034p;

    /* renamed from: q */
    public boolean f27035q = true;

    /* renamed from: r */
    public Boolean f27036r = Boolean.FALSE;

    /* renamed from: j9 */
    public static /* synthetic */ boolean m31687j9(View view, MotionEvent motionEvent) {
        return true;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m31706y9();
        }
        return true;
    }

    /* renamed from: r9 */
    public String mo31702r9() {
        return null;
    }

    /* renamed from: t9 */
    public InterfaceC0165e mo31703t9() {
        return null;
    }

    private void initView(View view) {
        this.f27029k = view.findViewById(C25727R.id.toolbar);
        View viewFindViewById = view.findViewById(C25727R.id.titleBar);
        this.f27030l = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f27029k.setVisibility(0);
        this.f27025g = (Button) view.findViewById(C25727R.id.btn_left);
        Button button = (Button) view.findViewById(C25727R.id.btnLeft);
        this.f27031m = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: le.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SearchForChoiceModelFragment.m31688k9(this.f138188a, view2);
            }
        });
        this.f27025g.setOnClickListener(new View.OnClickListener() { // from class: le.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SearchForChoiceModelFragment.m31690m9(this.f138189a, view2);
            }
        });
        EditText editText = (EditText) view.findViewById(C25727R.id.et_keyword);
        this.f27026h = editText;
        editText.setOnEditorActionListener(this);
        this.f27026h.addTextChangedListener(this);
        this.f27027i = (Button) view.findViewById(C25727R.id.btn_right);
        ImageView imageView = (ImageView) view.findViewById(C25727R.id.iv_clear);
        this.f27028j = imageView;
        imageView.setVisibility(8);
        this.f27028j.setOnClickListener(new View.OnClickListener() { // from class: le.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SearchForChoiceModelFragment.m31691n9(this.f138190a, view2);
            }
        });
    }

    /* renamed from: v9 */
    public static SearchForChoiceModelFragment m31694v9() {
        SearchForChoiceModelFragment searchForChoiceModelFragment = new SearchForChoiceModelFragment();
        searchForChoiceModelFragment.setArguments(new Bundle());
        return searchForChoiceModelFragment;
    }

    /* renamed from: B9 */
    public void m31696B9(String keyword) {
        SearchHistoryFragment searchHistoryFragment = this.f27032n;
        if (searchHistoryFragment != null) {
            searchHistoryFragment.m31711M7(keyword);
        }
    }

    @Override // com.chaoxing.mobile.common.InterfaceC10884f
    /* renamed from: D5 */
    public String mo31697D5() {
        return this.f27026h.getText().toString();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        if (this.f27024f != null) {
            return;
        }
        String string = s11.toString();
        if (C26117w.m106867s(string)) {
            this.f27028j.setVisibility(8);
        } else {
            this.f27028j.setVisibility(0);
        }
        if (this.f27035q) {
            m31700p9(s11.toString());
        } else if (C26117w.m106865q(string)) {
            m31700p9(string);
        }
    }

    @Override // am.InterfaceC0162b
    /* renamed from: k4 */
    public void mo913k4(int selCount) {
        if (this.f27036r.booleanValue()) {
            C22777k0.m91377a(getContext(), this.f27027i, selCount);
        }
    }

    /* renamed from: p9 */
    public void m31700p9(String keyword) {
        try {
            Fragment fragment = this.f27034p;
            if (fragment == null) {
                return;
            }
            if (!fragment.isAdded()) {
                getChildFragmentManager().beginTransaction().add(C25727R.id.container, this.f27034p).commitAllowingStateLoss();
            }
            m31695A9(keyword);
            mo31705x9(keyword);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: q9 */
    public void m31701q9() {
        Fragment fragment = this.f27034p;
        if (fragment != null && fragment.getArguments() != null) {
            Intent intent = new Intent();
            intent.putExtras(this.f27034p.getArguments());
            FragmentActivity activity = getActivity();
            getActivity();
            activity.setResult(0, intent);
        }
        getActivity().onBackPressed();
    }

    @Override // am.InterfaceC0162b
    /* renamed from: w8 */
    public void mo914w8() {
        String string = this.f27026h.getText().toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        m31696B9(string);
    }

    /* renamed from: w9 */
    public void m31704w9() {
        InterfaceC0165e interfaceC0165e = this.f27033o;
        if (interfaceC0165e != null) {
            interfaceC0165e.mo927t0();
        }
    }

    /* renamed from: x9 */
    public void mo31705x9(String keyword) {
        InterfaceC0165e interfaceC0165e = this.f27033o;
        if (interfaceC0165e != null) {
            interfaceC0165e.mo925N8(keyword);
        }
    }

    /* renamed from: z9 */
    public void m31707z9(boolean autoSearch) {
        this.f27035q = autoSearch;
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m31688k9(SearchForChoiceModelFragment searchForChoiceModelFragment, View view) {
        searchForChoiceModelFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        searchForChoiceModelFragment.getActivity().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m31689l9(SearchForChoiceModelFragment searchForChoiceModelFragment, View view) {
        searchForChoiceModelFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        searchForChoiceModelFragment.m31704w9();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m31690m9(SearchForChoiceModelFragment searchForChoiceModelFragment, View view) {
        searchForChoiceModelFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        searchForChoiceModelFragment.getActivity().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m31691n9(SearchForChoiceModelFragment searchForChoiceModelFragment, View view) {
        searchForChoiceModelFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        searchForChoiceModelFragment.f27026h.setText("");
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: s9 */
    private static int m31692s9(String keyword, List<C0163c> historyKeyword) {
        Iterator<C0163c> it = historyKeyword.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().m916b().equals(keyword)) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: u9 */
    private void m31693u9() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            mo913k4(arguments.getInt("selCount", 0));
        }
    }

    /* renamed from: A9 */
    public void m31695A9(String keyword) {
        Fragment fragment;
        Fragment fragment2;
        if (C26117w.m106865q(keyword)) {
            fragment = this.f27032n;
        } else {
            fragment = this.f27034p;
        }
        if (C26117w.m106865q(keyword)) {
            fragment2 = this.f27034p;
        } else {
            fragment2 = this.f27032n;
        }
        getChildFragmentManager().beginTransaction().hide(fragment2).commitAllowingStateLoss();
        getChildFragmentManager().beginTransaction().show(fragment).commitAllowingStateLoss();
    }

    @Override // com.chaoxing.mobile.app.SearchHistoryFragment.InterfaceC8270d
    /* renamed from: d */
    public void mo31670d(String keyword) {
        m31696B9(keyword);
        this.f27026h.setText(keyword);
        EditText editText = this.f27026h;
        editText.setSelection(editText.length());
        C26119y.m106911a0(getContext(), this.f27026h);
        if (!this.f27035q) {
            m31706y9();
        }
    }

    @Override // com.chaoxing.mobile.app.SearchHistoryFragment.InterfaceC8269c
    /* renamed from: d1 */
    public void mo31698d1(int range) {
        C6335d.m22919d().mo22935D("onSelectRange..range = " + range);
        InterfaceC0165e interfaceC0165e = this.f27033o;
        if (interfaceC0165e instanceof InterfaceC0166f) {
            ((InterfaceC0166f) interfaceC0165e).mo929d1(range);
        }
    }

    /* renamed from: o9 */
    public void m31699o9() {
        try {
            this.f27033o = mo31703t9();
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putInt(C0164d.f693a, this.f27023e);
            InterfaceC0165e interfaceC0165e = this.f27033o;
            if (interfaceC0165e != null) {
                interfaceC0165e.mo926V0(this);
                Fragment fragment = (Fragment) this.f27033o;
                this.f27034p = fragment;
                fragment.setArguments(arguments);
            }
            getChildFragmentManager().beginTransaction().add(C25727R.id.container, this.f27034p).commitAllowingStateLoss();
            SearchHistoryFragment searchHistoryFragment = new SearchHistoryFragment();
            this.f27032n = searchHistoryFragment;
            if (this.f27033o instanceof InterfaceC0166f) {
                searchHistoryFragment.m31720s9(this);
            }
            this.f27032n.m31721t9(this);
            this.f27032n.setArguments(arguments);
            getChildFragmentManager().beginTransaction().add(C25727R.id.container, this.f27032n).commitAllowingStateLoss();
            m31695A9(this.f27024f);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f27024f = arguments.getString("keyword");
            this.f27036r = Boolean.valueOf(arguments.getBoolean("choiceModel", false));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.fragment_search_for_choice_model, container, false);
        viewInflate.setOnTouchListener(new View.OnTouchListener() { // from class: le.m
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchForChoiceModelFragment.m31687j9(view, motionEvent);
            }
        });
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
        initView(view);
        this.f27026h.requestFocus();
        if (C26117w.m106865q(this.f27024f)) {
            C37443h.m153811b(this.f27026h);
        } else {
            C37443h.m153810a(this.f27026h);
        }
        if (!C26117w.m106865q(this.f27024f)) {
            this.f27026h.setText(this.f27024f);
            EditText editText = this.f27026h;
            editText.setSelection(editText.length());
        }
        m31699o9();
        if (this.f27036r.booleanValue()) {
            this.f27027i.setVisibility(0);
            this.f27027i.setOnClickListener(new View.OnClickListener() { // from class: le.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SearchForChoiceModelFragment.m31689l9(this.f138187a, view2);
                }
            });
            m31693u9();
        }
        String strMo31702r9 = mo31702r9();
        if (!TextUtils.isEmpty(strMo31702r9)) {
            this.f27026h.setHint(strMo31702r9);
        }
    }

    /* renamed from: y9 */
    public void m31706y9() {
        C26119y.m106911a0(getContext(), this.f27026h);
        String strTrim = this.f27026h.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            return;
        }
        m31696B9(strTrim);
        m31700p9(strTrim);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
    }
}
