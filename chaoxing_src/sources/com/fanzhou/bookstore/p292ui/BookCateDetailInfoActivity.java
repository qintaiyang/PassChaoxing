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
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import p932rv.C39619a;
import sv.C40097a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookCateDetailInfoActivity extends DefaultFragmentActivity implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f98438a;

    /* renamed from: b */
    public TextView f98439b;

    /* renamed from: c */
    public GestureRelativeLayout f98440c;

    /* renamed from: d */
    public GestureDetector f98441d;

    /* renamed from: e */
    public FragmentManager f98442e;

    /* renamed from: f */
    public BookListFragment f98443f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.BookCateDetailInfoActivity$a */
    public class C25734a extends GestureDetectorOnGestureListenerC26105k {
        public C25734a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            BookCateDetailInfoActivity.this.finish();
        }
    }

    /* renamed from: T4 */
    private void m105136T4() {
        this.f98438a.setOnClickListener(this);
        this.f98440c = (GestureRelativeLayout) findViewById(C25727R.id.libContentConter);
        GestureDetector gestureDetector = new GestureDetector(this, new C25734a(this));
        this.f98441d = gestureDetector;
        this.f98440c.setGestureDetector(gestureDetector);
    }

    /* renamed from: U4 */
    private void m105137U4() {
        this.f98439b = (TextView) findViewById(C25727R.id.title);
        this.f98438a = (ImageView) findViewById(C25727R.id.btnBack);
    }

    /* renamed from: Q4 */
    public final void m105138Q4() throws UnsupportedEncodingException {
        String stringExtra = getIntent().getStringExtra("cataName");
        int intExtra = getIntent().getIntExtra("bookType", 1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format(C39619a.f143821e, "" + intExtra));
        sb2.append(C39619a.f143822f);
        String string = sb2.toString();
        this.f98439b.setText(stringExtra);
        this.f98442e = getSupportFragmentManager();
        this.f98443f = new BookListFragment();
        Bundle bundle = new Bundle();
        bundle.putString(C40097a.c.f146145g, string);
        bundle.putBoolean("isSearch", false);
        try {
            stringExtra = URLEncoder.encode(stringExtra, "utf-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        bundle.putString("keyWord", stringExtra);
        this.f98443f.setArguments(bundle);
        this.f98442e.beginTransaction().add(C25727R.id.nFrangentContainer, this.f98443f).commit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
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
    public void onCreate(Bundle savedInstanceState) throws UnsupportedEncodingException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.category_book_detail);
        m105137U4();
        m105136T4();
        m105138Q4();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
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
