package com.chaoxing.mobile.settings;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelfFragment;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.bookshelf.C6661n;
import com.chaoxing.bookshelf.dao.BookSync;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.document.Book;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8792v0;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.main.Model.ClearCacheData;
import com.chaoxing.mobile.main.Model.ClearCacheItem;
import com.chaoxing.mobile.note.dao.C17331c;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ht.C33691f;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1161zl.C41951d;
import p1161zl.C41954g;
import p584ft.C33162v;
import sa.C40040e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClearCacheService extends Service {

    /* renamed from: o */
    public static final String f80916o = "ClearCacheService";

    /* renamed from: a */
    public Context f80917a;

    /* renamed from: b */
    public HandlerC21911b f80918b = new HandlerC21911b(this, null);

    /* renamed from: c */
    public InterfaceC6831d f80919c;

    /* renamed from: d */
    public InterfaceC6834g f80920d;

    /* renamed from: e */
    public C41951d f80921e;

    /* renamed from: f */
    public C41954g f80922f;

    /* renamed from: g */
    public C21917h f80923g;

    /* renamed from: h */
    public C21914e f80924h;

    /* renamed from: i */
    public InterfaceC21916g f80925i;

    /* renamed from: j */
    public C21913d f80926j;

    /* renamed from: k */
    public BinderC21915f f80927k;

    /* renamed from: l */
    public C8792v0 f80928l;

    /* renamed from: m */
    public C12049g f80929m;

    /* renamed from: n */
    public BookDownloadProvider f80930n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.ClearCacheService$a */
    public class RunnableC21910a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21910a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6661n.m24289c().m24296i(ClearCacheService.this.f80917a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.ClearCacheService$b */
    public class HandlerC21911b extends Handler {
        private static final int CALC_FINISHED = 2;
        private static final int CALC_START = 4;
        private static final int DELETE_FINISHED = 3;
        private static final int ONPROCESS = 1;
        private static final int START_DELETE = 0;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private HandlerC21911b() {
        }

        public /* synthetic */ HandlerC21911b(ClearCacheService clearCacheService, RunnableC21910a runnableC21910a) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(final Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 4 && ClearCacheService.this.f80926j != null) {
                                ClearCacheService.this.f80926j.mo65971c();
                            }
                        } else {
                            C6335d.m22919d().mo22909i(ClearCacheService.f80916o, "DELETE_FINISHED");
                            if (ClearCacheService.this.f80925i != null) {
                                ClearCacheService.this.f80925i.mo65967b();
                            }
                            ClearCacheService.this.m87522x();
                        }
                    } else if (ClearCacheService.this.f80926j != null) {
                        ClearCacheService.this.f80926j.mo65970b((ClearCacheData) msg.obj);
                    }
                } else if (ClearCacheService.this.f80925i != null) {
                    ClearCacheService.this.f80925i.mo65968c(msg.arg1);
                }
            } else if (ClearCacheService.this.f80925i != null) {
                ClearCacheService.this.f80925i.mo65966a();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.ClearCacheService$c */
    public interface InterfaceC21912c {
        /* renamed from: a */
        void mo65969a();

        /* renamed from: b */
        void mo65970b(ClearCacheData clearData);

        /* renamed from: c */
        void mo65971c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.ClearCacheService$d */
    public class C21913d implements InterfaceC21912c {

        /* renamed from: a */
        public List<InterfaceC21912c> f80931a = new ArrayList();

        public C21913d() {
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21912c
        /* renamed from: a */
        public void mo65969a() {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f80931a);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC21912c) it.next()).mo65969a();
            }
            arrayList.clear();
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21912c
        /* renamed from: b */
        public void mo65970b(ClearCacheData clearData) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f80931a);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC21912c) it.next()).mo65970b(clearData);
            }
            arrayList.clear();
        }

        @Override // com.chaoxing.mobile.settings.ClearCacheService.InterfaceC21912c
        /* renamed from: c */
        public void mo65971c() {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f80931a);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC21912c) it.next()).mo65971c();
            }
            arrayList.clear();
        }

        /* renamed from: d */
        public void m87525d(InterfaceC21912c listener) {
            this.f80931a.add(listener);
        }

        /* renamed from: e */
        public void m87526e(InterfaceC21912c listener) {
            this.f80931a.remove(listener);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.ClearCacheService$e */
    public class C21914e extends Thread {
        public C21914e() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.ClearCacheService$f */
    public class BinderC21915f extends Binder {
        public BinderC21915f() {
        }

        /* renamed from: a */
        public void m87527a(InterfaceC21912c listener) {
            ClearCacheService.this.f80926j.m87525d(listener);
        }

        /* renamed from: b */
        public void m87528b() {
            ClearCacheService.this.m87522x();
        }

        /* renamed from: c */
        public void m87529c() {
            ClearCacheData clearCacheData = new ClearCacheData();
            clearCacheData.setClearSystem(true);
            ClearCacheService.this.m87523y(clearCacheData);
        }

        /* renamed from: d */
        public void m87530d(ClearCacheData clearType) {
            ClearCacheService.this.m87523y(clearType);
        }

        /* renamed from: e */
        public void m87531e(List<ClearCacheItem> cacheItems) {
            ClearCacheService.this.m87524z(cacheItems);
        }

        /* renamed from: f */
        public void m87532f(InterfaceC21912c listener) {
            ClearCacheService.this.f80926j.m87526e(listener);
        }

        /* renamed from: g */
        public void m87533g(InterfaceC21916g clearListener) {
            ClearCacheService.this.f80925i = clearListener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.ClearCacheService$g */
    public interface InterfaceC21916g {
        /* renamed from: a */
        void mo65966a();

        /* renamed from: b */
        void mo65967b();

        /* renamed from: c */
        void mo65968c(int progress);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.ClearCacheService$h */
    public class C21917h extends Thread {
        List<ClearCacheItem> cacheItems;
        ClearCacheData clearType;
        Handler mHandler;

        public C21917h(HandlerC21911b handler, ClearCacheData clearType) {
            this.mHandler = handler;
            this.clearType = clearType;
        }

        private int clearAllSqliteData(List<RssCollectionsInfo> collections, final int totalDeleteSize, int curDeleteSize) {
            for (int i11 = 0; i11 < collections.size(); i11++) {
                ClearCacheService clearCacheService = ClearCacheService.this;
                clearCacheService.f80922f = C41954g.m169913g(clearCacheService.getApplicationContext(), collections.get(i11).getSiteId());
                ClearCacheService.this.f80922f.m169916c();
                curDeleteSize++;
                AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                String str = ClearCacheService.f80916o;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("delete site dao:");
                int i12 = (curDeleteSize * 100) / totalDeleteSize;
                sb2.append(i12);
                sb2.append(C34306j.f129810a);
                abstractC6346oM22919d.mo22909i(str, sb2.toString());
                this.mHandler.obtainMessage(1, i12, 0).sendToTarget();
            }
            C17331c.m67137l(ClearCacheService.this.f80917a).m67139h();
            return curDeleteSize;
        }

        private void clearCacheData(ClearCacheData clearType) {
            clearCaches();
            clearMsgCache();
        }

        private int delete(File[] flist, final int totalDeleteSize, int curDeleteSize) {
            for (int i11 = 0; i11 < flist.length; i11++) {
                if (i11 > 0 && i11 % 50 == 0) {
                    C6335d.m22919d().mo22909i(ClearCacheService.f80916o, "delete image covers:" + ((curDeleteSize * 100) / totalDeleteSize) + C34306j.f129810a);
                    curDeleteSize++;
                    this.mHandler.obtainMessage(1, (curDeleteSize * 100) / totalDeleteSize, 0).sendToTarget();
                }
                if (flist[i11].isFile()) {
                    flist[i11].delete();
                } else {
                    delete(flist[i11]);
                }
            }
            return curDeleteSize;
        }

        private void clearAllImages(final File[] flist, File[] flist2, File[] flist3, File[] flist4, final int totalDeleteSize, int curDeleteSize) {
            if (flist != null) {
                curDeleteSize = delete(flist, totalDeleteSize, curDeleteSize);
            }
            if (flist2 != null) {
                curDeleteSize = delete(flist2, totalDeleteSize, curDeleteSize);
            }
            if (flist3 != null) {
                curDeleteSize = delete(flist3, totalDeleteSize, curDeleteSize);
            }
            if (flist4 != null) {
                delete(flist4, totalDeleteSize, curDeleteSize);
            }
            this.mHandler.obtainMessage(1, 100, 0).sendToTarget();
        }

        private void clearGlidCache() {
            ComponentCallbacks2C5403c.m17360e(ClearCacheService.this.getApplicationContext()).m17373b();
        }

        private void clearMsgCache() {
            ClearCacheService.this.f80928l.m34173d();
        }

        private List<RssCollectionsInfo> getCurrentUserCollections() {
            return ClearCacheService.this.f80921e.m169872g(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            this.mHandler.sendEmptyMessage(0);
            ClearCacheData clearCacheData = this.clearType;
            if (clearCacheData != null) {
                clearCacheData(clearCacheData);
            } else {
                List<ClearCacheItem> list = this.cacheItems;
                if (list != null) {
                    clearCacheData(list);
                }
            }
            this.mHandler.sendEmptyMessage(3);
        }

        private void clearCacheData(List<ClearCacheItem> cacheItems) throws Throwable {
            ArrayList arrayList = new ArrayList();
            for (ClearCacheItem clearCacheItem : cacheItems) {
                if (clearCacheItem.getItemType() == 40960) {
                    File file = new File(clearCacheItem.getItemPath());
                    if (file.exists()) {
                        file.delete();
                    }
                } else if (clearCacheItem.getItemType() == 40962 || clearCacheItem.getItemType() == 40961 || clearCacheItem.getItemType() == 40964) {
                    arrayList.add(clearCacheItem);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            ClearCacheService.this.m87514p(arrayList);
        }

        private void clearCaches() {
            getCurrentUserCollections();
        }

        public C21917h(HandlerC21911b handler, List<ClearCacheItem> cacheItems) {
            this.mHandler = handler;
            this.cacheItems = cacheItems;
        }

        private void delete(File file) {
            if (file == null) {
                return;
            }
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    file2.delete();
                } else {
                    delete(file2);
                }
            }
            file.delete();
        }
    }

    /* renamed from: A */
    public final void m87508A(List<ClearCacheItem> items) throws Throwable {
        ArrayList arrayList = new ArrayList();
        for (ClearCacheItem clearCacheItem : items) {
            if (!clearCacheItem.getItemId().equals(BookShelfFragment.f20179q) && clearCacheItem.getItemType() != 40964 && clearCacheItem.getItemType() != 40961) {
                arrayList.add(m87509k(clearCacheItem));
                this.f80930n.m25054s(String.valueOf(clearCacheItem.getItemId()));
                this.f80920d.updateCompletedFlag(clearCacheItem.getItemId(), 2);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C6661n.m24289c().m24297j(this.f80917a, arrayList);
        new Thread(new RunnableC21910a()).start();
    }

    /* renamed from: k */
    public final BookSync m87509k(ClearCacheItem book) {
        BookSync bookSync = new BookSync();
        bookSync.setUid(C6660m.m24253m().m24277p(this.f80917a));
        bookSync.setKey(book.getItemId());
        bookSync.setOperate(0);
        bookSync.setSource(book.getOtherSet());
        return bookSync;
    }

    /* renamed from: l */
    public final long m87510l(Book book) {
        long jM87519u = 0;
        for (DownloadTask downloadTask : C12049g.m46431n(this.f80917a).m46445p(C40040e.m162764r(this.f80919c.get(book.ssid, SqliteBookDao.BOOK_INFO_MAPPER).subject))) {
            if (downloadTask != null) {
                jM87519u = jM87519u + m87519u(new File(downloadTask.getFilePath(), downloadTask.getFileName())) + m87519u(new File(C12046d.m46427b(getApplicationContext()).getDirectory(), downloadTask.getId()));
            }
        }
        return jM87519u;
    }

    /* renamed from: m */
    public final long m87511m(Book book) {
        String strM162764r = C40040e.m162764r(this.f80919c.get(book.ssid, SqliteBookDao.BOOK_INFO_MAPPER).subject);
        return m87519u(new File(C12046d.m46428c(getApplicationContext()).getDirectory(), book.ssid + ".zip")) + m87519u(new File(C12046d.m46429d(getApplicationContext()).getDirectory(), strM162764r));
    }

    /* renamed from: n */
    public void m87512n(List<ClearCacheItem> cacheItems) throws InterruptedException {
        if (cacheItems == null || cacheItems.isEmpty()) {
            return;
        }
        Iterator<ClearCacheItem> it = cacheItems.iterator();
        while (it.hasNext()) {
            this.f80929m.m46434c(getApplicationContext(), it.next().getItemId());
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent arg0) {
        return this.f80927k;
    }

    /* renamed from: r */
    public final ClearCacheItem m87516r() {
        long jM87511m;
        List<Book> allshelfbooks = this.f80920d.getAllshelfbooks();
        ClearCacheItem clearCacheItem = new ClearCacheItem();
        ArrayList arrayList = new ArrayList();
        if (allshelfbooks != null && !allshelfbooks.isEmpty()) {
            long j11 = 0;
            for (Book book : allshelfbooks) {
                if (!C26117w.m106852d(book.getSsid(), BookShelfFragment.f20179q) && book.getCompleted() == 1) {
                    ClearCacheItem clearCacheItem2 = new ClearCacheItem();
                    clearCacheItem2.setItemId(book.ssid);
                    if (book.getBook_source() == 13) {
                        clearCacheItem2.setItemType(40964);
                        jM87511m = m87510l(book);
                    } else if (book.getBook_source() == 12) {
                        clearCacheItem2.setItemType(40961);
                        jM87511m = m87511m(book);
                    } else {
                        File fileM134747m = C33162v.m134747m(getApplicationContext(), book);
                        long jM87519u = m87519u(fileM134747m);
                        clearCacheItem2.setItemPath(fileM134747m.getAbsolutePath());
                        clearCacheItem2.setItemType(40962);
                        jM87511m = jM87519u;
                    }
                    clearCacheItem2.setItemSize(jM87511m);
                    clearCacheItem2.setItemName(book.getTitle());
                    clearCacheItem2.setOtherSet(book.getBook_source());
                    arrayList.add(clearCacheItem2);
                    j11 += jM87511m;
                }
            }
            clearCacheItem.setItemSize(j11);
            clearCacheItem.getChildItem().clear();
            clearCacheItem.getChildItem().addAll(arrayList);
        }
        return clearCacheItem;
    }

    /* renamed from: s */
    public final ClearCacheItem m87517s(File file, int type) {
        ClearCacheItem clearCacheItem = new ClearCacheItem();
        if (file.isFile()) {
            clearCacheItem.setItemName(file.getName());
            clearCacheItem.setItemSize(file.length());
            return clearCacheItem;
        }
        File[] fileArrListFiles = file.listFiles();
        ArrayList arrayList = new ArrayList();
        if (fileArrListFiles != null) {
            long length = 0;
            for (File file2 : fileArrListFiles) {
                if (file.isFile()) {
                    ClearCacheItem clearCacheItem2 = new ClearCacheItem();
                    clearCacheItem2.setItemName(file2.getName());
                    clearCacheItem2.setItemSize(file2.length());
                    clearCacheItem2.setItemType(type);
                    clearCacheItem2.setItemPath(file2.getAbsolutePath());
                    arrayList.add(clearCacheItem2);
                    length += file.length();
                }
            }
            clearCacheItem.setChildItem(arrayList);
            clearCacheItem.setItemSize(length);
            clearCacheItem.setItemType(type);
        }
        return clearCacheItem;
    }

    /* renamed from: t */
    public final ClearCacheItem m87518t(File file, int type) {
        ClearCacheItem clearCacheItem = new ClearCacheItem();
        if (file.isFile()) {
            clearCacheItem.setItemName(file.getName());
            clearCacheItem.setItemSize(file.length());
            return clearCacheItem;
        }
        File[] fileArrListFiles = file.listFiles();
        ArrayList arrayList = new ArrayList();
        if (fileArrListFiles != null) {
            int i11 = 1;
            long length = 0;
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    ClearCacheItem clearCacheItem2 = new ClearCacheItem();
                    clearCacheItem2.setItemId(file2.getName());
                    clearCacheItem2.setItemName("课程视频" + i11);
                    clearCacheItem2.setItemSize(file2.length());
                    clearCacheItem2.setItemType(type);
                    clearCacheItem2.setItemPath(file2.getAbsolutePath());
                    arrayList.add(clearCacheItem2);
                    length += file2.length();
                    i11++;
                }
            }
            clearCacheItem.setChildItem(arrayList);
            clearCacheItem.setItemSize(length);
            clearCacheItem.setItemType(type);
        }
        return clearCacheItem;
    }

    /* renamed from: v */
    public final long m87520v() {
        long jM87519u = 0;
        try {
            for (File file : new File(getApplicationContext().getCacheDir() + "/image_manager_disk_cache").listFiles()) {
                jM87519u += file.isDirectory() ? m87519u(file) : file.length();
            }
            return jM87519u;
        } catch (Exception e11) {
            e11.printStackTrace();
            return jM87519u;
        }
    }

    /* renamed from: w */
    public final boolean m87521w() {
        C21914e c21914e = this.f80924h;
        if (c21914e == null || !c21914e.isAlive()) {
            return false;
        }
        C6518a.m23605j(this.f80917a, C8207R.string.message_remove_cache_not_finished).m23623s();
        return true;
    }

    /* renamed from: x */
    public final void m87522x() {
        C21914e c21914e = this.f80924h;
        if (c21914e == null || !c21914e.isAlive()) {
            C21913d c21913d = this.f80926j;
            if (c21913d != null) {
                c21913d.mo65971c();
            }
            C21914e c21914e2 = new C21914e();
            this.f80924h = c21914e2;
            c21914e2.start();
        }
    }

    /* renamed from: o */
    public final void m87513o(File courseFile) {
        if (!courseFile.isFile()) {
            ArrayList<String> arrayListM136358b = C33691f.m136356e(this.f80917a).m136358b();
            File[] fileArrListFiles = courseFile.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    int i11 = 0;
                    while (true) {
                        if (i11 < arrayListM136358b.size()) {
                            if (C26117w.m106852d(name, arrayListM136358b.get(i11) + ".mp4")) {
                                break;
                            } else {
                                i11++;
                            }
                        } else {
                            file.delete();
                            break;
                        }
                    }
                }
            }
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f80917a = this;
        this.f80920d = new C6619i(getApplicationContext());
        this.f80919c = new SqliteBookDao(getApplicationContext());
        this.f80926j = new C21913d();
        this.f80921e = C41951d.m169865o(getApplicationContext());
        this.f80927k = new BinderC21915f();
        this.f80928l = new C8792v0(this.f80917a);
        this.f80929m = C12049g.m46431n(this.f80917a);
        BookDownloadProvider bookDownloadProvider = new BookDownloadProvider();
        this.f80930n = bookDownloadProvider;
        bookDownloadProvider.m25063c(this.f80917a);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f80930n.mo25042d();
    }

    /* renamed from: p */
    public final void m87514p(List<ClearCacheItem> items) throws Throwable {
        if (!items.isEmpty()) {
            m87508A(items);
            for (ClearCacheItem clearCacheItem : items) {
                if (!clearCacheItem.getItemId().equals(BookShelfFragment.f20179q)) {
                    if (clearCacheItem.getItemType() == 40961) {
                        Book book = this.f80919c.get(clearCacheItem.getItemId(), SqliteBookDao.BOOK_INFO_MAPPER);
                        if (book != null) {
                            C6660m.m24253m().m24267e(this.f80917a, book);
                        } else {
                            return;
                        }
                    } else if (clearCacheItem.getItemType() == 40964) {
                        Book book2 = this.f80919c.get(clearCacheItem.getItemId(), SqliteBookDao.BOOK_INFO_MAPPER);
                        if (book2 != null) {
                            C6660m.m24253m().m24268f(this.f80917a, book2);
                        } else {
                            return;
                        }
                    } else {
                        m87515q(new File(clearCacheItem.getItemPath()), true);
                    }
                    this.f80920d.delete(clearCacheItem.getItemId());
                }
            }
        }
    }

    /* renamed from: q */
    public final void m87515q(File file, boolean isDelDirectory) {
        if (file.isFile()) {
            file.delete();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
                if (fileArrListFiles[i11].isDirectory()) {
                    m87515q(fileArrListFiles[i11], true);
                } else {
                    fileArrListFiles[i11].delete();
                }
            }
        }
        if (isDelDirectory) {
            file.delete();
        }
    }

    /* renamed from: u */
    public final long m87519u(File file) {
        long length;
        long j11 = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (file.isFile()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
                if (fileArrListFiles[i11].isDirectory()) {
                    length = m87519u(fileArrListFiles[i11]);
                } else {
                    length = fileArrListFiles[i11].length();
                }
                j11 += length;
            }
        }
        return j11;
    }

    /* renamed from: y */
    public final void m87523y(ClearCacheData clearType) {
        if (m87521w()) {
            C21913d c21913d = this.f80926j;
            if (c21913d != null) {
                c21913d.mo65969a();
                return;
            }
            return;
        }
        C21917h c21917h = this.f80923g;
        if (c21917h != null && c21917h.isAlive()) {
            return;
        }
        C21917h c21917h2 = new C21917h(this.f80918b, clearType);
        this.f80923g = c21917h2;
        c21917h2.start();
    }

    /* renamed from: z */
    public final void m87524z(List<ClearCacheItem> cacheItems) {
        if (m87521w()) {
            C21913d c21913d = this.f80926j;
            if (c21913d != null) {
                c21913d.mo65969a();
                return;
            }
            return;
        }
        C21917h c21917h = this.f80923g;
        if (c21917h != null && c21917h.isAlive()) {
            return;
        }
        C21917h c21917h2 = new C21917h(this.f80918b, cacheItems);
        this.f80923g = c21917h2;
        c21917h2.start();
    }
}
