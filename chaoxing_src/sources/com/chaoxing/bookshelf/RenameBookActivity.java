package com.chaoxing.bookshelf;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.Nullable;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.document.Book;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RenameBookActivity extends BaseActivity {

    /* renamed from: j */
    public static final String f20441j = "bookId";

    /* renamed from: a */
    public CToolbar f20442a;

    /* renamed from: b */
    public EditText f20443b;

    /* renamed from: c */
    public View f20444c;

    /* renamed from: d */
    public String f20445d;

    /* renamed from: e */
    public Book f20446e;

    /* renamed from: f */
    public InterfaceC6831d f20447f;

    /* renamed from: g */
    public CToolbar.InterfaceC8173c f20448g = new C6599a();

    /* renamed from: h */
    public View.OnClickListener f20449h = new ViewOnClickListenerC6600b();

    /* renamed from: i */
    public TextWatcher f20450i = new C6601c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.RenameBookActivity$a */
    public class C6599a implements CToolbar.InterfaceC8173c {
        public C6599a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == toolbar.getLeftAction()) {
                RenameBookActivity.this.onBackPressed();
            } else if (actionView == toolbar.getRightAction()) {
                RenameBookActivity.this.m24009g5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.RenameBookActivity$b */
    public class ViewOnClickListenerC6600b implements View.OnClickListener {
        public ViewOnClickListenerC6600b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RenameBookActivity.this.f20443b.setText((CharSequence) null);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.RenameBookActivity$c */
    public class C6601c implements TextWatcher {
        public C6601c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            RenameBookActivity.this.m24011i5();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.RenameBookActivity$d */
    public class C6602d implements InterfaceC40499d<Book> {
        public C6602d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Book book) {
            if (book == null) {
                RenameBookActivity.this.finish();
            } else {
                RenameBookActivity.this.f20446e = book;
                RenameBookActivity.this.m24010h5();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            RenameBookActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.RenameBookActivity$e */
    public class C6603e implements InterfaceC40498c<Book> {
        public C6603e() {
        }

        /* renamed from: a */
        public Book m24013a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Book book = RenameBookActivity.this.f20447f.getBook(RenameBookActivity.this.f20445d);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return book;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Book doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Book bookM24013a = m24013a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bookM24013a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.RenameBookActivity$f */
    public class C6604f implements InterfaceC40499d<Boolean> {
        public C6604f() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean result) {
            if (result == Boolean.TRUE) {
                RenameBookActivity.this.setResult(-1);
                RenameBookActivity.this.finish();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.RenameBookActivity$g */
    public class C6605g implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f20457a;

        public C6605g(final String val$name) {
            this.f20457a = val$name;
        }

        /* renamed from: a */
        public Boolean m24015a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolValueOf = Boolean.valueOf(RenameBookActivity.this.f20447f.updateBookName(RenameBookActivity.this.f20446e.ssid, this.f20457a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM24015a = m24015a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM24015a;
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C25727R.id.toolbar);
        this.f20442a = cToolbar;
        cToolbar.setTitle(C25727R.string.common_rename);
        this.f20442a.getRightAction().setText(C25727R.string.save);
        this.f20442a.getRightAction().setVisibility(0);
        this.f20442a.setOnActionClickListener(this.f20448g);
        EditText editText = (EditText) findViewById(C25727R.id.et_name);
        this.f20443b = editText;
        editText.addTextChangedListener(this.f20450i);
        View viewFindViewById = findViewById(C25727R.id.clear_view);
        this.f20444c = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f20449h);
    }

    /* renamed from: g5 */
    public final void m24009g5() {
        C40496a.m164887c().mo31222a(new C6605g(this.f20443b.getText().toString().trim())).mo31204a(this, new C6604f());
    }

    /* renamed from: h5 */
    public final void m24010h5() {
        if (this.f20443b.getText().length() == 0) {
            this.f20443b.setText(this.f20446e.getTitle());
        }
    }

    /* renamed from: i5 */
    public final void m24011i5() {
        ActionView rightAction = this.f20442a.getRightAction();
        if ((this.f20446e == null || this.f20443b.getText().toString().trim().length() <= 0) ? false : !r1.equals(this.f20446e.getTitle())) {
            rightAction.setTextColor(-16737793);
            rightAction.setEnabled(true);
        } else {
            rightAction.setTextColor(-6710887);
            rightAction.setEnabled(false);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f5 */
    public final void m24008f5() {
        C40496a.m164887c().mo31222a(new C6603e()).mo31204a(this, new C6602d());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_rename_book);
        String stringExtra = getIntent().getStringExtra(f20441j);
        this.f20445d = stringExtra;
        if (C33960f.m137127c(stringExtra)) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        this.f20447f = new SqliteBookDao(this);
        initView();
        m24011i5();
        m24008f5();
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
