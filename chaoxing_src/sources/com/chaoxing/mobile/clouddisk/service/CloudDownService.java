package com.chaoxing.mobile.clouddisk.service;

import ae.C0133a;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6401b;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.chaoxing.android.media.audioplayer.p210ui.C6411l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10362m;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.mobile.clouddisk.p219ui.CloudDownCenterActivity;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.study.account.AccountManager;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.C28860m;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.dispatcher.C28834b;
import com.liulishuo.okdownload.core.exception.ServerCanceledException;
import com.xiaomi.mipush.sdk.Constants;
import de.C32522f;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.http.HttpHeaders;
import p559ez.C32916a;
import p559ez.C32918c;
import p639hz.AbstractC33727e;
import p667iz.C34994c;
import p741lf.C37452a;
import p741lf.C37453b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudDownService extends Service {

    /* renamed from: e */
    public static final String f35186e = "cx-cloud-download";

    /* renamed from: f */
    public static final String f35187f = "云盘文件下载";

    /* renamed from: g */
    public static final String f35188g = "com.chaoxing.mobile.clouddisk.download";

    /* renamed from: h */
    public static final String f35189h = "downData";

    /* renamed from: i */
    public static Map<String, C28854g> f35190i = new HashMap();

    /* renamed from: j */
    public static Map<String, C28854g> f35191j = new HashMap();

    /* renamed from: a */
    public int f35192a;

    /* renamed from: b */
    public InterfaceC10406f f35193b;

    /* renamed from: c */
    public final IBinder f35194c = new BinderC10404d();

    /* renamed from: d */
    public BroadcastReceiver f35195d = new C10401a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.service.CloudDownService$a */
    public class C10401a extends BroadcastReceiver {
        public C10401a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(CloudDownService.f35189h);
            if (C33960f.m137131g(parcelableArrayListExtra)) {
                return;
            }
            CloudDownService.this.m39740v(parcelableArrayListExtra);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.service.CloudDownService$b */
    public class C10402b implements Observer<List<DownCloudData>> {
        public C10402b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<DownCloudData> list) {
            CloudDownService.this.m39731m(list);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.service.CloudDownService$c */
    public class C10403c implements Observer<DownCloudData> {

        /* renamed from: a */
        public final /* synthetic */ C28854g f35198a;

        public C10403c(final C28854g val$task) {
            this.f35198a = val$task;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DownCloudData data) {
            if (data != null) {
                if (this.f35198a.m115274M() != null) {
                    CloudDownService.f35191j.remove(this.f35198a.m115274M());
                    CloudDownService.f35190i.remove(this.f35198a.m115274M());
                }
                this.f35198a.m115282X();
                this.f35198a.m115293m();
                data.setDownState(DownCloudData.DownState.STATE_DOWNLOADING.ordinal());
                CloudDownService.m39726j(CloudDownService.this.getApplicationContext(), data);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.service.CloudDownService$d */
    public class BinderC10404d extends Binder {
        public BinderC10404d() {
        }

        /* renamed from: a */
        public CloudDownService m39747a() {
            return CloudDownService.this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.service.CloudDownService$e */
    public class C10405e extends AbstractC33727e {

        /* renamed from: b */
        public long f35201b;

        public C10405e() {
        }

        public /* synthetic */ C10405e(CloudDownService cloudDownService, C10401a c10401a) {
            this();
        }

        @Override // p667iz.C34994c.a
        /* renamed from: c */
        public void mo39748c(@NonNull C28854g task, @NonNull EndCause cause, @Nullable Exception realCause, @NonNull C28860m taskSpeed) {
            DownCloudData downCloudData = new DownCloudData();
            if (cause == EndCause.COMPLETED) {
                C6335d.m22919d().mo22952m("cloud_down service taskEnd complete" + C0133a.m642g(downCloudData));
                CloudDownService.this.m39739u(task, downCloudData);
                return;
            }
            if (cause == EndCause.CANCELED) {
                C6335d.m22919d().mo22952m("cloud_down service taskEnd cancel" + C0133a.m642g(downCloudData));
                CloudDownService.this.m39738t(task, downCloudData);
                return;
            }
            C6335d.m22919d().mo22952m("cloud_down service taskEnd other " + cause.ordinal());
            if (!(realCause instanceof ServerCanceledException)) {
                CloudDownService.this.m39737s(task, realCause, downCloudData);
            } else {
                C28856i.m115325l().m115326a().remove(task.mo115043c());
                CloudDownService.this.m39744z(task);
            }
        }

        @Override // p667iz.C34994c.a
        /* renamed from: f */
        public void mo39749f(@NonNull C28854g task, @NonNull C32918c info, boolean fromBreakpoint, @NonNull C34994c.b model) {
            this.f35201b = info.m133882l();
        }

        @Override // p667iz.C34994c.a
        /* renamed from: g */
        public void mo39750g(@NonNull C28854g task, long currentOffset, @NonNull C28860m taskSpeed) {
            m39753o(task, currentOffset, taskSpeed);
        }

        /* renamed from: o */
        public final void m39753o(C28854g task, long currentOffset, C28860m taskSpeed) {
            String strM115363p = taskSpeed.m115363p();
            DownCloudData downCloudData = new DownCloudData();
            downCloudData.setDownState(DownCloudData.DownState.STATE_DOWNLOADING.ordinal());
            downCloudData.setDownSize(currentOffset);
            downCloudData.setSpeed(strM115363p);
            downCloudData.setPuid(AccountManager.m97946E().m97969F().getPuid());
            if (task.m115274M() != null) {
                downCloudData.setObjectId((String) task.m115274M());
                downCloudData.setId((String) task.m115274M());
            }
            C6335d.m22919d().mo22952m("cloud_down service handleProgress " + C0133a.m642g(downCloudData));
            C37452a.m153829d().m153833e(CloudDownService.this.getApplicationContext(), downCloudData);
            if (CloudDownService.this.f35193b != null) {
                CloudDownService.this.f35193b.mo39755b(downCloudData);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskStart(@NonNull C28854g task) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectStart(@NonNull C28854g task, int blockIndex, @NonNull Map<String, List<String>> requestHeaderFields) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectEnd(@NonNull C28854g task, int blockIndex, int responseCode, @NonNull Map<String, List<String>> responseHeaderFields) {
        }

        @Override // p667iz.C34994c.a
        /* renamed from: j */
        public void mo39751j(@NonNull C28854g task, int blockIndex, C32916a info, @NonNull C28860m blockSpeed) {
        }

        @Override // p667iz.C34994c.a
        /* renamed from: l */
        public void mo39752l(@NonNull C28854g task, int blockIndex, long currentBlockOffset, @NonNull C28860m blockSpeed) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.service.CloudDownService$f */
    public interface InterfaceC10406f {
        /* renamed from: a */
        void mo39754a(DownCloudData data);

        /* renamed from: b */
        void mo39755b(DownCloudData data);

        /* renamed from: c */
        void mo39756c(DownCloudData data);

        /* renamed from: d */
        void mo39757d(DownCloudData data);
    }

    /* renamed from: j */
    public static void m39726j(Context context, DownCloudData data) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(data);
        m39727k(context, arrayList);
    }

    /* renamed from: k */
    public static void m39727k(Context context, ArrayList<DownCloudData> data) {
        Intent intent = new Intent(f35188g);
        intent.putParcelableArrayListExtra(f35189h, data);
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
    }

    /* renamed from: A */
    public void m39728A(ArrayList<DownCloudData> data) {
        if (C33960f.m137141q(f35190i.values())) {
            f35191j.clear();
            f35191j.putAll(f35190i);
            C28854g.m115265q((C28854g[]) f35190i.values().toArray(new C28854g[0]), new C10405e(this, null));
        } else if (C33960f.m137141q(data)) {
            m39727k(this, data);
        }
    }

    /* renamed from: B */
    public void m39729B(InterfaceC10406f onDownloadListener) {
        this.f35193b = onDownloadListener;
    }

    /* renamed from: l */
    public void m39730l(String objectId) {
        Iterator<C28854g> it = f35190i.values().iterator();
        while (it.hasNext()) {
            C28854g next = it.next();
            if (next != null && next.m115274M() != null && Objects.equals(objectId, next.m115274M())) {
                next.m115293m();
                next.m115282X();
                it.remove();
                return;
            }
        }
    }

    /* renamed from: m */
    public final void m39731m(List<DownCloudData> list) {
        HashMap map = new HashMap();
        for (DownCloudData downCloudData : list) {
            if (!"-1000".equals(downCloudData.getResId()) && !CloudFragment.f35803o1.equals(downCloudData.getResId()) && C33960f.m137137m(downCloudData.getObjectId()) && !f35190i.containsKey(downCloudData.getObjectId()) && (downCloudData.getDownState() == DownCloudData.DownState.STATE_PREPARE.ordinal() || downCloudData.getDownState() == DownCloudData.DownState.STATE_DOWNLOADING.ordinal() || downCloudData.getDownState() == DownCloudData.DownState.STATE_PAUSE.ordinal())) {
                File directory = C10362m.m39539b(this, downCloudData.getObjectId()).getDirectory();
                String name = downCloudData.getName();
                if (!directory.exists()) {
                    directory.mkdirs();
                    name = new File(directory, downCloudData.getName()).getName();
                }
                File fileM39732n = m39732n(directory);
                String strM39733o = m39733o(name);
                C28854g c28854gM115306b = new C28854g.a(downCloudData.getRemoteUrl(), fileM39732n).m115309e(strM39733o).m115312h(m39734p(fileM39732n, strM39733o)).m115313i(1000).m115308d(1).m115314j(false).m115306b();
                c28854gM115306b.m115288d0(downCloudData.getObjectId());
                map.put(downCloudData.getObjectId(), c28854gM115306b);
            }
        }
        if (map.isEmpty()) {
            return;
        }
        f35190i.putAll(map);
        f35191j.putAll(map);
        C28854g.m115265q((C28854g[]) map.values().toArray(new C28854g[0]), new C10405e(this, null));
    }

    /* renamed from: o */
    public final String m39733o(String fileName) {
        return fileName + ".temp";
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.f35194c;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            NotificationChannel notificationChannelM23248a = C6402c.m23248a(f35186e, f35187f, 4);
            notificationChannelM23248a.setLockscreenVisibility(-1);
            notificationChannelM23248a.setName(f35187f);
            notificationChannelM23248a.setDescription(getString(C8207R.string.cloud_down));
            notificationChannelM23248a.setSound(null, null);
            notificationChannelM23248a.enableVibration(false);
            notificationChannelM23248a.enableLights(false);
            notificationManager.createNotificationChannel(notificationChannelM23248a);
            PendingIntent activity = PendingIntent.getActivity(getApplicationContext(), 0, new Intent(this, (Class<?>) CloudDownCenterActivity.class), 0);
            C6401b.m23247a();
            startForeground(this.f35192a, C6411l.m23257a(getApplicationContext(), f35186e).setContentTitle(getString(C8207R.string.cloud_downloading)).setSmallIcon(C8207R.drawable.ic_launcher_study).setContentIntent(activity).setAutoCancel(true).build());
        }
        return super.onStartCommand(intent, flags, startId);
    }

    /* renamed from: p */
    public final Map<String, List<String>> m39734p(File parentPath, String downFileName) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(C32522f.m132401h());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(C32522f.m132397d());
        map.put("User-Agent", arrayList);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, arrayList2);
        long jM39736r = m39736r(parentPath, downFileName);
        if (jM39736r > 0) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add("bytes=" + jM39736r + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            map.put("rang", arrayList3);
        }
        return map;
    }

    /* renamed from: q */
    public List<C28854g> m39735q() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f35191j.values());
        return arrayList;
    }

    /* renamed from: r */
    public final long m39736r(File parentPath, String downFileName) {
        File file = new File(parentPath, downFileName);
        if (file.exists()) {
            return file.length();
        }
        return -1L;
    }

    /* renamed from: s */
    public final void m39737s(C28854g task, Exception realCause, DownCloudData data) {
        if (realCause != null) {
            data.setDownState(DownCloudData.DownState.STATE_ERROR.ordinal());
            data.setPuid(AccountManager.m97946E().m97969F().getPuid());
            data.setLastInsertTime(System.currentTimeMillis());
            data.setObjectId((String) task.m115274M());
            data.setId((String) task.m115274M());
            if (task.m115274M() != null) {
                f35191j.remove(task.m115274M());
            }
            InterfaceC10406f interfaceC10406f = this.f35193b;
            if (interfaceC10406f != null) {
                interfaceC10406f.mo39754a(data);
            }
        }
    }

    /* renamed from: v */
    public final void m39740v(List<DownCloudData> data) {
        ArrayList arrayList = new ArrayList();
        for (DownCloudData downCloudData : data) {
            if (downCloudData.getDownState() != DownCloudData.DownState.STATE_COMPLETE.ordinal() && !"-1000".equals(downCloudData.getResId()) && !CloudFragment.f35803o1.equals(downCloudData.getResId())) {
                arrayList.add(downCloudData);
            }
        }
        if (arrayList.size() > 0) {
            C37453b.m153853k().m153857j(getApplicationContext(), arrayList).observeForever(new C10402b());
        } else {
            m39731m(data);
        }
    }

    /* renamed from: w */
    public void m39741w() {
        f35191j.clear();
        if (C33960f.m137141q(f35190i.values())) {
            C28854g.m115264n((C28854g[]) f35190i.values().toArray(new C28854g[0]));
        }
    }

    /* renamed from: y */
    public final void m39743y() {
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f35195d, new IntentFilter(f35188g));
    }

    /* renamed from: n */
    public final File m39732n(File parentFile) {
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        return parentFile;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f35192a = getResources().getInteger(C8207R.integer.foreground_service_cloud_down);
        C28834b.m115125D(3);
        m39743y();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    /* renamed from: t */
    public final void m39738t(C28854g task, DownCloudData data) {
        if (task.m115274M() != null) {
            File file = new File(m39732n(C10362m.m39539b(getApplicationContext(), (String) task.m115274M()).getDirectory()), task.mo115042b());
            if (file.exists()) {
                data.setDownState(DownCloudData.DownState.STATE_PAUSE.ordinal());
                data.setPuid(AccountManager.m97946E().m97969F().getPuid());
                data.setLastInsertTime(System.currentTimeMillis());
                data.setName(file.getName());
                data.setLocalPath(file.getAbsolutePath());
                data.setObjectId((String) task.m115274M());
                data.setId((String) task.m115274M());
                f35191j.remove(task.m115274M());
                InterfaceC10406f interfaceC10406f = this.f35193b;
                if (interfaceC10406f != null) {
                    interfaceC10406f.mo39757d(data);
                }
            }
        }
    }

    /* renamed from: u */
    public final void m39739u(C28854g task, DownCloudData data) {
        if (task.m115274M() != null) {
            File directory = C10362m.m39539b(getApplicationContext(), (String) task.m115274M()).getDirectory();
            String strSubstring = task.mo115042b().substring(0, task.mo115042b().lastIndexOf(".temp"));
            File file = new File(m39732n(directory), task.mo115042b());
            if (file.exists()) {
                File file2 = new File(directory, strSubstring);
                file.renameTo(file2);
                data.setDownState(DownCloudData.DownState.STATE_COMPLETE.ordinal());
                data.setPuid(AccountManager.m97946E().m97969F().getPuid());
                data.setLastInsertTime(System.currentTimeMillis());
                data.setName(file2.getName());
                data.setDownSize(file2.length());
                data.setTotalSize(file2.length());
                data.setSpeed("");
                data.setObjectId((String) task.m115274M());
                data.setId((String) task.m115274M());
                data.setLocalPath(file2.getAbsolutePath());
                f35190i.remove(task.m115274M());
                f35191j.remove(task.m115274M());
                task.m115282X();
                InterfaceC10406f interfaceC10406f = this.f35193b;
                if (interfaceC10406f != null) {
                    interfaceC10406f.mo39756c(data);
                }
            }
        }
    }

    /* renamed from: x */
    public void m39742x(DownCloudData data, boolean pause) {
        String objectId = data.getObjectId();
        if (f35190i.containsKey(objectId)) {
            f35191j.remove(objectId);
            Iterator<C28854g> it = f35190i.values().iterator();
            while (it.hasNext()) {
                C28854g next = it.next();
                if (next != null && next.m115274M() != null && Objects.equals(objectId, next.m115274M())) {
                    if (pause) {
                        next.m115293m();
                        return;
                    } else {
                        next.m115295p(new C10405e(this, null));
                        return;
                    }
                }
                it.remove();
                m39726j(this, data);
            }
            return;
        }
        m39726j(this, data);
    }

    /* renamed from: z */
    public final void m39744z(C28854g task) {
        C37453b.m153853k().m153856i(this, task).observeForever(new C10403c(task));
    }
}
