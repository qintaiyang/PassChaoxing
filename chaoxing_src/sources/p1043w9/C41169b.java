package p1043w9;

import android.os.Handler;
import androidx.lifecycle.MediatorLiveData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w9.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41169b {

    /* renamed from: a */
    public Handler f149481a;

    /* renamed from: b */
    public long f149482b;

    /* renamed from: d */
    public long f149484d;

    /* renamed from: c */
    public final List<C41170c> f149483c = new ArrayList();

    /* renamed from: e */
    public final MediatorLiveData<C41171d> f149485e = new MediatorLiveData<>();

    public C41169b() {
    }

    /* renamed from: d */
    public void m166560d() {
        synchronized (this) {
            if (!this.f149483c.isEmpty()) {
                Iterator<C41170c> it = this.f149483c.iterator();
                while (it.hasNext()) {
                    C41170c next = it.next();
                    try {
                        try {
                            m166558b(next.contentLength());
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            next.m166566c();
                        }
                    } finally {
                        it.remove();
                    }
                }
                m166562f();
            }
        }
    }

    /* renamed from: b */
    public void m166558b(long count) {
        if (count > 0) {
            this.f149482b += count;
        }
    }

    /* renamed from: c */
    public void m166559c(C41170c requestBody) {
        if (requestBody != null) {
            this.f149483c.add(requestBody);
        }
    }

    /* renamed from: f */
    public final void m166562f() {
        final C41171d c41171d = new C41171d(this.f149482b, this.f149484d);
        Handler handler = this.f149481a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: w9.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f149479a.f149485e.setValue(c41171d);
                }
            });
        } else {
            this.f149485e.postValue(c41171d);
        }
    }

    /* renamed from: g */
    public MediatorLiveData<C41171d> m166563g() {
        return this.f149485e;
    }

    /* renamed from: e */
    public void m166561e(C41170c requestBody, long count) {
        if (!requestBody.m166565b()) {
            this.f149484d += count;
            m166562f();
        }
    }

    public C41169b(Handler handler) {
        this.f149481a = handler;
    }
}
