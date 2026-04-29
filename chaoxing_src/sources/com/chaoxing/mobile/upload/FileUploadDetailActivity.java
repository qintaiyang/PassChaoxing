package com.chaoxing.mobile.upload;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.upload.C22721c;
import com.chaoxing.upload.entity.UploadFileInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import et.C32900a;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p751lw.C37567b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FileUploadDetailActivity extends DefaultActivity implements View.OnClickListener, C22721c.a {

    /* renamed from: c */
    public ListView f83917c;

    /* renamed from: d */
    public View f83918d;

    /* renamed from: e */
    public TextView f83919e;

    /* renamed from: f */
    public TextView f83920f;

    /* renamed from: g */
    public ImageView f83921g;

    /* renamed from: h */
    public C32900a f83922h;

    /* renamed from: i */
    public List<UploadFileInfo> f83923i;

    /* renamed from: j */
    public C22719a f83924j;

    /* renamed from: l */
    public GestureRelativeLayout f83926l;

    /* renamed from: m */
    public GestureDetector f83927m;

    /* renamed from: o */
    public C37567b f83929o;

    /* renamed from: p */
    public boolean f83930p;

    /* renamed from: q */
    public int f83931q;

    /* renamed from: a */
    public TextView f83915a = null;

    /* renamed from: b */
    public ImageView f83916b = null;

    /* renamed from: k */
    public C22715b f83925k = new C22715b();

    /* renamed from: n */
    public Context f83928n = this;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.upload.FileUploadDetailActivity$a */
    public class C22714a extends GestureDetectorOnGestureListenerC26105k {
        public C22714a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            FileUploadDetailActivity.this.finish();
            FileUploadDetailActivity.this.overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.upload.FileUploadDetailActivity$b */
    public class C22715b implements C22721c.a {

        /* renamed from: a */
        public List<C22721c.b> f83933a = Collections.synchronizedList(new LinkedList());

        public C22715b() {
        }

        @Override // com.chaoxing.mobile.upload.C22721c.a
        /* renamed from: D1 */
        public void mo91021D1(C22721c.b l11) {
            this.f83933a.add(l11);
        }

        @Override // com.chaoxing.mobile.upload.C22721c.a
        /* renamed from: E1 */
        public void mo91022E1(UploadFileInfo uploadFileInfo) {
            throw new UnsupportedOperationException();
        }

        @Override // com.chaoxing.mobile.upload.C22721c.a
        /* renamed from: Q3 */
        public void mo91023Q3(UploadFileInfo uploadFileInfo) {
            throw new UnsupportedOperationException();
        }

        @Override // com.chaoxing.mobile.upload.C22721c.a
        /* renamed from: Y3 */
        public void mo91025Y3(UploadFileInfo uploadFileInfo) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: a */
        public void m91027a() {
            Iterator<C22721c.b> it = this.f83933a.iterator();
            while (it.hasNext()) {
                it.next().mo91044a();
            }
        }

        /* renamed from: b */
        public void m91028b() {
            Iterator<C22721c.b> it = this.f83933a.iterator();
            while (it.hasNext()) {
                it.next().mo91045c();
            }
        }

        @Override // com.chaoxing.mobile.upload.C22721c.a
        /* renamed from: t1 */
        public void mo91026t1(C22721c.b l11) {
            this.f83933a.remove(l11);
        }
    }

    /* renamed from: T4 */
    private void m91020T4() {
        this.f83916b = (ImageView) findViewById(C8207R.id.btnBack);
        this.f83915a = (TextView) findViewById(C8207R.id.title);
        TextView textView = (TextView) findViewById(C8207R.id.tvText);
        this.f83919e = textView;
        textView.setText(C25727R.string.no_uploading);
        TextView textView2 = (TextView) findViewById(C8207R.id.tvTips);
        this.f83920f = textView2;
        textView2.setText("");
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_item);
        this.f83921g = imageView;
        imageView.setVisibility(4);
        this.f83916b.setOnClickListener(this);
        this.f83917c = (ListView) findViewById(C8207R.id.lvUpload);
        this.f83918d = findViewById(C8207R.id.view_no_content);
        this.f83926l = (GestureRelativeLayout) findViewById(C8207R.id.libContentConter);
        GestureDetector gestureDetector = new GestureDetector(this, new C22714a(this));
        this.f83927m = gestureDetector;
        this.f83926l.setGestureDetector(gestureDetector);
    }

    @Override // com.chaoxing.mobile.upload.C22721c.a
    /* renamed from: D1 */
    public void mo91021D1(C22721c.b l11) {
        this.f83925k.mo91021D1(l11);
    }

    @Override // com.chaoxing.mobile.upload.C22721c.a
    /* renamed from: E1 */
    public void mo91022E1(UploadFileInfo uploadFileInfo) {
        this.f83923i.remove(uploadFileInfo);
        this.f83924j.notifyDataSetChanged();
        if (this.f83922h.m133733f(this.f83931q).size() == 0) {
            m91024Q4();
        }
    }

    @Override // com.chaoxing.mobile.upload.C22721c.a
    /* renamed from: Q3 */
    public void mo91023Q3(UploadFileInfo uploadFileInfo) {
        this.f83923i.remove(uploadFileInfo);
        this.f83924j.notifyDataSetChanged();
        this.f83930p = true;
        if (this.f83922h.m133733f(this.f83931q).size() == 0) {
            m91024Q4();
        }
    }

    /* renamed from: Q4 */
    public final void m91024Q4() {
        Intent intent = new Intent();
        intent.putExtra("uploadFinished", this.f83930p);
        setResult(-1, intent);
        finish();
        overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
    }

    @Override // com.chaoxing.mobile.upload.C22721c.a
    /* renamed from: Y3 */
    public void mo91025Y3(UploadFileInfo uploadFileInfo) {
        this.f83929o.m154468i(uploadFileInfo.getUpid());
        this.f83922h.m133729b(uploadFileInfo.getUpid());
        if (this.f83922h.m133733f(this.f83931q).size() == 0) {
            m91024Q4();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f83929o.mo25042d();
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.upload.C22721c.a
    /* renamed from: t1 */
    public void mo91026t1(C22721c.b l11) {
        this.f83925k.mo91026t1(l11);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m91024Q4();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View arg0) {
        NBSActionInstrumentation.onClickEventEnter(arg0);
        if (arg0.getId() == C8207R.id.btnBack) {
            m91024Q4();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.book_upload_detail);
        m91020T4();
        int intExtra = getIntent().getIntExtra("type", UploadFileInfo.bookType);
        this.f83931q = intExtra;
        if (intExtra == UploadFileInfo.bookType) {
            this.f83915a.setText(C25727R.string.upload_detail);
        } else {
            this.f83915a.setText(C25727R.string.upload_audio_detail);
        }
        this.f83930p = false;
        C37567b c37567b = new C37567b();
        this.f83929o = c37567b;
        c37567b.m25063c(this.f83928n);
        C32900a c32900aM133727h = C32900a.m133727h(this.f83928n);
        this.f83922h = c32900aM133727h;
        this.f83923i = c32900aM133727h.m133733f(this.f83931q);
        C22719a c22719a = new C22719a(this.f83928n);
        this.f83924j = c22719a;
        c22719a.m91055e(this);
        this.f83924j.m91054d(this.f83923i);
        this.f83917c.setAdapter((ListAdapter) this.f83924j);
        if (this.f83923i.size() == 0) {
            this.f83918d.setVisibility(0);
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f83925k.m91027a();
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        this.f83925k.m91028b();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
