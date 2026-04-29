package com.fanzhou.bookstore.p292ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.upload.entity.UploadFileInfo;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.AbstractC25732a;
import com.fanzhou.bookstore.document.BookInfo;
import com.fanzhou.bookstore.document.C25733b;
import com.fanzhou.bookstore.document.SeriesBookInfo;
import com.fanzhou.bookstore.p292ui.HotBookFragment;
import com.fanzhou.bookstore.p292ui.OpdsLibraryFragment;
import com.fanzhou.bookstore.p292ui.RecommentBookFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p932rv.C39619a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookStoreActivity extends DefaultFragmentActivity implements View.OnClickListener, HotBookFragment.InterfaceC25748d, RecommentBookFragment.InterfaceC25795c, OpdsLibraryFragment.InterfaceC25769i {

    /* renamed from: j */
    public static final int f98485j = 992;

    /* renamed from: c */
    public ImageView f98488c;

    /* renamed from: e */
    public View f98490e;

    /* renamed from: f */
    public TextView f98491f;

    /* renamed from: g */
    public boolean f98492g;

    /* renamed from: h */
    public boolean f98493h;

    /* renamed from: i */
    public OpdsLibraryFragment f98494i;

    /* renamed from: a */
    public TextView f98486a = null;

    /* renamed from: b */
    public ImageView f98487b = null;

    /* renamed from: d */
    public Context f98489d = this;

    @Override // com.fanzhou.bookstore.p292ui.RecommentBookFragment.InterfaceC25795c
    /* renamed from: T */
    public void mo105174T() {
        this.f98493h = true;
        if (this.f98492g) {
            this.f98490e.setVisibility(8);
        }
    }

    @Override // com.fanzhou.bookstore.p292ui.HotBookFragment.InterfaceC25748d
    /* renamed from: v3 */
    public void mo105181v3() {
        this.f98492g = true;
        if (this.f98493h) {
            this.f98490e.setVisibility(8);
        }
    }

    /* renamed from: b5 */
    private void m105171b5() {
        this.f98487b = (ImageView) findViewById(C25727R.id.btnBack);
        this.f98488c = (ImageView) findViewById(C25727R.id.btnUpload);
        TextView textView = (TextView) findViewById(C25727R.id.title);
        this.f98486a = textView;
        textView.setText(C25727R.string.shucheng);
        this.f98488c.setVisibility(0);
        this.f98487b.setOnClickListener(this);
        this.f98488c.setOnClickListener(this);
        this.f98490e = findViewById(C25727R.id.pbContentWait);
        TextView textView2 = (TextView) findViewById(C25727R.id.tvLoading);
        this.f98491f = textView2;
        textView2.setText(C25727R.string.loading_data_please_wait);
    }

    /* renamed from: Q4 */
    public void m105173Q4(AbstractC25732a bookInfo) {
        if (bookInfo == null) {
            return;
        }
        if (bookInfo instanceof BookInfo) {
            m105175T4((BookInfo) bookInfo);
        } else if (bookInfo instanceof SeriesBookInfo) {
            m105176U4((SeriesBookInfo) bookInfo);
        }
    }

    /* renamed from: T4 */
    public final void m105175T4(BookInfo bookInfo) {
        Intent intent = new Intent(this.f98489d, (Class<?>) OpdsBookDetailActivity.class);
        intent.putExtra("type", 4);
        intent.putExtra(OpdsBookDetailActivity.f98530e, bookInfo);
        startActivity(intent);
    }

    /* renamed from: U4 */
    public final void m105176U4(SeriesBookInfo seriesBookInfo) {
        Intent intent = new Intent(this.f98489d, (Class<?>) SearchOpdsResultActivity.class);
        intent.putExtra("searchPath", C39619a.f143825i);
        intent.putExtra("title", seriesBookInfo.getTitle());
        intent.putExtra("seriesId", seriesBookInfo.f98432id);
        startActivity(intent);
    }

    @Override // com.fanzhou.bookstore.p292ui.HotBookFragment.InterfaceC25748d
    /* renamed from: c1 */
    public void mo105179c1(C25733b hotBookInfo) {
        if (hotBookInfo != null) {
            Intent intent = new Intent(this.f98489d, (Class<?>) SearchOpdsResultActivity.class);
            intent.putExtra("searchPath", C39619a.f143826j);
            intent.putExtra("title", hotBookInfo.f98434b);
            intent.putExtra("seriesId", hotBookInfo.f98435c);
            startActivity(intent);
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OpdsLibraryFragment opdsLibraryFragment = this.f98494i;
        if (opdsLibraryFragment != null && opdsLibraryFragment.mo24544i9()) {
            this.f98494i.mo24536n9();
        } else {
            super.onBackPressed();
            finish();
        }
    }

    @Override // com.fanzhou.bookstore.p292ui.OpdsLibraryFragment.InterfaceC25769i
    /* renamed from: s2 */
    public void mo105180s2(boolean show, String msg) {
        if (!show) {
            this.f98490e.setVisibility(8);
            return;
        }
        this.f98491f.setText(msg);
        this.f98490e.setVisibility(0);
        this.f98490e.bringToFront();
    }

    /* renamed from: W4 */
    private void m105170W4() {
        getSupportFragmentManager().beginTransaction().add(C25727R.id.fragment_recoment, RecommentBookFragment.m105334x9()).commit();
    }

    @Override // com.fanzhou.bookstore.p292ui.HotBookFragment.InterfaceC25748d
    /* renamed from: Q0 */
    public void mo105172Q0(AbstractC25732a bookInfo) {
        m105173Q4(bookInfo);
    }

    /* renamed from: X4 */
    public final void m105177X4() {
        getSupportFragmentManager().beginTransaction().add(C25727R.id.fragment_bookList, HotBookFragment.m105191B9()).commit();
    }

    /* renamed from: a5 */
    public final void m105178a5() {
        this.f98494i = OpdsLibraryFragment.m105248J9();
        getSupportFragmentManager().beginTransaction().add(C25727R.id.fragment_opdsLibrary, this.f98494i).commit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.btnBack) {
            finish();
        } else if (id2 == C25727R.id.btnUpload && !C6660m.m24253m().m24265c(this, 992)) {
            Intent intent = new Intent();
            intent.putExtra("uploadType", UploadFileInfo.bookType);
            C6660m.m24253m().m24256C(this, intent);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_book_store);
        m105171b5();
        this.f98492g = false;
        this.f98493h = false;
        m105170W4();
        m105177X4();
        m105178a5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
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

    @Override // com.fanzhou.bookstore.p292ui.RecommentBookFragment.InterfaceC25795c
    /* renamed from: w1 */
    public void mo105182w1(AbstractC25732a bookInfo) {
        m105173Q4(bookInfo);
    }
}
