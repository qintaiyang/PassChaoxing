package com.chaoxing.mobile.rklive;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rklive.C21757u1;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26107m;
import com.liulishuo.okdownload.C28825b;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.InterfaceC28851d;
import com.liulishuo.okdownload.StatusUtil;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.dispatcher.C28834b;
import de.C32522f;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpHeaders;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p639hz.AbstractC33723a;
import p667iz.C34992a;
import p925rl.C39583a;
import p925rl.C39584b;
import p925rl.C39585c;
import p925rl.C39586d;
import p925rl.C39587e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkDownloadService extends Service {

    /* renamed from: e */
    public static final int f79851e = 1;

    /* renamed from: f */
    public static final String f79852f = "time_stamp";

    /* renamed from: g */
    public static final String f79853g = "course_info";

    /* renamed from: h */
    public static final String f79854h = "chapter_info";

    /* renamed from: i */
    public static final String f79855i = "download_info";

    /* renamed from: j */
    public static final String f79856j = "password_info";

    /* renamed from: k */
    public static final String f79857k = "share_info";

    /* renamed from: l */
    public static final Map<String, RkCourseInfoEntity> f79858l = new HashMap();

    /* renamed from: m */
    public static final Map<String, RkChapterEntity> f79859m = new HashMap();

    /* renamed from: n */
    public static final Map<String, C28854g> f79860n = new HashMap();

    /* renamed from: o */
    public static final Map<String, String> f79861o = new HashMap();

    /* renamed from: p */
    public static final Map<String, String> f79862p = new HashMap();

    /* renamed from: a */
    public InterfaceC28851d f79863a;

    /* renamed from: b */
    public C28825b.d f79864b;

    /* renamed from: c */
    public String f79865c;

    /* renamed from: d */
    public C28825b.f f79866d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkDownloadService$a */
    public class C21632a extends AbstractC33723a {
        public C21632a() {
        }

        @Override // p667iz.C34992a.a
        /* renamed from: a */
        public void mo85607a(@NonNull C28854g task, @NonNull EndCause cause, @Nullable Exception realCause, @NonNull C34992a.b model) throws NoSuchAlgorithmException {
            if (cause == EndCause.CANCELED) {
                RkDownloadService.this.m85601l(task, 0, -1L, -1L);
                if (task.m115275N(1) == null) {
                    return;
                }
                if (((Boolean) task.m115275N(1)).booleanValue()) {
                    EventBus.getDefault().post(new C39584b(task.m115274M().toString()));
                    task.m115283Y(1);
                }
            }
            if (cause == EndCause.COMPLETED) {
                String string = task.m115274M().toString();
                RkDownloadService.this.m85601l(task, 0, -1L, -1L);
                EventBus.getDefault().post(new C39585c(task, -1L, -1L));
                RkDownloadService.this.m85596g(string);
            }
        }

        @Override // p667iz.C34992a.a
        /* renamed from: f */
        public void mo85611f(@NonNull C28854g task, long currentOffset, long totalLength) throws NoSuchAlgorithmException {
            RkDownloadService.this.m85602m(task, currentOffset, totalLength);
            EventBus.getDefault().post(new C39585c(task, currentOffset, totalLength));
        }

        @Override // p667iz.C34992a.a
        /* renamed from: c */
        public void mo85609c(@NonNull C28854g task, @NonNull ResumeFailedCause cause) {
        }

        @Override // p667iz.C34992a.a
        /* renamed from: e */
        public void mo85610e(@NonNull C28854g task, @NonNull C34992a.b model) {
        }

        @Override // p667iz.C34992a.a
        /* renamed from: b */
        public void mo85608b(@NonNull C28854g task, int blockCount, long currentOffset, long totalLength) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkDownloadService$b */
    public class C21633b implements C21757u1.b {
        public C21633b() {
        }

        @Override // com.chaoxing.mobile.rklive.C21757u1.b
        /* renamed from: a */
        public void mo85612a(String tag) {
            RkDownloadService.f79862p.remove(tag);
            RkDownloadService.this.m85606q(tag);
            EventBus.getDefault().post(new C39587e(tag));
        }

        @Override // com.chaoxing.mobile.rklive.C21757u1.b
        public void onError(String tag) throws InterruptedException {
            RkDownloadService.f79862p.remove(tag);
            RkDownloadService.this.m85597h(tag);
            EventBus.getDefault().post(new C39586d(tag));
            C6518a.m23605j(RkDownloadService.this.getApplicationContext(), C8207R.string.ys_download_error).m23623s();
        }

        @Override // com.chaoxing.mobile.rklive.C21757u1.b
        public void onStart() {
        }
    }

    /* renamed from: m */
    public final void m85602m(C28854g task, long currentOffset, long totalLength) throws NoSuchAlgorithmException {
        m85601l(task, 1, currentOffset, totalLength);
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* renamed from: g */
    public final void m85596g(String tag) {
        String str = tag.split("_")[0];
        f79860n.remove(tag);
        Map<String, RkChapterEntity> map = f79859m;
        map.remove(tag);
        Iterator<Map.Entry<String, RkChapterEntity>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().split("_")[0].equals(str)) {
                return;
            }
        }
        f79858l.remove(str);
        f79861o.remove(str);
    }

    /* renamed from: i */
    public final String m85598i() {
        String absolutePath = new File(new File(getApplication().getFilesDir(), "rkdownload"), AccountManager.m97946E().m97969F().getPuid()).getAbsolutePath();
        File file = new File(absolutePath);
        if (!file.exists() && !file.isDirectory()) {
            file.mkdirs();
        }
        return absolutePath;
    }

    /* renamed from: j */
    public final void m85599j() {
        this.f79866d = new C28825b.f();
        HashMap map = new HashMap(2);
        map.put("User-Agent", Collections.singletonList(C26107m.f100226a));
        map.put(HttpHeaders.ACCEPT_LANGUAGE, Collections.singletonList(C32522f.m132397d()));
        this.f79866d.m115040z(map);
        C28834b.m115125D(2);
        this.f79863a = new C21632a();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        this.f79864b = this.f79866d.m115017B(m85598i()).m115016A(1200).m115026l();
        if (intent == null) {
            return 2;
        }
        this.f79865c = intent.getStringExtra("time_stamp");
        String stringExtra = intent.getStringExtra(f79857k);
        RkCourseInfoEntity rkCourseInfoEntity = (RkCourseInfoEntity) intent.getParcelableExtra(f79853g);
        f79858l.put(String.valueOf(rkCourseInfoEntity.getId()), rkCourseInfoEntity);
        f79861o.put(String.valueOf(rkCourseInfoEntity.getId()), stringExtra);
        Iterator it = intent.getParcelableArrayListExtra(f79854h).iterator();
        while (it.hasNext()) {
            RkChapterEntity rkChapterEntity = (RkChapterEntity) it.next();
            f79859m.put(rkChapterEntity.getTag(), rkChapterEntity);
        }
        Map<? extends String, ? extends String> map = (Map) intent.getSerializableExtra(f79856j);
        if (map != null && map.size() > 0) {
            f79862p.putAll(map);
        }
        m85603n((Map) intent.getSerializableExtra(f79855i));
        return 2;
    }

    /* renamed from: q */
    public final void m85606q(String tag) {
        List<RkChapterEntity> listM85985m = C21704d.m85979l(getApplicationContext()).m85985m("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and " + C21760v1.f80264f + "=" + tag.split("_")[0] + " and id=" + tag.split("_")[1]);
        if (listM85985m == null || listM85985m.size() <= 0) {
            return;
        }
        RkChapterEntity rkChapterEntity = listM85985m.get(0);
        rkChapterEntity.setUnzipStatus(1);
        C21704d.m85979l(getApplicationContext()).m85982i(rkChapterEntity);
    }

    @Subscribe
    public void cancelDownloadTask(C39583a event) {
        String strM160567a = event.m160567a();
        boolean zM160568b = event.m160568b();
        C28854g c28854g = f79860n.get(strM160567a);
        if (c28854g != null) {
            c28854g.m115292k(1, Boolean.valueOf(zM160568b));
            C28854g.m115264n(new C28854g[]{c28854g});
        }
    }

    /* renamed from: h */
    public final void m85597h(String tag) throws InterruptedException {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String str = tag.split("_")[0];
        C21704d.m85979l(getApplicationContext()).m85983j(puid, str, tag.split("_")[1]);
        List<RkChapterEntity> listM85985m = C21704d.m85979l(getApplicationContext()).m85985m("puid=" + puid + " and " + C21760v1.f80264f + "=" + str);
        if (listM85985m != null && listM85985m.size() != 0) {
            return;
        }
        C21710f.m85989l(getApplicationContext()).m85993j(puid, str);
    }

    /* renamed from: k */
    public final void m85600k() {
        EventBus.getDefault().register(this);
    }

    /* renamed from: l */
    public final void m85601l(C28854g task, int isStartDownload, long currentOffset, long totalLength) throws NoSuchAlgorithmException {
        String courseName;
        String string = task.m115274M().toString();
        String str = string.split("_")[0];
        RkCourseInfoEntity rkCourseInfoEntity = f79858l.get(str);
        if (rkCourseInfoEntity != null) {
            rkCourseInfoEntity.setTimeStamp(this.f79865c);
            rkCourseInfoEntity.setShare(f79861o.get(str));
            rkCourseInfoEntity.setPuid(AccountManager.m97946E().m97969F().getPuid());
            C21710f.m85989l(getApplicationContext()).m85992i(rkCourseInfoEntity);
        }
        RkChapterEntity rkChapterEntity = f79859m.get(string);
        if (rkChapterEntity != null) {
            File fileM115298t = task.m115298t();
            if (fileM115298t != null) {
                String path = fileM115298t.getPath();
                rkChapterEntity.setFilePath(path.substring(0, path.lastIndexOf(C3734b.f7400h)));
            }
            if (rkCourseInfoEntity != null) {
                rkChapterEntity.setClassify(rkCourseInfoEntity.getClassify());
            }
            if (currentOffset > 0) {
                rkChapterEntity.setCurrentSize(currentOffset);
            }
            if (totalLength > 0) {
                rkChapterEntity.setTotalSize(totalLength);
            }
            rkChapterEntity.setDownloadStatus(StatusUtil.m114979d(task).ordinal());
            rkChapterEntity.setUnzipStatus(0);
            String expiryTime = "";
            if (rkCourseInfoEntity == null) {
                courseName = "";
            } else {
                courseName = rkCourseInfoEntity.getCourseName();
            }
            rkChapterEntity.setCourseName(courseName);
            rkChapterEntity.setTimeStamp(this.f79865c);
            rkChapterEntity.setShare(f79861o.get(String.valueOf(rkChapterEntity.getCourseId())));
            if (rkCourseInfoEntity != null) {
                expiryTime = rkCourseInfoEntity.getExpiryTime();
            }
            rkChapterEntity.setExpiryTime(expiryTime);
            rkChapterEntity.setStartDownload(isStartDownload);
            rkChapterEntity.setDownloadUrl(task.mo115046h());
            rkChapterEntity.setPuid(AccountManager.m97946E().m97969F().getPuid());
            rkChapterEntity.setSubRoomId(f79862p.get(task.m115274M()));
            C21704d.m85979l(getApplicationContext()).m85982i(rkChapterEntity);
        }
        if (StatusUtil.m114981f(task)) {
            m85605p(task);
        }
    }

    /* renamed from: n */
    public final void m85603n(Map<String, String> downloadInfoMap) {
        C28854g[] c28854gArr = new C28854g[downloadInfoMap.size()];
        int i11 = 0;
        for (Map.Entry<String, String> entry : downloadInfoMap.entrySet()) {
            C28854g c28854gM114999b = this.f79864b.m114999b(entry.getValue());
            c28854gM114999b.m115288d0(entry.getKey());
            c28854gArr[i11] = c28854gM114999b;
            f79860n.put(entry.getKey(), c28854gM114999b);
            i11++;
        }
        C28854g.m115265q(c28854gArr, this.f79863a);
    }

    /* renamed from: o */
    public final void m85604o() {
        EventBus.getDefault().unregister(this);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m85600k();
        m85599j();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m85604o();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, C28854g> entry : f79860n.entrySet()) {
            if (entry.getValue() != null) {
                arrayList.add(entry.getValue());
            }
        }
        if (arrayList.size() > 0) {
            C28854g[] c28854gArr = new C28854g[arrayList.size()];
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                c28854gArr[i11] = (C28854g) arrayList.get(i11);
            }
            C28854g.m115264n(c28854gArr);
        }
    }

    /* renamed from: p */
    public final void m85605p(C28854g task) throws NoSuchAlgorithmException {
        String string = task.m115274M().toString();
        C21757u1.m86092f(getApplication(), task.m115298t(), m85598i(), C26104j.m106658d(C26104j.m106658d(f79862p.get(string))), string, new C21633b());
    }
}
