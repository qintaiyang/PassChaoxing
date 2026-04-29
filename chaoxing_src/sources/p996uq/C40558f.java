package p996uq;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import ar.C2795a;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import gr.C33383c;
import p929rq.C39597e;
import p929rq.C39599g;
import p929rq.C39601i;
import p949sq.C40084c;
import p949sq.C40085d;
import p949sq.C40086e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uq.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40558f extends AbstractC40553a implements InterfaceC40555c {

    /* renamed from: f */
    public static final String f147953f = "f";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: uq.f$a */
    public class a extends C40084c.e<C40086e<C39597e>> {

        /* renamed from: a */
        public final /* synthetic */ C39597e f147954a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f147955b;

        public a(final C39597e val$pageInfo, final MediatorLiveData val$pdgBookResourceLiveData) {
            this.f147954a = val$pageInfo;
            this.f147955b = val$pdgBookResourceLiveData;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(C40086e<C39597e> resource) {
            this.f147955b.setValue(resource);
            C40558f.this.m162934c();
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            C6335d.m22919d().m22986L().mo22908e(C40558f.f147953f, (String) null, e11);
            this.f147955b.setValue(C40086e.m162956b(this.f147954a));
            C40558f.this.m162934c();
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C40086e<C39597e> mo96465a() {
            byte[] pdzBuffer;
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            if (C40558f.this.f146078a.m160741w()) {
                pdzBuffer = C40085d.m162949a().m162952d().parsePdg1Buffer(this.f147954a.m160670c(), this.f147954a.m160674g(), this.f147954a.m160673f(), new int[1], new int[1]);
            } else {
                pdzBuffer = C40085d.m162949a().m162952d().parsePdzBuffer(this.f147954a.m160670c(), C40558f.this.f146078a.m160721c().getBookKey(), this.f147954a.m160674g(), this.f147954a.m160673f(), 0, 0);
                if (pdzBuffer == null) {
                    pdzBuffer = C40085d.m162949a().m162952d().parsePdzBuffer(this.f147954a.m160670c(), C2795a.f2746f, this.f147954a.m160674g(), this.f147954a.m160673f(), 0, 0);
                }
            }
            if (pdzBuffer == null) {
                return C40086e.m162956b(this.f147954a);
            }
            C6335d.m22919d().mo22905d(C40558f.f147953f, String.format("load onSuccess type:%d page:%d time:%d", Integer.valueOf(this.f147954a.m160674g()), Integer.valueOf(this.f147954a.m160673f()), Long.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis)));
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inDither = false;
            options.inPurgeable = true;
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(pdzBuffer, 0, pdzBuffer.length, options);
            C6335d.m22919d().mo22905d(C40558f.f147953f, String.format("load page size:%s w:%d h:%d ", C33383c.m135273i(pdzBuffer.length), Integer.valueOf(bitmapDecodeByteArray.getWidth()), Integer.valueOf(bitmapDecodeByteArray.getHeight())));
            this.f147954a.m160682o(bitmapDecodeByteArray);
            C40558f.this.m165013o(this.f147954a, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
            return C40086e.m162960f(this.f147954a);
        }
    }

    @Override // p996uq.AbstractC40553a
    /* renamed from: g */
    public LiveData<C40086e<C39597e>> mo164967g(C39597e pageInfo) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (m162933b()) {
            mediatorLiveData.setValue(C40086e.m162955a(pageInfo));
            return mediatorLiveData;
        }
        C40085d.m162949a().m162952d().setZoomType(pageInfo.m160671d().x < pageInfo.m160671d().y ? 2 : 1);
        C40085d.m162949a().m162952d().setOutputWidth((int) (pageInfo.m160671d().x * C39601i.m160753b().m160757c()));
        C40085d.m162949a().m162952d().setOutputHeight((int) (pageInfo.m160671d().y * C39601i.m160753b().m160757c()));
        this.f146079b.m162946d(new a(pageInfo, mediatorLiveData));
        return mediatorLiveData;
    }

    public C40558f(C39599g bookStorage) {
        super(bookStorage);
    }

    @Override // p949sq.AbstractC40082a, p996uq.InterfaceC40555c
    public void destroy() {
        super.destroy();
    }

    /* renamed from: o */
    public final void m165013o(C39597e pageInfo, int width, int height) {
        if (!pageInfo.m160676i() && width == C39601i.m160753b().m160763j()) {
            pageInfo.m160671d().set(width, height);
            pageInfo.m160684q(true);
        }
    }
}
