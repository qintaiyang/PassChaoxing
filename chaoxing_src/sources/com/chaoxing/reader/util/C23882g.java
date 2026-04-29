package com.chaoxing.reader.util;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.reader.C23522d;
import com.chaoxing.reader.epub.BookFont;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.InterfaceC28851d;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.dispatcher.C28834b;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpHeaders;
import p639hz.AbstractC33723a;
import p667iz.C34992a;
import p894qq.C39314e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23882g {

    /* renamed from: g */
    public static final int f89595g = 1;

    /* renamed from: h */
    public static C23882g f89596h;

    /* renamed from: a */
    public final Map<Integer, InterfaceC23877b0> f89597a = new HashMap();

    /* renamed from: b */
    public final Map<Integer, String> f89598b = new HashMap();

    /* renamed from: c */
    public final Map<Integer, File> f89599c = new HashMap();

    /* renamed from: d */
    public final Map<Integer, C28854g> f89600d = new HashMap();

    /* renamed from: e */
    public final Map<String, List<String>> f89601e = new HashMap(2);

    /* renamed from: f */
    public final InterfaceC28851d f89602f = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.util.g$a */
    public class a extends AbstractC33723a {
        public a() {
        }

        @Override // p667iz.C34992a.a
        /* renamed from: a */
        public void mo85607a(@NonNull C28854g task, @NonNull EndCause cause, @Nullable Exception realCause, @NonNull C34992a.b model) {
            InterfaceC23877b0 interfaceC23877b0 = (InterfaceC23877b0) C23882g.this.f89597a.get(task.m115274M());
            if (cause.equals(EndCause.COMPLETED)) {
                if (interfaceC23877b0 != null) {
                    interfaceC23877b0.mo95298b(task);
                }
            } else if (cause.equals(EndCause.ERROR)) {
                if (interfaceC23877b0 != null) {
                    interfaceC23877b0.mo95301e(task, C23893r.m97229g(realCause) ? realCause.getLocalizedMessage() : "请稍后重试");
                }
            } else if (cause.equals(EndCause.CANCELED)) {
                if (task.m115275N(1) == null) {
                    return;
                }
                if (((Boolean) task.m115275N(1)).booleanValue()) {
                    task.m115283Y(1);
                    if (interfaceC23877b0 != null) {
                        interfaceC23877b0.mo95300d(task);
                    }
                }
            }
            C23882g.this.m97079l(((Integer) task.m115274M()).intValue());
        }

        @Override // p667iz.C34992a.a
        /* renamed from: f */
        public void mo85611f(@NonNull C28854g task, long currentOffset, long totalLength) {
            InterfaceC23877b0 interfaceC23877b0 = (InterfaceC23877b0) C23882g.this.f89597a.get(task.m115274M());
            if (interfaceC23877b0 != null) {
                interfaceC23877b0.mo95297a(task, (int) ((currentOffset * 100) / totalLength));
            }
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

    /* renamed from: j */
    public static C23882g m97070j() {
        if (f89596h == null) {
            synchronized (C23882g.class) {
                try {
                    if (f89596h == null) {
                        f89596h = new C23882g();
                    }
                } finally {
                }
            }
        }
        return f89596h;
    }

    /* renamed from: d */
    public void m97072d() {
        int size = this.f89600d.size();
        C28854g[] c28854gArr = new C28854g[size];
        Iterator<Map.Entry<Integer, C28854g>> it = this.f89600d.entrySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            i11++;
            c28854gArr[i11] = this.f89600d.get(it.next().getKey());
        }
        if (size > 0) {
            C28854g.m115264n(c28854gArr);
        }
        m97073e();
        m97074f();
    }

    /* renamed from: e */
    public final void m97073e() {
        this.f89597a.clear();
        this.f89599c.clear();
        this.f89598b.clear();
        this.f89600d.clear();
    }

    /* renamed from: f */
    public final void m97074f() {
        Iterator<Map.Entry<Integer, File>> it = this.f89599c.entrySet().iterator();
        while (it.hasNext()) {
            m97076h(this.f89599c.get(it.next().getKey()));
        }
    }

    /* renamed from: g */
    public final void m97075g(int tag) {
        File file = this.f89599c.get(Integer.valueOf(tag));
        if (file == null || !file.exists()) {
            return;
        }
        file.delete();
    }

    /* renamed from: h */
    public final void m97076h(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        file.delete();
    }

    /* renamed from: i */
    public void m97077i(Context context, int tag, BookFont downloadParams, InterfaceC23877b0 onDownloadCallBack) {
        this.f89597a.put(Integer.valueOf(tag), onDownloadCallBack);
        File file = new File(C23522d.m94841b(context.getApplicationContext()).getAbsolutePath() + File.separator + (downloadParams.getObjectId() + C3734b.f7400h + downloadParams.getSuffix()));
        this.f89599c.put(Integer.valueOf(tag), file);
        this.f89598b.put(Integer.valueOf(tag), downloadParams.getDownloadLink());
        C28834b.m115125D(3);
        C28854g c28854gM115306b = new C28854g.a(downloadParams.getDownloadLink(), file).m115312h(this.f89601e).m115311g(2048).m115317m(2048).m115308d(1).m115306b();
        c28854gM115306b.m115288d0(Integer.valueOf(tag));
        this.f89600d.put(Integer.valueOf(tag), c28854gM115306b);
        c28854gM115306b.m115295p(this.f89602f);
    }

    /* renamed from: k */
    public final void m97078k() {
        this.f89601e.clear();
        this.f89601e.put("User-Agent", Collections.singletonList(C39314e.m160027b()));
        this.f89601e.put(HttpHeaders.ACCEPT_LANGUAGE, Collections.singletonList(C39314e.m160026a()));
    }

    /* renamed from: l */
    public final void m97079l(int tag) {
        this.f89600d.remove(Integer.valueOf(tag));
        this.f89599c.remove(Integer.valueOf(tag));
        this.f89597a.remove(Integer.valueOf(tag));
        this.f89598b.remove(Integer.valueOf(tag));
    }

    public C23882g() {
        m97073e();
        m97078k();
    }

    /* renamed from: c */
    public void m97071c(int tag) {
        m97075g(tag);
        C28854g c28854g = this.f89600d.get(Integer.valueOf(tag));
        if (c28854g != null) {
            c28854g.m115292k(1, Boolean.TRUE);
            C28854g.m115264n(new C28854g[]{c28854g});
        }
        m97079l(tag);
    }
}
