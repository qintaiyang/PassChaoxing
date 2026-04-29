package p996uq;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.PointF;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.artifex.mupdf.MuPDFCore;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import p929rq.C39597e;
import p929rq.C39599g;
import p929rq.C39601i;
import p949sq.AbstractC40082a;
import p949sq.C40084c;
import p949sq.C40085d;
import p949sq.C40086e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: uq.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40557e extends AbstractC40082a implements InterfaceC40555c {

    /* renamed from: e */
    public static final String f147949e = "e";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: uq.e$a */
    public class a extends C40084c.e<C40086e<C39597e>> {

        /* renamed from: a */
        public final /* synthetic */ C39597e f147950a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f147951b;

        public a(final C39597e val$pageInfo, final MutableLiveData val$pageLiveData) {
            this.f147950a = val$pageInfo;
            this.f147951b = val$pageLiveData;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            this.f147951b.setValue(C40086e.m162956b(this.f147950a));
            C40557e.this.m162934c();
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(C40086e<C39597e> resource) {
            this.f147951b.setValue(resource);
            C40557e.this.m162934c();
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C40086e<C39597e> mo96465a() {
            float fMin;
            MuPDFCore muPDFCoreM162950b = C40085d.m162949a().m162950b(C40557e.this.f146078a.m160721c().getBookPath());
            if (muPDFCoreM162950b == null) {
                return C40086e.m162956b(this.f147950a);
            }
            MuPDFCore.setOutputWidth(this.f147950a.m160671d().x * C39601i.m160753b().m160757c());
            MuPDFCore.setOutputHeight(this.f147950a.m160671d().y * C39601i.m160753b().m160757c());
            PointF pageSize = muPDFCoreM162950b.getPageSize(this.f147950a.m160673f() - 1);
            if (!this.f147950a.m160676i()) {
                C40557e.this.m165002k(this.f147950a, pageSize);
                this.f147950a.m160684q(true);
            }
            if (MuPDFCore.getOutputWidth() > MuPDFCore.getOutputHeight()) {
                fMin = MuPDFCore.getOutputWidth() / pageSize.x;
            } else {
                fMin = Math.min(MuPDFCore.getOutputWidth() / pageSize.x, MuPDFCore.getOutputHeight() / pageSize.y);
            }
            Point point = new Point((int) (pageSize.x * fMin), (int) (pageSize.y * fMin));
            if (point.x > 0 && point.y > 0) {
                System.gc();
                int i11 = point.x;
                int i12 = point.y;
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, config);
                int iM160673f = this.f147950a.m160673f() - 1;
                int i13 = point.x;
                int i14 = point.y;
                muPDFCoreM162950b.drawPage(iM160673f, bitmapCreateBitmap, i13, i14, 0, 0, i13, i14);
                byte[] bArrM165003i = C40557e.this.m165003i(bitmapCreateBitmap);
                if (bitmapCreateBitmap != null && !bitmapCreateBitmap.isRecycled()) {
                    bitmapCreateBitmap.recycle();
                }
                if (bArrM165003i != null && bArrM165003i.length > 0) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = false;
                    options.inDither = false;
                    options.inPurgeable = true;
                    options.inPreferredConfig = config;
                    this.f147950a.m160682o(NBSBitmapFactoryInstrumentation.decodeByteArray(bArrM165003i, 0, bArrM165003i.length, options));
                    return C40086e.m162960f(this.f147950a);
                }
            }
            return C40086e.m162956b(this.f147950a);
        }
    }

    /* renamed from: i */
    public final byte[] m165003i(Bitmap bitmap) {
        byte[] byteArray = null;
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                System.gc();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                bitmap.recycle();
                byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                System.gc();
                return byteArray;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return byteArray;
    }

    /* renamed from: j */
    public final Bitmap m165004j(byte[] data) {
        if (data != null && data.length != 0) {
            try {
                System.gc();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = false;
                options.inDither = false;
                options.inPurgeable = true;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                return NBSBitmapFactoryInstrumentation.decodeByteArray(data, 0, data.length, options);
            } catch (Throwable th2) {
                Log.e(f147949e, Log.getStackTraceString(th2));
            }
        }
        return null;
    }

    @Override // p996uq.InterfaceC40555c
    /* renamed from: a */
    public LiveData<C40086e<C39597e>> mo164963a(final C39597e pageInfo) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (m162933b()) {
            mutableLiveData.setValue(C40086e.m162955a(pageInfo));
            return mutableLiveData;
        }
        this.f146079b.m162946d(new a(pageInfo, mutableLiveData));
        return mutableLiveData;
    }

    public C40557e(C39599g bookStorage) {
        super(bookStorage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m165002k(C39597e pageInfo, PointF size) {
        float fMin;
        int i11 = pageInfo.m160671d().x;
        int i12 = pageInfo.m160671d().y;
        if (i11 > i12) {
            fMin = i11 / size.x;
        } else {
            fMin = Math.min(i11 / size.x, i12 / size.y);
        }
        Point point = new Point((int) (size.x * fMin), (int) (size.y * fMin));
        if (!pageInfo.m160676i()) {
            pageInfo.m160671d().set(point.x, point.y);
        }
    }

    @Override // p949sq.AbstractC40082a, p996uq.InterfaceC40555c
    public void destroy() {
        super.destroy();
    }
}
