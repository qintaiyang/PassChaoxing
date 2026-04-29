package com.chaoxing.study.settings.cache;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import at.C2804e;
import at.C2805f;
import at.InterfaceC2800a;
import at.InterfaceC2801b;
import at.InterfaceC2803d;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.bookshelf.C6663p;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.settings.cache.book.C24860b;
import com.chaoxing.study.settings.cache.book.C24861c;
import com.chaoxing.webkit.layer.StorageUnit;
import com.hyphenate.chat.EMClient;
import com.hyphenate.util.PathUtil;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p878q9.C39258a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CacheService extends Service {

    /* renamed from: d */
    public static final String f94485d = "system";

    /* renamed from: e */
    public static final String f94486e = "download";

    /* renamed from: a */
    public MediatorLiveData<List<CacheItem>> f94487a = new MediatorLiveData<>();

    /* renamed from: b */
    public MediatorLiveData<CacheItem> f94488b = new MediatorLiveData<>();

    /* renamed from: c */
    public MediatorLiveData<CacheItem> f94489c = new MediatorLiveData<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheService$a */
    public class C24850a implements InterfaceC40499d<List<CacheItem>> {
        public C24850a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<CacheItem> cacheList) {
            CacheService.this.f94487a.setValue(cacheList);
            CacheService.this.m101608m();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.settings.cache.CacheService$b */
    public class C24851b implements InterfaceC40498c<List<CacheItem>> {
        public C24851b() {
        }

        /* renamed from: a */
        public List<CacheItem> m101621a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            CacheItem cacheItemM101616u = CacheService.this.m101616u();
            arrayList.add(cacheItemM101616u);
            CacheService.this.f94488b.postValue(cacheItemM101616u);
            CacheItem cacheItemM101614s = CacheService.this.m101614s();
            arrayList.add(cacheItemM101614s);
            CacheService.this.f94489c.postValue(cacheItemM101614s);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<CacheItem> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<CacheItem> listM101621a = m101621a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM101621a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheService$c */
    public class C24852c implements InterfaceC40499d<List<CacheItem>> {
        public C24852c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<CacheItem> calcCacheList) {
            CacheItem next;
            List<CacheItem> list = (List) CacheService.this.f94487a.getValue();
            if (list == null) {
                return;
            }
            boolean z11 = true;
            for (CacheItem cacheItem : list) {
                Iterator<CacheItem> it = calcCacheList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Objects.equals(cacheItem.getKey(), next.getKey())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next != null) {
                    cacheItem.setSize(next.getSize());
                } else {
                    z11 = false;
                }
            }
            CacheService.this.f94487a.postValue(list);
            if (z11) {
                return;
            }
            CacheService.this.m101608m();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.settings.cache.CacheService$d */
    public class C24853d implements InterfaceC40498c<List<CacheItem>> {

        /* renamed from: a */
        public final /* synthetic */ List f94493a;

        public C24853d(final List val$cacheList) {
            this.f94493a = val$cacheList;
        }

        /* renamed from: a */
        public List<CacheItem> m101623a() {
            long size;
            NBSRunnableInstrumentation.preRunMethod(this);
            for (CacheItem cacheItem : this.f94493a) {
                List<CacheFile> fileList = cacheItem.getFileList();
                Iterator<CacheFile> it = fileList.iterator();
                while (true) {
                    size = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    CacheFile next = it.next();
                    if (next.getPath() != null) {
                        size = CacheService.this.m101615t(new File(next.getPath()));
                    }
                    next.setSize(size);
                    InterfaceC2801b clearExecutor = next.getClearExecutor();
                    if (clearExecutor instanceof InterfaceC2803d) {
                        ((InterfaceC2803d) clearExecutor).mo2938b(size);
                    }
                    C6335d.m22919d().m23008u().mo22935D("cache directory size: " + size + "(" + StorageUnit.BYTES.toMegabytesF(size) + "MB) dir: " + next.getPath());
                }
                Iterator<CacheFile> it2 = fileList.iterator();
                while (it2.hasNext()) {
                    size += it2.next().getSize();
                }
                cacheItem.setSize(size);
            }
            List<CacheItem> list = this.f94493a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return list;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<CacheItem> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<CacheItem> listM101623a = m101623a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM101623a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheService$e */
    public class C24854e implements InterfaceC40499d<Long> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f94495a;

        public C24854e(final MutableLiveData val$result) {
            this.f94495a = val$result;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            MutableLiveData mutableLiveData = this.f94495a;
            mutableLiveData.postValue(((C2804e) mutableLiveData.getValue()).m2940b(1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Long clearSize) {
            C6335d.m22919d().m23008u().mo22935D("clear cache total size: " + StorageUnit.BYTES.toMegabytesF(clearSize.longValue()) + NBSSpanMetricUnit.Megabytes);
            MutableLiveData mutableLiveData = this.f94495a;
            mutableLiveData.postValue(((C2804e) mutableLiveData.getValue()).m2940b(1));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.settings.cache.CacheService$f */
    public class C24855f implements InterfaceC40498c<Long> {

        /* renamed from: a */
        public final /* synthetic */ List f94497a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f94498b;

        public C24855f(final List val$itemList, final MutableLiveData val$result) {
            this.f94497a = val$itemList;
            this.f94498b = val$result;
        }

        /* renamed from: a */
        public Long m101625a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            long jM101610o = 0;
            for (CacheItem cacheItem : this.f94497a) {
                List<CacheFile> fileList = cacheItem.getFileList();
                if (fileList == null) {
                    fileList = new ArrayList<>();
                }
                Iterator<CacheFile> it = fileList.iterator();
                while (it.hasNext()) {
                    jM101610o += CacheService.this.m101610o(it.next(), cacheItem.isDeleteInclusive(), this.f94498b);
                }
                InterfaceC2800a deletedCallback = cacheItem.getDeletedCallback();
                if (deletedCallback != null) {
                    deletedCallback.mo2936a();
                }
            }
            Long lValueOf = Long.valueOf(jM101610o);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Long doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lM101625a = m101625a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lM101625a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheService$g */
    public class C24856g implements InterfaceC40499d<Long> {

        /* renamed from: a */
        public final /* synthetic */ String f94500a;

        /* renamed from: b */
        public final /* synthetic */ List f94501b;

        /* renamed from: c */
        public final /* synthetic */ MutableLiveData f94502c;

        public C24856g(final String val$cacheItemKey, final List val$cacheFiles, final MutableLiveData val$result) {
            this.f94500a = val$cacheItemKey;
            this.f94501b = val$cacheFiles;
            this.f94502c = val$result;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Long clearSize) {
            CacheService.this.m101618w(this.f94500a, this.f94501b);
            this.f94502c.postValue(clearSize);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            this.f94502c.postValue(0L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.settings.cache.CacheService$h */
    public class C24857h implements InterfaceC40498c<Long> {

        /* renamed from: a */
        public final /* synthetic */ List f94504a;

        /* renamed from: b */
        public final /* synthetic */ CacheItem f94505b;

        public C24857h(final List val$cacheFiles, final CacheItem val$cacheItem) {
            this.f94504a = val$cacheFiles;
            this.f94505b = val$cacheItem;
        }

        /* renamed from: a */
        public Long m101627a() {
            InterfaceC2800a deletedCallback;
            boolean zIsDeleteInclusive;
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = this.f94504a.iterator();
            long jM101610o = 0;
            while (true) {
                deletedCallback = null;
                if (!it.hasNext()) {
                    break;
                }
                CacheFile cacheFile = (CacheFile) it.next();
                CacheService cacheService = CacheService.this;
                CacheItem cacheItem = this.f94505b;
                if (cacheItem != null) {
                    zIsDeleteInclusive = cacheItem.isDeleteInclusive();
                } else {
                    zIsDeleteInclusive = true;
                }
                jM101610o += cacheService.m101610o(cacheFile, zIsDeleteInclusive, null);
            }
            CacheItem cacheItem2 = this.f94505b;
            if (cacheItem2 != null) {
                deletedCallback = cacheItem2.getDeletedCallback();
            }
            if (deletedCallback != null) {
                deletedCallback.mo2936a();
            }
            Long lValueOf = Long.valueOf(jM101610o);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Long doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lM101627a = m101627a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lM101627a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheService$i */
    public class BinderC24858i extends Binder {
        public BinderC24858i() {
        }

        /* renamed from: a */
        public LiveData<C2804e> m101628a(List<CacheItem> cacheItemList) {
            return CacheService.this.m101609n(cacheItemList);
        }

        /* renamed from: b */
        public LiveData<Long> m101629b(String cahceItemKey, List<CacheFile> cacheFiles) {
            return CacheService.this.m101611p(cahceItemKey, cacheFiles);
        }

        /* renamed from: c */
        public LiveData<CacheItem> m101630c(String cacheItemKey) {
            return Objects.equals(cacheItemKey, "download") ? CacheService.this.m101613r() : new MutableLiveData();
        }

        /* renamed from: d */
        public LiveData<List<CacheItem>> m101631d() {
            return CacheService.this.f94487a;
        }

        /* renamed from: e */
        public void m101632e() {
            CacheService.this.m101617v();
        }
    }

    /* renamed from: m */
    public final void m101608m() {
        List<CacheItem> value = this.f94487a.getValue();
        if (value == null) {
            return;
        }
        C40496a.m164887c().mo31222a(new C24853d(value)).mo31205b(new C24852c());
    }

    /* renamed from: n */
    public final LiveData<C2804e> m101609n(List<CacheItem> cacheItemList) {
        MutableLiveData mutableLiveData = new MutableLiveData(new C2804e(0L, 0));
        C40496a.m164887c().mo31222a(new C24855f(new ArrayList(cacheItemList), mutableLiveData)).mo31205b(new C24854e(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: o */
    public final long m101610o(CacheFile cacheFile, boolean inclusive, MutableLiveData<C2804e> progress) {
        int i11;
        InterfaceC2801b clearExecutor = cacheFile.getClearExecutor();
        if (clearExecutor != null) {
            return clearExecutor.mo2937a(progress);
        }
        File file = new File(cacheFile.getPath());
        long length = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (file.isFile()) {
            if (file.delete()) {
                long length2 = file.length();
                if (progress != null) {
                    progress.postValue(progress.getValue().m2939a(length2));
                }
                return length2;
            }
        } else if (file.isDirectory()) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(file);
            while (!arrayDeque.isEmpty()) {
                File file2 = (File) arrayDeque.poll();
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles != null) {
                    int length3 = fileArrListFiles.length;
                    int i12 = 0;
                    while (i12 < length3) {
                        File file3 = fileArrListFiles[i12];
                        if (file3.isDirectory()) {
                            arrayDeque.add(file3);
                            i11 = i12;
                        } else {
                            boolean zDelete = file3.delete();
                            if (zDelete) {
                                length += file3.length();
                                if (progress != null) {
                                    progress.postValue(progress.getValue().m2939a(length));
                                }
                            }
                            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("clear cache: ");
                            sb2.append(zDelete);
                            sb2.append(" size: ");
                            i11 = i12;
                            sb2.append(StorageUnit.BYTES.toMegabytesF(length));
                            sb2.append("MB ");
                            sb2.append(file3.getAbsolutePath());
                            abstractC6346oM23008u.mo22935D(sb2.toString());
                        }
                        i12 = i11 + 1;
                    }
                    boolean zDelete2 = (file2.compareTo(file) != 0 || inclusive) ? file2.delete() : false;
                    C6335d.m22919d().m23008u().mo22935D("clear cache: " + zDelete2 + " dir: " + file2.getAbsolutePath());
                }
            }
        }
        return length;
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return new BinderC24858i();
    }

    /* renamed from: p */
    public final LiveData<Long> m101611p(String cacheItemKey, List<CacheFile> cacheFiles) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        C40496a.m164887c().mo31222a(new C24857h(cacheFiles, m101612q(cacheItemKey).getValue())).mo31205b(new C24856g(cacheItemKey, cacheFiles, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: q */
    public final MutableLiveData<CacheItem> m101612q(String cacheItemKey) {
        if (!"system".equals(cacheItemKey)) {
            "download".equals(cacheItemKey);
        }
        CacheItem cacheItem = new CacheItem();
        cacheItem.setKey(cacheItemKey);
        cacheItem.setFileList(new ArrayList());
        MutableLiveData<CacheItem> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(cacheItem);
        return mutableLiveData;
    }

    /* renamed from: r */
    public LiveData<CacheItem> m101613r() {
        return this.f94489c;
    }

    /* renamed from: s */
    public final CacheItem m101614s() {
        CacheItem cacheItem = new CacheItem();
        cacheItem.setKey("download");
        cacheItem.setTitle(getString(C8207R.string.clean_download));
        ArrayList arrayList = new ArrayList();
        for (Book book : new C6663p(getApplication()).m24300a()) {
            if (!C33960f.m137127c(book.getSsid())) {
                arrayList.add(C24861c.m101648c(getApplicationContext(), book, null));
            }
        }
        cacheItem.setFileList(arrayList);
        cacheItem.setDetails(true);
        cacheItem.setDeleteInclusive(true);
        cacheItem.setDeletedCallback(new C24860b(getApplicationContext()));
        return cacheItem;
    }

    /* renamed from: u */
    public final CacheItem m101616u() {
        CacheItem cacheItem = new CacheItem();
        cacheItem.setKey("system");
        cacheItem.setTitle(getString(C8207R.string.clean_system));
        ArrayList arrayList = new ArrayList();
        CacheFile cacheFile = new CacheFile();
        cacheFile.setName(getString(C8207R.string.clean_system));
        cacheFile.setPath(C39258a.m159704f(getApplicationContext()).getDirectory().getAbsolutePath());
        arrayList.add(cacheFile);
        CacheFile cacheFile2 = new CacheFile();
        cacheFile2.setName("Glide Internal Cache");
        cacheFile2.setPath(new File(getCacheDir(), "image_manager_disk_cache").getAbsolutePath());
        cacheFile2.setClearExecutor(new C2805f(getApplicationContext(), 0L));
        arrayList.add(cacheFile2);
        CacheFile cacheFile3 = new CacheFile();
        cacheFile3.setName("Glide External Cache");
        cacheFile3.setPath(new File(C39258a.m159704f(getApplicationContext()).getDirectory(), "image_manager_disk_cache").getAbsolutePath());
        cacheFile3.setClearExecutor(new C2805f(getApplicationContext(), 0L));
        arrayList.add(cacheFile3);
        File voicePath = PathUtil.getInstance().getVoicePath();
        if (voicePath != null) {
            CacheFile cacheFile4 = new CacheFile();
            cacheFile4.setName("聊天音频");
            cacheFile4.setPath(voicePath.getPath());
            arrayList.add(cacheFile4);
        }
        File videoPath = PathUtil.getInstance().getVideoPath();
        if (videoPath != null) {
            CacheFile cacheFile5 = new CacheFile();
            cacheFile5.setName("聊天视频");
            cacheFile5.setPath(videoPath.getPath());
            arrayList.add(cacheFile5);
        }
        String currentUser = EMClient.getInstance().getCurrentUser();
        if (!TextUtils.isEmpty(currentUser)) {
            CacheFile cacheFile6 = new CacheFile();
            cacheFile6.setName(getString(C8207R.string.tab_message));
            cacheFile6.setPath(new File(C39258a.m159704f(getApplicationContext()).getDirectory().getParent(), "cx-dev#cxstudy/files/" + currentUser).getAbsolutePath());
            arrayList.add(cacheFile6);
        }
        CacheFile cacheFile7 = new CacheFile();
        cacheFile7.setName("笔记图片");
        cacheFile7.setPath(C39258a.m159707i(getApplicationContext(), "note", "images").getDirectory().getAbsolutePath());
        arrayList.add(cacheFile7);
        cacheItem.setFileList(arrayList);
        cacheItem.setDetails(false);
        cacheItem.setDeleteInclusive(false);
        return cacheItem;
    }

    /* renamed from: w */
    public final void m101618w(String cacheItemKey, List<CacheFile> cacheFiles) {
        CacheItem cacheItem;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f94487a.getValue());
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                cacheItem = (CacheItem) it.next();
                if (Objects.equals(cacheItem.getKey(), cacheItemKey)) {
                    break;
                }
            } else {
                cacheItem = null;
                break;
            }
        }
        if (cacheFiles == null) {
            return;
        }
        for (CacheFile cacheFile : cacheFiles) {
            Iterator<CacheFile> it2 = cacheItem.getFileList().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (Objects.equals(it2.next().getPath(), cacheFile.getPath())) {
                        it2.remove();
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        m101612q(cacheItemKey).postValue(cacheItem);
    }

    /* renamed from: x */
    public final void m101619x(List<CacheItem> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f94487a.getValue());
        for (CacheItem cacheItem : list) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Objects.equals(cacheItem.getKey(), ((CacheItem) it.next()).getKey())) {
                        it.remove();
                        break;
                    }
                }
            }
        }
        this.f94487a.setValue(arrayList);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f94487a.setValue(new ArrayList());
        m101617v();
    }

    /* renamed from: t */
    public final long m101615t(File file) {
        long length = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (file.isFile()) {
            return file.length();
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(file);
        while (!arrayDeque.isEmpty()) {
            File[] fileArrListFiles = ((File) arrayDeque.poll()).listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        arrayDeque.add(file2);
                    } else {
                        length += file2.length();
                    }
                }
            }
        }
        return length;
    }

    /* renamed from: v */
    public final void m101617v() {
        C40496a.m164887c().mo31222a(new C24851b()).mo31205b(new C24850a());
    }
}
