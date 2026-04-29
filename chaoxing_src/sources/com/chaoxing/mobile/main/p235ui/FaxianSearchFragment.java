package com.chaoxing.mobile.main.p235ui;

import am.C0163c;
import am.C0164d;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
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
import androidx.fragment.app.FragmentManager;
import bm.C2994b;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.search.p249ui.SearchHistoryFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewerFragment;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FaxianSearchFragment extends ChildFragment implements View.OnClickListener, SearchHistoryFragment.InterfaceC21900c, TextView.OnEditorActionListener {

    /* renamed from: h */
    public EditText f60710h;

    /* renamed from: i */
    public Button f60711i;

    /* renamed from: j */
    public ImageView f60712j;

    /* renamed from: k */
    public C2994b f60713k;

    /* renamed from: l */
    public List<C0163c> f60714l;

    /* renamed from: m */
    public SearchHistoryFragment f60715m;

    /* renamed from: o */
    public int f60717o;

    /* renamed from: n */
    public boolean f60716n = false;

    /* renamed from: p */
    public boolean f60718p = true;

    /* renamed from: q */
    public boolean f60719q = true;

    /* renamed from: r */
    public boolean f60720r = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.FaxianSearchFragment$a */
    public class C17030a implements TextWatcher {
        public C17030a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            FaxianSearchFragment faxianSearchFragment = FaxianSearchFragment.this;
            if (faxianSearchFragment.f60719q) {
                faxianSearchFragment.m66004I9(s11.toString());
            } else {
                faxianSearchFragment.mo66009d(s11.toString());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m66001F9(this.f60710h);
            String string = this.f60710h.getText().toString();
            if (string != null && !string.equals("")) {
                mo66009d(string);
            }
        }
        return true;
    }

    /* renamed from: G9 */
    private void m66002G9(View rootView) {
        this.f60710h = (EditText) rootView.findViewById(C8207R.id.edit_keyword);
        this.f60711i = (Button) rootView.findViewById(C8207R.id.btn_search);
        this.f60712j = (ImageView) rootView.findViewById(C8207R.id.iv_clear);
    }

    /* renamed from: H9 */
    private void m66003H9() {
        this.f60712j.setOnClickListener(this);
        this.f60711i.setOnClickListener(this);
        this.f60710h.setOnEditorActionListener(this);
        this.f60710h.addTextChangedListener(new C17030a());
        this.f60710h.setOnClickListener(this);
    }

    /* renamed from: J9 */
    private void m66005J9() {
        this.f60715m = new SearchHistoryFragment();
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putInt(C0164d.f693a, this.f60717o);
        this.f60715m.setArguments(arguments);
        this.f60715m.m87448q9(this);
        getActivity().getSupportFragmentManager().beginTransaction().replace(C8207R.id.fragment_search, this.f60715m).commitAllowingStateLoss();
    }

    /* renamed from: K9 */
    private void m66006K9() {
        m66004I9(this.f60710h.getText().toString());
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        if (supportFragmentManager.getBackStackEntryCount() > 0) {
            supportFragmentManager.popBackStack();
        }
    }

    /* renamed from: M7 */
    public void m66008M7(String keyWord) {
        int iM66000E9 = m66000E9(keyWord, this.f60714l);
        if (iM66000E9 <= -1 || iM66000E9 >= this.f60714l.size()) {
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(keyWord);
            c0163c.m924j(this.f60717o);
            this.f60714l.add(0, c0163c);
            this.f60713k.m4536n(c0163c);
        } else {
            C0163c c0163c2 = this.f60714l.get(iM66000E9);
            if (c0163c2 != null) {
                c0163c2.m920f(c0163c2.m915a() + 1);
                c0163c2.m923i(System.currentTimeMillis());
                this.f60713k.m4538p(c0163c2);
            }
        }
        this.f60715m.m87450u9();
    }

    @Override // com.chaoxing.mobile.search.p249ui.SearchHistoryFragment.InterfaceC21900c
    /* renamed from: d */
    public void mo66009d(String kw2) {
        if (this.f60718p) {
            m66008M7(kw2);
            this.f60710h.setText(kw2);
            this.f60710h.setSelection(kw2.length());
            m66001F9(this.f60710h);
            this.f60711i.setText(EditorForHtmlFragment.f41743O1);
        }
        this.f60716n = false;
        m66007L9(kw2);
    }

    @Override // com.chaoxing.core.ChildFragment, com.chaoxing.core.DefaultFragment
    /* renamed from: n9 */
    public void mo24536n9() {
        m66001F9(this.f60710h);
        super.mo24536n9();
    }

    /* renamed from: E9 */
    private static int m66000E9(String keyword, List<C0163c> searchHistoryList) {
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

    /* renamed from: F9 */
    private void m66001F9(View v11) {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m66004I9(String kw2) {
        if (!TextUtils.isEmpty(kw2)) {
            this.f60711i.setText(getString(C8207R.string.comment_serarch));
            this.f60712j.setVisibility(0);
            if (!this.f60716n) {
                this.f60716n = true;
                return;
            }
            return;
        }
        this.f60711i.setText(EditorForHtmlFragment.f41743O1);
        this.f60716n = false;
        this.f60712j.setVisibility(8);
    }

    /* renamed from: L9 */
    public void m66007L9(String kw2) {
        mo24536n9();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        webViewerParams.setUrl(String.format("https://m.chaoxing.com/msearch.jsp?sw=%s", C26107m.m106669b(kw2)));
        webViewerParams.setTitle(getString(C8207R.string.knowledge_search));
        if (this.f20927g != null) {
            this.f20927g.mo24543i7(WebAppCommonViewerFragment.m93434qa(webViewerParams));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btn_search) {
            if (this.f60716n) {
                String strTrim = this.f60710h.getText().toString().trim();
                if (!strTrim.equals("")) {
                    mo66009d(strTrim);
                } else {
                    C6518a.m23605j(getActivity(), C8207R.string.message_topic_search).m23623s();
                }
            } else {
                m66001F9(this.f60710h);
                mo24536n9();
            }
        } else if (id2 == C8207R.id.iv_clear) {
            this.f60710h.setText("");
            m66006K9();
        } else if (id2 == C8207R.id.edit_keyword && this.f60718p) {
            m66006K9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_search, (ViewGroup) null);
        m66002G9(viewInflate);
        m66003H9();
        this.f60717o = 1;
        if (this.f60718p) {
            this.f60714l = new ArrayList();
            C2994b c2994bM4529l = C2994b.m4529l(getActivity());
            this.f60713k = c2994bM4529l;
            this.f60714l = c2994bM4529l.m4534k(this.f60717o);
        }
        m66005J9();
        this.f60710h.setHint(C8207R.string.knowledge_search);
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
