package com.chaoxing.reader.pdz.bookcatalog;

import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.pdz.bookcatalog.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC23805d implements Callback {

    /* renamed from: a */
    public String f89152a;

    /* renamed from: b */
    public String f89153b;

    /* renamed from: c */
    public String f89154c;

    /* renamed from: d */
    public Handler f89155d = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.bookcatalog.d$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ IOException val$e;

        public a(final IOException val$e) {
            this.val$e = val$e;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC23805d.this.mo96472b(this.val$e);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.bookcatalog.d$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Response val$response;
        final /* synthetic */ int val$responseCode;

        public b(final int val$responseCode, final Response val$response) {
            this.val$responseCode = val$responseCode;
            this.val$response = val$response;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC23805d.this.mo96472b(new Exception(this.val$responseCode + "::" + this.val$response.message()));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.bookcatalog.d$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ long val$finalSum;
        final /* synthetic */ long val$total;

        public c(final long val$finalSum, final long val$total) {
            this.val$finalSum = val$finalSum;
            this.val$total = val$total;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC23805d.this.mo96474d((int) (((this.val$finalSum * 1.0f) / this.val$total) * 100.0f));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.bookcatalog.d$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ File val$dirFile;
        final /* synthetic */ File val$downFile;

        public d(final File val$dirFile, final File val$downFile) {
            this.val$dirFile = val$dirFile;
            this.val$downFile = val$downFile;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            File file = new File(this.val$dirFile, AbstractC23805d.this.f89153b);
            this.val$downFile.renameTo(file);
            AbstractC23805d.this.mo96473c(file);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.bookcatalog.d$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Exception val$e;

        public e(final Exception val$e) {
            this.val$e = val$e;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC23805d.this.mo96472b(this.val$e);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public abstract void mo96472b(Exception e11);

    /* renamed from: c */
    public abstract void mo96473c(File file);

    /* renamed from: d */
    public abstract void mo96474d(int progress);

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c1 A[Catch: Exception -> 0x00c5, TryCatch #8 {Exception -> 0x00c5, blocks: (B:48:0x00b8, B:50:0x00c1, B:54:0x00ca), top: B:61:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ca A[Catch: Exception -> 0x00c5, TRY_LEAVE, TryCatch #8 {Exception -> 0x00c5, blocks: (B:48:0x00b8, B:50:0x00c1, B:54:0x00ca), top: B:61:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m96478e(Response response) throws Throwable {
        InputStream inputStreamByteStream;
        FileOutputStream fileOutputStream;
        AbstractC23805d abstractC23805d;
        byte[] bArr = new byte[2048];
        InputStream inputStream = null;
        try {
            try {
                File file = new File(this.f89152a);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, this.f89154c);
                if (file2.exists()) {
                    file2.delete();
                }
                long jContentLength = response.body().contentLength();
                inputStreamByteStream = response.body().byteStream();
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    long j11 = 0;
                    while (true) {
                        try {
                            int i11 = inputStreamByteStream.read(bArr);
                            if (i11 == -1) {
                                abstractC23805d = this;
                                fileOutputStream.flush();
                                abstractC23805d.f89155d.post(new d(file, file2));
                                response.body().close();
                                inputStreamByteStream.close();
                                fileOutputStream.close();
                                return;
                            }
                            long j12 = i11 + j11;
                            fileOutputStream.write(bArr, 0, i11);
                            abstractC23805d = this;
                            try {
                                this.f89155d.post(abstractC23805d.new c(j12, jContentLength));
                                j11 = j12;
                            } catch (Exception e11) {
                                e = e11;
                                inputStream = inputStreamByteStream;
                                try {
                                    abstractC23805d.f89155d.post(new e(e));
                                    response.body().close();
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    inputStreamByteStream = inputStream;
                                    Throwable th3 = th;
                                    try {
                                        response.body().close();
                                        if (inputStreamByteStream != null) {
                                            inputStreamByteStream.close();
                                        }
                                        if (fileOutputStream != null) {
                                            throw th3;
                                        }
                                        fileOutputStream.close();
                                        throw th3;
                                    } catch (Exception e12) {
                                        e12.printStackTrace();
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                Throwable th32 = th;
                                response.body().close();
                                if (inputStreamByteStream != null) {
                                }
                                if (fileOutputStream != null) {
                                }
                            }
                        } catch (Exception e13) {
                            e = e13;
                            abstractC23805d = this;
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    }
                } catch (Exception e14) {
                    e = e14;
                    abstractC23805d = this;
                    fileOutputStream = null;
                } catch (Throwable th6) {
                    th = th6;
                    fileOutputStream = null;
                }
            } catch (Exception e15) {
                e15.printStackTrace();
            }
        } catch (Exception e16) {
            e = e16;
            abstractC23805d = this;
            fileOutputStream = null;
        } catch (Throwable th7) {
            th = th7;
            inputStreamByteStream = null;
            fileOutputStream = null;
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException e11) {
        this.f89155d.post(new a(e11));
    }

    public AbstractC23805d(String dstDir, String fileName) {
        this.f89152a = dstDir;
        this.f89153b = fileName;
        this.f89154c = fileName + ".temp";
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) throws Throwable {
        if (response.isSuccessful()) {
            m96478e(response);
        } else {
            this.f89155d.post(new b(response.code(), response));
        }
    }
}
