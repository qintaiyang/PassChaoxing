package com.chaoxing.mobile.rss;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.view.View;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C22703t;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import ie.C33960f;
import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p1126yl.C41662r;
import p1126yl.C41666v;
import p1135yv.InterfaceC41779f;
import p1161zl.C41951d;
import p1161zl.C41954g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssDownloadService extends Service {

    /* renamed from: a */
    public List<RssDownloadCollectionsInfo> f80491a;

    /* renamed from: b */
    public C21840a f80492b;

    /* renamed from: c */
    public RssDownloadCollectionsInfo f80493c;

    /* renamed from: d */
    public Context f80494d;

    /* renamed from: e */
    public C41951d f80495e;

    /* renamed from: f */
    public C41954g f80496f;

    /* renamed from: g */
    public C41666v f80497g;

    /* renamed from: i */
    public InterfaceC21842c f80499i;

    /* renamed from: j */
    public Account f80500j;

    /* renamed from: h */
    public BinderC21841b f80498h = new BinderC21841b();

    /* renamed from: k */
    public C25836a f80501k = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssDownloadService$a */
    public class C21840a {

        /* renamed from: g */
        public C41662r f80508g;

        /* renamed from: a */
        public final String f80502a = C21840a.class.getSimpleName();

        /* renamed from: b */
        public Integer f80503b = 0;

        /* renamed from: c */
        public int f80504c = -1;

        /* renamed from: d */
        public boolean f80505d = false;

        /* renamed from: e */
        public boolean f80506e = false;

        /* renamed from: f */
        public boolean f80507f = true;

        /* renamed from: h */
        public int f80509h = 0;

        /* renamed from: i */
        public int f80510i = 0;

        /* renamed from: j */
        public int f80511j = 0;

        /* renamed from: k */
        public InterfaceC26057a f80512k = new a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.rss.RssDownloadService$a$a */
        public class a implements InterfaceC26057a {
            public a() {
            }

            @Override // com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    C21840a.m86370b(C21840a.this);
                }
                C21840a.this.f80506e = false;
                if (RssDownloadService.this.f80493c != null && C21840a.this.f80503b.intValue() < 100) {
                    RssDownloadService.this.f80493c.setPercent(-2);
                    if (RssDownloadService.this.f80499i != null) {
                        RssDownloadService.this.f80499i.mo86410b();
                    }
                }
                if (RssDownloadService.this.f80499i != null) {
                    C21840a c21840a = C21840a.this;
                    if (c21840a.f80504c == RssDownloadService.this.f80491a.size() - 1) {
                        RssDownloadService.this.f80499i.mo86409a();
                        if (RssDownloadService.this.f80492b.m86388p() > 0) {
                            Context context = RssDownloadService.this.f80494d;
                            RssDownloadService rssDownloadService = RssDownloadService.this;
                            C6518a.m23606k(context, rssDownloadService.getString(C8207R.string.rss_update_channels_this_time, Integer.valueOf(rssDownloadService.f80492b.m86388p()))).m23623s();
                        } else {
                            C6518a.m23605j(RssDownloadService.this.f80494d, C8207R.string.rss_no_channel_to_update).m23623s();
                        }
                    }
                }
                if (C21840a.this.f80508g != null && !C21840a.this.f80508g.m168776w()) {
                    C21840a.this.f80508g.m168779z(true);
                }
                C21840a.this.f80510i = 0;
                if (C21840a.this.f80505d) {
                    return;
                }
                C21840a.this.m86381B();
            }

            @Override // com.fanzhou.task.InterfaceC26057a
            public void onPreExecute() {
                C21840a.this.f80503b = 0;
                if (RssDownloadService.this.f80493c == null || RssDownloadService.this.f80499i == null) {
                    return;
                }
                InterfaceC21842c interfaceC21842c = RssDownloadService.this.f80499i;
                C21840a c21840a = C21840a.this;
                interfaceC21842c.mo86411c(c21840a.f80504c, RssDownloadService.this.f80493c.getSiteName(), C21840a.this.f80511j);
            }

            @Override // com.fanzhou.task.InterfaceC26057a
            public void onUpdateProgress(Object obj) {
                if (!(obj instanceof Integer)) {
                    if (obj instanceof RssNewsDetailInfo) {
                        C21840a.this.m86386n((RssNewsDetailInfo) obj);
                        return;
                    } else {
                        if (obj instanceof RssChannelItemInfo) {
                            C21840a.this.m86387o((RssChannelItemInfo) obj);
                            return;
                        }
                        return;
                    }
                }
                C21840a c21840a = C21840a.this;
                c21840a.f80503b = (Integer) obj;
                if (RssDownloadService.this.f80493c != null) {
                    RssDownloadService.this.f80493c.setPercent(C21840a.this.f80503b.intValue());
                    C21840a c21840a2 = C21840a.this;
                    C21840a.m86375g(c21840a2, c21840a2.f80503b.intValue() - C21840a.this.f80510i);
                    C21840a c21840a3 = C21840a.this;
                    c21840a3.f80510i = c21840a3.f80503b.intValue();
                    C6335d.m22919d().mo22910v("RssDownloadFragment", "progress = " + C21840a.this.f80503b + " ,progressCount = " + C21840a.this.f80511j);
                    if (RssDownloadService.this.f80499i != null) {
                        InterfaceC21842c interfaceC21842c = RssDownloadService.this.f80499i;
                        C21840a c21840a4 = C21840a.this;
                        interfaceC21842c.mo86411c(c21840a4.f80504c, RssDownloadService.this.f80493c.getSiteName(), C21840a.this.f80511j);
                    }
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.rss.RssDownloadService$a$b */
        public class b implements InterfaceC41779f {

            /* renamed from: a */
            public final /* synthetic */ File f80515a;

            public b(final File val$bmpFile) {
                this.f80515a = val$bmpFile;
            }

            @Override // p1135yv.InterfaceC41779f
            public void onComplete(String imageUri, View view, Bitmap loadedImage) {
                if (loadedImage == null) {
                    return;
                }
                C26119y.m106935m0(loadedImage, this.f80515a.toString());
            }

            @Override // p1135yv.InterfaceC41779f
            public void onCancelled(String imageUri, View view) {
            }

            @Override // p1135yv.InterfaceC41779f
            public void onStarted(String imageUri, View view) {
            }

            @Override // p1135yv.InterfaceC41779f
            public void onFailed(String imageUri, View view, LoadingException loadingException) {
            }
        }

        /* renamed from: B */
        public void m86381B() {
            this.f80505d = false;
            if (this.f80507f) {
                if (C33960f.m137142r(RssDownloadService.this.f80494d)) {
                    m86385m();
                    return;
                }
                if (RssDownloadService.this.f80497g == null || RssDownloadService.this.f80497g.m168811d() != 1) {
                    m86385m();
                    return;
                }
                if (RssDownloadService.this.f80499i != null) {
                    RssDownloadService.this.f80499i.mo86412d();
                } else {
                    C6518a.m23606k(RssDownloadService.this.f80494d, RssDownloadService.this.f80494d.getString(C8207R.string.current_wifi_only)).m23623s();
                }
                this.f80507f = false;
            }
        }

        /* renamed from: C */
        public final void m86382C() {
            RssDownloadCollectionsInfo rssDownloadCollectionsInfo = (RssDownloadCollectionsInfo) RssDownloadService.this.f80491a.get(this.f80504c);
            RssDownloadService.this.f80493c = rssDownloadCollectionsInfo;
            if (rssDownloadCollectionsInfo != null) {
                String str = rssDownloadCollectionsInfo.getResourceType() == 2 ? String.format(C8510b0.f27892R, rssDownloadCollectionsInfo.getSiteId(), 1, "") : String.format(C8510b0.f27881L0, rssDownloadCollectionsInfo.getSiteId(), 1);
                RssDownloadService rssDownloadService = RssDownloadService.this;
                rssDownloadService.f80496f = C41954g.m169913g(rssDownloadService.f80494d, rssDownloadCollectionsInfo.getSiteId());
                C41662r c41662r = new C41662r(RssDownloadService.this.f80496f);
                this.f80508g = c41662r;
                c41662r.mo890t(this.f80512k);
                this.f80508g.m106456f(str, String.valueOf(rssDownloadCollectionsInfo.getResourceType()));
            }
        }

        /* renamed from: l */
        public void m86384l() {
            this.f80504c = -1;
            for (RssDownloadCollectionsInfo rssDownloadCollectionsInfo : RssDownloadService.this.f80491a) {
                this.f80504c++;
                if (rssDownloadCollectionsInfo.getPercent() >= -1 && rssDownloadCollectionsInfo.getPercent() < 100) {
                    return;
                }
            }
        }

        /* renamed from: m */
        public final void m86385m() {
            this.f80506e = true;
            int iM86390r = m86390r();
            this.f80504c = iM86390r;
            if (iM86390r < 0 || iM86390r >= RssDownloadService.this.f80491a.size()) {
                RssDownloadService.this.f80493c = null;
                this.f80506e = false;
                return;
            }
            PrintStream printStream = System.out;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("loadTask==null?");
            sb2.append(this.f80508g == null);
            printStream.println(sb2.toString());
            C41662r c41662r = this.f80508g;
            if (c41662r == null || c41662r.m168775v()) {
                m86382C();
            }
        }

        /* renamed from: t */
        public void m86392t() {
            this.f80510i = 0;
            this.f80511j = 0;
        }

        public C21840a() {
        }

        /* renamed from: b */
        public static /* synthetic */ int m86370b(C21840a c21840a) {
            int i11 = c21840a.f80509h;
            c21840a.f80509h = i11 + 1;
            return i11;
        }

        /* renamed from: g */
        public static /* synthetic */ int m86375g(C21840a c21840a, int i11) {
            int i12 = c21840a.f80511j + i11;
            c21840a.f80511j = i12;
            return i12;
        }

        /* renamed from: h */
        public static /* synthetic */ int m86376h(C21840a c21840a, int i11) {
            int i12 = c21840a.f80511j - i11;
            c21840a.f80511j = i12;
            return i12;
        }

        /* renamed from: A */
        public void m86380A(boolean netReady) {
            this.f80507f = netReady;
        }

        /* renamed from: D */
        public void m86383D() {
            C41662r c41662r = this.f80508g;
            if (c41662r != null) {
                c41662r.m168772A(true);
                this.f80508g.m106455d(true);
                this.f80508g.m168779z(true);
                this.f80508g = null;
            }
            RssDownloadService.this.f80493c = null;
            this.f80505d = true;
            this.f80506e = false;
            this.f80510i = 0;
            this.f80511j = 0;
        }

        /* renamed from: n */
        public final void m86386n(RssNewsDetailInfo newsDetail) {
            if (newsDetail == null) {
                return;
            }
            Matcher matcher = Pattern.compile("<img[^>]*/>").matcher(newsDetail.getArticle());
            int i11 = 0;
            while (matcher.find()) {
                String strGroup = matcher.group();
                int iIndexOf = strGroup.indexOf("src=\"");
                if (iIndexOf > 0) {
                    int i12 = iIndexOf + 5;
                    String strSubstring = strGroup.substring(i12, strGroup.indexOf("\"", i12));
                    i11++;
                    C6335d.m22919d().mo22907e(this.f80502a, "save article image imgUrl:" + strSubstring);
                    String strM4695d = C3030c.m4695d(strSubstring);
                    C6335d.m22919d().mo22909i(this.f80502a, "save article image path:" + strM4695d);
                    if (!C26117w.m106865q(strM4695d)) {
                        File file = new File(strM4695d);
                        if (!file.exists()) {
                            RssDownloadService.this.f80501k.m105607l(strSubstring, new b(file));
                        }
                    }
                }
            }
            C6335d.m22919d().mo22909i(this.f80502a, "download " + i11 + " images for article:" + newsDetail.getTitle());
        }

        /* renamed from: p */
        public int m86388p() {
            return this.f80509h;
        }

        /* renamed from: q */
        public int m86389q() {
            return this.f80504c;
        }

        /* renamed from: r */
        public final int m86390r() {
            Iterator it = RssDownloadService.this.f80491a.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                if (((RssDownloadCollectionsInfo) it.next()).getPercent() == -1) {
                    return i11;
                }
                i11++;
            }
            return -1;
        }

        /* renamed from: s */
        public int m86391s() {
            return this.f80511j;
        }

        /* renamed from: u */
        public boolean m86393u() {
            return this.f80505d;
        }

        /* renamed from: v */
        public boolean m86394v() {
            return this.f80507f;
        }

        /* renamed from: w */
        public boolean m86395w() {
            return this.f80506e;
        }

        /* renamed from: x */
        public void m86396x() {
            C41662r c41662r = this.f80508g;
            if (c41662r != null) {
                c41662r.m168772A(true);
                this.f80508g.m168779z(true);
                this.f80508g.m106455d(true);
            }
            m86381B();
        }

        /* renamed from: y */
        public void m86397y() {
            Iterator it = RssDownloadService.this.f80491a.iterator();
            while (it.hasNext()) {
                ((RssDownloadCollectionsInfo) it.next()).setPercent(-1);
            }
            if (RssDownloadService.this.f80499i != null) {
                RssDownloadService.this.f80499i.mo86410b();
            }
            this.f80509h = 0;
        }

        /* renamed from: z */
        public void m86398z(boolean canceled) {
            this.f80505d = canceled;
        }

        /* renamed from: o */
        public final void m86387o(RssChannelItemInfo channelItemInfo) {
            String strM4696e = C3030c.m4696e(channelItemInfo.getId());
            File file = new File(strM4696e);
            String iphCover = channelItemInfo.getIphCover();
            C6335d.m22919d().mo22909i(this.f80502a, "save iphCover with path:" + strM4696e);
            if (iphCover != null && C26117w.m106871w(iphCover) && !file.exists()) {
                new C22703t().m106456f(iphCover, strM4696e);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssDownloadService$b */
    public class BinderC21841b extends Binder {
        public BinderC21841b() {
        }

        /* renamed from: a */
        public void m86399a(RssDownloadCollectionsInfo downloadCollectionInfo) {
            RssDownloadService.this.f80491a.add(downloadCollectionInfo);
            if (RssDownloadService.this.f80499i != null) {
                RssDownloadService.this.f80499i.mo86410b();
            }
            if (RssDownloadService.this.f80492b == null || RssDownloadService.this.f80492b.m86395w()) {
                return;
            }
            RssDownloadService.this.f80492b.m86384l();
            RssDownloadService.this.f80492b.m86381B();
        }

        /* renamed from: b */
        public InterfaceC21842c m86400b() {
            return RssDownloadService.this.f80499i;
        }

        /* renamed from: c */
        public C21840a m86401c() {
            return RssDownloadService.this.f80492b;
        }

        /* renamed from: d */
        public List<RssDownloadCollectionsInfo> m86402d() {
            return RssDownloadService.this.f80491a;
        }

        /* renamed from: e */
        public RssDownloadService m86403e() {
            return RssDownloadService.this;
        }

        /* renamed from: f */
        public void m86404f() {
            RssDownloadService.this.m86368p();
        }

        /* renamed from: g */
        public void m86405g() {
            RssDownloadService.this.f80491a.clear();
            if (RssDownloadService.this.f80492b != null && RssDownloadService.this.f80492b.m86395w()) {
                RssDownloadService.this.f80492b.m86383D();
                RssDownloadService.this.f80492b.m86384l();
            }
            if (RssDownloadService.this.f80499i != null) {
                RssDownloadService.this.f80499i.mo86411c(-1, "", 0);
            }
        }

        /* renamed from: h */
        public void m86406h(RssDownloadCollectionsInfo downloadCollectionInfo) {
            int size = RssDownloadService.this.f80491a.size();
            for (int i11 = 0; i11 < size; i11++) {
                RssDownloadCollectionsInfo rssDownloadCollectionsInfo = (RssDownloadCollectionsInfo) RssDownloadService.this.f80491a.get(i11);
                if (rssDownloadCollectionsInfo.getSiteId().equals(downloadCollectionInfo.getSiteId())) {
                    RssDownloadService.this.f80491a.remove(i11);
                    if (RssDownloadService.this.f80493c == null || !rssDownloadCollectionsInfo.getSiteId().equals(RssDownloadService.this.f80493c.getSiteId())) {
                        if (RssDownloadService.this.f80492b.m86389q() > i11 || RssDownloadService.this.f80492b.m86389q() == -1) {
                            C21840a.m86376h(RssDownloadService.this.f80492b, 100);
                        }
                        if (RssDownloadService.this.f80492b.m86389q() != -1) {
                            RssDownloadService.this.f80492b.m86384l();
                        }
                    } else {
                        if (RssDownloadService.this.f80492b.m86395w()) {
                            RssDownloadService.this.f80492b.m86396x();
                        }
                        C21840a.m86376h(RssDownloadService.this.f80492b, RssDownloadService.this.f80492b.f80510i);
                    }
                    if (RssDownloadService.this.f80499i != null) {
                        RssDownloadService.this.f80499i.mo86410b();
                        if (i11 == 0) {
                            RssDownloadService.this.f80499i.mo86411c(-1, "", RssDownloadService.this.f80492b.f80511j);
                            return;
                        } else {
                            int i12 = i11 - 1;
                            RssDownloadService.this.f80499i.mo86411c(i12, ((RssDownloadCollectionsInfo) RssDownloadService.this.f80491a.get(i12)).getSiteName(), RssDownloadService.this.f80492b.f80511j);
                            return;
                        }
                    }
                    return;
                }
            }
        }

        /* renamed from: i */
        public void m86407i(InterfaceC21842c dlListener) {
            RssDownloadService.this.f80499i = dlListener;
        }

        /* renamed from: j */
        public void m86408j(C41666v usi) {
            RssDownloadService.this.f80497g = usi;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssDownloadService$c */
    public interface InterfaceC21842c {
        /* renamed from: a */
        void mo86409a();

        /* renamed from: b */
        void mo86410b();

        /* renamed from: c */
        void mo86411c(int index, String name, int progress);

        /* renamed from: d */
        void mo86412d();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f80498h;
    }

    /* renamed from: m */
    public void m86365m() {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        List<RssCollectionsInfo> listM169878m = this.f80495e.m169878m(accountM97969F.getFid(), accountM97969F.getUid());
        this.f80491a.clear();
        if (listM169878m != null) {
            for (RssCollectionsInfo rssCollectionsInfo : listM169878m) {
                if (!rssCollectionsInfo.getSiteId().startsWith(getString(C8207R.string.fixed_site_id_header))) {
                    this.f80491a.add(new RssDownloadCollectionsInfo(rssCollectionsInfo));
                }
            }
        }
    }

    /* renamed from: n */
    public final boolean m86366n(String id2, List<RssCollectionsInfo> offLineList) {
        Iterator<RssCollectionsInfo> it = offLineList.iterator();
        while (it.hasNext()) {
            if (it.next().getSiteId().equals(id2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: o */
    public final boolean m86367o() {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        Account account = this.f80500j;
        if (account != null && account.getUid().equals(accountM97969F.getUid()) && this.f80500j.getFid().equals(accountM97969F.getFid())) {
            return false;
        }
        return true;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f80494d = getBaseContext();
        this.f80491a = new ArrayList();
        this.f80495e = C41951d.m169865o(this);
        m86365m();
        this.f80492b = new C21840a();
        C26112r.m106725K(this.f80494d);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int startId) {
        super.onStart(intent, startId);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return super.onStartCommand(intent, flags, startId);
    }

    /* renamed from: p */
    public void m86368p() {
        List<RssCollectionsInfo> listM169878m;
        if (m86367o()) {
            this.f80500j = AccountManager.m97946E().m97969F();
            this.f80492b.m86383D();
        }
        if (!this.f80492b.m86395w()) {
            m86365m();
            return;
        }
        if (this.f80491a != null && (listM169878m = this.f80495e.m169878m(this.f80500j.getFid(), this.f80500j.getUid())) != null) {
            int i11 = 0;
            while (i11 < this.f80491a.size()) {
                RssDownloadCollectionsInfo rssDownloadCollectionsInfo = this.f80491a.get(i11);
                if (!m86366n(rssDownloadCollectionsInfo.getSiteId(), listM169878m)) {
                    this.f80498h.m86406h(rssDownloadCollectionsInfo);
                    i11--;
                }
                i11++;
            }
        }
    }
}
