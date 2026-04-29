package com.liulishuo.okdownload;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p559ez.C32918c;
import p667iz.InterfaceC34995d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28861n {

    /* renamed from: b */
    public final List<Integer> f108681b = new ArrayList();

    /* renamed from: c */
    public final InterfaceC28851d f108682c = new a();

    /* renamed from: a */
    public final SparseArray<ArrayList<InterfaceC28851d>> f108680a = new SparseArray<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.n$a */
    public class a implements InterfaceC28851d {
        public a() {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectEnd(@NonNull C28854g c28854g, int i11, int i12, @NonNull Map<String, List<String>> map) {
            InterfaceC28851d[] interfaceC28851dArrM115366k = C28861n.m115366k(c28854g, C28861n.this.f108680a);
            if (interfaceC28851dArrM115366k == null) {
                return;
            }
            for (InterfaceC28851d interfaceC28851d : interfaceC28851dArrM115366k) {
                if (interfaceC28851d != null) {
                    interfaceC28851d.connectEnd(c28854g, i11, i12, map);
                }
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectStart(@NonNull C28854g c28854g, int i11, @NonNull Map<String, List<String>> map) {
            InterfaceC28851d[] interfaceC28851dArrM115366k = C28861n.m115366k(c28854g, C28861n.this.f108680a);
            if (interfaceC28851dArrM115366k == null) {
                return;
            }
            for (InterfaceC28851d interfaceC28851d : interfaceC28851dArrM115366k) {
                if (interfaceC28851d != null) {
                    interfaceC28851d.connectStart(c28854g, i11, map);
                }
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectTrialEnd(@NonNull C28854g c28854g, int i11, @NonNull Map<String, List<String>> map) {
            InterfaceC28851d[] interfaceC28851dArrM115366k = C28861n.m115366k(c28854g, C28861n.this.f108680a);
            if (interfaceC28851dArrM115366k == null) {
                return;
            }
            for (InterfaceC28851d interfaceC28851d : interfaceC28851dArrM115366k) {
                if (interfaceC28851d != null) {
                    interfaceC28851d.connectTrialEnd(c28854g, i11, map);
                }
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectTrialStart(@NonNull C28854g c28854g, @NonNull Map<String, List<String>> map) {
            InterfaceC28851d[] interfaceC28851dArrM115366k = C28861n.m115366k(c28854g, C28861n.this.f108680a);
            if (interfaceC28851dArrM115366k == null) {
                return;
            }
            for (InterfaceC28851d interfaceC28851d : interfaceC28851dArrM115366k) {
                if (interfaceC28851d != null) {
                    interfaceC28851d.connectTrialStart(c28854g, map);
                }
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void downloadFromBeginning(@NonNull C28854g c28854g, @NonNull C32918c c32918c, @NonNull ResumeFailedCause resumeFailedCause) {
            InterfaceC28851d[] interfaceC28851dArrM115366k = C28861n.m115366k(c28854g, C28861n.this.f108680a);
            if (interfaceC28851dArrM115366k == null) {
                return;
            }
            for (InterfaceC28851d interfaceC28851d : interfaceC28851dArrM115366k) {
                if (interfaceC28851d != null) {
                    interfaceC28851d.downloadFromBeginning(c28854g, c32918c, resumeFailedCause);
                }
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void downloadFromBreakpoint(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
            InterfaceC28851d[] interfaceC28851dArrM115366k = C28861n.m115366k(c28854g, C28861n.this.f108680a);
            if (interfaceC28851dArrM115366k == null) {
                return;
            }
            for (InterfaceC28851d interfaceC28851d : interfaceC28851dArrM115366k) {
                if (interfaceC28851d != null) {
                    interfaceC28851d.downloadFromBreakpoint(c28854g, c32918c);
                }
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchEnd(@NonNull C28854g c28854g, int i11, long j11) {
            InterfaceC28851d[] interfaceC28851dArrM115366k = C28861n.m115366k(c28854g, C28861n.this.f108680a);
            if (interfaceC28851dArrM115366k == null) {
                return;
            }
            for (InterfaceC28851d interfaceC28851d : interfaceC28851dArrM115366k) {
                if (interfaceC28851d != null) {
                    interfaceC28851d.fetchEnd(c28854g, i11, j11);
                }
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchProgress(@NonNull C28854g c28854g, int i11, long j11) {
            InterfaceC28851d[] interfaceC28851dArrM115366k = C28861n.m115366k(c28854g, C28861n.this.f108680a);
            if (interfaceC28851dArrM115366k == null) {
                return;
            }
            for (InterfaceC28851d interfaceC28851d : interfaceC28851dArrM115366k) {
                if (interfaceC28851d != null) {
                    interfaceC28851d.fetchProgress(c28854g, i11, j11);
                }
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchStart(@NonNull C28854g c28854g, int i11, long j11) {
            InterfaceC28851d[] interfaceC28851dArrM115366k = C28861n.m115366k(c28854g, C28861n.this.f108680a);
            if (interfaceC28851dArrM115366k == null) {
                return;
            }
            for (InterfaceC28851d interfaceC28851d : interfaceC28851dArrM115366k) {
                if (interfaceC28851d != null) {
                    interfaceC28851d.fetchStart(c28854g, i11, j11);
                }
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskEnd(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc) {
            InterfaceC28851d[] interfaceC28851dArrM115366k = C28861n.m115366k(c28854g, C28861n.this.f108680a);
            if (interfaceC28851dArrM115366k == null) {
                return;
            }
            for (InterfaceC28851d interfaceC28851d : interfaceC28851dArrM115366k) {
                if (interfaceC28851d != null) {
                    interfaceC28851d.taskEnd(c28854g, endCause, exc);
                }
            }
            if (C28861n.this.f108681b.contains(Integer.valueOf(c28854g.mo115043c()))) {
                C28861n.this.m115370e(c28854g.mo115043c());
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskStart(@NonNull C28854g c28854g) {
            InterfaceC28851d[] interfaceC28851dArrM115366k = C28861n.m115366k(c28854g, C28861n.this.f108680a);
            if (interfaceC28851dArrM115366k == null) {
                return;
            }
            for (InterfaceC28851d interfaceC28851d : interfaceC28851dArrM115366k) {
                if (interfaceC28851d != null) {
                    interfaceC28851d.taskStart(c28854g);
                }
            }
        }
    }

    /* renamed from: b */
    public synchronized void m115367b(int i11) {
        if (this.f108681b.contains(Integer.valueOf(i11))) {
            return;
        }
        this.f108681b.add(Integer.valueOf(i11));
    }

    /* renamed from: c */
    public synchronized void m115368c(@NonNull C28854g c28854g, @NonNull InterfaceC28851d interfaceC28851d) {
        m115369d(c28854g, interfaceC28851d);
        if (!m115376l(c28854g)) {
            c28854g.m115295p(this.f108682c);
        }
    }

    /* renamed from: d */
    public synchronized void m115369d(@NonNull C28854g c28854g, @NonNull InterfaceC28851d interfaceC28851d) {
        try {
            int iMo115043c = c28854g.mo115043c();
            ArrayList<InterfaceC28851d> arrayList = this.f108680a.get(iMo115043c);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f108680a.put(iMo115043c, arrayList);
            }
            if (!arrayList.contains(interfaceC28851d)) {
                arrayList.add(interfaceC28851d);
                if (interfaceC28851d instanceof InterfaceC34995d) {
                    ((InterfaceC34995d) interfaceC28851d).mo136590m(true);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: e */
    public synchronized void m115370e(int i11) {
        this.f108680a.remove(i11);
    }

    /* renamed from: f */
    public synchronized void m115371f(InterfaceC28851d interfaceC28851d) {
        try {
            int size = this.f108680a.size();
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < size; i11++) {
                ArrayList<InterfaceC28851d> arrayListValueAt = this.f108680a.valueAt(i11);
                if (arrayListValueAt != null) {
                    arrayListValueAt.remove(interfaceC28851d);
                    if (arrayListValueAt.isEmpty()) {
                        arrayList.add(Integer.valueOf(this.f108680a.keyAt(i11)));
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f108680a.remove(((Integer) it.next()).intValue());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: g */
    public synchronized boolean m115372g(@NonNull C28854g c28854g, InterfaceC28851d interfaceC28851d) {
        int iMo115043c = c28854g.mo115043c();
        ArrayList<InterfaceC28851d> arrayList = this.f108680a.get(iMo115043c);
        if (arrayList == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(interfaceC28851d);
        if (arrayList.isEmpty()) {
            this.f108680a.remove(iMo115043c);
        }
        return zRemove;
    }

    /* renamed from: h */
    public synchronized void m115373h(@NonNull C28854g c28854g, @NonNull InterfaceC28851d interfaceC28851d) {
        m115369d(c28854g, interfaceC28851d);
        c28854g.m115295p(this.f108682c);
    }

    /* renamed from: i */
    public synchronized void m115374i(@NonNull C28854g c28854g, @NonNull InterfaceC28851d interfaceC28851d) {
        m115369d(c28854g, interfaceC28851d);
        c28854g.m115296r(this.f108682c);
    }

    /* renamed from: m */
    public synchronized void m115377m(int i11) {
        this.f108681b.remove(Integer.valueOf(i11));
    }

    @NonNull
    /* renamed from: j */
    public InterfaceC28851d m115375j() {
        return this.f108682c;
    }

    /* renamed from: k */
    public static InterfaceC28851d[] m115366k(C28854g c28854g, SparseArray<ArrayList<InterfaceC28851d>> sparseArray) {
        ArrayList<InterfaceC28851d> arrayList = sparseArray.get(c28854g.mo115043c());
        if (arrayList != null && arrayList.size() > 0) {
            InterfaceC28851d[] interfaceC28851dArr = new InterfaceC28851d[arrayList.size()];
            arrayList.toArray(interfaceC28851dArr);
            return interfaceC28851dArr;
        }
        return null;
    }

    /* renamed from: l */
    public boolean m115376l(@NonNull C28854g c28854g) {
        return StatusUtil.m114984i(c28854g);
    }
}
