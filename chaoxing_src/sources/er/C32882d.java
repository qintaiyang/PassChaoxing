package er;

import com.chaoxing.reader.pdz.download.DownloadOverflowStrategy;
import com.liulishuo.okdownload.C28854g;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: er.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32882d {

    /* renamed from: g */
    public static final int f126716g = 3;

    /* renamed from: a */
    public String f126717a;

    /* renamed from: b */
    public int f126718b;

    /* renamed from: c */
    public Map<String, List<String>> f126719c;

    /* renamed from: d */
    public DownloadOverflowStrategy f126720d;

    /* renamed from: e */
    public File f126721e;

    /* renamed from: f */
    public List<C28854g> f126722f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: er.d$b */
    public static class b {

        /* renamed from: a */
        public String f126723a;

        /* renamed from: b */
        public int f126724b;

        /* renamed from: c */
        public Map<String, String> f126725c;

        /* renamed from: d */
        public DownloadOverflowStrategy f126726d;

        /* renamed from: a */
        public C32882d m133689a() {
            return new C32882d(this.f126723a, this.f126724b, this.f126725c, this.f126726d);
        }

        /* renamed from: b */
        public b m133690b(String downloadDestPath) {
            this.f126723a = downloadDestPath;
            return this;
        }

        /* renamed from: c */
        public b m133691c(Map<String, String> downloadHeaders) {
            this.f126725c = downloadHeaders;
            return this;
        }

        /* renamed from: d */
        public b m133692d(int downloadMaxCount) {
            this.f126724b = downloadMaxCount;
            return this;
        }

        /* renamed from: e */
        public b m133693e(DownloadOverflowStrategy downloadOverflowStrategy) {
            this.f126726d = downloadOverflowStrategy;
            return this;
        }
    }

    /* renamed from: c */
    public synchronized void m133688c(C32879a dTask, InterfaceC32880b callback) throws Exception {
        try {
            if (this.f126722f.size() > this.f126718b) {
                DownloadOverflowStrategy downloadOverflowStrategy = this.f126720d;
                if (downloadOverflowStrategy == DownloadOverflowStrategy.Error) {
                    throw new Exception("download overflow max:" + this.f126718b);
                }
                if (downloadOverflowStrategy == DownloadOverflowStrategy.DropBefore) {
                    this.f126722f.remove(0).m115293m();
                } else if (downloadOverflowStrategy == DownloadOverflowStrategy.DropLast) {
                    this.f126722f.remove(r0.size() - 1).m115293m();
                }
            }
            C28854g c28854gM133687b = m133687b(dTask);
            c28854gM133687b.m115295p(new C32881c(this.f126717a, dTask.m133680b(), callback));
            this.f126722f.add(c28854gM133687b);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C32882d(String downloadDestPath, int downloadMaxCount, Map<String, String> downloadHeaders, DownloadOverflowStrategy downloadOverflowStrategy) {
        this.f126717a = downloadDestPath;
        this.f126718b = downloadMaxCount <= 0 ? 3 : downloadMaxCount;
        this.f126719c = downloadHeaders == null ? new HashMap<>() : m133686a(downloadHeaders);
        this.f126720d = downloadOverflowStrategy == null ? DownloadOverflowStrategy.DropBefore : downloadOverflowStrategy;
        this.f126722f = new ArrayList(this.f126718b);
        File file = new File(this.f126717a);
        this.f126721e = file;
        if (file.exists()) {
            return;
        }
        this.f126721e.mkdirs();
    }

    /* renamed from: a */
    public final Map<String, List<String>> m133686a(Map<String, String> headers) {
        HashMap map = new HashMap();
        for (String str : headers.keySet()) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(headers.get(str));
            map.put(str, arrayList);
        }
        return map;
    }

    /* renamed from: b */
    public final C28854g m133687b(C32879a dTask) {
        if (dTask.m133679a() != null) {
            this.f126719c.putAll(m133686a(dTask.m133679a()));
        }
        return new C28854g.a(dTask.m133681c(), this.f126721e).m115309e(dTask.m133680b() + ".temp").m115312h(this.f126719c).m115314j(false).m115306b();
    }
}
