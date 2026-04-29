package com.chaoxing.mobile.upload;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.imports.AudioItem;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.upload.entity.UploadFileInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import et.C32900a;
import et.C32902c;
import ie.C33960f;
import p751lw.C37567b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FileUploadFormActivity extends DefaultActivity implements View.OnClickListener {

    /* renamed from: c */
    public Button f83937c;

    /* renamed from: d */
    public Button f83938d;

    /* renamed from: e */
    public TextView f83939e;

    /* renamed from: f */
    public EditText f83940f;

    /* renamed from: g */
    public EditText f83941g;

    /* renamed from: h */
    public EditText f83942h;

    /* renamed from: i */
    public EditText f83943i;

    /* renamed from: j */
    public LinearLayout f83944j;

    /* renamed from: k */
    public LinearLayout f83945k;

    /* renamed from: l */
    public LinearLayout f83946l;

    /* renamed from: m */
    public LinearLayout f83947m;

    /* renamed from: n */
    public String f83948n;

    /* renamed from: o */
    public String f83949o;

    /* renamed from: p */
    public GestureRelativeLayout f83950p;

    /* renamed from: q */
    public GestureDetector f83951q;

    /* renamed from: s */
    public C37567b f83953s;

    /* renamed from: t */
    public boolean f83954t;

    /* renamed from: a */
    public TextView f83935a = null;

    /* renamed from: b */
    public ImageView f83936b = null;

    /* renamed from: r */
    public Context f83952r = this;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.upload.FileUploadFormActivity$a */
    public class C22716a extends GestureDetectorOnGestureListenerC26105k {
        public C22716a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            FileUploadFormActivity.this.finish();
            FileUploadFormActivity.this.overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
        }
    }

    /* renamed from: T4 */
    private void m91029T4() {
        this.f83936b = (ImageView) findViewById(C8207R.id.btnBack);
        this.f83938d = (Button) findViewById(C8207R.id.btnCance);
        this.f83937c = (Button) findViewById(C8207R.id.btnStartUpload);
        TextView textView = (TextView) findViewById(C8207R.id.title);
        this.f83935a = textView;
        textView.setText(C25727R.string.book_upload);
        this.f83939e = (TextView) findViewById(C8207R.id.tvName);
        this.f83940f = (EditText) findViewById(C8207R.id.editFileTitle);
        this.f83941g = (EditText) findViewById(C8207R.id.editAutor);
        this.f83943i = (EditText) findViewById(C8207R.id.editSummary);
        this.f83942h = (EditText) findViewById(C8207R.id.editSource);
        this.f83944j = (LinearLayout) findViewById(C8207R.id.llName);
        this.f83945k = (LinearLayout) findViewById(C8207R.id.llAutor);
        this.f83946l = (LinearLayout) findViewById(C8207R.id.llSource);
        this.f83947m = (LinearLayout) findViewById(C8207R.id.llSummary);
        this.f83936b.setOnClickListener(this);
        this.f83938d.setOnClickListener(this);
        this.f83937c.setOnClickListener(this);
        this.f83950p = (GestureRelativeLayout) findViewById(C8207R.id.libContentConter);
        GestureDetector gestureDetector = new GestureDetector(this, new C22716a(this));
        this.f83951q = gestureDetector;
        this.f83950p.setGestureDetector(gestureDetector);
    }

    @Override // android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putExtra("uploadFinished", this.f83954t);
        setResult(-1, intent);
        super.finish();
        overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f83953s.mo25042d();
        super.onDestroy();
    }

    private void initData() {
        if (getIntent().getIntExtra("type", UploadFileInfo.bookType) == UploadFileInfo.bookType) {
            String stringExtra = getIntent().getStringExtra("title");
            String stringExtra2 = getIntent().getStringExtra(C32902c.c.f126786d);
            this.f83940f.setText(stringExtra);
            this.f83941g.setText(stringExtra2);
            this.f83948n = getIntent().getStringExtra("path");
            return;
        }
        this.f83935a.setText(C25727R.string.audio_upload);
        this.f83939e.setText(C25727R.string.filename);
        AudioItem audioItem = (AudioItem) getIntent().getSerializableExtra("audio");
        if (audioItem != null) {
            if (audioItem.getTitle() != null) {
                this.f83940f.setText(audioItem.getTitle());
            }
            if (audioItem.getArrtist() != null) {
                this.f83941g.setText(audioItem.getArrtist());
            }
            this.f83948n = audioItem.getUrl();
        }
    }

    /* renamed from: Q4 */
    public final void m91030Q4() {
        int intExtra = getIntent().getIntExtra("type", UploadFileInfo.bookType);
        if (this.f83940f.getText().toString().trim().equals("")) {
            if (intExtra == UploadFileInfo.bookType) {
                C6518a.m23605j(this.f83952r, C8207R.string.please_input_book_title).m23623s();
                return;
            } else {
                C6518a.m23605j(this.f83952r, C8207R.string.please_input_audio_title).m23623s();
                return;
            }
        }
        String string = this.f83940f.getText().toString();
        String string2 = this.f83941g.getText().toString();
        this.f83942h.getText().toString();
        String string3 = this.f83943i.getText().toString();
        if (this.f83953s != null) {
            UploadFileInfo uploadFileInfo = new UploadFileInfo();
            uploadFileInfo.setUploadUrl(C8510b0.f27860B);
            uploadFileInfo.setTitle(string);
            uploadFileInfo.setAutor(string2);
            uploadFileInfo.setAbstracts(string3);
            uploadFileInfo.setFileType(intExtra);
            uploadFileInfo.setLocalPath(this.f83948n);
            String strValueOf = String.valueOf(Math.abs(this.f83948n.hashCode()));
            this.f83949o = strValueOf;
            uploadFileInfo.setUpid(strValueOf);
            this.f83953s.m154467h(C32900a.m133727h(this.f83952r), uploadFileInfo, null);
            Intent intent = new Intent(this.f83952r, (Class<?>) FileUploadDetailActivity.class);
            intent.putExtra("type", intExtra);
            ((Activity) this.f83952r).startActivityForResult(intent, 65281);
            overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65281 && resultCode == -1) {
            if (data != null) {
                this.f83954t = data.getBooleanExtra("uploadFinished", false);
            }
            finish();
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View arg0) {
        NBSActionInstrumentation.onClickEventEnter(arg0);
        int id2 = arg0.getId();
        if (id2 == C8207R.id.btnBack) {
            finish();
            overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
        } else if (id2 == C8207R.id.btnCance) {
            finish();
        } else if (id2 == C8207R.id.btnStartUpload) {
            if (!C33960f.m137136l(this.f83952r)) {
                C6518a.m23605j(this.f83952r, C25727R.string.no_network).m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m91030Q4();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.book_upload_info);
        m91029T4();
        initData();
        C37567b c37567b = new C37567b();
        this.f83953s = c37567b;
        c37567b.m25063c(this.f83952r);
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

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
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
