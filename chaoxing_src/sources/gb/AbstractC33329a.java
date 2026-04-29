package gb;

import android.content.Context;
import android.graphics.RectF;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.facedetection.FaceLog;
import com.chaoxing.facedetection.p211rw.FaceDetectAction;
import com.chaoxing.facedetection.widget.CameraView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p542eb.C32797b;
import p542eb.C32798c;
import p542eb.C32799d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gb.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC33329a {

    /* renamed from: o */
    public static final FaceLog f127817o = new FaceLog();

    /* renamed from: e */
    public Context f127822e;

    /* renamed from: f */
    public C32799d f127823f;

    /* renamed from: g */
    public C32797b f127824g;

    /* renamed from: i */
    public CameraView f127826i;

    /* renamed from: j */
    public RectF f127827j;

    /* renamed from: m */
    public volatile boolean f127830m;

    /* renamed from: n */
    public volatile int f127831n;

    /* renamed from: a */
    public MutableLiveData<C33330b> f127818a = new MutableLiveData<>();

    /* renamed from: b */
    public MutableLiveData<Integer> f127819b = new MutableLiveData<>();

    /* renamed from: c */
    public MutableLiveData<FaceLog> f127820c = new MutableLiveData<>();

    /* renamed from: d */
    public MutableLiveData<RectF[]> f127821d = new MutableLiveData<>();

    /* renamed from: k */
    public List<FaceDetectAction> f127828k = new ArrayList();

    /* renamed from: l */
    public AtomicInteger f127829l = new AtomicInteger(0);

    /* renamed from: h */
    public C32798c f127825h = new C32798c();

    /* renamed from: a */
    public abstract void mo25296a();

    /* renamed from: b */
    public abstract void mo25297b();

    /* renamed from: i */
    public void m135109i(boolean z11) {
        if (!z11) {
            List<FaceDetectAction> listAsList = Arrays.asList(this.f127823f.m133353i());
            this.f127828k = listAsList;
            Collections.shuffle(listAsList);
            this.f127828k = this.f127828k.subList(0, this.f127823f.m133354j());
            this.f127829l.set(0);
        }
        this.f127831n = 0;
        this.f127819b.postValue(Integer.valueOf(this.f127829l.get()));
    }

    /* renamed from: n */
    public abstract void mo25299n(boolean z11);

    /* renamed from: o */
    public abstract void mo25300o();

    /* renamed from: c */
    public FaceDetectAction m135103c() {
        int i11 = this.f127829l.get();
        if (i11 < this.f127828k.size()) {
            return this.f127828k.get(i11);
        }
        return null;
    }

    /* renamed from: d */
    public LiveData<FaceLog> m135104d() {
        return this.f127820c;
    }

    /* renamed from: e */
    public LiveData<RectF[]> m135105e() {
        return this.f127821d;
    }

    /* renamed from: f */
    public LiveData<Integer> m135106f() {
        return this.f127819b;
    }

    /* renamed from: g */
    public LiveData<C33330b> m135107g() {
        return this.f127818a;
    }

    /* renamed from: h */
    public boolean m135108h() {
        return this.f127830m;
    }

    /* renamed from: j */
    public void mo25298j(CameraView cameraView, RectF rectF) {
        this.f127826i = cameraView;
        this.f127827j = rectF;
    }

    /* renamed from: k */
    public void m135110k() {
        this.f127824g.m133336a();
    }

    /* renamed from: l */
    public void m135111l(int i11) {
        this.f127831n = i11;
    }

    /* renamed from: m */
    public void m135112m(boolean z11) {
        this.f127830m = z11;
    }

    public AbstractC33329a(Context context, C32799d c32799d) {
        this.f127822e = context;
        this.f127823f = c32799d;
        this.f127824g = new C32797b(this.f127822e);
    }
}
