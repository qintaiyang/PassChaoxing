package com.liulishuo.okdownload.core.dispatcher;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.InterfaceC28851d;
import com.liulishuo.okdownload.InterfaceC28852e;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p559ez.C32918c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.dispatcher.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28833a {

    /* renamed from: c */
    public static final String f108498c = "CallbackDispatcher";

    /* renamed from: a */
    public final InterfaceC28851d f108499a;

    /* renamed from: b */
    public final Handler f108500b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Collection val$errorCollection;
        final /* synthetic */ Exception val$realCause;

        public a(Collection collection, Exception exc) {
            this.val$errorCollection = collection;
            this.val$realCause = exc;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (C28854g c28854g : this.val$errorCollection) {
                c28854g.m115304z().taskEnd(c28854g, EndCause.ERROR, this.val$realCause);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Collection val$completedTaskCollection;
        final /* synthetic */ Collection val$fileBusyCollection;
        final /* synthetic */ Collection val$sameTaskConflictCollection;

        public b(Collection collection, Collection collection2, Collection collection3) {
            this.val$completedTaskCollection = collection;
            this.val$sameTaskConflictCollection = collection2;
            this.val$fileBusyCollection = collection3;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (C28854g c28854g : this.val$completedTaskCollection) {
                c28854g.m115304z().taskEnd(c28854g, EndCause.COMPLETED, null);
            }
            for (C28854g c28854g2 : this.val$sameTaskConflictCollection) {
                c28854g2.m115304z().taskEnd(c28854g2, EndCause.SAME_TASK_BUSY, null);
            }
            for (C28854g c28854g3 : this.val$fileBusyCollection) {
                c28854g3.m115304z().taskEnd(c28854g3, EndCause.FILE_BUSY, null);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Collection val$canceledCollection;

        public c(Collection collection) {
            this.val$canceledCollection = collection;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (C28854g c28854g : this.val$canceledCollection) {
                c28854g.m115304z().taskEnd(c28854g, EndCause.CANCELED, null);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$d */
    public static class d implements InterfaceC28851d {

        /* renamed from: a */
        @NonNull
        public final Handler f108501a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$blockIndex;
            final /* synthetic */ long val$contentLength;
            final /* synthetic */ C28854g val$task;

            public a(C28854g c28854g, int i11, long j11) {
                this.val$task = c28854g;
                this.val$blockIndex = i11;
                this.val$contentLength = j11;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$task.m115304z().fetchEnd(this.val$task, this.val$blockIndex, this.val$contentLength);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$d$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ EndCause val$cause;
            final /* synthetic */ Exception val$realCause;
            final /* synthetic */ C28854g val$task;

            public b(C28854g c28854g, EndCause endCause, Exception exc) {
                this.val$task = c28854g;
                this.val$cause = endCause;
                this.val$realCause = exc;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$task.m115304z().taskEnd(this.val$task, this.val$cause, this.val$realCause);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$d$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ C28854g val$task;

            public c(C28854g c28854g) {
                this.val$task = c28854g;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$task.m115304z().taskStart(this.val$task);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$d$d, reason: collision with other inner class name */
        public class RunnableC42218d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Map val$headerFields;
            final /* synthetic */ C28854g val$task;

            public RunnableC42218d(C28854g c28854g, Map map) {
                this.val$task = c28854g;
                this.val$headerFields = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$task.m115304z().connectTrialStart(this.val$task, this.val$headerFields);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$d$e */
        public class e implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Map val$headerFields;
            final /* synthetic */ int val$responseCode;
            final /* synthetic */ C28854g val$task;

            public e(C28854g c28854g, int i11, Map map) {
                this.val$task = c28854g;
                this.val$responseCode = i11;
                this.val$headerFields = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$task.m115304z().connectTrialEnd(this.val$task, this.val$responseCode, this.val$headerFields);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$d$f */
        public class f implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ResumeFailedCause val$cause;
            final /* synthetic */ C32918c val$info;
            final /* synthetic */ C28854g val$task;

            public f(C28854g c28854g, C32918c c32918c, ResumeFailedCause resumeFailedCause) {
                this.val$task = c28854g;
                this.val$info = c32918c;
                this.val$cause = resumeFailedCause;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$task.m115304z().downloadFromBeginning(this.val$task, this.val$info, this.val$cause);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$d$g */
        public class g implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ C32918c val$info;
            final /* synthetic */ C28854g val$task;

            public g(C28854g c28854g, C32918c c32918c) {
                this.val$task = c28854g;
                this.val$info = c32918c;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$task.m115304z().downloadFromBreakpoint(this.val$task, this.val$info);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$d$h */
        public class h implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$blockIndex;
            final /* synthetic */ Map val$requestHeaderFields;
            final /* synthetic */ C28854g val$task;

            public h(C28854g c28854g, int i11, Map map) {
                this.val$task = c28854g;
                this.val$blockIndex = i11;
                this.val$requestHeaderFields = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$task.m115304z().connectStart(this.val$task, this.val$blockIndex, this.val$requestHeaderFields);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$d$i */
        public class i implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$blockIndex;
            final /* synthetic */ Map val$requestHeaderFields;
            final /* synthetic */ int val$responseCode;
            final /* synthetic */ C28854g val$task;

            public i(C28854g c28854g, int i11, int i12, Map map) {
                this.val$task = c28854g;
                this.val$blockIndex = i11;
                this.val$responseCode = i12;
                this.val$requestHeaderFields = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$task.m115304z().connectEnd(this.val$task, this.val$blockIndex, this.val$responseCode, this.val$requestHeaderFields);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$d$j */
        public class j implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$blockIndex;
            final /* synthetic */ long val$contentLength;
            final /* synthetic */ C28854g val$task;

            public j(C28854g c28854g, int i11, long j11) {
                this.val$task = c28854g;
                this.val$blockIndex = i11;
                this.val$contentLength = j11;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$task.m115304z().fetchStart(this.val$task, this.val$blockIndex, this.val$contentLength);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.liulishuo.okdownload.core.dispatcher.a$d$k */
        public class k implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$blockIndex;
            final /* synthetic */ long val$increaseBytes;
            final /* synthetic */ C28854g val$task;

            public k(C28854g c28854g, int i11, long j11) {
                this.val$task = c28854g;
                this.val$blockIndex = i11;
                this.val$increaseBytes = j11;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$task.m115304z().fetchProgress(this.val$task, this.val$blockIndex, this.val$increaseBytes);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectEnd(@NonNull C28854g c28854g, int i11, int i12, @NonNull Map<String, List<String>> map) {
            C28829c.m115075i(C28833a.f108498c, "<----- finish connection task(" + c28854g.mo115043c() + ") block(" + i11 + ") code[" + i12 + "]" + map);
            if (c28854g.m115277P()) {
                this.f108501a.post(new i(c28854g, i11, i12, map));
            } else {
                c28854g.m115304z().connectEnd(c28854g, i11, i12, map);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectStart(@NonNull C28854g c28854g, int i11, @NonNull Map<String, List<String>> map) {
            C28829c.m115075i(C28833a.f108498c, "-----> start connection task(" + c28854g.mo115043c() + ") block(" + i11 + ") " + map);
            if (c28854g.m115277P()) {
                this.f108501a.post(new h(c28854g, i11, map));
            } else {
                c28854g.m115304z().connectStart(c28854g, i11, map);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectTrialEnd(@NonNull C28854g c28854g, int i11, @NonNull Map<String, List<String>> map) {
            C28829c.m115075i(C28833a.f108498c, "<----- finish trial task(" + c28854g.mo115043c() + ") code[" + i11 + "]" + map);
            if (c28854g.m115277P()) {
                this.f108501a.post(new e(c28854g, i11, map));
            } else {
                c28854g.m115304z().connectTrialEnd(c28854g, i11, map);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectTrialStart(@NonNull C28854g c28854g, @NonNull Map<String, List<String>> map) {
            C28829c.m115075i(C28833a.f108498c, "-----> start trial task(" + c28854g.mo115043c() + ") " + map);
            if (c28854g.m115277P()) {
                this.f108501a.post(new RunnableC42218d(c28854g, map));
            } else {
                c28854g.m115304z().connectTrialStart(c28854g, map);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void downloadFromBeginning(@NonNull C28854g c28854g, @NonNull C32918c c32918c, @NonNull ResumeFailedCause resumeFailedCause) {
            C28829c.m115075i(C28833a.f108498c, "downloadFromBeginning: " + c28854g.mo115043c());
            m115121a(c28854g, c32918c, resumeFailedCause);
            if (c28854g.m115277P()) {
                this.f108501a.post(new f(c28854g, c32918c, resumeFailedCause));
            } else {
                c28854g.m115304z().downloadFromBeginning(c28854g, c32918c, resumeFailedCause);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void downloadFromBreakpoint(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
            C28829c.m115075i(C28833a.f108498c, "downloadFromBreakpoint: " + c28854g.mo115043c());
            m115122b(c28854g, c32918c);
            if (c28854g.m115277P()) {
                this.f108501a.post(new g(c28854g, c32918c));
            } else {
                c28854g.m115304z().downloadFromBreakpoint(c28854g, c32918c);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchEnd(@NonNull C28854g c28854g, int i11, long j11) {
            C28829c.m115075i(C28833a.f108498c, "fetchEnd: " + c28854g.mo115043c());
            if (c28854g.m115277P()) {
                this.f108501a.post(new a(c28854g, i11, j11));
            } else {
                c28854g.m115304z().fetchEnd(c28854g, i11, j11);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchStart(@NonNull C28854g c28854g, int i11, long j11) {
            C28829c.m115075i(C28833a.f108498c, "fetchStart: " + c28854g.mo115043c());
            if (c28854g.m115277P()) {
                this.f108501a.post(new j(c28854g, i11, j11));
            } else {
                c28854g.m115304z().fetchStart(c28854g, i11, j11);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskEnd(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc) {
            if (endCause == EndCause.ERROR) {
                C28829c.m115075i(C28833a.f108498c, "taskEnd: " + c28854g.mo115043c() + " " + endCause + " " + exc);
            }
            m115123c(c28854g, endCause, exc);
            if (c28854g.m115277P()) {
                this.f108501a.post(new b(c28854g, endCause, exc));
            } else {
                c28854g.m115304z().taskEnd(c28854g, endCause, exc);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskStart(@NonNull C28854g c28854g) {
            C28829c.m115075i(C28833a.f108498c, "taskStart: " + c28854g.mo115043c());
            m115124d(c28854g);
            if (c28854g.m115277P()) {
                this.f108501a.post(new c(c28854g));
            } else {
                c28854g.m115304z().taskStart(c28854g);
            }
        }

        public d(@NonNull Handler handler) {
            this.f108501a = handler;
        }

        /* renamed from: a */
        public void m115121a(@NonNull C28854g c28854g, @NonNull C32918c c32918c, @NonNull ResumeFailedCause resumeFailedCause) {
            InterfaceC28852e interfaceC28852eM115332g = C28856i.m115325l().m115332g();
            if (interfaceC28852eM115332g != null) {
                interfaceC28852eM115332g.mo114863c(c28854g, c32918c, resumeFailedCause);
            }
        }

        /* renamed from: b */
        public void m115122b(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
            InterfaceC28852e interfaceC28852eM115332g = C28856i.m115325l().m115332g();
            if (interfaceC28852eM115332g != null) {
                interfaceC28852eM115332g.mo114867g(c28854g, c32918c);
            }
        }

        /* renamed from: c */
        public void m115123c(C28854g c28854g, EndCause endCause, @Nullable Exception exc) {
            InterfaceC28852e interfaceC28852eM115332g = C28856i.m115325l().m115332g();
            if (interfaceC28852eM115332g != null) {
                interfaceC28852eM115332g.taskEnd(c28854g, endCause, exc);
            }
        }

        /* renamed from: d */
        public void m115124d(C28854g c28854g) {
            InterfaceC28852e interfaceC28852eM115332g = C28856i.m115325l().m115332g();
            if (interfaceC28852eM115332g != null) {
                interfaceC28852eM115332g.taskStart(c28854g);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchProgress(@NonNull C28854g c28854g, int i11, long j11) {
            if (c28854g.m115266A() > 0) {
                C28854g.c.m115323c(c28854g, SystemClock.uptimeMillis());
            }
            if (c28854g.m115277P()) {
                this.f108501a.post(new k(c28854g, i11, j11));
            } else {
                c28854g.m115304z().fetchProgress(c28854g, i11, j11);
            }
        }
    }

    public C28833a(@NonNull Handler handler, @NonNull InterfaceC28851d interfaceC28851d) {
        this.f108500b = handler;
        this.f108499a = interfaceC28851d;
    }

    /* renamed from: a */
    public InterfaceC28851d m115116a() {
        return this.f108499a;
    }

    /* renamed from: b */
    public void m115117b(@NonNull Collection<C28854g> collection, @NonNull Collection<C28854g> collection2, @NonNull Collection<C28854g> collection3) {
        if (collection.size() != 0 || collection2.size() != 0 || collection3.size() != 0) {
            C28829c.m115075i(f108498c, "endTasks completed[" + collection.size() + "] sameTask[" + collection2.size() + "] fileBusy[" + collection3.size() + "]");
            if (collection.size() > 0) {
                Iterator<C28854g> it = collection.iterator();
                while (it.hasNext()) {
                    C28854g next = it.next();
                    if (!next.m115277P()) {
                        next.m115304z().taskEnd(next, EndCause.COMPLETED, null);
                        it.remove();
                    }
                }
            }
            if (collection2.size() > 0) {
                Iterator<C28854g> it2 = collection2.iterator();
                while (it2.hasNext()) {
                    C28854g next2 = it2.next();
                    if (!next2.m115277P()) {
                        next2.m115304z().taskEnd(next2, EndCause.SAME_TASK_BUSY, null);
                        it2.remove();
                    }
                }
            }
            if (collection3.size() > 0) {
                Iterator<C28854g> it3 = collection3.iterator();
                while (it3.hasNext()) {
                    C28854g next3 = it3.next();
                    if (!next3.m115277P()) {
                        next3.m115304z().taskEnd(next3, EndCause.FILE_BUSY, null);
                        it3.remove();
                    }
                }
            }
            if (collection.size() == 0 && collection2.size() == 0 && collection3.size() == 0) {
                return;
            }
            this.f108500b.post(new b(collection, collection2, collection3));
        }
    }

    /* renamed from: c */
    public void m115118c(@NonNull Collection<C28854g> collection) {
        if (collection.size() <= 0) {
            return;
        }
        C28829c.m115075i(f108498c, "endTasksWithCanceled canceled[" + collection.size() + "]");
        Iterator<C28854g> it = collection.iterator();
        while (it.hasNext()) {
            C28854g next = it.next();
            if (!next.m115277P()) {
                next.m115304z().taskEnd(next, EndCause.CANCELED, null);
                it.remove();
            }
        }
        this.f108500b.post(new c(collection));
    }

    /* renamed from: d */
    public void m115119d(@NonNull Collection<C28854g> collection, @NonNull Exception exc) {
        if (collection.size() <= 0) {
            return;
        }
        C28829c.m115075i(f108498c, "endTasksWithError error[" + collection.size() + "] realCause: " + exc);
        Iterator<C28854g> it = collection.iterator();
        while (it.hasNext()) {
            C28854g next = it.next();
            if (!next.m115277P()) {
                next.m115304z().taskEnd(next, EndCause.ERROR, exc);
                it.remove();
            }
        }
        this.f108500b.post(new a(collection, exc));
    }

    /* renamed from: e */
    public boolean m115120e(C28854g c28854g) {
        long jM115266A = c28854g.m115266A();
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jM115266A > 0 && jUptimeMillis - C28854g.c.m115321a(c28854g) < jM115266A) {
            return false;
        }
        return true;
    }

    public C28833a() {
        Handler handler = new Handler(Looper.getMainLooper());
        this.f108500b = handler;
        this.f108499a = new d(handler);
    }
}
