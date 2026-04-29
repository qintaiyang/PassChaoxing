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
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import bm.C2994b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.app.SearchHistoryFragment;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.util.C22777k0;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SwipeBackSearchForChoiceModelActivity extends BaseActivity implements TextView.OnEditorActionListener, TextWatcher, SearchHistoryFragment.InterfaceC8270d, SearchHistoryFragment.InterfaceC8269c, InterfaceC0162b, InterfaceC10884f {

    /* renamed from: p */
    public static final String f27058p = "keyword";

    /* renamed from: q */
    public static final int f27059q = 63897;

    /* renamed from: a */
    public int f27060a;

    /* renamed from: b */
    public String f27061b;

    /* renamed from: c */
    public Button f27062c;

    /* renamed from: d */
    public EditText f27063d;

    /* renamed from: e */
    public Button f27064e;

    /* renamed from: f */
    public ImageView f27065f;

    /* renamed from: g */
    public View f27066g;

    /* renamed from: h */
    public View f27067h;

    /* renamed from: i */
    public Button f27068i;

    /* renamed from: j */
    public C2994b f27069j;

    /* renamed from: k */
    public SearchHistoryFragment f27070k;

    /* renamed from: l */
    public InterfaceC0165e f27071l;

    /* renamed from: m */
    public Fragment f27072m;

    /* renamed from: n */
    public boolean f27073n = true;

    /* renamed from: o */
    public Boolean f27074o = Boolean.FALSE;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity$a */
    public class ViewOnClickListenerC8274a implements View.OnClickListener {
        public ViewOnClickListenerC8274a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SwipeBackSearchForChoiceModelActivity.this.m31743m2();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity$b */
    public class ViewOnClickListenerC8275b implements View.OnClickListener {
        public ViewOnClickListenerC8275b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SwipeBackSearchForChoiceModelActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity$c */
    public class ViewOnClickListenerC8276c implements View.OnClickListener {
        public ViewOnClickListenerC8276c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SwipeBackSearchForChoiceModelActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity$d */
    public class ViewOnClickListenerC8277d implements View.OnClickListener {
        public ViewOnClickListenerC8277d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SwipeBackSearchForChoiceModelActivity.this.f27063d.setText("");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: X4 */
    public String mo31735X4() {
        return null;
    }

    /* renamed from: b5 */
    public InterfaceC0165e mo31736b5() {
        return null;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m31739f5();
        }
        return true;
    }

    private void initView() {
        this.f27066g = findViewById(C25727R.id.toolbar);
        View viewFindViewById = findViewById(C25727R.id.titleBar);
        this.f27067h = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f27066g.setVisibility(0);
        this.f27062c = (Button) findViewById(C25727R.id.btn_left);
        Button button = (Button) findViewById(C25727R.id.btnLeft);
        this.f27068i = button;
        button.setOnClickListener(new ViewOnClickListenerC8275b());
        this.f27062c.setOnClickListener(new ViewOnClickListenerC8276c());
        EditText editText = (EditText) findViewById(C25727R.id.et_keyword);
        this.f27063d = editText;
        editText.setOnEditorActionListener(this);
        this.f27063d.addTextChangedListener(this);
        this.f27064e = (Button) findViewById(C25727R.id.btn_right);
        ImageView imageView = (ImageView) findViewById(C25727R.id.iv_clear);
        this.f27065f = imageView;
        imageView.setVisibility(8);
        this.f27065f.setOnClickListener(new ViewOnClickListenerC8277d());
    }

    @Override // com.chaoxing.mobile.common.InterfaceC10884f
    /* renamed from: D5 */
    public String mo31697D5() {
        return this.f27063d.getText().toString();
    }

    /* renamed from: U4 */
    public void m31733U4(String keyword) {
        try {
            Fragment fragment = this.f27072m;
            if (fragment == null) {
                return;
            }
            if (!fragment.isAdded()) {
                getSupportFragmentManager().beginTransaction().add(C25727R.id.container, this.f27072m).commitAllowingStateLoss();
            }
            mo31741h5(keyword);
            mo31738e5(keyword);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: W4 */
    public void m31734W4() {
        Fragment fragment = this.f27072m;
        if (fragment != null && fragment.getArguments() != null) {
            Intent intent = new Intent();
            intent.putExtras(this.f27072m.getArguments());
            setResult(0, intent);
        }
        finish();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        if (this.f27061b != null) {
            return;
        }
        String string = s11.toString();
        if (C26117w.m106867s(string)) {
            this.f27065f.setVisibility(8);
        } else {
            this.f27065f.setVisibility(0);
        }
        if (this.f27073n) {
            m31733U4(s11.toString());
        } else if (C26117w.m106865q(string)) {
            m31733U4(string);
        }
    }

    /* renamed from: e5 */
    public void mo31738e5(String keyword) {
        InterfaceC0165e interfaceC0165e = this.f27071l;
        if (interfaceC0165e != null) {
            interfaceC0165e.mo925N8(keyword);
        }
    }

    /* renamed from: f5 */
    public void m31739f5() {
        C26119y.m106911a0(this, this.f27063d);
        String strTrim = this.f27063d.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            return;
        }
        m31742i5(strTrim);
        m31733U4(strTrim);
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        C26119y.m106911a0(this, this.f27063d);
        super.finish();
    }

    /* renamed from: g5 */
    public void m31740g5(boolean autoSearch) {
        this.f27073n = autoSearch;
    }

    /* renamed from: i5 */
    public void m31742i5(String keyword) {
        SearchHistoryFragment searchHistoryFragment = this.f27070k;
        if (searchHistoryFragment != null) {
            searchHistoryFragment.m31711M7(keyword);
        }
    }

    @Override // am.InterfaceC0162b
    /* renamed from: k4 */
    public void mo913k4(int selCount) {
        if (this.f27074o.booleanValue()) {
            C22777k0.m91377a(this, this.f27064e, selCount);
        }
    }

    /* renamed from: m2 */
    public void m31743m2() {
        InterfaceC0165e interfaceC0165e = this.f27071l;
        if (interfaceC0165e != null) {
            interfaceC0165e.mo927t0();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        InterfaceC0165e interfaceC0165e = this.f27071l;
        if (interfaceC0165e == null) {
            m31734W4();
        } else {
            if (interfaceC0165e.onBackPressed()) {
                return;
            }
            m31734W4();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipeToCloseBefore() {
        InterfaceC0165e interfaceC0165e = this.f27071l;
        if (interfaceC0165e != null) {
            interfaceC0165e.onBackPressed();
        }
    }

    @Override // am.InterfaceC0162b
    /* renamed from: w8 */
    public void mo914w8() {
        String string = this.f27063d.getText().toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        m31742i5(string);
    }

    /* renamed from: a5 */
    private static int m31731a5(String keyword, List<C0163c> historyKeyword) {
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

    /* renamed from: T4 */
    public void mo31732T4() {
        try {
            this.f27071l = mo31736b5();
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putInt(C0164d.f693a, this.f27060a);
            InterfaceC0165e interfaceC0165e = this.f27071l;
            if (interfaceC0165e != null) {
                interfaceC0165e.mo926V0(this);
                Fragment fragment = (Fragment) this.f27071l;
                this.f27072m = fragment;
                fragment.setArguments(extras);
            }
            getSupportFragmentManager().beginTransaction().add(C25727R.id.container, this.f27072m).commitAllowingStateLoss();
            SearchHistoryFragment searchHistoryFragment = new SearchHistoryFragment();
            this.f27070k = searchHistoryFragment;
            if (this.f27071l instanceof InterfaceC0166f) {
                searchHistoryFragment.m31720s9(this);
            }
            this.f27070k.setArguments(extras);
            getSupportFragmentManager().beginTransaction().add(C25727R.id.container, this.f27070k).commitAllowingStateLoss();
            mo31741h5(this.f27061b);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c5 */
    public final void m31737c5() {
        mo913k4(getIntent().getIntExtra("selCount", 0));
    }

    @Override // com.chaoxing.mobile.app.SearchHistoryFragment.InterfaceC8270d
    /* renamed from: d */
    public void mo31670d(String keyword) {
        m31742i5(keyword);
        this.f27063d.setText(keyword);
        EditText editText = this.f27063d;
        editText.setSelection(editText.length());
        C26119y.m106911a0(this, this.f27063d);
        if (!this.f27073n) {
            m31739f5();
        }
    }

    @Override // com.chaoxing.mobile.app.SearchHistoryFragment.InterfaceC8269c
    /* renamed from: d1 */
    public void mo31698d1(int range) {
        C6335d.m22919d().mo22935D("onSelectRange..range = " + range);
        InterfaceC0165e interfaceC0165e = this.f27071l;
        if (interfaceC0165e instanceof InterfaceC0166f) {
            ((InterfaceC0166f) interfaceC0165e).mo929d1(range);
        }
    }

    /* renamed from: h5 */
    public void mo31741h5(String keyword) {
        Fragment fragment;
        Fragment fragment2;
        if (C26117w.m106865q(keyword)) {
            fragment = this.f27070k;
        } else {
            fragment = this.f27072m;
        }
        if (C26117w.m106865q(keyword)) {
            fragment2 = this.f27072m;
        } else {
            fragment2 = this.f27070k;
        }
        getSupportFragmentManager().beginTransaction().hide(fragment2).commitAllowingStateLoss();
        getSupportFragmentManager().beginTransaction().show(fragment).commitAllowingStateLoss();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f27061b = extras.getString("keyword");
            this.f27074o = Boolean.valueOf(extras.getBoolean("choiceModel", false));
        }
        if (C26117w.m106865q(this.f27061b)) {
            getWindow().setSoftInputMode(4);
        } else {
            getWindow().setSoftInputMode(2);
        }
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_base_searcher2);
        initView();
        this.f27063d.requestFocus();
        if (!C26117w.m106865q(this.f27061b)) {
            this.f27063d.setText(this.f27061b);
            EditText editText = this.f27063d;
            editText.setSelection(editText.length());
        }
        this.f27069j = C2994b.m4529l(this);
        mo31732T4();
        if (this.f27074o.booleanValue()) {
            this.f27064e.setVisibility(0);
            this.f27064e.setOnClickListener(new ViewOnClickListenerC8274a());
            m31737c5();
        }
        String strMo31735X4 = mo31735X4();
        if (!TextUtils.isEmpty(strMo31735X4)) {
            this.f27063d.setHint(strMo31735X4);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
    }
}
