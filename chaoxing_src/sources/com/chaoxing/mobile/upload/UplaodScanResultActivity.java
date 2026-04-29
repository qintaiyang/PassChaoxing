package com.chaoxing.mobile.upload;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.bookshelf.imports.AudioItem;
import com.chaoxing.bookshelf.imports.C6653k;
import com.chaoxing.bookshelf.imports.C6655m;
import com.chaoxing.bookshelf.imports.ImportFileInfo;
import com.chaoxing.bookshelf.imports.ScanBookResultActivity;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.upload.entity.UploadFileInfo;
import com.chaoxing.util.EpubParser;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import et.C32902c;
import java.io.File;
import p751lw.C37566a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UplaodScanResultActivity extends ScanBookResultActivity {

    /* renamed from: u */
    public static final int f83956u = 65281;

    /* renamed from: s */
    public C22717a f83957s;

    /* renamed from: t */
    public boolean f83958t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.upload.UplaodScanResultActivity$a */
    public class C22717a extends BroadcastReceiver {
        public C22717a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context arg0, Intent arg1) {
            if (arg1.getAction().equals(C37566a.f138572e)) {
                UplaodScanResultActivity.this.f83958t = true;
            }
        }
    }

    @Override // com.chaoxing.bookshelf.imports.ScanBookResultActivity
    /* renamed from: Q4 */
    public void mo24085Q4(ImportFileInfo file) {
        Book book;
        int i11 = this.f20587q;
        if (i11 != UploadFileInfo.bookType) {
            if (i11 == UploadFileInfo.audioType) {
                AudioItem audioItemM24205a = C6655m.m24205a(this, file.getAbsolutePath());
                Intent intent = new Intent(this, (Class<?>) FileUploadFormActivity.class);
                if (audioItemM24205a == null) {
                    audioItemM24205a = new AudioItem();
                    audioItemM24205a.setUrl(file.getAbsolutePath());
                    audioItemM24205a.setTitle(file.getName());
                }
                intent.putExtra("audio", audioItemM24205a);
                intent.putExtra("type", UploadFileInfo.audioType);
                startActivityForResult(intent, 65281);
                overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
                return;
            }
            return;
        }
        int iM91032t5 = m91032t5(file);
        if (iM91032t5 == 1) {
            book = m91033u5(file);
        } else if (iM91032t5 == 2) {
            book = m91034v5(file);
        } else if (iM91032t5 == 5) {
            book = m91035w5(file);
        } else if (iM91032t5 == 4) {
            book = new Book();
            book.title = file.getName();
        } else {
            book = null;
        }
        if (book != null) {
            Intent intent2 = new Intent(this, (Class<?>) FileUploadFormActivity.class);
            intent2.putExtra("title", book.title);
            intent2.putExtra(C32902c.c.f126786d, book.author);
            intent2.putExtra("path", file.getAbsolutePath());
            startActivityForResult(intent2, 65281);
            overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
        }
    }

    /* renamed from: v5 */
    public final Book m91034v5(File pdfFile) {
        Book book = new Book();
        String name = pdfFile.getName();
        book.setSsid(name.substring(0, name.toLowerCase().lastIndexOf(BookFormat.FORMAT_PDF)));
        book.setSsid(book.getSsid());
        book.setBookPath(pdfFile.getAbsolutePath());
        book.setBookType(2);
        book.setTitle(name);
        book.setCompleted(1);
        return book;
    }

    /* renamed from: w5 */
    public final Book m91035w5(File pdzxFile) {
        return new C6653k().m24185b(pdzxFile.getAbsolutePath());
    }

    /* renamed from: x5 */
    public final void m91036x5(Book book, Book epubBook) {
        book.setTitle(epubBook.title);
        book.setAuthor(epubBook.author);
        book.setSubject(epubBook.subject);
        book.setPublisher(epubBook.publisher);
        book.setPublishdate(epubBook.publishdate);
    }

    @Override // com.chaoxing.bookshelf.imports.ScanBookResultActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (this.f83958t) {
            setResult(-1);
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65281 && resultCode == -1 && data != null) {
            this.f83958t = data.getBooleanExtra("uploadFinished", false);
        }
    }

    @Override // com.chaoxing.bookshelf.imports.ScanBookResultActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f83957s = new C22717a();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(C37566a.f138572e);
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f83957s, intentFilter);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f83957s != null) {
            LocalBroadcastManager.getInstance(this).unregisterReceiver(this.f83957s);
        }
    }

    @Override // com.chaoxing.bookshelf.imports.ScanBookResultActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.bookshelf.imports.ScanBookResultActivity, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.bookshelf.imports.ScanBookResultActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.bookshelf.imports.ScanBookResultActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.bookshelf.imports.ScanBookResultActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: t5 */
    public final int m91032t5(File file) {
        String name;
        int iLastIndexOf;
        if (!file.isFile() || (iLastIndexOf = (name = file.getName()).lastIndexOf(46)) <= -1) {
            return -1;
        }
        return Book.getBookType(name.substring(iLastIndexOf));
    }

    /* renamed from: u5 */
    public final Book m91033u5(File epubFile) {
        Book bookInfo = EpubParser.getInstance(this).getBookInfo(epubFile.getAbsolutePath(), "com/chaoxing/document/Book");
        Book book = new Book();
        m91036x5(book, bookInfo);
        book.setBookType(1);
        book.setBookPath(epubFile.getAbsolutePath());
        book.setCompleted(1);
        return book;
    }
}
