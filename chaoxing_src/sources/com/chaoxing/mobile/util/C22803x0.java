package com.chaoxing.mobile.util;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.StringUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d80.C32456j;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.CompressionLevel;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;
import net.lingala.zip4j.progress.ProgressMonitor;
import w70.C41146a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22803x0 {

    /* renamed from: b */
    public static c f84257b;

    /* renamed from: a */
    public b f84258a = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.x0$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$dest;
        final /* synthetic */ boolean val$isdelete;
        final /* synthetic */ String val$passwd;
        final /* synthetic */ File val$zipFile;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.util.x0$a$a, reason: collision with other inner class name */
        public class RunnableC42151a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ProgressMonitor val$progressMonitor;

            public RunnableC42151a(final ProgressMonitor val$progressMonitor) {
                this.val$progressMonitor = val$progressMonitor;
            }

            @Override // java.lang.Runnable
            public void run() {
                int iM156113g;
                NBSRunnableInstrumentation.preRunMethod(this);
                do {
                    SystemClock.sleep(100L);
                    iM156113g = this.val$progressMonitor.m156113g();
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 2;
                    messageObtain.obj = Integer.valueOf(iM156113g);
                    C22803x0.this.f84258a.sendMessage(messageObtain);
                } while (iM156113g < 100);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final File val$zipFile, final String val$dest, final String val$passwd, final boolean val$isdelete) {
            this.val$zipFile = val$zipFile;
            this.val$dest = val$dest;
            this.val$passwd = val$passwd;
            this.val$isdelete = val$isdelete;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException, IllegalArgumentException {
            C41146a c41146a;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                c41146a = new C41146a(this.val$zipFile);
                c41146a.m166463W0(Charset.forName("GBK"));
            } catch (ZipException e11) {
                e11.printStackTrace();
                C22803x0.this.f84258a.sendEmptyMessage(3);
            }
            if (c41146a.m166453M0()) {
                File file = new File(this.val$dest);
                if (file.isDirectory() && !file.exists()) {
                    file.mkdir();
                }
                if (c41146a.m166449I0()) {
                    c41146a.m166465Y0(this.val$passwd.toCharArray());
                }
                new Thread(new RunnableC42151a(c41146a.m166446F0())).start();
                c41146a.m166481n0(this.val$dest);
                List<C32456j> listM166444D0 = c41146a.m166444D0();
                ArrayList arrayList = new ArrayList();
                for (C32456j c32456j : listM166444D0) {
                    if (!c32456j.m132138s()) {
                        arrayList.add(new File(file, c32456j.m132129j()));
                    }
                }
                File[] fileArr = new File[arrayList.size()];
                arrayList.toArray(fileArr);
                if (this.val$isdelete) {
                    this.val$zipFile.delete();
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = fileArr;
                C22803x0.this.f84258a.sendMessage(messageObtain);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ZipException zipException = new ZipException("压缩文件不合法,可能被损坏.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw zipException;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.x0$b */
    public class b extends Handler {
        public static final int MSG_END = 1;
        public static final int MSG_ERROR = 3;
        public static final int MSG_PROCESS = 2;
        public static final int MSG_START = 0;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 == 3 && C22803x0.f84257b != null) {
                            C22803x0.f84257b.onError();
                        }
                    } else if (C22803x0.f84257b != null) {
                        C22803x0.f84257b.onProgress(((Integer) msg.obj).intValue());
                    }
                } else if (C22803x0.f84257b != null) {
                    C22803x0.f84257b.mo756a((File[]) msg.obj);
                }
            } else if (C22803x0.f84257b != null) {
                C22803x0.f84257b.onStart();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.x0$c */
    public interface c {
        /* renamed from: a */
        void mo756a(File[] files);

        void onError();

        void onProgress(int progress);

        void onStart();
    }

    /* renamed from: j */
    public static String m91564j(String src) {
        return m91565k(src, null);
    }

    /* renamed from: k */
    public static String m91565k(String src, String passwd) {
        return m91566l(src, null, passwd);
    }

    /* renamed from: l */
    public static String m91566l(String src, String dest, String passwd) {
        return m91567m(src, dest, true, passwd);
    }

    /* renamed from: c */
    public static void m91559c(String destParam) {
        String str = File.separator;
        File file = destParam.endsWith(str) ? new File(destParam) : new File(destParam.substring(0, destParam.lastIndexOf(str)));
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    /* renamed from: d */
    public static double m91560d(String zipFile) throws ZipException, IllegalArgumentException {
        C41146a c41146a = new C41146a(zipFile);
        c41146a.m166463W0(Charset.forName("GBK"));
        Iterator<C32456j> it = c41146a.m166444D0().iterator();
        long jM132134o = 0;
        while (it.hasNext()) {
            jM132134o += it.next().m132134o();
        }
        return jM132134o;
    }

    /* renamed from: f */
    public static File[] m91561f(File zipFile, String dest, String passwd) throws IOException, IllegalArgumentException {
        C41146a c41146a = new C41146a(zipFile);
        c41146a.m166463W0(Charset.forName("GBK"));
        if (!c41146a.m166453M0()) {
            throw new ZipException("压缩文件不合法,可能被损坏.");
        }
        File file = new File(dest);
        if (file.isDirectory() && !file.exists()) {
            file.mkdir();
        }
        if (c41146a.m166449I0()) {
            c41146a.m166465Y0(passwd.toCharArray());
        }
        c41146a.m166481n0(dest);
        List<C32456j> listM166444D0 = c41146a.m166444D0();
        ArrayList arrayList = new ArrayList();
        for (C32456j c32456j : listM166444D0) {
            if (!c32456j.m132138s()) {
                arrayList.add(new File(file, c32456j.m132129j()));
            }
        }
        File[] fileArr = new File[arrayList.size()];
        arrayList.toArray(fileArr);
        return fileArr;
    }

    /* renamed from: g */
    public static File[] m91562g(String zip, String passwd) throws ZipException {
        File file = new File(zip);
        return m91561f(file, file.getParentFile().getAbsolutePath(), passwd);
    }

    /* renamed from: h */
    public static File[] m91563h(String zip, String dest, String passwd) throws ZipException {
        return m91561f(new File(zip), dest, passwd);
    }

    /* renamed from: m */
    public static String m91567m(String src, String dest, boolean isCreateDir, String passwd) throws IOException {
        File file = new File(src);
        String strM91558b = m91558b(file, dest);
        ZipParameters zipParameters = new ZipParameters();
        zipParameters.m156105y(CompressionMethod.DEFLATE);
        zipParameters.m156104x(CompressionLevel.NORMAL);
        if (!StringUtils.isEmpty(passwd)) {
            zipParameters.m156065A(true);
            zipParameters.m156066B(EncryptionMethod.ZIP_STANDARD);
        }
        try {
            C41146a c41146a = new C41146a(strM91558b);
            if (!StringUtils.isEmpty(passwd)) {
                c41146a.m166465Y0(passwd.toCharArray());
            }
            if (!file.isDirectory()) {
                c41146a.m166469b(file, zipParameters);
                return strM91558b;
            }
            if (isCreateDir) {
                c41146a.m166485q(file, zipParameters);
                return strM91558b;
            }
            File[] fileArrListFiles = file.listFiles();
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, fileArrListFiles);
            c41146a.m166478j(arrayList, zipParameters);
            return strM91558b;
        } catch (ZipException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public void m91568e(c zipFileListener) {
        f84257b = zipFileListener;
    }

    /* renamed from: i */
    public void m91569i(final File zipFile, final String dest, final String passwd, final boolean isdelete) {
        c cVar = f84257b;
        if (cVar != null) {
            cVar.onStart();
        }
        new Thread(new a(zipFile, dest, passwd, isdelete)).start();
    }

    /* renamed from: b */
    public static String m91558b(File srcFile, String destParam) {
        String strSubstring;
        if (StringUtils.isEmpty(destParam)) {
            if (srcFile.isDirectory()) {
                return srcFile.getParent() + File.separator + srcFile.getName() + ".zip";
            }
            return srcFile.getParent() + File.separator + srcFile.getName().substring(0, srcFile.getName().lastIndexOf(C3734b.f7400h)) + ".zip";
        }
        m91559c(destParam);
        if (destParam.endsWith(File.separator)) {
            if (srcFile.isDirectory()) {
                strSubstring = srcFile.getName();
            } else {
                strSubstring = srcFile.getName().substring(0, srcFile.getName().lastIndexOf(C3734b.f7400h));
            }
            return destParam + strSubstring + ".zip";
        }
        return destParam;
    }
}
