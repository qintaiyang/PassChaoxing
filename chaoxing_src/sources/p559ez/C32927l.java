package p559ez;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.C28829c;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ez.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32927l implements Handler.Callback {

    /* renamed from: d */
    public static final String f126877d = "RemitSyncExecutor";

    /* renamed from: e */
    public static final int f126878e = 0;

    /* renamed from: f */
    public static final int f126879f = -1;

    /* renamed from: g */
    public static final int f126880g = -2;

    /* renamed from: h */
    public static final int f126881h = -3;

    /* renamed from: a */
    @NonNull
    public final Handler f126882a;

    /* renamed from: b */
    @NonNull
    public final Set<Integer> f126883b;

    /* renamed from: c */
    @NonNull
    public final a f126884c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ez.l$a */
    public interface a {
        /* renamed from: l */
        void mo133922l(int i11);

        /* renamed from: m */
        void mo133923m(List<Integer> list) throws IOException;

        /* renamed from: n */
        void mo133924n(int i11) throws IOException;
    }

    public C32927l(@NonNull a aVar) {
        this.f126884c = aVar;
        this.f126883b = new HashSet();
        HandlerThread handlerThread = new HandlerThread("OkDownload RemitHandoverToDB");
        handlerThread.start();
        this.f126882a = new Handler(handlerThread.getLooper(), this);
    }

    /* renamed from: i */
    public void m133933i(int[] iArr) {
        for (int i11 : iArr) {
            this.f126882a.removeMessages(i11);
        }
    }

    /* renamed from: a */
    public boolean m133925a(int i11) {
        return this.f126883b.contains(Integer.valueOf(i11));
    }

    /* renamed from: b */
    public void m133926b(int i11) {
        Message messageObtainMessage = this.f126882a.obtainMessage(-2);
        messageObtainMessage.arg1 = i11;
        this.f126882a.sendMessage(messageObtainMessage);
    }

    /* renamed from: c */
    public void m133927c(List<Integer> list) {
        Message messageObtainMessage = this.f126882a.obtainMessage(-1);
        messageObtainMessage.obj = list;
        this.f126882a.sendMessage(messageObtainMessage);
    }

    /* renamed from: d */
    public void m133928d(int i11) {
        Message messageObtainMessage = this.f126882a.obtainMessage(-3);
        messageObtainMessage.arg1 = i11;
        this.f126882a.sendMessage(messageObtainMessage);
    }

    /* renamed from: e */
    public void m133929e(int i11) {
        this.f126882a.sendEmptyMessage(i11);
    }

    /* renamed from: f */
    public void m133930f(List<Integer> list) {
        Message messageObtainMessage = this.f126882a.obtainMessage(0);
        messageObtainMessage.obj = list;
        this.f126882a.sendMessage(messageObtainMessage);
    }

    /* renamed from: g */
    public void m133931g(int i11, long j11) {
        this.f126882a.sendEmptyMessageDelayed(i11, j11);
    }

    /* renamed from: h */
    public void m133932h(int i11) {
        this.f126882a.removeMessages(i11);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i11 = message.what;
        if (i11 == -3) {
            int i12 = message.arg1;
            this.f126883b.remove(Integer.valueOf(i12));
            this.f126884c.mo133922l(i12);
            C28829c.m115075i(f126877d, "remove info " + i12);
            return true;
        }
        if (i11 == -2) {
            int i13 = message.arg1;
            this.f126883b.remove(Integer.valueOf(i13));
            C28829c.m115075i(f126877d, "remove free bunch id " + i13);
            return true;
        }
        if (i11 == -1) {
            List list = (List) message.obj;
            this.f126883b.removeAll(list);
            C28829c.m115075i(f126877d, "remove free bunch ids " + list);
            return true;
        }
        if (i11 != 0) {
            try {
                this.f126884c.mo133924n(i11);
                this.f126883b.add(Integer.valueOf(i11));
                C28829c.m115075i(f126877d, "sync info with id: " + i11);
                return true;
            } catch (IOException unused) {
                C28829c.m115066F(f126877d, "sync cache to db failed for id: " + i11);
                return true;
            }
        }
        List<Integer> list2 = (List) message.obj;
        try {
            this.f126884c.mo133923m(list2);
            this.f126883b.addAll(list2);
            C28829c.m115075i(f126877d, "sync bunch info with ids: " + list2);
            return true;
        } catch (IOException unused2) {
            C28829c.m115066F(f126877d, "sync info to db failed for ids: " + list2);
            return true;
        }
    }

    /* renamed from: j */
    public void m133934j() {
        this.f126882a.getLooper().quit();
    }

    public C32927l(@NonNull a aVar, @Nullable Handler handler, @NonNull Set<Integer> set) {
        this.f126884c = aVar;
        this.f126882a = handler;
        this.f126883b = set;
    }
}
