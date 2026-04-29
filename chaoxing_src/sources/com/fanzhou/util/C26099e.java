package com.fanzhou.util;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Base64;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.common.C10881c;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import ge.C33346i;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import okhttp3.ResponseBody;
import p1063wv.InterfaceC41242c;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.fanzhou.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26099e {

    /* renamed from: a */
    public static final int f100198a = 65331;

    /* renamed from: b */
    public static final int f100199b = 65332;

    /* renamed from: c */
    public static final Executor f100200c = Executors.newSingleThreadExecutor();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.util.e$a */
    public class a implements InterfaceC39534f<ResponseBody> {

        /* renamed from: a */
        public final /* synthetic */ String f100201a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f100202b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.util.e$a$a, reason: collision with other inner class name */
        public class RunnableC42200a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ C39533e0 val$response;

            public RunnableC42200a(final C39533e0 val$response) {
                this.val$response = val$response;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C26099e.m106612j(a.this.f100201a, ((ResponseBody) this.val$response.m160413a()).byteStream(), null);
                    TData tData = new TData();
                    tData.setResult(1);
                    tData.setData(new File(a.this.f100201a));
                    a.this.f100202b.postValue(tData);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    a.this.m106615d(-1);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> call, Throwable t11) {
            m106615d(-1);
        }

        public a(final String val$path, final MutableLiveData val$liveData) {
            this.f100201a = val$path;
            this.f100202b = val$liveData;
        }

        /* renamed from: d */
        public final void m106615d(int errorCode) {
            TData tData = new TData();
            tData.setResult(errorCode);
            this.f100202b.postValue(tData);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
            if (response.m160417g()) {
                if (!TextUtils.isEmpty(this.f100201a)) {
                    C10881c.m41486f().execute(new RunnableC42200a(response));
                    return;
                }
                return;
            }
            m106615d(response.m160414b());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.util.e$b */
    public interface b {
        /* renamed from: a */
        void m106616a(long downloadSize, boolean downloadOver);

        /* renamed from: b */
        void m106617b();
    }

    /* renamed from: a */
    public static void m106603a(File fromFile, File toFile) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(fromFile);
            FileChannel channel = fileInputStream.getChannel();
            File file = new File(toFile.getAbsoluteFile() + ".temp");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            FileChannel channel2 = fileOutputStream.getChannel();
            channel2.transferFrom(channel, 0L, channel.size());
            channel.close();
            fileInputStream.close();
            channel2.close();
            fileOutputStream.close();
            file.renameTo(toFile);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public static void m106604b(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            file.delete();
        } else if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                m106604b(file2);
            }
        }
        file.delete();
    }

    /* renamed from: d */
    public static LiveData<TData<File>> m106606d(String url, String path) {
        return m106607e(url, path, 0L);
    }

    /* renamed from: g */
    public static boolean m106609g(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(file.getPath(), options);
        return TextUtils.equals("image/gif", options.outMimeType);
    }

    /* renamed from: h */
    public static boolean m106610h(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(file.getPath(), options);
        return TextUtils.equals("image/heif", options.outMimeType);
    }

    /* renamed from: i */
    public static String m106611i(String filePath) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(filePath);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[51200];
        while (true) {
            int i11 = fileInputStream.read(bArr);
            if (i11 == -1) {
                return new String(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    /* renamed from: k */
    public static boolean m106613k(String filePath, String content) throws Exception {
        return m106612j(filePath, new ByteArrayInputStream(content.getBytes()), null);
    }

    /* renamed from: c */
    public static LiveData<TData<File>> m106605c(String url) {
        return m106606d(url, C3030c.m4692a(url));
    }

    /* renamed from: e */
    public static LiveData<TData<File>> m106607e(String url, String path, long timeOut) {
        if (TextUtils.isEmpty(url)) {
            return null;
        }
        int iIndexOf = url.indexOf("/", 9);
        String strSubstring = url.substring(0, iIndexOf + 1);
        String strSubstring2 = url.substring(iIndexOf);
        MutableLiveData mutableLiveData = new MutableLiveData();
        C33346i c33346iM132429a = C32535s.m132429a();
        if (timeOut > 0) {
            c33346iM132429a.m135171f(timeOut);
        }
        ((InterfaceC41242c) c33346iM132429a.m135168c(strSubstring).m160426g(InterfaceC41242c.class)).m166797a(strSubstring2).mo160392i(new a(path, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: f */
    public static String m106608f(String path) throws Exception {
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        File file = new File(path);
        if (!file.isFile()) {
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[(int) file.length()];
        fileInputStream.read(bArr);
        fileInputStream.close();
        return Base64.encodeToString(bArr, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m106612j(String filePath, InputStream is2, b downloadListener) throws Exception {
        FileOutputStream fileOutputStream;
        Throwable th2;
        Exception e11;
        if (TextUtils.isEmpty(filePath)) {
            return false;
        }
        File file = new File(filePath);
        File file2 = new File(filePath + ".temp");
        if (file2.isFile()) {
            file2.delete();
        }
        File parentFile = file.getParentFile();
        if (!parentFile.isDirectory()) {
            parentFile.mkdirs();
        }
        try {
            fileOutputStream = new FileOutputStream(file2);
            try {
                try {
                    byte[] bArr = new byte[51200];
                    long j11 = 0;
                    while (true) {
                        int i11 = is2.read(bArr);
                        if (i11 == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i11);
                        j11 += i11;
                        if (downloadListener != null) {
                            downloadListener.m106616a(j11, false);
                        }
                    }
                    fileOutputStream.flush();
                    if (file.isFile()) {
                        file.delete();
                    }
                    file2.renameTo(file);
                    try {
                        fileOutputStream.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                    try {
                        is2.close();
                        return true;
                    } catch (IOException e13) {
                        e13.printStackTrace();
                        return true;
                    }
                } catch (Exception e14) {
                    e11 = e14;
                    C6335d.m22919d().m23008u().mo22955z("saveFile error", e11);
                    throw new Exception("download Error");
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e15) {
                        e15.printStackTrace();
                    }
                }
                if (is2 == null) {
                    try {
                        is2.close();
                        throw th2;
                    } catch (IOException e16) {
                        e16.printStackTrace();
                        throw th2;
                    }
                }
                throw th2;
            }
        } catch (Exception e17) {
            fileOutputStream = null;
            e11 = e17;
        } catch (Throwable th4) {
            fileOutputStream = null;
            th2 = th4;
            if (fileOutputStream != null) {
            }
            if (is2 == null) {
            }
        }
    }
}
