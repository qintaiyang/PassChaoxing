package y00;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import l00.C37291c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y00.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41508b {

    /* renamed from: a */
    public volatile boolean f150829a = false;

    /* renamed from: b */
    public List f150830b;

    /* renamed from: c */
    public Handler f150831c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y00.b$a */
    public static abstract class a {
        /* renamed from: a */
        public abstract String mo167924a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y00.b$b */
    public static class b {

        /* renamed from: a */
        public static final C41508b f150832a = new C41508b();
    }

    /* renamed from: b */
    public synchronized void m167920b() {
        this.f150829a = false;
        this.f150831c.removeCallbacksAndMessages(null);
        this.f150831c.getLooper().quit();
    }

    /* renamed from: f */
    public synchronized void m167923f() {
        if (this.f150829a) {
            C37291c.m153268j("AppMonitor", "start , is started return");
            return;
        }
        HandlerThread handlerThread = new HandlerThread("AppMonitor");
        handlerThread.start();
        this.f150829a = true;
        Handler handler = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: y00.a
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f150828a.m167921c(message);
            }
        });
        this.f150831c = handler;
        handler.sendEmptyMessageDelayed(4369, C23470c.f86893b);
    }

    /* renamed from: d */
    public static C41508b m167918d() {
        return b.f150832a;
    }

    /* renamed from: a */
    public C41508b m167919a(Context context) {
        if (!this.f150829a) {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.f150830b = copyOnWriteArrayList;
            copyOnWriteArrayList.add(new C41509c(context));
        }
        return this;
    }

    /* renamed from: c */
    public final /* synthetic */ boolean m167921c(Message message) {
        if (4369 != message.what) {
            return false;
        }
        m167922e();
        return false;
    }

    /* renamed from: e */
    public final void m167922e() {
        if (this.f150829a) {
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < this.f150830b.size(); i11++) {
                sb2.append(((a) this.f150830b.get(i11)).mo167924a());
                sb2.append("\n");
            }
            C37291c.m153262d("AppMonitor", sb2.toString());
            if (this.f150829a) {
                this.f150831c.sendEmptyMessageDelayed(4369, C23470c.f86893b);
            }
        }
    }
}
