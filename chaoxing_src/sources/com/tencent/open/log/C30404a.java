package com.tencent.open.log;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.tauth.Tencent;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.log.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30404a extends Tracer implements Handler.Callback {

    /* renamed from: a */
    private C30405b f115739a;

    /* renamed from: b */
    private FileWriter f115740b;

    /* renamed from: c */
    private File f115741c;

    /* renamed from: d */
    private char[] f115742d;

    /* renamed from: e */
    private volatile C30409f f115743e;

    /* renamed from: f */
    private volatile C30409f f115744f;

    /* renamed from: g */
    private volatile C30409f f115745g;

    /* renamed from: h */
    private volatile C30409f f115746h;

    /* renamed from: i */
    private volatile boolean f115747i;

    /* renamed from: j */
    private HandlerThread f115748j;

    /* renamed from: k */
    private Handler f115749k;

    public C30404a(C30405b c30405b) {
        this(C30406c.f115760b, true, C30410g.f115777a, c30405b);
    }

    /* renamed from: i */
    private void m123141i() {
        synchronized (this) {
            try {
                if (this.f115745g == this.f115743e) {
                    this.f115745g = this.f115744f;
                    this.f115746h = this.f115743e;
                } else {
                    this.f115745g = this.f115743e;
                    this.f115746h = this.f115744f;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m123142a() {
        if (this.f115749k.hasMessages(1024)) {
            this.f115749k.removeMessages(1024);
        }
        this.f115749k.sendEmptyMessage(1024);
    }

    /* renamed from: b */
    public void m123144b() throws IOException {
        m123140h();
        this.f115748j.quit();
    }

    public C30404a(int i11, boolean z11, C30410g c30410g, C30405b c30405b) {
        super(i11, z11, c30410g);
        this.f115747i = false;
        m123143a(c30405b);
        this.f115743e = new C30409f();
        this.f115744f = new C30409f();
        this.f115745g = this.f115743e;
        this.f115746h = this.f115744f;
        this.f115742d = new char[c30405b.m123156c()];
        HandlerThread handlerThread = new HandlerThread(c30405b.m123152b(), c30405b.m123159d());
        this.f115748j = handlerThread;
        handlerThread.start();
        if (!this.f115748j.isAlive() || this.f115748j.getLooper() == null) {
            return;
        }
        this.f115749k = new Handler(this.f115748j.getLooper(), this);
    }

    /* renamed from: h */
    private void m123140h() throws IOException {
        try {
            FileWriter fileWriter = this.f115740b;
            if (fileWriter != null) {
                fileWriter.flush();
                this.f115740b.close();
            }
        } catch (IOException e11) {
            SLog.m123117e(SLog.TAG, "-->closeAppSpecificFileWriter() exception:", e11);
        }
    }

    /* renamed from: c */
    public C30405b m123145c() {
        return this.f115739a;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1024) {
            return true;
        }
        m123138f();
        return true;
    }

    /* renamed from: b */
    private boolean m123137b(File file) {
        if (file == null) {
            return false;
        }
        String name = file.getName();
        SLog.m123114d("FileTracer", "name=" + name);
        return !TextUtils.isEmpty(name) && name.length() == 47 && name.startsWith("com.tencent.mobileqq_connectSdk.") && name.endsWith(".log");
    }

    /* renamed from: f */
    private void m123138f() {
        if (Thread.currentThread() != this.f115748j || this.f115747i) {
            return;
        }
        this.f115747i = true;
        m123141i();
        try {
            try {
                this.f115746h.m123168a(m123139g(), this.f115742d);
            } catch (IOException e11) {
                SLog.m123117e("FileTracer", "flushBuffer exception", e11);
            }
            this.f115747i = false;
        } finally {
            this.f115746h.m123169b();
        }
    }

    /* renamed from: g */
    private Writer m123139g() throws IOException {
        File fileM123149a = m123145c().m123149a();
        if (fileM123149a != null && (!fileM123149a.equals(this.f115741c) || this.f115740b == null)) {
            this.f115741c = fileM123149a;
            m123140h();
            try {
                this.f115740b = new FileWriter(this.f115741c, true);
            } catch (IOException unused) {
                this.f115740b = null;
                SLog.m123116e(SLog.TAG, "-->obtainFileWriter() app specific file permission denied");
            }
            m123135a(fileM123149a);
        }
        return this.f115740b;
    }

    @Override // com.tencent.open.log.Tracer
    public void doTrace(int i11, Thread thread, long j11, String str, String str2, Throwable th2) {
        m123136a(m123134e().m123171a(i11, thread, j11, str, str2, th2));
    }

    /* renamed from: a */
    private void m123136a(String str) {
        this.f115745g.m123167a(str);
        if (this.f115745g.m123166a() >= m123145c().m123156c()) {
            m123142a();
        }
    }

    /* renamed from: a */
    private void m123135a(File file) {
        File[] fileArrListFiles;
        File parentFile = file.getParentFile();
        if (parentFile == null || !parentFile.exists() || !parentFile.isDirectory() || (fileArrListFiles = parentFile.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (m123137b(file2)) {
                String name = file2.getName();
                if (C30405b.m123146a(System.currentTimeMillis() - (Tencent.USE_ONE_HOUR ? 3600000L : 259200000L)).compareTo(name.substring(32, 43)) > 0) {
                    SLog.m123114d("FileTracer", "delete name=" + name + ", success=" + file2.delete());
                }
            }
        }
    }

    /* renamed from: a */
    public void m123143a(C30405b c30405b) {
        this.f115739a = c30405b;
    }
}
