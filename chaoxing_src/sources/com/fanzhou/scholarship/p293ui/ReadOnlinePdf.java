package com.fanzhou.scholarship.p293ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.router.reader.bean.CBook;
import com.chaoxing.router.reader.services.IReaderService;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import p1100xv.C41488a;
import p1161zl.C41948a;
import p878q9.C39258a;
import p895qr.C39317a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ReadOnlinePdf extends DefaultActivity {

    /* renamed from: e */
    public static final String f99459e = "deleteAfterRead";

    /* renamed from: f */
    public static final int f99460f = 0;

    /* renamed from: g */
    public static final int f99461g = 1;

    /* renamed from: a */
    public String f99462a;

    /* renamed from: b */
    public C25972b f99463b;

    /* renamed from: c */
    public String f99464c;

    /* renamed from: d */
    public Handler f99465d = new HandlerC25971a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.ReadOnlinePdf$a */
    public class HandlerC25971a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25971a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 == 1) {
                    Object obj = msg.obj;
                    if (obj != null) {
                        C6518a.m23606k(ReadOnlinePdf.this, (String) obj).m23623s();
                    } else {
                        C6518a.m23606k(ReadOnlinePdf.this, "获取文件失败").m23623s();
                    }
                    ReadOnlinePdf.this.finish();
                }
            } else {
                ReadOnlinePdf.this.m106070U4((String) msg.obj);
                ReadOnlinePdf.this.finish();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.ReadOnlinePdf$b */
    public class C25972b extends Thread {
        private String fileName;
        private String url;
        private boolean finished = false;
        private boolean done = false;

        public void finish() {
            this.finished = true;
        }

        public C25972b(String url, String fileName) {
            this.url = url;
            this.fileName = fileName;
        }

        /* JADX WARN: Removed duplicated region for block: B:64:0x0151 A[Catch: Exception -> 0x013f, IOException -> 0x015b, PHI: r5
  0x0151: PHI (r5v7 java.io.FileInputStream) = (r5v6 java.io.FileInputStream), (r5v8 java.io.FileInputStream) binds: [B:63:0x014f, B:67:0x0158] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #8 {IOException -> 0x015b, blocks: (B:50:0x013b, B:64:0x0151), top: B:92:0x013b, outer: #0 }] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            FileInputStream fileInputStream;
            if (this.fileName == null) {
                String strM167905e = C41488a.m167905e(this.url, C41948a.c.f152355i, "");
                if (strM167905e == null || strM167905e.equals("")) {
                    this.fileName = C26104j.m106658d(this.url) + BookFormat.FORMAT_PDF;
                } else {
                    this.fileName = strM167905e + BookFormat.FORMAT_PDF;
                }
            }
            File file = new File(ReadOnlinePdf.this.f99462a, this.fileName);
            if (file.exists()) {
                ReadOnlinePdf.this.f99465d.obtainMessage(0, file.getAbsolutePath()).sendToTarget();
                return;
            }
            File file2 = new File(ReadOnlinePdf.this.f99462a, C26104j.m106658d(this.url) + ".temp");
            if (!file2.exists()) {
                try {
                    file2.createNewFile();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
            while (!this.finished && !this.done) {
                try {
                    long jM106668a = C26107m.m106668a(this.url, file2);
                    C6335d.m22919d().mo22910v("wsg", "downloadSize == " + jM106668a);
                    if (jM106668a <= 0) {
                        this.done = true;
                        if (this.finished) {
                            return;
                        }
                        ReadOnlinePdf.this.f99465d.obtainMessage(1).sendToTarget();
                        return;
                    }
                    this.done = true;
                    byte[] bArr = new byte[(int) file2.length()];
                    FileInputStream fileInputStream2 = null;
                    FileInputStream fileInputStream3 = null;
                    fileInputStream2 = null;
                    try {
                        try {
                            fileInputStream = new FileInputStream(file2);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (FileNotFoundException e12) {
                        e = e12;
                    } catch (IOException e13) {
                        e = e13;
                    }
                    try {
                        fileInputStream.read(bArr);
                        String str = new String(bArr);
                        if (str.startsWith("%PDF") || str.startsWith("%pdf")) {
                            file2.renameTo(file);
                            if (!this.finished) {
                                ReadOnlinePdf.this.f99465d.obtainMessage(0, file.getAbsolutePath()).sendToTarget();
                            }
                        } else if (!this.finished) {
                            ReadOnlinePdf.this.f99465d.obtainMessage(1, str.contains("暂不提供全文") ? ReadOnlinePdf.this.getString(C25727R.string.no_online_resource_try_transmit) : null).sendToTarget();
                        }
                        try {
                            fileInputStream.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    } catch (FileNotFoundException e15) {
                        e = e15;
                        fileInputStream2 = fileInputStream;
                        e.printStackTrace();
                        if (fileInputStream2 != null) {
                            fileInputStream2.close();
                        }
                        file2.delete();
                    } catch (IOException e16) {
                        e = e16;
                        fileInputStream2 = fileInputStream;
                        e.printStackTrace();
                        if (fileInputStream2 != null) {
                        }
                        file2.delete();
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream3 = fileInputStream;
                        if (fileInputStream3 != null) {
                            try {
                                fileInputStream3.close();
                            } catch (IOException e17) {
                                e17.printStackTrace();
                            }
                        }
                        file2.delete();
                        throw th;
                    }
                    file2.delete();
                } catch (Exception e18) {
                    e18.printStackTrace();
                    ReadOnlinePdf.this.f99465d.obtainMessage(1).sendToTarget();
                    return;
                }
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C25972b c25972b = this.f99463b;
        if (c25972b != null) {
            c25972b.finish();
        }
        super.onDestroy();
    }

    /* renamed from: U4 */
    public void m106070U4(String path) {
        boolean booleanExtra = getIntent().getBooleanExtra(f99459e, false);
        IReaderService iReaderService = (IReaderService) C39317a.m160032a(IReaderService.class);
        if (iReaderService != null) {
            CBook cBook = new CBook();
            cBook.setTitle(this.f99464c);
            cBook.setFormat(BookFormat.pdf());
            cBook.setPath(path);
            cBook.setDeleteAfterRead(booleanExtra);
            iReaderService.startPdg(this, cBook);
        }
        Intent intent = new Intent();
        intent.setData(Uri.parse("file://" + path));
        intent.putExtra("fromJCXT", false);
        intent.putExtra("title", this.f99464c);
        intent.putExtra(f99459e, booleanExtra);
        setResult(-1, intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(C25727R.layout.loading_path);
        this.f99462a = new File(C39258a.m159705g(this, C39258a.f142641e, new String[0]).getDirectory(), "pdf").getAbsolutePath();
        File file = new File(this.f99462a);
        if (!file.exists()) {
            file.mkdirs();
        }
        String stringExtra = getIntent().getStringExtra("url");
        this.f99464c = getIntent().getStringExtra("title");
        C25972b c25972b = new C25972b(stringExtra, null);
        this.f99463b = c25972b;
        c25972b.start();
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
