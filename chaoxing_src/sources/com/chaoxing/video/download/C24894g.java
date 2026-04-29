package com.chaoxing.video.download;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.network.ServerException;
import com.fanzhou.util.C26107m;
import ht.C33691f;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Response;
import org.apache.http.protocol.HTTP;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.download.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24894g {

    /* renamed from: n */
    public static final String f94634n = "System.out";

    /* renamed from: a */
    public int f94635a;

    /* renamed from: b */
    public int f94636b;

    /* renamed from: c */
    public C24891d[] f94637c;

    /* renamed from: d */
    public File f94638d;

    /* renamed from: f */
    public int f94640f;

    /* renamed from: g */
    public String f94641g;

    /* renamed from: j */
    public C33691f f94644j;

    /* renamed from: k */
    public String f94645k;

    /* renamed from: l */
    public InterfaceC24892e f94646l;

    /* renamed from: m */
    public boolean f94647m;

    /* renamed from: e */
    public Map<Integer, Integer> f94639e = new ConcurrentHashMap();

    /* renamed from: h */
    public boolean f94642h = false;

    /* renamed from: i */
    public boolean f94643i = false;

    /* renamed from: a */
    public synchronized void m101745a(int size) {
        this.f94635a += size;
    }

    /* renamed from: b */
    public int m101746b() throws Exception {
        C24894g c24894g;
        this.f94642h = false;
        try {
        } catch (Exception e11) {
            e = e11;
            c24894g = this;
        }
        if (this.f94636b <= 0) {
            return 0;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.f94638d, "rw");
        randomAccessFile.setLength(this.f94636b);
        randomAccessFile.close();
        URL url = new URL(this.f94641g);
        if (this.f94639e.size() != this.f94637c.length) {
            this.f94639e.clear();
            int i11 = 0;
            while (i11 < this.f94637c.length) {
                i11++;
                this.f94639e.put(Integer.valueOf(i11), 0);
            }
        }
        int i12 = 0;
        while (i12 < this.f94637c.length) {
            int i13 = i12 + 1;
            if (this.f94639e.get(Integer.valueOf(i13)).intValue() >= this.f94640f || this.f94635a >= this.f94636b) {
                this.f94637c[i12] = null;
            } else {
                c24894g = this;
                try {
                    this.f94637c[i12] = new C24891d(c24894g, url, this.f94638d, this.f94640f, this.f94635a, i13);
                    c24894g.f94637c[i12].setPriority(7);
                    c24894g.f94637c[i12].setFileId(c24894g.f94645k);
                    c24894g.f94637c[i12].start();
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    return c24894g.f94635a;
                }
            }
            i12 = i13;
        }
        c24894g = this;
        c24894g.f94644j.m136357a(c24894g.f94645k);
        c24894g.f94644j.m136362g(c24894g.f94645k, c24894g.f94639e, c24894g.f94636b);
        boolean z11 = true;
        while (z11 && !c24894g.f94642h) {
            Thread.sleep(500L);
            z11 = false;
            int i14 = 0;
            while (true) {
                C24891d[] c24891dArr = c24894g.f94637c;
                if (i14 >= c24891dArr.length) {
                    break;
                }
                C24891d c24891d = c24891dArr[i14];
                if (c24891d != null) {
                    if (!c24891d.isFinish()) {
                        if (c24891d.getDownLength() == -1) {
                            c24891d = new C24891d(c24894g, url, c24894g.f94638d, c24894g.f94640f, c24894g.f94635a, i14 + 1);
                            c24891d.setPriority(7);
                            c24891d.setFileId(c24894g.f94645k);
                            c24891d.start();
                        }
                        z11 = true;
                    }
                    c24894g.f94644j.m136363h(c24891d.getFileId(), c24891d.getThreadId(), c24891d.getDownLength());
                }
                i14++;
            }
            InterfaceC24892e interfaceC24892e = c24894g.f94646l;
            if (interfaceC24892e != null) {
                interfaceC24892e.mo26083e(c24894g.f94645k, c24894g.f94635a, c24894g.f94636b);
            }
        }
        if (c24894g.f94642h) {
            c24894g.f94643i = false;
        } else {
            c24894g.f94643i = true;
            C6335d.m22919d().mo22909i("System.out", "file downloader finished++++++++++++++++++");
        }
        return c24894g.f94635a;
    }

    /* renamed from: c */
    public InterfaceC24892e m101747c() {
        return this.f94646l;
    }

    /* renamed from: d */
    public int m101748d() {
        return this.f94636b;
    }

    /* renamed from: e */
    public int m101749e() {
        return this.f94637c.length;
    }

    /* renamed from: f */
    public boolean m101750f() {
        return this.f94643i;
    }

    /* renamed from: g */
    public void m101751g(InterfaceC24892e downloadListener) {
        this.f94646l = downloadListener;
    }

    /* renamed from: h */
    public void m101752h() {
        if (this.f94637c == null) {
            return;
        }
        this.f94642h = true;
        int i11 = 0;
        while (true) {
            C24891d[] c24891dArr = this.f94637c;
            if (i11 >= c24891dArr.length) {
                return;
            }
            C24891d c24891d = c24891dArr[i11];
            if (c24891d != null) {
                c24891d.stopThread();
            }
            i11++;
        }
    }

    public C24894g(C33691f downloadDataDao, String videoId, String downloadUrl, String saveFileName, int threadNum, int downloadLen) throws IOException {
        int length;
        int i11 = 0;
        this.f94635a = 0;
        this.f94636b = 0;
        try {
            this.f94641g = downloadUrl;
            this.f94635a = downloadLen;
            this.f94644j = downloadDataDao;
            this.f94645k = videoId;
            File file = new File(saveFileName);
            this.f94638d = file;
            if (file.getParentFile() != null && !this.f94638d.getParentFile().exists()) {
                this.f94638d.getParentFile().mkdirs();
            }
            if (!this.f94638d.exists()) {
                this.f94647m = true;
                this.f94638d.createNewFile();
            }
            this.f94637c = new C24891d[threadNum];
            Response responseExecute = C35095f.m139230l(downloadUrl).m139274k("Accept-Encoding", HTTP.IDENTITY_CODING).m139274k("User-agent", C26107m.f100226a).m139277n().execute();
            try {
                if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                    int iContentLength = (int) responseExecute.body().contentLength();
                    this.f94636b = iContentLength;
                    if (iContentLength > 0) {
                        Map<Integer, Integer> mapM136359c = downloadDataDao.m136359c(videoId);
                        if (mapM136359c.size() > 0) {
                            for (Map.Entry<Integer, Integer> entry : mapM136359c.entrySet()) {
                                if (this.f94647m && entry.getValue().intValue() == this.f94636b) {
                                    this.f94639e.put(entry.getKey(), 0);
                                } else {
                                    this.f94639e.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        if (this.f94639e.size() == this.f94637c.length) {
                            while (i11 < this.f94637c.length) {
                                i11++;
                                this.f94635a += this.f94639e.get(Integer.valueOf(i11)).intValue();
                            }
                        }
                        int i12 = this.f94636b;
                        C24891d[] c24891dArr = this.f94637c;
                        if (i12 % c24891dArr.length == 0) {
                            length = i12 / c24891dArr.length;
                        } else {
                            length = (i12 / c24891dArr.length) + 1;
                        }
                        this.f94640f = length;
                        responseExecute.close();
                        return;
                    }
                    throw new RuntimeException("Unkown file size ");
                }
                throw new ServerException(responseExecute.code());
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
