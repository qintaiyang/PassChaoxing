package com.chaoxing.record;

import android.content.Context;
import android.media.MediaRecorder;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.format.Time;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.record.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23912c {

    /* renamed from: g */
    public static final String f89896g = "voice";

    /* renamed from: h */
    public static final String f89897h = ".amr";

    /* renamed from: i */
    public static final String f89898i = "/voice/";

    /* renamed from: a */
    public MediaRecorder f89899a;

    /* renamed from: c */
    public long f89901c;

    /* renamed from: e */
    public File f89903e;

    /* renamed from: f */
    public Handler f89904f;

    /* renamed from: b */
    public boolean f89900b = false;

    /* renamed from: d */
    public String f89902d = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.record.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            while (C23912c.this.f89900b) {
                try {
                    Message message = new Message();
                    message.what = (C23912c.this.f89899a.getMaxAmplitude() * 30) / 32767;
                    C23912c.this.f89904f.sendMessage(message);
                    SystemClock.sleep(100L);
                } catch (Exception unused) {
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: k */
    public String m97454k(String str, String str2, Context context, int i11, int i12, int i13, int i14) throws IllegalStateException, IOException {
        this.f89903e = null;
        try {
            MediaRecorder mediaRecorder = this.f89899a;
            if (mediaRecorder != null) {
                mediaRecorder.release();
                this.f89899a = null;
            }
            MediaRecorder mediaRecorder2 = new MediaRecorder();
            this.f89899a = mediaRecorder2;
            mediaRecorder2.setAudioSource(1);
            this.f89899a.setOutputFormat(i11);
            this.f89899a.setAudioEncoder(i12);
            this.f89899a.setAudioChannels(1);
            this.f89899a.setAudioSamplingRate(i13);
            this.f89899a.setAudioEncodingBitRate(i14);
            this.f89902d = m97449f(str2);
            File file = new File(m97450g(context));
            this.f89903e = file;
            this.f89899a.setOutputFile(file.getAbsolutePath());
            this.f89899a.prepare();
            this.f89900b = true;
            this.f89899a.start();
        } catch (IOException unused) {
        }
        new Thread(new a()).start();
        this.f89901c = System.currentTimeMillis();
        File file2 = this.f89903e;
        if (file2 == null) {
            return null;
        }
        return file2.getAbsolutePath();
    }

    /* renamed from: c */
    public void m97448c() throws IllegalStateException {
        MediaRecorder mediaRecorder = this.f89899a;
        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
                this.f89899a.release();
                this.f89899a = null;
                File file = this.f89903e;
                if (file != null && file.exists() && !this.f89903e.isDirectory()) {
                    this.f89903e.delete();
                }
            } catch (IllegalStateException | RuntimeException unused) {
            }
            this.f89900b = false;
        }
    }

    /* renamed from: f */
    public String m97449f(String str) {
        Time time = new Time();
        time.setToNow();
        return str + time.toString().substring(0, 15) + f89897h;
    }

    /* renamed from: i */
    public boolean m97452i() {
        return this.f89900b;
    }

    /* renamed from: j */
    public String m97453j(String str, String str2, Context context) {
        return m97454k(str, str2, context, 4, 2, 16000, 64);
    }

    /* renamed from: l */
    public int m97455l() throws IllegalStateException {
        MediaRecorder mediaRecorder = this.f89899a;
        if (mediaRecorder == null) {
            return 0;
        }
        this.f89900b = false;
        mediaRecorder.stop();
        this.f89899a.release();
        this.f89899a = null;
        File file = this.f89903e;
        if (file == null || !file.exists() || !this.f89903e.isFile()) {
            return 401;
        }
        if (this.f89903e.length() != 0) {
            return ((int) (System.currentTimeMillis() - this.f89901c)) / 1000;
        }
        this.f89903e.delete();
        return 401;
    }

    /* renamed from: m */
    public long m97456m() throws IllegalStateException {
        MediaRecorder mediaRecorder = this.f89899a;
        if (mediaRecorder == null) {
            return 0L;
        }
        this.f89900b = false;
        mediaRecorder.stop();
        this.f89899a.release();
        this.f89899a = null;
        File file = this.f89903e;
        long jCurrentTimeMillis = 401;
        if (file != null && file.exists() && this.f89903e.isFile()) {
            if (this.f89903e.length() == 0) {
                this.f89903e.delete();
                return 401L;
            }
            jCurrentTimeMillis = System.currentTimeMillis() - this.f89901c;
            if (jCurrentTimeMillis < 1000) {
                return 0L;
            }
        }
        return jCurrentTimeMillis;
    }

    public C23912c(Handler handler) {
        this.f89904f = handler;
    }

    /* renamed from: d */
    public static File m97446d(String str, Context context) {
        return new File(m97447e(context), ("/Android/data/" + context.getPackageName() + "/") + str + "/voice/");
    }

    /* renamed from: e */
    public static File m97447e(Context context) {
        File directory = C39258a.m159706h(context).getDirectory();
        if (directory.exists()) {
            return directory;
        }
        return context.getFilesDir();
    }

    public void finalize() throws Throwable {
        super.finalize();
        MediaRecorder mediaRecorder = this.f89899a;
        if (mediaRecorder != null) {
            mediaRecorder.release();
        }
    }

    /* renamed from: g */
    public String m97450g(Context context) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (TextUtils.isEmpty(puid)) {
            puid = AccountManager.m97946E().m97969F().getName();
        }
        File fileM97446d = m97446d(puid, context);
        if (!fileM97446d.exists()) {
            fileM97446d.mkdirs();
        }
        return fileM97446d + "/" + this.f89902d;
    }

    /* renamed from: h */
    public String m97451h(Context context, String str) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (TextUtils.isEmpty(puid)) {
            puid = AccountManager.m97946E().m97969F().getName();
        }
        File fileM97446d = m97446d(puid, context);
        if (!fileM97446d.exists()) {
            fileM97446d.mkdirs();
        }
        return fileM97446d + "/" + str;
    }
}
