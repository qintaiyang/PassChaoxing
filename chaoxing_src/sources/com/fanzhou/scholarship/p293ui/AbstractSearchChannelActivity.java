package com.fanzhou.scholarship.p293ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.DefaultFragmentActivity;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.SpeechActivity;
import com.fanzhou.scholarship.document.C25894b;
import com.fanzhou.scholarship.p293ui.C26021l;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cw.C32306b;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p527dw.C32662c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractSearchChannelActivity extends DefaultFragmentActivity implements View.OnClickListener, TextView.OnEditorActionListener, InterfaceC26015f {

    /* renamed from: i */
    public static final int f99027i;

    /* renamed from: j */
    public static final int f99028j;

    /* renamed from: k */
    public static final int f99029k;

    /* renamed from: l */
    public static final int f99030l;

    /* renamed from: m */
    public static final int f99031m;

    /* renamed from: n */
    public static final int f99032n;

    /* renamed from: o */
    public static final int f99033o = 5;

    /* renamed from: p */
    public static final int f99034p = 6;

    /* renamed from: q */
    public static final int f99035q = 7;

    /* renamed from: r */
    public static final int f99036r = 8;

    /* renamed from: s */
    public static final int f99037s = 9;

    /* renamed from: t */
    public static final int f99038t = 10;

    /* renamed from: u */
    public static final String f99039u = "searchKeyWord";

    /* renamed from: v */
    public static final int f99040v = 100;

    /* renamed from: w */
    public static final String f99041w;

    /* renamed from: a */
    public EditText f99042a;

    /* renamed from: b */
    public ImageView f99043b;

    /* renamed from: c */
    public ImageView f99044c;

    /* renamed from: d */
    public Button f99045d;

    /* renamed from: e */
    public ImageView f99046e;

    /* renamed from: f */
    public String f99047f;

    /* renamed from: g */
    public int f99048g;

    /* renamed from: h */
    public Fragment f99049h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class SearchHistoryFragment extends Fragment implements View.OnClickListener, AdapterView.OnItemClickListener, C26021l.c, InterfaceC25897a {

        /* renamed from: d */
        public View f99050d;

        /* renamed from: e */
        public Button f99051e;

        /* renamed from: f */
        public ListView f99052f;

        /* renamed from: g */
        public List<C25894b> f99053g;

        /* renamed from: h */
        public C26021l f99054h;

        /* renamed from: i */
        public C32662c f99055i;

        /* renamed from: j */
        public int f99056j;

        /* renamed from: k */
        public FragmentActivity f99057k;

        /* renamed from: l */
        public InterfaceC26015f f99058l;

        public SearchHistoryFragment() {
        }

        public SearchHistoryFragment(int selectedChannel) {
            this.f99056j = selectedChannel;
        }

        /* renamed from: j9 */
        private void m105798j9(List<C25894b> searchHistoryList) {
            List<C25894b> listM132814f = this.f99055i.m132814f(this.f99056j);
            if (listM132814f != null) {
                searchHistoryList.addAll(listM132814f);
            }
        }

        /* renamed from: k9 */
        public static Fragment m105799k9(int selectedChannel) {
            return new SearchHistoryFragment(selectedChannel);
        }

        @Override // com.fanzhou.scholarship.p293ui.AbstractSearchChannelActivity.InterfaceC25897a
        /* renamed from: M7 */
        public void mo105800M7(String keyWord) {
            int iM105797i9 = m105797i9(keyWord, this.f99053g);
            if (iM105797i9 <= -1 || iM105797i9 >= this.f99053g.size()) {
                C25894b c25894b = new C25894b();
                c25894b.m105754e(this.f99056j);
                c25894b.m105755f(1);
                c25894b.m105757h(System.currentTimeMillis());
                c25894b.m105756g(keyWord);
                this.f99055i.m132816i(c25894b);
            } else {
                C25894b c25894bRemove = this.f99053g.remove(iM105797i9);
                c25894bRemove.m105755f(c25894bRemove.m105751b() + 1);
                c25894bRemove.m105757h(System.currentTimeMillis());
                this.f99053g.add(0, c25894bRemove);
                this.f99055i.m132817j(c25894bRemove);
            }
            this.f99054h.notifyDataSetChanged();
        }

        @Override // com.fanzhou.scholarship.p293ui.C26021l.c
        /* renamed from: x7 */
        public void mo105801x7(C25894b searchHistory) {
            List<C25894b> list = this.f99053g;
            if (list != null) {
                list.remove(searchHistory);
                this.f99054h.notifyDataSetChanged();
            }
            C32662c c32662c = this.f99055i;
            if (c32662c != null) {
                c32662c.m132811c(searchHistory.m105750a(), searchHistory.m105752c());
            }
        }

        /* renamed from: i9 */
        private int m105797i9(String keyword, List<C25894b> searchHistoryList) {
            Iterator<C25894b> it = searchHistoryList.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                if (it.next().m105752c().equals(keyword)) {
                    return i11;
                }
                i11++;
            }
            return -1;
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle savedInstanceState) {
            super.onActivityCreated(savedInstanceState);
            this.f99057k = getActivity();
            this.f99051e.setOnClickListener(this);
            this.f99055i = C32662c.m132808g(getActivity().getApplicationContext());
            LinkedList linkedList = new LinkedList();
            this.f99053g = linkedList;
            m105798j9(linkedList);
            C26021l c26021l = new C26021l(this.f99057k, this.f99053g);
            this.f99054h = c26021l;
            this.f99052f.setAdapter((ListAdapter) c26021l);
            this.f99052f.setOnItemClickListener(this);
            this.f99054h.m106250b(this);
            if (this.f99053g.size() == 0) {
                this.f99050d.setVisibility(8);
            } else {
                this.f99050d.setVisibility(0);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.fragment.app.Fragment
        public void onAttach(Activity activity) {
            super.onAttach(activity);
            if (activity instanceof InterfaceC26015f) {
                this.f99058l = (InterfaceC26015f) activity;
                return;
            }
            C6335d.m22919d().mo22952m("activity must implements DoSearchCallback: " + this.f99058l);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C25727R.id.btnClearHistory) {
                this.f99053g.clear();
                this.f99055i.m132810b(this.f99056j);
                this.f99054h.notifyDataSetChanged();
                this.f99050d.setVisibility(8);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
            View viewInflate = inflater.inflate(C25727R.layout.fragment_clear_histroy, container, false);
            this.f99052f = (ListView) viewInflate.findViewById(C25727R.id.lvSearchHistory);
            this.f99050d = viewInflate.findViewById(C25727R.id.llSearchHistory);
            this.f99051e = (Button) viewInflate.findViewById(C25727R.id.btnClearHistory);
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void onHiddenChanged(boolean z11) {
            super.onHiddenChanged(z11);
            FragmentTrackHelper.trackOnHiddenChanged(this, z11);
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            C25894b c25894b = this.f99053g.get(position);
            InterfaceC26015f interfaceC26015f = this.f99058l;
            if (interfaceC26015f != null) {
                interfaceC26015f.mo44069d(c25894b.m105752c());
            }
            NBSActionInstrumentation.onItemClickExit();
        }

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void onPause() {
            super.onPause();
            FragmentTrackHelper.trackFragmentPause(this);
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

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void onViewCreated(View view, Bundle bundle) {
            super.onViewCreated(view, bundle);
            FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
        }

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void setUserVisibleHint(boolean z11) {
            super.setUserVisibleHint(z11);
            FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.AbstractSearchChannelActivity$a */
    public interface InterfaceC25897a {
        /* renamed from: M7 */
        void mo105800M7(String keyword);
    }

    /* renamed from: T4 */
    public abstract String mo44068T4();

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m105790X4();
        }
        return true;
    }

    static {
        int[] iArr = C32306b.f124757c;
        f99027i = iArr[0];
        f99028j = iArr[1];
        f99029k = iArr[2];
        int i11 = iArr[3];
        f99030l = i11;
        f99031m = i11;
        f99032n = iArr[4];
        f99041w = AbstractSearchChannelActivity.class.getSimpleName();
    }

    /* renamed from: X4 */
    private void m105790X4() {
        String string = this.f99042a.getText().toString();
        m105792U4();
        if (string == null || string.equals("")) {
            return;
        }
        this.f99047f = string;
        ActivityResultCaller activityResultCaller = this.f99049h;
        if (activityResultCaller != null && (activityResultCaller instanceof InterfaceC25897a)) {
            ((InterfaceC25897a) activityResultCaller).mo105800M7(string);
        }
        mo44069d(string);
    }

    private void initView() {
        this.f99046e = (ImageView) findViewById(C25727R.id.ivSpeak);
        this.f99042a = (EditText) findViewById(C25727R.id.etSearch);
        this.f99044c = (ImageView) findViewById(C25727R.id.ivDelete);
        this.f99043b = (ImageView) findViewById(C25727R.id.ivSearch);
        this.f99045d = (Button) findViewById(C25727R.id.btnSearch);
    }

    /* renamed from: Q4 */
    public final Fragment m105791Q4() {
        return SearchHistoryFragment.m105799k9(this.f99048g);
    }

    /* renamed from: U4 */
    public final void m105792U4() {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(this.f99042a.getWindowToken(), 0);
        }
    }

    /* renamed from: a5 */
    public void m105794a5(boolean isFinish) {
        Intent intent = new Intent();
        intent.putExtra(f99039u, this.f99042a.getText().toString());
        intent.putExtra("isFinish", isFinish);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: b5 */
    public void m105795b5(Intent intent, String searchPath) {
        intent.putExtra("searchPath", searchPath);
        startActivity(intent);
        m105794a5(true);
    }

    /* renamed from: c5 */
    public void m105796c5(Intent intent, String keyword, int channel) {
        intent.putExtra("channel", this.f99048g);
        intent.putExtra(f99039u, keyword);
        startActivity(intent);
        m105794a5(true);
    }

    /* renamed from: d */
    public void mo44069d(String keyword) {
        this.f99042a.setText(keyword);
        this.f99042a.setSelection(keyword.length());
        m105792U4();
    }

    /* renamed from: W4 */
    public void m105793W4(Fragment defaultFragment) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (this.f99049h != null) {
            supportFragmentManager.beginTransaction().remove(this.f99049h).commit();
        }
        this.f99049h = defaultFragment;
        supportFragmentManager.beginTransaction().add(C25727R.id.fragmentContainer, this.f99049h).commit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra("result");
            this.f99047f = stringExtra;
            this.f99042a.setText(stringExtra);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.ivSearch) {
            m105790X4();
        } else if (id2 == C25727R.id.ivDelete) {
            this.f99042a.setText("");
        } else if (id2 == C25727R.id.ivSpeak) {
            startActivityForResult(new Intent(this, (Class<?>) SpeechActivity.class), 100);
        } else if (id2 == C25727R.id.btnSearch) {
            m105790X4();
        } else if (id2 == C25727R.id.etSearch) {
            C6335d.m22919d().mo22909i(f99041w, "onClick etSearch");
            if (!(this.f99049h instanceof SearchHistoryFragment)) {
                m105793W4(m105791Q4());
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.search_channel);
        initView();
        this.f99042a.setOnEditorActionListener(this);
        this.f99042a.setOnClickListener(this);
        this.f99046e.setOnClickListener(this);
        this.f99044c.setOnClickListener(this);
        this.f99043b.setOnClickListener(this);
        this.f99044c.setOnClickListener(this);
        this.f99045d.setOnClickListener(this);
        this.f99048g = getIntent().getIntExtra("channel", f99027i);
        this.f99042a.setHint(mo44068T4());
        m105793W4(m105791Q4());
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C26112r.m106754e0(this);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        EditText editText;
        super.onResume();
        C26112r.m106774o0(this);
        String stringExtra = getIntent().getStringExtra(f99039u);
        if (!C26115u.m106829l(stringExtra)) {
            this.f99042a.setText(stringExtra);
        }
        if (!C26115u.m106829l(this.f99047f) && (editText = this.f99042a) != null) {
            editText.setText(this.f99047f);
        }
        EditText editText2 = this.f99042a;
        editText2.setSelection(editText2.getText().length());
    }
}
