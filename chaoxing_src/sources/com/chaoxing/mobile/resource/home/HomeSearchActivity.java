package com.chaoxing.mobile.resource.home;

import am.C0163c;
import am.C0164d;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bm.C2994b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.search.p249ui.SearchHistoryFragment;
import com.chaoxing.mobile.webapp.C23366y;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HomeSearchActivity extends BaseActivity implements TextView.OnEditorActionListener, SearchHistoryFragment.InterfaceC21900c {

    /* renamed from: k */
    public static final int f77706k = 63897;

    /* renamed from: l */
    public static final int f77707l = 1;

    /* renamed from: m */
    public static final int f77708m = 2;

    /* renamed from: b */
    public Button f77710b;

    /* renamed from: c */
    public EditText f77711c;

    /* renamed from: d */
    public Button f77712d;

    /* renamed from: e */
    public ImageView f77713e;

    /* renamed from: f */
    public View f77714f;

    /* renamed from: h */
    public C2994b f77716h;

    /* renamed from: j */
    public SearchHistoryFragment f77718j;

    /* renamed from: a */
    public final int f77709a = 1;

    /* renamed from: g */
    public int f77715g = 2;

    /* renamed from: i */
    public List<C0163c> f77717i = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchActivity$a */
    public class ViewOnClickListenerC21155a implements View.OnClickListener {
        public ViewOnClickListenerC21155a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchActivity$b */
    public class ViewOnClickListenerC21156b implements View.OnClickListener {
        public ViewOnClickListenerC21156b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchActivity.this.f77711c.setText("");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchActivity$c */
    public final class C21157c implements LoaderManager.LoaderCallbacks<Result> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchActivity$c$a */
        public class a implements DataLoader.OnLoadingListener {
            public a() {
            }

            @Override // com.fanzhou.loader.support.DataLoader.OnLoadingListener
            public void onLoadingInBackground(DataLoader loader, Result result) {
                List<C0163c> listM4534k = HomeSearchActivity.this.f77716h.m4534k(1);
                if (listM4534k == null) {
                    listM4534k = new ArrayList<>();
                }
                result.setData(listM4534k);
                result.setStatus(1);
            }
        }

        public C21157c() {
        }

        public /* synthetic */ C21157c(HomeSearchActivity homeSearchActivity, ViewOnClickListenerC21155a viewOnClickListenerC21155a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(HomeSearchActivity.this, args);
            if (id2 == 63897) {
                dataLoader.setOnLoadingListener(new a());
            }
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            HomeSearchActivity.this.getSupportLoaderManager().destroyLoader(id2);
            if (id2 == 63897) {
                HomeSearchActivity.this.f77717i.addAll((ArrayList) data.getData());
                HomeSearchActivity.this.f77711c.setEnabled(true);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m83603c5();
        }
        return true;
    }

    /* renamed from: W4 */
    private void m83598W4() {
        this.f77718j = new SearchHistoryFragment();
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putInt(C0164d.f693a, 1);
        this.f77718j.setArguments(extras);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.container, this.f77718j).commit();
    }

    /* renamed from: e5 */
    private void m83601e5(String keyword) {
        int iM83599X4 = m83599X4(keyword, this.f77717i);
        if (iM83599X4 < 0 || iM83599X4 >= this.f77717i.size()) {
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(keyword);
            c0163c.m924j(1);
            this.f77717i.add(0, c0163c);
            this.f77716h.m4536n(c0163c);
        } else {
            C0163c c0163c2 = this.f77717i.get(iM83599X4);
            if (c0163c2 != null) {
                c0163c2.m920f(c0163c2.m915a() + 1);
                c0163c2.m923i(System.currentTimeMillis());
                this.f77716h.m4538p(c0163c2);
            }
        }
        this.f77718j.m87450u9();
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btn_left);
        this.f77710b = button;
        button.setOnClickListener(new ViewOnClickListenerC21155a());
        EditText editText = (EditText) findViewById(C8207R.id.et_keyword);
        this.f77711c = editText;
        editText.setOnEditorActionListener(this);
        this.f77711c.setEnabled(false);
        this.f77712d = (Button) findViewById(C8207R.id.btn_right);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_clear);
        this.f77713e = imageView;
        imageView.setOnClickListener(new ViewOnClickListenerC21156b());
        View viewFindViewById = findViewById(C8207R.id.titleBar);
        this.f77714f = viewFindViewById;
        if (this.f77715g == 1) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    /* renamed from: b5 */
    public void m83602b5(String keyword) {
        try {
            C23366y.m93668b(this, C21883s.m86928X(URLEncoder.encode(keyword, "UTF-8")));
            finish();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c5 */
    public void m83603c5() {
        String strTrim = this.f77711c.getText().toString().trim();
        C26119y.m106911a0(this, this.f77711c);
        if (C26117w.m106865q(strTrim)) {
            return;
        }
        m83601e5(strTrim);
        m83602b5(strTrim);
    }

    /* renamed from: X4 */
    private static int m83599X4(String keyword, List<C0163c> historyKeyword) {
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
    private void m83600a5() {
        getSupportLoaderManager().destroyLoader(63897);
        getSupportLoaderManager().initLoader(63897, null, new C21157c(this, null));
    }

    @Override // com.chaoxing.mobile.search.p249ui.SearchHistoryFragment.InterfaceC21900c
    /* renamed from: d */
    public void mo66009d(String keyword) {
        m83601e5(keyword);
        this.f77711c.setText(keyword);
        EditText editText = this.f77711c;
        editText.setSelection(editText.length());
        C26119y.m106911a0(this, this.f77711c);
        m83603c5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_base_searcher2);
        this.f77715g = getIntent().getIntExtra("toolbar", 2);
        initView();
        this.f77716h = C2994b.m4529l(this);
        m83598W4();
        m83600a5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
