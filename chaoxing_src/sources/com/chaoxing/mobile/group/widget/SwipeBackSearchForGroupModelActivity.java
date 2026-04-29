package com.chaoxing.mobile.group.widget;

import am.C0163c;
import am.C0164d;
import am.InterfaceC0161a;
import am.InterfaceC0162b;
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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SwipeBackSearchForGroupModelActivity extends BaseActivity implements TextView.OnEditorActionListener, TextWatcher, SearchHistoryFragment.InterfaceC8270d, InterfaceC0162b, InterfaceC10884f {

    /* renamed from: s */
    public static final String f57007s = "keyword";

    /* renamed from: t */
    public static final int f57008t = 63897;

    /* renamed from: a */
    public int f57009a;

    /* renamed from: b */
    public String f57010b;

    /* renamed from: c */
    public Button f57011c;

    /* renamed from: d */
    public EditText f57012d;

    /* renamed from: e */
    public Button f57013e;

    /* renamed from: f */
    public ImageView f57014f;

    /* renamed from: g */
    public View f57015g;

    /* renamed from: h */
    public View f57016h;

    /* renamed from: i */
    public TextView f57017i;

    /* renamed from: j */
    public TextView f57018j;

    /* renamed from: k */
    public TextView f57019k;

    /* renamed from: l */
    public C2994b f57020l;

    /* renamed from: m */
    public SearchHistoryFragment f57021m;

    /* renamed from: n */
    public InterfaceC0161a f57022n;

    /* renamed from: o */
    public Fragment f57023o;

    /* renamed from: p */
    public boolean f57024p = true;

    /* renamed from: q */
    public Boolean f57025q = Boolean.FALSE;

    /* renamed from: r */
    public int f57026r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.SwipeBackSearchForGroupModelActivity$a */
    public class ViewOnClickListenerC15982a implements View.OnClickListener {
        public ViewOnClickListenerC15982a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SwipeBackSearchForGroupModelActivity.this.m61867m2();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.SwipeBackSearchForGroupModelActivity$b */
    public class ViewOnClickListenerC15983b implements View.OnClickListener {
        public ViewOnClickListenerC15983b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SwipeBackSearchForGroupModelActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.SwipeBackSearchForGroupModelActivity$c */
    public class ViewOnClickListenerC15984c implements View.OnClickListener {
        public ViewOnClickListenerC15984c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SwipeBackSearchForGroupModelActivity.this.f57012d.setText("");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.SwipeBackSearchForGroupModelActivity$d */
    public class ViewOnClickListenerC15985d implements View.OnClickListener {
        public ViewOnClickListenerC15985d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SwipeBackSearchForGroupModelActivity swipeBackSearchForGroupModelActivity = SwipeBackSearchForGroupModelActivity.this;
            swipeBackSearchForGroupModelActivity.f57026r = 1;
            swipeBackSearchForGroupModelActivity.f57012d.setHint("搜索姓名");
            SwipeBackSearchForGroupModelActivity.this.m61864i5(false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.SwipeBackSearchForGroupModelActivity$e */
    public class ViewOnClickListenerC15986e implements View.OnClickListener {
        public ViewOnClickListenerC15986e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SwipeBackSearchForGroupModelActivity swipeBackSearchForGroupModelActivity = SwipeBackSearchForGroupModelActivity.this;
            swipeBackSearchForGroupModelActivity.f57026r = 2;
            swipeBackSearchForGroupModelActivity.f57012d.setHint("搜索标题");
            SwipeBackSearchForGroupModelActivity.this.m61864i5(false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.SwipeBackSearchForGroupModelActivity$f */
    public class ViewOnClickListenerC15987f implements View.OnClickListener {
        public ViewOnClickListenerC15987f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SwipeBackSearchForGroupModelActivity swipeBackSearchForGroupModelActivity = SwipeBackSearchForGroupModelActivity.this;
            swipeBackSearchForGroupModelActivity.f57026r = 3;
            swipeBackSearchForGroupModelActivity.f57012d.setHint("搜索正文");
            SwipeBackSearchForGroupModelActivity.this.m61864i5(false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: a5 */
    public String m61860a5() {
        return null;
    }

    /* renamed from: c5 */
    public InterfaceC0161a mo60522c5() {
        return null;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m61862g5();
        }
        return true;
    }

    private void initView() {
        View viewFindViewById = findViewById(C25727R.id.toolbar);
        this.f57015g = viewFindViewById;
        viewFindViewById.setVisibility(0);
        Button button = (Button) findViewById(C25727R.id.btn_left);
        this.f57011c = button;
        button.setOnClickListener(new ViewOnClickListenerC15983b());
        EditText editText = (EditText) findViewById(C25727R.id.et_keyword);
        this.f57012d = editText;
        editText.setOnEditorActionListener(this);
        this.f57012d.addTextChangedListener(this);
        this.f57013e = (Button) findViewById(C25727R.id.btn_right);
        ImageView imageView = (ImageView) findViewById(C25727R.id.iv_clear);
        this.f57014f = imageView;
        imageView.setVisibility(8);
        this.f57014f.setOnClickListener(new ViewOnClickListenerC15984c());
        this.f57016h = findViewById(C25727R.id.ll_option_content);
        this.f57017i = (TextView) findViewById(C25727R.id.tv_name);
        this.f57018j = (TextView) findViewById(C25727R.id.tv_title);
        this.f57019k = (TextView) findViewById(C25727R.id.tv_content);
        this.f57017i.setOnClickListener(new ViewOnClickListenerC15985d());
        this.f57018j.setOnClickListener(new ViewOnClickListenerC15986e());
        this.f57019k.setOnClickListener(new ViewOnClickListenerC15987f());
    }

    /* renamed from: D5 */
    public String mo31697D5() {
        return this.f57012d.getText().toString();
    }

    /* renamed from: W4 */
    public void m61858W4(String keyword) {
        try {
            Fragment fragment = this.f57023o;
            if (fragment == null) {
                return;
            }
            if (!fragment.isAdded()) {
                getSupportFragmentManager().beginTransaction().add(C25727R.id.container, this.f57023o).commitAllowingStateLoss();
            }
            m61865j5(keyword);
            m61861f5(keyword);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: X4 */
    public void m61859X4() {
        Fragment fragment = this.f57023o;
        if (fragment != null && fragment.getArguments() != null) {
            Intent intent = new Intent();
            intent.putExtras(this.f57023o.getArguments());
            setResult(0, intent);
        }
        finish();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        if (this.f57010b != null) {
            return;
        }
        String string = s11.toString();
        if (C26117w.m106867s(string)) {
            this.f57014f.setVisibility(8);
        } else {
            this.f57014f.setVisibility(0);
        }
        if (this.f57024p) {
            m61858W4(s11.toString());
        } else if (C26117w.m106865q(string)) {
            m61858W4(string);
        }
    }

    /* renamed from: f5 */
    public void m61861f5(String keyword) {
        InterfaceC0161a interfaceC0161a = this.f57022n;
        if (interfaceC0161a != null) {
            interfaceC0161a.mo910I1(keyword, this.f57026r);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        C26119y.m106911a0(this, this.f57012d);
        super.finish();
    }

    /* renamed from: g5 */
    public void m61862g5() {
        C26119y.m106911a0(this, this.f57012d);
        String strTrim = this.f57012d.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            return;
        }
        m61866l5(strTrim);
        m61858W4(strTrim);
    }

    /* renamed from: h5 */
    public void m61863h5(boolean autoSearch) {
        this.f57024p = autoSearch;
    }

    /* renamed from: i5 */
    public final void m61864i5(boolean isShow) {
        SearchHistoryFragment searchHistoryFragment;
        if (isShow) {
            this.f57016h.setVisibility(0);
            return;
        }
        this.f57016h.setVisibility(8);
        if (this.f57026r == 0 || (searchHistoryFragment = this.f57021m) == null) {
            return;
        }
        getSupportFragmentManager().beginTransaction().hide(searchHistoryFragment).commitAllowingStateLoss();
    }

    /* renamed from: j5 */
    public void m61865j5(String keyword) {
        if (this.f57026r == 0) {
            Fragment fragment = C26117w.m106865q(keyword) ? this.f57021m : this.f57023o;
            getSupportFragmentManager().beginTransaction().hide(C26117w.m106865q(keyword) ? this.f57023o : this.f57021m).commitAllowingStateLoss();
            getSupportFragmentManager().beginTransaction().show(fragment).commitAllowingStateLoss();
            m61864i5(C26117w.m106865q(keyword));
            return;
        }
        Fragment fragment2 = this.f57023o;
        if (TextUtils.isEmpty(keyword)) {
            if (this.f57023o != null) {
                getSupportFragmentManager().beginTransaction().hide(fragment2).commitAllowingStateLoss();
            }
        } else if (this.f57023o != null) {
            getSupportFragmentManager().beginTransaction().show(fragment2).commitAllowingStateLoss();
        }
        m61864i5(false);
    }

    @Override // am.InterfaceC0162b
    /* renamed from: k4 */
    public void mo913k4(int selCount) {
        if (this.f57025q.booleanValue()) {
            C22777k0.m91377a(this, this.f57013e, selCount);
        }
    }

    /* renamed from: l5 */
    public void m61866l5(String keyword) {
        SearchHistoryFragment searchHistoryFragment = this.f57021m;
        if (searchHistoryFragment != null) {
            searchHistoryFragment.m31711M7(keyword);
        }
    }

    /* renamed from: m2 */
    public void m61867m2() {
        InterfaceC0161a interfaceC0161a = this.f57022n;
        if (interfaceC0161a != null) {
            interfaceC0161a.mo912t0();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        InterfaceC0161a interfaceC0161a = this.f57022n;
        if (interfaceC0161a == null) {
            m61859X4();
        } else {
            if (interfaceC0161a.onBackPressed()) {
                return;
            }
            m61859X4();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipeToCloseBefore() {
        InterfaceC0161a interfaceC0161a = this.f57022n;
        if (interfaceC0161a != null) {
            interfaceC0161a.onBackPressed();
        }
    }

    @Override // am.InterfaceC0162b
    /* renamed from: w8 */
    public void mo914w8() {
        String string = this.f57012d.getText().toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        m61866l5(string);
    }

    /* renamed from: b5 */
    private static int m61855b5(String keyword, List<C0163c> historyKeyword) {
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

    /* renamed from: e5 */
    private void m61856e5() {
        mo913k4(getIntent().getIntExtra("selCount", 0));
    }

    /* renamed from: U4 */
    public void m61857U4() {
        try {
            this.f57022n = mo60522c5();
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putInt(C0164d.f693a, this.f57009a);
            InterfaceC0161a interfaceC0161a = this.f57022n;
            if (interfaceC0161a != null) {
                interfaceC0161a.mo911V0(this);
                Fragment fragment = (Fragment) this.f57022n;
                this.f57023o = fragment;
                fragment.setArguments(extras);
            }
            getSupportFragmentManager().beginTransaction().add(C25727R.id.container, this.f57023o).commitAllowingStateLoss();
            SearchHistoryFragment searchHistoryFragment = new SearchHistoryFragment();
            this.f57021m = searchHistoryFragment;
            searchHistoryFragment.setArguments(extras);
            getSupportFragmentManager().beginTransaction().add(C25727R.id.container, this.f57021m).commitAllowingStateLoss();
            m61865j5(this.f57010b);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.app.SearchHistoryFragment.InterfaceC8270d
    /* renamed from: d */
    public void mo31670d(String keyword) {
        m61866l5(keyword);
        this.f57012d.setText(keyword);
        EditText editText = this.f57012d;
        editText.setSelection(editText.length());
        C26119y.m106911a0(this, this.f57012d);
        if (!this.f57024p) {
            m61862g5();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f57010b = extras.getString("keyword");
            this.f57025q = Boolean.valueOf(extras.getBoolean("choiceModel", false));
        }
        if (C26117w.m106865q(this.f57010b)) {
            getWindow().setSoftInputMode(4);
        } else {
            getWindow().setSoftInputMode(2);
        }
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_base_grou_searcher);
        initView();
        this.f57012d.requestFocus();
        if (!C26117w.m106865q(this.f57010b)) {
            this.f57012d.setText(this.f57010b);
            EditText editText = this.f57012d;
            editText.setSelection(editText.length());
        }
        this.f57020l = C2994b.m4529l(this);
        m61857U4();
        if (this.f57025q.booleanValue()) {
            this.f57013e.setVisibility(0);
            this.f57013e.setOnClickListener(new ViewOnClickListenerC15982a());
            m61856e5();
        }
        String strM61860a5 = m61860a5();
        if (!TextUtils.isEmpty(strM61860a5)) {
            this.f57012d.setHint(strM61860a5);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
    }
}
