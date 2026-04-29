package com.chaoxing.record;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libspeechrecognizer.C8183g;
import com.chaoxing.mobile.common.C10881c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.record.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23910a {

    /* renamed from: f */
    public static Executor f89888f = C10881c.m41487g();

    /* renamed from: a */
    public File f89889a;

    /* renamed from: b */
    public OutputStream f89890b;

    /* renamed from: c */
    public MutableLiveData<File> f89891c = new MutableLiveData<>();

    /* renamed from: d */
    public long f89892d = 0;

    /* renamed from: e */
    public C23911b f89893e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.record.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$fAppend;
        final /* synthetic */ boolean val$isConvertToAmr;

        public a(boolean z11, boolean z12) {
            this.val$isConvertToAmr = z11;
            this.val$fAppend = z12;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            int i11;
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().mo22909i("voice", "-writeFileStart--ris---");
            if (this.val$isConvertToAmr) {
                C8183g.m31379b(C23910a.this.f89893e, C23910a.this.f89890b, this.val$fAppend);
            } else {
                byte[] bArr = new byte[320];
                while (true) {
                    try {
                        i11 = C23910a.this.f89893e.read(bArr, 0, 320);
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                    if (i11 <= 0) {
                        try {
                            break;
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    } else {
                        C23910a.this.f89890b.write(bArr, 0, i11);
                    }
                }
                C23910a.this.f89890b.close();
                try {
                    C23910a.this.f89893e.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
            C23910a.this.f89891c.postValue(C23910a.this.f89889a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: e */
    public LiveData<File> m97438e() {
        return this.f89891c;
    }

    /* renamed from: f */
    public long m97439f() {
        return this.f89892d;
    }

    /* renamed from: g */
    public void m97440g(byte[] bArr) {
        this.f89892d += (bArr.length * 1000) / 16000;
        this.f89893e.m97443a(bArr);
    }

    /* renamed from: h */
    public void m97441h() {
        try {
            this.f89893e.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m97442i(boolean z11) {
        boolean z12;
        if (!this.f89889a.isFile() || this.f89889a.length() <= 0) {
            z12 = false;
        } else {
            z12 = true;
            try {
                this.f89890b = new FileOutputStream(this.f89889a, true);
                this.f89893e = new C23911b();
            } catch (FileNotFoundException e11) {
                e11.printStackTrace();
            }
        }
        f89888f.execute(new a(z11, z12));
    }

    public C23910a(String str) throws Exception {
        if (!TextUtils.isEmpty(str)) {
            this.f89889a = new File(str);
            this.f89890b = new FileOutputStream(this.f89889a);
            this.f89893e = new C23911b();
            return;
        }
        throw new Exception("out file path is empty");
    }
}
