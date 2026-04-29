package com.chaoxing.mobile.main.branch;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.branch.SetLanguageAdapter;
import com.chaoxing.mobile.main.branch.model.LanguageItem;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32522f;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p517di.C32600h;
import p740le.C37446k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SetLanguageActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f60196a;

    /* renamed from: b */
    public RecyclerView f60197b;

    /* renamed from: c */
    public LanguageItem f60198c;

    /* renamed from: d */
    public Locale f60199d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.SetLanguageActivity$a */
    public class C16926a implements CToolbar.InterfaceC8173c {
        public C16926a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                SetLanguageActivity.this.finish();
                return;
            }
            if (view == cToolbar.getRightAction() && SetLanguageActivity.this.f60198c != null) {
                SetLanguageActivity setLanguageActivity = SetLanguageActivity.this;
                C37446k.m153816c(setLanguageActivity, setLanguageActivity.f60198c.getLanguage(), SetLanguageActivity.this.f60198c.getArea());
                new WebView(SetLanguageActivity.this).destroy();
                C37446k.m153814a(SetLanguageActivity.this.getApplication());
                C32522f.m132404k(C37446k.m153820g(SetLanguageActivity.this).toString(), true);
                C32600h.m132538e(SetLanguageActivity.this.getApplicationContext());
                WebClient.f100158l = C32600h.m132537d();
                C6335d.m22917b().m22960c("webview_changeLanguage_study_ua_" + C32600h.m132537d());
                WebClient.f100159m = C32600h.m132537d();
                C32522f.m132405l(C32600h.m132535b());
                SetLanguageActivity.this.m65536g5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.SetLanguageActivity$b */
    public class C16927b implements SetLanguageAdapter.InterfaceC16930c {
        public C16927b() {
        }

        @Override // com.chaoxing.mobile.main.branch.SetLanguageAdapter.InterfaceC16930c
        /* renamed from: a */
        public void mo65538a(LanguageItem item) {
            SetLanguageActivity.this.f60198c = item;
            SetLanguageActivity.this.m65537h5(!r0.m65535f5(item, r0.f60199d));
        }
    }

    private void initView() throws Resources.NotFoundException {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.topBar);
        this.f60196a = cToolbar;
        cToolbar.setTitle(C8207R.string.setting_set_language);
        this.f60196a.getRightAction().setText(C8207R.string.f26861ok);
        this.f60196a.getRightAction().setVisibility(0);
        m65537h5(false);
        this.f60196a.setOnActionClickListener(new C16926a());
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rvLanguage);
        this.f60197b = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        List<LanguageItem> listM65533c5 = m65533c5();
        SetLanguageAdapter setLanguageAdapter = new SetLanguageAdapter(getApplicationContext(), listM65533c5);
        setLanguageAdapter.m65542q(new C16927b());
        int iM65534e5 = m65534e5(listM65533c5);
        LanguageItem languageItem = listM65533c5.get(iM65534e5);
        this.f60199d = new Locale(languageItem.getLanguage(), languageItem.getArea());
        setLanguageAdapter.m65541p(iM65534e5);
        this.f60197b.setAdapter(setLanguageAdapter);
    }

    /* renamed from: c5 */
    public final List<LanguageItem> m65533c5() throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(C8207R.array.set_language_name);
        String[] stringArray2 = getResources().getStringArray(C8207R.array.set_language_country);
        String[] stringArray3 = getResources().getStringArray(C8207R.array.set_language_area);
        if (stringArray != null && stringArray2 != null && stringArray3 != null) {
            for (int i11 = 0; i11 < stringArray.length; i11++) {
                LanguageItem languageItem = new LanguageItem();
                languageItem.setName(stringArray[i11]);
                languageItem.setLanguage(stringArray2[i11]);
                languageItem.setArea(stringArray3[i11]);
                arrayList.add(languageItem);
            }
        }
        return arrayList;
    }

    /* renamed from: e5 */
    public final int m65534e5(List<LanguageItem> items) {
        Locale localeM153822i = this.f60199d;
        if (C33960f.m137127c(localeM153822i.getLanguage()) || C33960f.m137127c(this.f60199d.getLanguage())) {
            localeM153822i = C37446k.m153822i();
        }
        for (int i11 = 0; i11 < items.size(); i11++) {
            if (m65535f5(items.get(i11), localeM153822i)) {
                return i11;
            }
        }
        return 0;
    }

    /* renamed from: h5 */
    public final void m65537h5(boolean canClickable) {
        if (canClickable) {
            this.f60196a.getRightAction().setTextColor(Color.parseColor("#0099ff"));
            this.f60196a.getRightAction().setEnabled(true);
        } else {
            this.f60196a.getRightAction().setTextColor(Color.parseColor("#999999"));
            this.f60196a.getRightAction().setEnabled(false);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f5 */
    public final boolean m65535f5(LanguageItem item, Locale locale) {
        if (C26117w.m106852d(locale.getLanguage(), item.getLanguage()) && C26117w.m106852d(locale.getCountry(), item.getArea())) {
            return true;
        }
        return false;
    }

    /* renamed from: g5 */
    public final void m65536g5() {
        C8104e.m30969l().m30978k();
        Intent intent = new Intent(this, (Class<?>) MainTabActivity.class);
        intent.setFlags(268468224);
        startActivity(intent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_set_language);
        this.f60199d = C37446k.m153820g(this);
        initView();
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
