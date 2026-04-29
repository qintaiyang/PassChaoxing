package com.chaoxing.mobile.note.manager;

import com.chaoxing.mobile.note.C17384r;
import com.chaoxing.mobile.note.bean.VideoDirBean;
import com.chaoxing.mobile.note.bean.VideoFileBean;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.manager.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17378t {

    /* renamed from: e */
    public InterfaceC40497b<List<VideoDirBean>> f62319e;

    /* renamed from: a */
    public List<VideoDirBean> f62315a = new ArrayList();

    /* renamed from: c */
    public List<InterfaceC40499d<List<VideoDirBean>>> f62317c = new ArrayList();

    /* renamed from: d */
    public boolean f62318d = false;

    /* renamed from: b */
    public FileFilter f62316b = new C17384r();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.t$a */
    public class a implements InterfaceC40498c<List<VideoDirBean>> {

        /* renamed from: a */
        public final /* synthetic */ File f62320a;

        public a(final File val$file) {
            this.f62320a = val$file;
        }

        /* renamed from: a */
        public List<VideoDirBean> m67653a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17378t.this.f62318d = true;
            List<VideoDirBean> listM67652g = C17378t.this.m67652g(this.f62320a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM67652g;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<VideoDirBean> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<VideoDirBean> listM67653a = m67653a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM67653a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.t$b */
    public class b implements InterfaceC40499d<List<VideoDirBean>> {
        public b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<VideoDirBean> videoDirBeans) {
            Iterator it = C17378t.this.f62317c.iterator();
            while (it.hasNext()) {
                ((InterfaceC40499d) it.next()).onComplete(videoDirBeans);
            }
            C17378t.this.f62317c.clear();
            C17378t.this.f62318d = false;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            Iterator it = C17378t.this.f62317c.iterator();
            while (it.hasNext()) {
                ((InterfaceC40499d) it.next()).onError(throwable);
            }
            C17378t.this.f62317c.clear();
            C17378t.this.f62318d = false;
        }
    }

    /* renamed from: g */
    public List<VideoDirBean> m67652g(File... params) {
        m67650e(params[0]);
        Collections.sort(this.f62315a);
        return this.f62315a;
    }

    /* renamed from: d */
    public boolean m67649d() {
        return this.f62318d;
    }

    /* renamed from: e */
    public final void m67650e(File dirFile) {
        File[] fileArrListFiles = dirFile.listFiles(this.f62316b);
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            InterfaceC40497b<List<VideoDirBean>> interfaceC40497b = this.f62319e;
            if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
                return;
            }
            if (file.isDirectory()) {
                m67650e(file);
            } else {
                m67648c(file);
            }
        }
    }

    /* renamed from: f */
    public void m67651f(File file, InterfaceC40499d<List<VideoDirBean>> jobCallback) {
        this.f62317c.add(jobCallback);
        if (this.f62318d) {
            return;
        }
        InterfaceC40497b<List<VideoDirBean>> interfaceC40497bMo31222a = C40496a.m164887c().mo31222a(new a(file));
        this.f62319e = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31205b(new b());
    }

    /* renamed from: c */
    public final void m67648c(File file) {
        VideoDirBean videoDirBean;
        File parentFile = file.getParentFile();
        Iterator<VideoDirBean> it = this.f62315a.iterator();
        while (true) {
            if (it.hasNext()) {
                videoDirBean = it.next();
                if (videoDirBean.getDir().equals(parentFile)) {
                    break;
                }
            } else {
                videoDirBean = null;
                break;
            }
        }
        if (videoDirBean == null) {
            videoDirBean = new VideoDirBean(parentFile);
            this.f62315a.add(videoDirBean);
        }
        videoDirBean.getVideoList().add(new VideoFileBean(file.getAbsolutePath()));
    }
}
