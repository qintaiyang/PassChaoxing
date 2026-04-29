package p524dt;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.download.C6856c;
import com.chaoxing.download.InterfaceC6842a;
import com.chaoxing.upload.entity.UploadFileInfo;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dt.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32654b {

    /* renamed from: b */
    public static final int f126110b = 100;

    /* renamed from: c */
    public static final int f126111c = 1;

    /* renamed from: d */
    public static List<C32653a> f126112d = new ArrayList();

    /* renamed from: e */
    public static Queue<C32653a> f126113e = new LinkedList();

    /* renamed from: f */
    public static String f126114f = C32654b.class.getName();

    /* renamed from: a */
    public Context f126115a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dt.b$b */
    public class b extends C6856c {
        public b() {
        }

        @Override // com.chaoxing.download.C6856c, com.chaoxing.download.InterfaceC6842a
        /* renamed from: b */
        public void mo23738b(String id2) {
            synchronized (C32654b.class) {
                try {
                    C32653a c32653aM132769m = C32654b.m132769m(C32654b.f126112d, id2);
                    if (c32653aM132769m != null) {
                        C32654b.f126112d.remove(c32653aM132769m);
                        C6335d.m22919d().mo22909i(C32654b.f126114f, "onCancel  uploadingTasks size=" + C32654b.f126112d.size());
                        C32654b.this.m132779t();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            super.mo23738b(id2);
        }

        @Override // com.chaoxing.download.C6856c, com.chaoxing.download.InterfaceC6842a
        /* renamed from: d */
        public void mo23739d(String id2) {
            synchronized (C32654b.class) {
                C32654b.f126112d.remove(C32654b.m132769m(C32654b.f126112d, id2));
                C6335d.m22919d().mo22909i(C32654b.f126114f, "onCompleted  uploadingTasks size=" + C32654b.f126112d.size());
                C32654b.this.m132779t();
            }
            super.mo23739d(id2);
        }

        @Override // com.chaoxing.download.C6856c, com.chaoxing.download.InterfaceC6842a
        /* renamed from: j */
        public void mo23745j(String id2, Throwable error) {
            synchronized (C32654b.class) {
                C32654b.f126112d.remove(C32654b.m132769m(C32654b.f126112d, id2));
                C6335d.m22919d().mo22909i(C32654b.f126114f, "onError  uploadingTasks size=" + C32654b.f126112d.size());
                C32654b.this.m132779t();
            }
            super.mo23745j(id2, error);
        }
    }

    /* renamed from: t */
    public synchronized void m132779t() {
        C32653a c32653aPoll = f126113e.poll();
        if (c32653aPoll != null) {
            f126112d.add(c32653aPoll);
            C6335d.m22919d().mo22909i(f126114f, "startTask uploadingTasks.size" + f126112d.size());
            c32653aPoll.m25027f(new Void[0]);
        }
    }

    /* renamed from: d */
    public static synchronized void m132762d(String taskId, InterfaceC6842a listener) {
        try {
            C32653a c32653aM132769m = m132769m(f126112d, taskId);
            if (c32653aM132769m == null) {
                c32653aM132769m = m132769m(f126113e, taskId);
            }
            if (c32653aM132769m != null) {
                c32653aM132769m.m132752u(listener);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: g */
    public static synchronized void m132763g(String taskId) {
        C32653a c32653aM132769m = m132769m(f126112d, taskId);
        if (c32653aM132769m == null) {
            C32653a c32653aM132769m2 = m132769m(f126113e, taskId);
            if (c32653aM132769m2 != null) {
                c32653aM132769m2.mo25033l();
                c32653aM132769m2.m132755x().mo23738b(taskId);
                c32653aM132769m2.m132750A();
                f126113e.remove(c32653aM132769m2);
            }
            return;
        }
        c32653aM132769m.mo25033l();
        c32653aM132769m.m132755x().mo23738b(taskId);
        c32653aM132769m.m132750A();
        f126112d.remove(c32653aM132769m);
        C6335d.m22919d().mo22909i(f126114f, "cancelTask  uploadingTasks size=" + f126112d.size());
    }

    /* renamed from: h */
    public static synchronized void m132764h(String taskId) {
        C32653a c32653aM132769m = m132769m(f126112d, taskId);
        if (c32653aM132769m == null) {
            C32653a c32653aM132769m2 = m132769m(f126113e, taskId);
            if (c32653aM132769m2 != null) {
                c32653aM132769m2.mo25033l();
                c32653aM132769m2.m132755x().mo23738b(taskId);
                c32653aM132769m2.m132750A();
                f126113e.remove(c32653aM132769m2);
                return;
            }
            return;
        }
        c32653aM132769m.mo25033l();
        c32653aM132769m.m132755x().mo23738b(taskId);
        c32653aM132769m.m132750A();
        f126112d.remove(c32653aM132769m);
        C6335d.m22919d().mo22909i(f126114f, "deleteTask  uploadingTasks size=" + f126112d.size());
    }

    /* renamed from: i */
    public static synchronized int m132765i() {
        return f126112d.size();
    }

    /* renamed from: j */
    public static synchronized int m132766j() {
        return f126113e.size();
    }

    /* renamed from: l */
    public static C32653a m132768l(String taskId) {
        C32653a c32653aM132769m = m132769m(f126112d, taskId);
        return c32653aM132769m == null ? m132769m(f126113e, taskId) : c32653aM132769m;
    }

    /* renamed from: n */
    public static synchronized boolean m132770n(String taskId) {
        return m132773q(f126113e, taskId);
    }

    /* renamed from: o */
    public static synchronized boolean m132771o(String taskId) {
        return m132773q(f126112d, taskId);
    }

    /* renamed from: q */
    public static synchronized boolean m132773q(Collection<C32653a> tasks, String taskId) {
        return m132769m(tasks, taskId) != null;
    }

    /* renamed from: s */
    public static synchronized void m132774s(String taskId, InterfaceC6842a listener) {
        try {
            C32653a c32653aM132769m = m132769m(f126112d, taskId);
            if (c32653aM132769m == null) {
                c32653aM132769m = m132769m(f126113e, taskId);
            }
            if (c32653aM132769m != null) {
                c32653aM132769m.m132751B(listener);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: u */
    public static synchronized void m132775u() {
        C6335d.m22919d().mo22909i(f126114f, "stopAllTask  uploadingTasks size=" + f126112d.size());
        if (f126113e.isEmpty() && f126112d.isEmpty()) {
            return;
        }
        for (C32653a c32653a : f126113e) {
            if (c32653a != null) {
                c32653a.m132755x().mo23738b(c32653a.m132754w());
            }
        }
        f126113e.clear();
        if (!f126112d.isEmpty()) {
            for (C32653a c32653a2 : f126112d) {
                if (c32653a2 != null) {
                    c32653a2.mo25033l();
                }
            }
        }
        f126112d.clear();
    }

    /* renamed from: f */
    public final void m132777f(C32653a task) {
        f126113e.offer(task);
        C6335d.m22919d().mo22909i(f126114f, "taskid" + task.m132754w());
        if (m132765i() < 1) {
            m132779t();
        } else {
            task.m132755x().mo23741f(task.m132754w());
        }
    }

    /* renamed from: r */
    public C32653a m132778r(UploadFileInfo uploadFileInfo, InterfaceC6842a... listener) throws MalformedURLException {
        C32653a c32653a = new C32653a(this.f126115a, uploadFileInfo, null);
        b bVar = new b();
        if (listener != null) {
            for (InterfaceC6842a interfaceC6842a : listener) {
                bVar.m25081a(interfaceC6842a);
            }
        }
        c32653a.m132752u(bVar);
        return c32653a;
    }

    public C32654b(Context context) {
        this.f126115a = context;
    }

    /* renamed from: k */
    public static int m132767k() {
        return m132766j() + m132765i();
    }

    /* renamed from: m */
    public static C32653a m132769m(Collection<C32653a> tasks, String taskId) {
        for (C32653a c32653a : tasks) {
            if (c32653a.m132754w().equals(taskId)) {
                return c32653a;
            }
        }
        return null;
    }

    /* renamed from: p */
    public static boolean m132772p(String taskId) {
        C6335d.m22919d().mo22909i("UploadManager", "hasTask taskid=" + taskId);
        if (!m132773q(f126113e, taskId) && !m132773q(f126112d, taskId)) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public void m132776e(UploadFileInfo uploadFileInfo, InterfaceC6842a... listener) {
        if (m132767k() >= 100) {
            C6518a.m23606k(this.f126115a, "任务列表已满").m23623s();
            return;
        }
        try {
            synchronized (C32654b.class) {
                try {
                    C32653a c32653aM132778r = m132778r(uploadFileInfo, listener);
                    if (m132772p(uploadFileInfo.getUpid())) {
                        return;
                    }
                    m132777f(c32653aM132778r);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (MalformedURLException e11) {
            e11.printStackTrace();
        }
    }
}
