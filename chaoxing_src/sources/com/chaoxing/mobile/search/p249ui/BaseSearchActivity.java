package com.chaoxing.mobile.search.p249ui;

import am.C0163c;
import am.C0164d;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import bm.C2994b;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.search.p249ui.SearchHistoryFragment;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p578fh.C33064b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BaseSearchActivity extends BaseActivity implements View.OnClickListener, SearchHistoryFragment.InterfaceC21900c, TextView.OnEditorActionListener, InterfaceC10884f {

    /* renamed from: a */
    public EditText f80843a;

    /* renamed from: b */
    public Button f80844b;

    /* renamed from: c */
    public ImageView f80845c;

    /* renamed from: d */
    public Button f80846d;

    /* renamed from: e */
    public C2994b f80847e;

    /* renamed from: f */
    public List<C0163c> f80848f;

    /* renamed from: g */
    public SearchHistoryFragment f80849g;

    /* renamed from: i */
    public int f80851i;

    /* renamed from: m */
    public String f80855m;

    /* renamed from: n */
    public View f80856n;

    /* renamed from: h */
    public boolean f80850h = false;

    /* renamed from: j */
    public boolean f80852j = true;

    /* renamed from: k */
    public boolean f80853k = true;

    /* renamed from: l */
    public boolean f80854l = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.search.ui.BaseSearchActivity$a */
    public class C21895a implements TextWatcher {
        public C21895a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            BaseSearchActivity baseSearchActivity = BaseSearchActivity.this;
            if (baseSearchActivity.f80853k) {
                baseSearchActivity.m87416i5(s11.toString());
            } else {
                baseSearchActivity.m87416i5(s11.toString());
                BaseSearchActivity.this.m87415f5(s11.toString());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* renamed from: a5 */
    private static int m87414a5(String keyword, List<C0163c> searchHistoryList) {
        if (searchHistoryList == null) {
            return -1;
        }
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

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m87421c5(this.f80843a);
            String string = this.f80843a.getText().toString();
            if (string != null && !string.equals("")) {
                m87418W4(string);
                if (this.f80852j) {
                    m87427s5(string);
                }
                m87415f5(string);
            }
        }
        return true;
    }

    /* renamed from: l5 */
    private void m87417l5() {
        m87416i5(this.f80843a.getText().toString());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.getBackStackEntryCount() > 0) {
            supportFragmentManager.popBackStack();
        }
    }

    @Override // com.chaoxing.mobile.common.InterfaceC10884f
    /* renamed from: D5 */
    public String mo31697D5() {
        return this.f80855m;
    }

    /* renamed from: W4 */
    public void m87418W4(String kw2) {
        if (this.f80852j) {
            m87427s5(kw2);
        }
    }

    /* renamed from: X4 */
    public String m87419X4() {
        return getString(C25727R.string.comment_serarch);
    }

    /* renamed from: b5 */
    public void m87420b5() {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.f80843a.getWindowToken(), 0);
    }

    /* renamed from: c5 */
    public void m87421c5(View v11) {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
    }

    @Override // com.chaoxing.mobile.search.p249ui.SearchHistoryFragment.InterfaceC21900c
    /* renamed from: d */
    public void mo66009d(String kw2) {
        if (this.f80852j) {
            m87427s5(kw2);
            this.f80843a.setText(kw2);
            this.f80843a.setSelection(kw2.length());
            m87421c5(this.f80843a);
            this.f80844b.setText(EditorForHtmlFragment.f41743O1);
        }
        this.f80850h = false;
        this.f80855m = kw2;
        mo37420n5(kw2);
    }

    /* renamed from: e5 */
    public void mo87422e5() {
        this.f80843a = (EditText) findViewById(C25727R.id.edit_keyword);
        this.f80844b = (Button) findViewById(C25727R.id.btn_search);
        this.f80845c = (ImageView) findViewById(C25727R.id.iv_clear);
        this.f80846d = (Button) findViewById(C25727R.id.btnBack);
        View viewFindViewById = findViewById(C25727R.id.fl_main_bottom);
        this.f80856n = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f80843a.setHint(m87419X4());
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        m87421c5(this.f80843a);
        super.finish();
    }

    /* renamed from: g5 */
    public void mo87423g5() {
        setContentView(C25727R.layout.activity_search);
    }

    /* renamed from: h5 */
    public void mo87424h5() {
        this.f80845c.setOnClickListener(this);
        this.f80844b.setOnClickListener(this);
        this.f80843a.setOnEditorActionListener(this);
        this.f80843a.requestFocus();
        this.f80846d.setOnClickListener(this);
        this.f80843a.addTextChangedListener(new C21895a());
        this.f80843a.setOnClickListener(this);
    }

    /* renamed from: j5 */
    public void m87425j5() {
        if (this.f80849g == null) {
            this.f80849g = new SearchHistoryFragment();
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putInt(C0164d.f693a, this.f80851i);
            this.f80849g.setArguments(extras);
        }
        if (!this.f80849g.isAdded()) {
            getSupportFragmentManager().beginTransaction().replace(C25727R.id.fragment_search, this.f80849g).commitAllowingStateLoss();
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        List<Fragment> fragments = supportFragmentManager.getFragments();
        if (fragments != null) {
            ArrayList arrayList = new ArrayList(fragments);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) arrayList.get(size);
                if (fragment != this.f80849g) {
                    supportFragmentManager.beginTransaction().hide(fragment).commitAllowingStateLoss();
                }
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m87421c5(this.f80843a);
        finish();
    }

    @Subscribe
    public void onSaveKeyWordEvent(C33064b keyWordEvent) {
        Context context = keyWordEvent.f127246a;
        if (context == null || !context.equals(this)) {
            return;
        }
        String strTrim = this.f80843a.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            return;
        }
        m87427s5(strTrim);
    }

    /* renamed from: s5 */
    public void m87427s5(String keyWord) {
        int iM87414a5 = m87414a5(keyWord, this.f80848f);
        if (iM87414a5 <= -1 || iM87414a5 >= this.f80848f.size()) {
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(keyWord);
            c0163c.m924j(this.f80851i);
            this.f80848f.add(0, c0163c);
            this.f80847e.m4536n(c0163c);
        } else {
            C0163c c0163c2 = this.f80848f.get(iM87414a5);
            if (c0163c2 != null) {
                c0163c2.m920f(c0163c2.m915a() + 1);
                c0163c2.m923i(System.currentTimeMillis());
                this.f80847e.m4538p(c0163c2);
            }
        }
        this.f80849g.m87450u9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m87415f5(String kw2) {
        if (TextUtils.isEmpty(kw2)) {
            m87425j5();
        } else {
            this.f80855m = kw2;
            mo37420n5(kw2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i5 */
    public void m87416i5(String kw2) {
        if (!TextUtils.isEmpty(kw2)) {
            this.f80844b.setText(getString(C25727R.string.comment_serarch));
            this.f80845c.setVisibility(0);
            if (!this.f80850h) {
                this.f80850h = true;
                return;
            }
            return;
        }
        this.f80844b.setText(EditorForHtmlFragment.f41743O1);
        this.f80850h = false;
        this.f80845c.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.btn_search) {
            if (this.f80850h) {
                String strTrim = this.f80843a.getText().toString().trim();
                if (!strTrim.equals("")) {
                    mo66009d(strTrim);
                } else {
                    C6518a.m23605j(this, C25727R.string.message_topic_search).m23623s();
                }
            } else {
                m87421c5(this.f80843a);
                finish();
            }
        } else if (id2 == C25727R.id.iv_clear) {
            this.f80843a.setText("");
            m87417l5();
            m87426q5(this.f80843a);
        } else if (id2 != C25727R.id.edit_keyword && id2 == C25727R.id.btnBack) {
            m87421c5(this.f80843a);
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mo87423g5();
        mo87422e5();
        mo87424h5();
        if (this.f80851i == 0) {
            this.f80851i = getIntent().getIntExtra(C0164d.f693a, this.f80851i);
        }
        this.f80852j = getIntent().getBooleanExtra("isShowSearchHistory", true);
        this.f80853k = getIntent().getBooleanExtra("isShowSearchButton", true);
        if (this.f80852j) {
            this.f80848f = new ArrayList();
            C2994b c2994bM4529l = C2994b.m4529l(this);
            this.f80847e = c2994bM4529l;
            this.f80848f = c2994bM4529l.m4534k(this.f80851i);
        }
        m87425j5();
        EventBus.getDefault().register(this);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    /* renamed from: q5 */
    public void m87426q5(View v11) {
        v11.requestFocus();
        ((InputMethodManager) getSystemService("input_method")).showSoftInput(v11, 2);
    }

    /* renamed from: n5 */
    public void mo37420n5(String kw2) {
    }
}
