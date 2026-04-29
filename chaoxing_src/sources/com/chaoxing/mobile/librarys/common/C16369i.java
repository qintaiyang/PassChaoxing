package com.chaoxing.mobile.librarys.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.manager.C7690g;
import com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e;
import com.fanzhou.util.C26107m;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.InterfaceC28851d;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import de.C32522f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpHeaders;
import p559ez.C32918c;
import p990uj.InterfaceC40526i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16369i implements InterfaceC40526i {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.i$a */
    public class a implements InterfaceC28851d {

        /* renamed from: a */
        public final /* synthetic */ File f58469a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC12047e f58470b;

        public a(final File val$file, final InterfaceC12047e val$listener) {
            this.f58469a = val$file;
            this.f58470b = val$listener;
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskEnd(@NonNull C28854g task, @NonNull EndCause cause, @Nullable Exception realCause) {
            String str;
            if (cause == EndCause.COMPLETED) {
                File file = this.f58469a;
                if (file == null || !file.exists()) {
                    InterfaceC12047e interfaceC12047e = this.f58470b;
                    if (interfaceC12047e != null) {
                        interfaceC12047e.mo738f(task.m115274M() + "");
                        return;
                    }
                    return;
                }
                InterfaceC12047e interfaceC12047e2 = this.f58470b;
                if (interfaceC12047e2 != null) {
                    interfaceC12047e2.mo737e(this.f58469a.getPath(), task.m115274M() + "");
                    return;
                }
                return;
            }
            if (cause == EndCause.ERROR) {
                AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                if (("---downLoadNewEditor--realCause==" + realCause) == null) {
                    str = "";
                } else {
                    str = realCause + "---cause==" + cause;
                }
                abstractC6346oM22919d.mo22905d(C7690g.f24998n, str);
                InterfaceC12047e interfaceC12047e3 = this.f58470b;
                if (interfaceC12047e3 != null) {
                    interfaceC12047e3.mo738f(task.m115274M() + "");
                }
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskStart(@NonNull C28854g task) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectTrialStart(@NonNull C28854g task, @NonNull Map<String, List<String>> requestHeaderFields) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void downloadFromBreakpoint(@NonNull C28854g task, @NonNull C32918c info) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectStart(@NonNull C28854g task, int blockIndex, @NonNull Map<String, List<String>> requestHeaderFields) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectTrialEnd(@NonNull C28854g task, int responseCode, @NonNull Map<String, List<String>> responseHeaderFields) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void downloadFromBeginning(@NonNull C28854g task, @NonNull C32918c info, @NonNull ResumeFailedCause cause) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchEnd(@NonNull C28854g task, int blockIndex, long contentLength) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchProgress(@NonNull C28854g task, int blockIndex, long increaseBytes) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchStart(@NonNull C28854g task, int blockIndex, long contentLength) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectEnd(@NonNull C28854g task, int blockIndex, int responseCode, @NonNull Map<String, List<String>> responseHeaderFields) {
        }
    }

    @Override // p990uj.InterfaceC40526i
    /* renamed from: a */
    public void mo63282a(String taskId, String url, File file, InterfaceC12047e listener) {
        if (file == null) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(C26107m.f100226a);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(C32522f.m132397d());
        map.put("User-Agent", arrayList);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, arrayList2);
        C28854g c28854gM115306b = new C28854g.a(url, file.getParentFile()).m115309e(file.getName()).m115313i(30).m115314j(false).m115312h(map).m115308d(1).m115306b();
        c28854gM115306b.m115288d0(taskId);
        c28854gM115306b.m115295p(new a(file, listener));
    }
}
