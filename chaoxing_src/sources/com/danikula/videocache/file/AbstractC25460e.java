package com.danikula.videocache.file;

import com.danikula.videocache.C25466h;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.file.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC25460e implements InterfaceC25456a {

    /* renamed from: a */
    public final ExecutorService f97018a = Executors.newSingleThreadExecutor();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.danikula.videocache.file.e$a */
    public class a implements Callable<Void> {
        private final File file;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Void call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidCall2;
        }

        public a(File file) {
            this.file = file;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public Void call2() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC25460e.this.m104127e(this.file);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* renamed from: b */
    public abstract boolean mo104125b(File file, long j11, int i11);

    @Override // com.danikula.videocache.file.InterfaceC25456a
    /* renamed from: a */
    public void mo104114a(File file) throws IOException {
        this.f97018a.submit(new a(file));
    }

    /* renamed from: d */
    public final long m104126d(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }

    /* renamed from: e */
    public final void m104127e(File file) throws IOException {
        C25459d.m104121e(file);
        m104128f(C25459d.m104117a(file.getParentFile()));
    }

    /* renamed from: f */
    public final void m104128f(List<File> list) {
        long jM104126d = m104126d(list);
        int size = list.size();
        for (File file : list) {
            if (!mo104125b(file, jM104126d, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    jM104126d -= length;
                    C25466h.m104144g("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    C25466h.m104141d("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }
}
