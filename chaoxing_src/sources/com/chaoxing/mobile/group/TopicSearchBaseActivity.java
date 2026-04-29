package com.chaoxing.mobile.group;

import am.C0163c;
import am.C0164d;
import android.R;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import bm.C2994b;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SearchHistoryFragment;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.fanzhou.C25727R;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p578fh.C33064b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicSearchBaseActivity extends BaseActivity implements View.OnClickListener, SearchHistoryFragment.InterfaceC8270d, TextView.OnEditorActionListener, InterfaceC10884f {

    /* renamed from: a */
    public EditText f46780a;

    /* renamed from: b */
    public Button f46781b;

    /* renamed from: c */
    public ImageView f46782c;

    /* renamed from: d */
    public Button f46783d;

    /* renamed from: e */
    public C2994b f46784e;

    /* renamed from: f */
    public List<C0163c> f46785f;

    /* renamed from: g */
    public SearchHistoryFragment f46786g;

    /* renamed from: i */
    public int f46788i;

    /* renamed from: m */
    public String f46792m;

    /* renamed from: n */
    public View f46793n;

    /* renamed from: h */
    public boolean f46787h = false;

    /* renamed from: j */
    public boolean f46789j = true;

    /* renamed from: k */
    public boolean f46790k = true;

    /* renamed from: l */
    public boolean f46791l = false;

    /* renamed from: o */
    public boolean f46794o = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicSearchBaseActivity$a */
    public class C13643a implements TextWatcher {
        public C13643a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            TopicSearchBaseActivity topicSearchBaseActivity = TopicSearchBaseActivity.this;
            if (topicSearchBaseActivity.f46790k) {
                topicSearchBaseActivity.m52481i5(s11.toString());
            } else {
                topicSearchBaseActivity.m52481i5(s11.toString());
            }
            TopicSearchBaseActivity.this.m52473f5(s11.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* renamed from: a5 */
    private static int m52472a5(String keyword, List<C0163c> searchHistoryList) {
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

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(TopicSearchBaseActivity.class, this, savedInstanceState, 32);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m52477c5(this.f46780a);
            String string = this.f46780a.getText().toString();
            if (string != null && !string.equals("")) {
                m52474W4(string);
                if (this.f46789j) {
                    m52486s5(string);
                }
                m52473f5(string);
            }
        }
        return true;
    }

    @Override // com.chaoxing.mobile.common.InterfaceC10884f
    /* renamed from: D5 */
    public String mo31697D5() {
        return this.f46792m;
    }

    /* renamed from: W4 */
    public void m52474W4(String kw2) {
        if (this.f46789j) {
            m52486s5(kw2);
        }
    }

    /* renamed from: X4 */
    public String mo52475X4() {
        return getString(C8207R.string.comment_serarch);
    }

    /* renamed from: b5 */
    public void m52476b5() {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.f46780a.getWindowToken(), 0);
    }

    /* renamed from: c5 */
    public void m52477c5(View v11) {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
    }

    @Override // com.chaoxing.mobile.app.SearchHistoryFragment.InterfaceC8270d
    /* renamed from: d */
    public void mo31670d(String kw2) {
        if (this.f46789j) {
            m52486s5(kw2);
            this.f46780a.setText(kw2);
            this.f46780a.setSelection(kw2.length());
            m52477c5(this.f46780a);
            this.f46781b.setText(EditorForHtmlFragment.f41743O1);
        }
        this.f46787h = false;
        this.f46792m = kw2;
        mo52484n5(kw2);
    }

    /* renamed from: e5 */
    public void mo52478e5() {
        EditText editText = (EditText) findViewById(C8207R.id.edit_keyword);
        this.f46780a = editText;
        editText.requestFocus();
        this.f46781b = (Button) findViewById(C8207R.id.btn_search);
        this.f46782c = (ImageView) findViewById(C8207R.id.iv_clear);
        this.f46783d = (Button) findViewById(C8207R.id.btnBack);
        View viewFindViewById = findViewById(C8207R.id.fl_main_bottom);
        this.f46793n = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f46780a.setHint(mo52475X4());
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        m52477c5(this.f46780a);
        super.finish();
        overridePendingTransition(C6447R.anim.cx_empty, R.anim.fade_out);
    }

    /* renamed from: g5 */
    public void mo52479g5() {
        setContentView(C25727R.layout.activity_search);
    }

    /* renamed from: h5 */
    public void mo52480h5() {
        this.f46782c.setOnClickListener(this);
        this.f46781b.setOnClickListener(this);
        this.f46780a.setOnEditorActionListener(this);
        this.f46783d.setOnClickListener(this);
        this.f46780a.addTextChangedListener(new C13643a());
        this.f46780a.setOnClickListener(this);
    }

    /* renamed from: j5 */
    public void m52482j5() {
        if (this.f46786g == null) {
            this.f46786g = new SearchHistoryFragment();
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putInt(C0164d.f693a, this.f46788i);
            this.f46786g.setArguments(extras);
        }
        if (!this.f46786g.isAdded()) {
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.fragment_search, this.f46786g).commitAllowingStateLoss();
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        List<Fragment> fragments = supportFragmentManager.getFragments();
        if (fragments != null) {
            ArrayList arrayList = new ArrayList(fragments);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) arrayList.get(size);
                if (fragment != this.f46786g) {
                    supportFragmentManager.beginTransaction().hide(fragment).commitAllowingStateLoss();
                }
            }
        }
    }

    /* renamed from: l5 */
    public final void m52483l5() {
        m52481i5(this.f46780a.getText().toString());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.getBackStackEntryCount() > 0) {
            supportFragmentManager.popBackStack();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m52477c5(this.f46780a);
        finish();
    }

    @Subscribe
    public void onSaveKeyWordEvent(C33064b keyWordEvent) {
        Context context = keyWordEvent.f127246a;
        if (context == null || !context.equals(this)) {
            return;
        }
        String strTrim = this.f46780a.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            return;
        }
        m52486s5(strTrim);
    }

    /* renamed from: s5 */
    public void m52486s5(String keyWord) {
        int iM52472a5 = m52472a5(keyWord, this.f46785f);
        if (iM52472a5 <= -1 || iM52472a5 >= this.f46785f.size()) {
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(keyWord);
            c0163c.m924j(this.f46788i);
            this.f46785f.add(0, c0163c);
            this.f46784e.m4536n(c0163c);
        } else {
            C0163c c0163c2 = this.f46785f.get(iM52472a5);
            if (c0163c2 != null) {
                c0163c2.m920f(c0163c2.m915a() + 1);
                c0163c2.m923i(System.currentTimeMillis());
                this.f46784e.m4538p(c0163c2);
            }
        }
        this.f46786g.m31724x9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m52473f5(String kw2) {
        if (TextUtils.isEmpty(kw2)) {
            m52482j5();
        } else {
            this.f46792m = kw2;
            mo52484n5(kw2);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i5 */
    public final void m52481i5(String kw2) {
        if (!TextUtils.isEmpty(kw2)) {
            this.f46781b.setText(getString(C8207R.string.comment_serarch));
            this.f46782c.setVisibility(0);
            if (!this.f46787h) {
                this.f46787h = true;
                return;
            }
            return;
        }
        this.f46781b.setText(EditorForHtmlFragment.f41743O1);
        this.f46787h = false;
        this.f46782c.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btn_search) {
            if (this.f46787h) {
                String strTrim = this.f46780a.getText().toString().trim();
                if (!strTrim.equals("")) {
                    mo31670d(strTrim);
                } else {
                    C6518a.m23605j(this, C8207R.string.message_topic_search).m23623s();
                }
            } else {
                m52477c5(this.f46780a);
                finish();
            }
        } else if (id2 == C8207R.id.iv_clear) {
            this.f46780a.setText("");
            m52483l5();
            m52485q5(this.f46780a);
        } else if (id2 != C8207R.id.edit_keyword && id2 == C8207R.id.btnBack) {
            m52477c5(this.f46780a);
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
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

    /* renamed from: q5 */
    public void m52485q5(View v11) {
        v11.requestFocus();
        ((InputMethodManager) getSystemService("input_method")).showSoftInput(v11, 2);
    }

    /* renamed from: n5 */
    public void mo52484n5(String kw2) {
    }
}
