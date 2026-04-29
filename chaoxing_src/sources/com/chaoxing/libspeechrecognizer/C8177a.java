package com.chaoxing.libspeechrecognizer;

import android.annotation.SuppressLint;
import android.media.AudioRecord;
import android.os.AsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libspeechrecognizer.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8177a {

    /* renamed from: h */
    public static final int f26607h = 8000;

    /* renamed from: i */
    public static final int f26608i = 16;

    /* renamed from: j */
    public static final int f26609j = 2;

    /* renamed from: k */
    public static final int f26610k = 1;

    /* renamed from: l */
    public static C8177a f26611l = new C8177a();

    /* renamed from: a */
    public int f26612a = 0;

    /* renamed from: b */
    public ArrayList<byte[]> f26613b = new ArrayList<>();

    /* renamed from: c */
    public boolean f26614c = false;

    /* renamed from: d */
    public int f26615d = 0;

    /* renamed from: e */
    public File f26616e;

    /* renamed from: f */
    public b f26617f;

    /* renamed from: g */
    public AudioRecord f26618g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libspeechrecognizer.a$a */
    public class a extends AsyncTask<Void, byte[], Void> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ b val$audioRecordListener;

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Void doInBackground(Void[] voidArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidDoInBackground2 = doInBackground2(voidArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidDoInBackground2;
        }

        public a(b bVar) {
            this.val$audioRecordListener = bVar;
        }

        /* JADX WARN: Finally extract failed */
        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Void doInBackground2(Void... voidArr) {
            C8177a c8177a;
            NBSRunnableInstrumentation.preRunMethod(this);
            C8177a c8177a2 = C8177a.this;
            c8177a2.f26614c = true;
            c8177a2.f26618g = c8177a2.m31356k();
            try {
                C8177a.this.f26618g.startRecording();
                while (true) {
                    c8177a = C8177a.this;
                    if (!c8177a.f26614c) {
                        break;
                    }
                    byte[] bArr = new byte[c8177a.f26612a];
                    int i11 = C8177a.this.f26618g.read(bArr, 0, C8177a.this.f26612a);
                    if (-3 != i11) {
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
                        if (this.val$audioRecordListener != null) {
                            this.val$audioRecordListener.mo31362w(bArrCopyOf, C8177a.m31354j(bArrCopyOf));
                        }
                        synchronized (C8177a.this.f26613b) {
                            try {
                                C8177a.this.f26613b.add(bArr);
                            } catch (Throwable th2) {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th2;
                            }
                        }
                    }
                }
                c8177a.f26615d = 0;
            } catch (Throwable th3) {
                C8177a.this.f26615d = 2;
                b bVar = this.val$audioRecordListener;
                if (bVar != null) {
                    bVar.mo31361t(th3);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Void r12) {
            super.onPostExecute((a) r12);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libspeechrecognizer.a$b */
    public interface b {
        /* renamed from: a */
        void mo31360a(File file, long j11);

        /* renamed from: t */
        void mo31361t(Throwable th2);

        /* renamed from: w */
        void mo31362w(byte[] bArr, double d11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libspeechrecognizer.a$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0070 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #4 {all -> 0x003d, blocks: (B:3:0x0003, B:7:0x000f, B:9:0x0016, B:10:0x0033, B:12:0x0039, B:17:0x0042, B:22:0x004e, B:24:0x0057, B:27:0x0064, B:29:0x0070, B:32:0x007c, B:34:0x009c, B:35:0x009f, B:37:0x00a7, B:38:0x00b7, B:39:0x00bd, B:48:0x00e6, B:51:0x00ef, B:54:0x00f5, B:55:0x00f8, B:21:0x004a, B:40:0x00be, B:42:0x00ca, B:46:0x00e3), top: B:69:0x0003, inners: #0, #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x007c A[Catch: all -> 0x003d, TRY_ENTER, TryCatch #4 {all -> 0x003d, blocks: (B:3:0x0003, B:7:0x000f, B:9:0x0016, B:10:0x0033, B:12:0x0039, B:17:0x0042, B:22:0x004e, B:24:0x0057, B:27:0x0064, B:29:0x0070, B:32:0x007c, B:34:0x009c, B:35:0x009f, B:37:0x00a7, B:38:0x00b7, B:39:0x00bd, B:48:0x00e6, B:51:0x00ef, B:54:0x00f5, B:55:0x00f8, B:21:0x004a, B:40:0x00be, B:42:0x00ca, B:46:0x00e3), top: B:69:0x0003, inners: #0, #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            File file;
            FileOutputStream fileOutputStream;
            byte[] bArr;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
            } catch (Throwable th2) {
                if (C8177a.this.f26617f != null) {
                    C8177a.this.f26617f.mo31361t(th2);
                }
            }
            if (C8177a.this.f26616e != null) {
                C8177a.this.f26615d = 1;
                try {
                    file = new File(C8177a.this.f26616e + ".pcm");
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                        fileOutputStream = new FileOutputStream(file);
                    } catch (Exception e11) {
                        e = e11;
                        e.printStackTrace();
                        fileOutputStream = null;
                        while (true) {
                            if (C8177a.this.f26615d != 1) {
                                break;
                            }
                            synchronized (C8177a.this.f26613b) {
                            }
                        }
                        fileOutputStream.close();
                        if (C8177a.this.f26615d != 2) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    file = null;
                }
                while (true) {
                    if (C8177a.this.f26615d != 1 && C8177a.this.f26613b.size() <= 0) {
                        break;
                        break;
                    }
                    synchronized (C8177a.this.f26613b) {
                        try {
                            if (C8177a.this.f26613b.size() > 0) {
                                bArr = (byte[]) C8177a.this.f26613b.get(0);
                                C8177a.this.f26613b.remove(0);
                            } else {
                                bArr = null;
                            }
                        } catch (Throwable th3) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th3;
                        }
                    }
                    if (bArr != null) {
                        try {
                            fileOutputStream.write(bArr);
                            fileOutputStream.flush();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                }
                fileOutputStream.close();
                if (C8177a.this.f26615d != 2) {
                    file.delete();
                    C8177a.this.f26615d = 0;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                long length = (file.length() * 1000) / 16000;
                C8183g.m31381d(file, C8177a.this.f26616e);
                if (C8177a.this.f26616e.isFile()) {
                    file.delete();
                }
                if (C8177a.this.f26617f != null) {
                    C8177a.this.f26617f.mo31360a(C8177a.this.f26616e, length);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: j */
    public static double m31354j(byte[] bArr) {
        double dAbs = 0.0d;
        for (int i11 = 0; i11 < bArr.length; i11 += 2) {
            int i12 = (bArr[i11] & 255) + ((bArr[i11 + 1] & 255) << 8);
            if (i12 >= 32768) {
                i12 = 65535 - i12;
            }
            dAbs += Math.abs(i12);
        }
        return Math.log10(((dAbs / bArr.length) / 2.0d) + 1.0d) * 10.0d;
    }

    /* renamed from: l */
    public static C8177a m31355l() {
        return f26611l;
    }

    /* renamed from: m */
    public final int m31357m() {
        if (this.f26612a == 0) {
            this.f26612a = AudioRecord.getMinBufferSize(8000, 16, 2);
        }
        return this.f26612a;
    }

    /* renamed from: n */
    public void m31358n(File file, b bVar) {
        if (this.f26614c) {
            return;
        }
        this.f26616e = file;
        this.f26617f = bVar;
        new a(bVar).execute(new Void[0]);
        new Thread(new c()).start();
    }

    /* renamed from: o */
    public void m31359o() throws IllegalStateException {
        if (this.f26614c) {
            this.f26614c = false;
            AudioRecord audioRecord = this.f26618g;
            if (audioRecord != null) {
                audioRecord.stop();
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: k */
    public final AudioRecord m31356k() {
        return new AudioRecord(1, 8000, 16, 1, m31357m());
    }
}
