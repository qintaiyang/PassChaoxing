package com.chaoxing.mobile.app;

import am.C0163c;
import am.C0164d;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bm.C2994b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.app.SearchHistoryFragment;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class BaseSearchActivity extends BaseActivity implements TextView.OnEditorActionListener, TextWatcher, SearchHistoryFragment.InterfaceC8270d {

    /* renamed from: o */
    public static final String f26988o = "keyword";

    /* renamed from: p */
    public static final int f26989p = 63897;

    /* renamed from: a */
    public int f26990a;

    /* renamed from: b */
    public String f26991b;

    /* renamed from: c */
    public CToolbar f26992c;

    /* renamed from: d */
    public TextView f26993d;

    /* renamed from: e */
    public EditText f26994e;

    /* renamed from: f */
    public TextView f26995f;

    /* renamed from: g */
    public TextView f26996g;

    /* renamed from: h */
    public ImageView f26997h;

    /* renamed from: i */
    public View f26998i;

    /* renamed from: j */
    public View f26999j;

    /* renamed from: k */
    public C2994b f27000k;

    /* renamed from: m */
    public SearchHistoryFragment f27002m;

    /* renamed from: l */
    public List<C0163c> f27001l = new ArrayList();

    /* renamed from: n */
    public boolean f27003n = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.app.BaseSearchActivity$a */
    public class C8263a implements CToolbar.InterfaceC8173c {
        public C8263a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == BaseSearchActivity.this.f26992c.getLeftAction()) {
                BaseSearchActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.app.BaseSearchActivity$b */
    public class ViewOnClickListenerC8264b implements View.OnClickListener {
        public ViewOnClickListenerC8264b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BaseSearchActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.app.BaseSearchActivity$c */
    public class ViewOnClickListenerC8265c implements View.OnClickListener {
        public ViewOnClickListenerC8265c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BaseSearchActivity.this.f26994e.setText("");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.app.BaseSearchActivity$d */
    public final class C8266d implements LoaderManager.LoaderCallbacks<Result> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.app.BaseSearchActivity$d$a */
        public class a implements DataLoader.OnLoadingListener {
            public a() {
            }

            @Override // com.fanzhou.loader.support.DataLoader.OnLoadingListener
            public void onLoadingInBackground(DataLoader loader, Result result) {
                List<C0163c> listM4534k = BaseSearchActivity.this.f27000k.m4534k(BaseSearchActivity.this.f26990a);
                if (listM4534k == null) {
                    listM4534k = new ArrayList<>();
                }
                result.setData(listM4534k);
                result.setStatus(1);
            }
        }

        public C8266d() {
        }

        public /* synthetic */ C8266d(BaseSearchActivity baseSearchActivity, C8263a c8263a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(BaseSearchActivity.this, args);
            if (id2 == 63897) {
                dataLoader.setOnLoadingListener(new a());
            }
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            BaseSearchActivity.this.getSupportLoaderManager().destroyLoader(id2);
            if (id2 == 63897) {
                BaseSearchActivity.this.f27001l.addAll((ArrayList) data.getData());
                BaseSearchActivity.this.f26994e.setEnabled(true);
                if (!C26117w.m106865q(BaseSearchActivity.this.f26991b)) {
                    BaseSearchActivity baseSearchActivity = BaseSearchActivity.this;
                    baseSearchActivity.m31667l5(baseSearchActivity.f26991b);
                    BaseSearchActivity.this.f26991b = null;
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: e5 */
    public abstract Fragment mo26016e5();

    /* renamed from: g5 */
    public abstract void mo26017g5(String keyword);

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m31672h5();
        }
        return true;
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C25727R.id.toolbar);
        this.f26992c = cToolbar;
        cToolbar.setOnActionClickListener(new C8263a());
        this.f26992c.setVisibility(8);
        this.f26999j = findViewById(C25727R.id.container);
        View viewFindViewById = findViewById(C25727R.id.search_bar);
        this.f26998i = viewFindViewById;
        viewFindViewById.setVisibility(0);
        TextView textView = (TextView) findViewById(C25727R.id.tv_cancel);
        this.f26993d = textView;
        textView.setContentDescription(getResources().getString(C25727R.string.accessibility_back_content_description));
        this.f26993d.setOnClickListener(new ViewOnClickListenerC8264b());
        EditText editText = (EditText) findViewById(C25727R.id.et_keyword);
        this.f26994e = editText;
        editText.setOnEditorActionListener(this);
        this.f26994e.addTextChangedListener(this);
        this.f26994e.setEnabled(false);
        this.f26995f = (TextView) findViewById(C25727R.id.tv_action);
        this.f26996g = (TextView) findViewById(C25727R.id.tv_action);
        ImageView imageView = (ImageView) findViewById(C25727R.id.iv_clear);
        this.f26997h = imageView;
        imageView.setVisibility(8);
        this.f26997h.setOnClickListener(new ViewOnClickListenerC8265c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m31667l5(String keyword) {
        int iM31666b5 = m31666b5(keyword, this.f27001l);
        if (iM31666b5 < 0 || iM31666b5 >= this.f27001l.size()) {
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(keyword);
            c0163c.m924j(this.f26990a);
            this.f27001l.add(0, c0163c);
            this.f27000k.m4536n(c0163c);
        } else {
            C0163c c0163c2 = this.f27001l.get(iM31666b5);
            if (c0163c2 != null) {
                c0163c2.m920f(c0163c2.m915a() + 1);
                c0163c2.m923i(System.currentTimeMillis());
                this.f27000k.m4538p(c0163c2);
            }
        }
        this.f27002m.m31724x9();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        if (this.f26991b != null) {
            return;
        }
        String string = s11.toString();
        if (C26117w.m106867s(string)) {
            this.f26997h.setVisibility(8);
        } else {
            this.f26997h.setVisibility(0);
        }
        if (this.f27003n) {
            m31668a5(s11.toString());
        } else if (C26117w.m106865q(string)) {
            m31668a5(string);
        }
    }

    /* renamed from: c5 */
    public String m31669c5() {
        EditText editText = this.f26994e;
        if (editText == null) {
            return "";
        }
        editText.getText().toString().getClass();
        return "";
    }

    /* renamed from: h5 */
    public void m31672h5() {
        C26119y.m106911a0(this, this.f26994e);
        String strTrim = this.f26994e.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            return;
        }
        m31667l5(strTrim);
        m31668a5(strTrim);
    }

    /* renamed from: i5 */
    public void m31673i5(boolean autoSearch) {
        this.f27003n = autoSearch;
    }

    /* renamed from: X4 */
    private void m31665X4() {
        getSupportFragmentManager().beginTransaction().add(C25727R.id.container, mo26016e5()).commit();
        this.f27002m = new SearchHistoryFragment();
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putInt(C0164d.f693a, this.f26990a);
        this.f27002m.setArguments(extras);
        getSupportFragmentManager().beginTransaction().add(C25727R.id.container, this.f27002m).commit();
        m31674j5(this.f26991b);
    }

    /* renamed from: b5 */
    public static int m31666b5(String keyword, List<C0163c> historyKeyword) {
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

    /* renamed from: a5 */
    public void m31668a5(String keyword) {
        if (mo26016e5() == null) {
            return;
        }
        Fragment fragmentMo26016e5 = mo26016e5();
        if (!fragmentMo26016e5.isAdded()) {
            getSupportFragmentManager().beginTransaction().add(C25727R.id.container, fragmentMo26016e5).commit();
        }
        m31674j5(keyword);
        mo26017g5(keyword);
    }

    @Override // com.chaoxing.mobile.app.SearchHistoryFragment.InterfaceC8270d
    /* renamed from: d */
    public void mo31670d(String keyword) {
        m31667l5(keyword);
        this.f26994e.setText(keyword);
        EditText editText = this.f26994e;
        editText.setSelection(editText.length());
        C26119y.m106911a0(this, this.f26994e);
        if (!this.f27003n) {
            m31672h5();
        }
    }

    /* renamed from: f5 */
    public final void m31671f5() {
        getSupportLoaderManager().destroyLoader(63897);
        getSupportLoaderManager().initLoader(63897, null, new C8266d(this, null));
    }

    /* renamed from: j5 */
    public void m31674j5(String keyword) {
        Fragment fragmentMo26016e5;
        Fragment fragmentMo26016e52;
        if (C26117w.m106865q(keyword)) {
            fragmentMo26016e5 = this.f27002m;
        } else {
            fragmentMo26016e5 = mo26016e5();
        }
        if (C26117w.m106865q(keyword)) {
            fragmentMo26016e52 = mo26016e5();
        } else {
            fragmentMo26016e52 = this.f27002m;
        }
        getSupportFragmentManager().beginTransaction().hide(fragmentMo26016e52).commit();
        getSupportFragmentManager().beginTransaction().show(fragmentMo26016e5).commit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f26991b = extras.getString("keyword");
        }
        if (C26117w.m106865q(this.f26991b)) {
            getWindow().setSoftInputMode(4);
        } else {
            getWindow().setSoftInputMode(2);
        }
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_base_searcher);
        initView();
        if (!C26117w.m106865q(this.f26991b)) {
            this.f26994e.setText(this.f26991b);
            EditText editText = this.f26994e;
            editText.setSelection(editText.length());
        }
        this.f27000k = C2994b.m4529l(this);
        m31665X4();
        m31671f5();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
    }
}
