package com.fanzhou.bookstore.p292ui;

import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.core.DefaultFragmentActivity;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.OpdsLibraryInfo;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import sv.C40097a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SearchOpdsResultActivity extends DefaultFragmentActivity implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f98734a;

    /* renamed from: b */
    public TextView f98735b;

    /* renamed from: c */
    public GestureRelativeLayout f98736c;

    /* renamed from: d */
    public GestureDetector f98737d;

    /* renamed from: e */
    public FragmentManager f98738e;

    /* renamed from: f */
    public BookListFragment f98739f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.SearchOpdsResultActivity$a */
    public class C25796a extends GestureDetectorOnGestureListenerC26105k {
        public C25796a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            SearchOpdsResultActivity.this.finish();
        }
    }

    /* renamed from: Q4 */
    private void m105336Q4() {
        this.f98735b = (TextView) findViewById(C25727R.id.title);
        ImageView imageView = (ImageView) findViewById(C25727R.id.btnBack);
        this.f98734a = imageView;
        imageView.setOnClickListener(this);
        this.f98736c = (GestureRelativeLayout) findViewById(C25727R.id.libContentConter);
        GestureDetector gestureDetector = new GestureDetector(this, new C25796a(this));
        this.f98737d = gestureDetector;
        this.f98736c.setGestureDetector(gestureDetector);
    }

    /* renamed from: T4 */
    private void m105337T4() {
        boolean z11;
        OpdsLibraryInfo opdsLibraryInfo = (OpdsLibraryInfo) getIntent().getParcelableExtra("lib");
        String stringExtra = getIntent().getStringExtra("keyWord");
        int intExtra = getIntent().getIntExtra("seriesId", -1);
        if (opdsLibraryInfo != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            this.f98735b.setText(opdsLibraryInfo.getTitle());
        } else {
            this.f98735b.setText(getIntent().getStringExtra("title"));
        }
        this.f98738e = getSupportFragmentManager();
        this.f98739f = new BookListFragment();
        Bundle bundle = new Bundle();
        bundle.putString(C40097a.c.f146145g, getIntent().getStringExtra("searchPath"));
        bundle.putBoolean("isSearch", z11);
        if (stringExtra != null) {
            bundle.putString("keyWord", stringExtra);
        }
        if (intExtra > -1) {
            bundle.putInt("seriesId", intExtra);
        }
        this.f98739f.setArguments(bundle);
        this.f98738e.beginTransaction().add(C25727R.id.nFragContainer, this.f98739f).commit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C25727R.id.btnBack) {
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_book_store_search);
        m105336Q4();
        m105337T4();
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
