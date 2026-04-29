package com.chaoxing.mobile.resource;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.document.Book;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.reader.CReader;
import com.chaoxing.router.reader.bean.CBook;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p584ft.C33161u;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BookResourceDownloadActivity extends BaseActivity implements CToolbar.InterfaceC8173c {

    /* renamed from: a */
    public CToolbar f76305a;

    /* renamed from: b */
    public BookDownloadProvider f76306b;

    /* renamed from: c */
    public C20776b f76307c;

    /* renamed from: d */
    public List<Book> f76308d = new ArrayList();

    /* renamed from: e */
    public final BookDownloadProvider.InterfaceC6846b f76309e = new C20775a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.BookResourceDownloadActivity$a */
    public class C20775a implements BookDownloadProvider.InterfaceC6846b {
        public C20775a() {
        }

        @Override // com.chaoxing.download.book.BookDownloadProvider.InterfaceC6846b
        public void onReady() {
            if (BookResourceDownloadActivity.this.f76308d == null || BookResourceDownloadActivity.this.f76308d.isEmpty()) {
                return;
            }
            Book book = (Book) BookResourceDownloadActivity.this.f76308d.remove(0);
            if (BookResourceDownloadActivity.this.f76307c == null) {
                BookResourceDownloadActivity bookResourceDownloadActivity = BookResourceDownloadActivity.this;
                bookResourceDownloadActivity.f76307c = bookResourceDownloadActivity.new C20776b(book);
            }
            BookResourceDownloadActivity.this.f76306b.m25052q(book, BookResourceDownloadActivity.this.f76307c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.BookResourceDownloadActivity$b */
    public class C20776b extends C21082b {
        public C20776b(Book book) {
            super(book);
        }

        @Override // com.chaoxing.mobile.resource.C21082b, com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: b */
        public void mo23738b(String id2) {
            super.mo23738b(id2);
            BookResourceDownloadActivity.this.finish();
        }

        @Override // com.chaoxing.mobile.resource.C21082b, com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: d */
        public void mo23739d(String id2) {
            super.mo23739d(id2);
            try {
                BookResourceDownloadActivity.m82183e5(BookResourceDownloadActivity.this, this.f77342a, new File(C39258a.m159704f(BookResourceDownloadActivity.this).getDirectory(), this.f77342a.ssid + Book.exts[this.f77342a.bookType]));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            BookResourceDownloadActivity.this.finish();
        }
    }

    /* renamed from: a5 */
    private void m82182a5() {
        C20776b c20776b;
        try {
            if (this.f76306b != null && (c20776b = this.f76307c) != null) {
                this.f76306b.m25054s(String.valueOf(c20776b.f77342a.ssid));
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        finish();
    }

    /* renamed from: e5 */
    public static void m82183e5(Activity activity, Book book, File file) {
        int i11 = book.bookType;
        if (i11 < 6 || i11 > 11) {
            CBook cBookM134733n = C33161u.m134733n(activity, book, file);
            if (cBookM134733n != null) {
                CReader.openBook(activity, cBookM134733n);
                return;
            }
            return;
        }
        String strM134717F = C33161u.m134717F(i11);
        if (C26117w.m106865q(strM134717F)) {
            return;
        }
        C33161u.m134728Q(activity, file, strM134717F);
    }

    /* renamed from: g5 */
    public static void m82184g5(Context context, Book book) {
        Intent intent = new Intent(context, (Class<?>) BookResourceDownloadActivity.class);
        intent.putExtra(C6606a.f20459a, book);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: b5 */
    public final void m82185b5(Book book) {
        BookDownloadProvider bookDownloadProvider = new BookDownloadProvider();
        this.f76306b = bookDownloadProvider;
        bookDownloadProvider.m25060y(this, this.f76309e);
        this.f76306b.m25063c(this);
        if (!this.f76306b.m25064f()) {
            this.f76308d.clear();
            this.f76308d.add(book);
        } else {
            if (this.f76307c == null) {
                this.f76307c = new C20776b(book);
            }
            this.f76306b.m25052q(book, this.f76307c);
        }
    }

    /* renamed from: c5 */
    public final void m82186c5(Book book) {
        findViewById(C8207R.id.view_loading);
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f76305a = cToolbar;
        cToolbar.setOnActionClickListener(this);
        this.f76305a.setTitle(book.getTitle());
    }

    /* renamed from: f5 */
    public final void m82187f5() {
        C20776b c20776b;
        try {
            if (this.f76306b == null || (c20776b = this.f76307c) == null) {
                return;
            }
            this.f76306b.m25059x(String.valueOf(c20776b.f77342a.ssid), this.f76307c);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar cToolbar, View view) {
        if (view == cToolbar.getLeftAction()) {
            finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m82182a5();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_cxbook_resource_download);
        Book book = (Book) getIntent().getSerializableExtra(C6606a.f20459a);
        if (book == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            m82186c5(book);
            m82185b5(book);
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        m82187f5();
        BookDownloadProvider bookDownloadProvider = this.f76306b;
        if (bookDownloadProvider != null) {
            bookDownloadProvider.mo25042d();
        }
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
}
