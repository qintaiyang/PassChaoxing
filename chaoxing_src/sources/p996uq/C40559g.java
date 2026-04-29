package p996uq;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ar.C2795a;
import com.artifex.mupdf.MuPDFCore;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.util.pdzParser;
import java.io.File;
import p929rq.C39593a;
import p929rq.C39597e;
import p929rq.C39599g;
import p929rq.C39601i;
import p949sq.C40084c;
import p949sq.C40085d;
import p949sq.C40086e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uq.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40559g extends AbstractC40553a implements InterfaceC40555c {

    /* renamed from: g */
    public static final String f147957g = "g";

    /* renamed from: f */
    public final Object f147958f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uq.g$a */
    public class a extends C40084c.e<C40086e<C39597e>> {

        /* renamed from: a */
        public final /* synthetic */ C39597e f147959a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f147960b;

        public a(final C39597e val$pageInfo, final MutableLiveData val$liveData) {
            this.f147959a = val$pageInfo;
            this.f147960b = val$liveData;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            this.f147960b.setValue(C40086e.m162956b(this.f147959a));
            C40559g.this.m162934c();
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C40086e<C39597e> mo96465a() throws Exception {
            Bitmap bitmapM160621d;
            synchronized (C40559g.this.f147958f) {
                try {
                    int[] iArr = new int[1];
                    int[] iArr2 = new int[1];
                    if (C40559g.this.f146078a.m160720b() == 1) {
                        C40085d.m162949a().m162951c().StartPdf(this.f147959a.m160670c(), "", "", C40559g.this.f146078a.m160732n(), C40559g.this.f146078a.m160731m(), C40559g.this.f146078a.m160735q());
                    } else {
                        C40085d.m162949a().m162951c().StartPdf(this.f147959a.m160670c(), "", "", iArr, iArr2, C40559g.this.f146078a.m160735q());
                    }
                    C40559g c40559g = C40559g.this;
                    C39593a c39593aM165026s = c40559g.m165026s(this.f147959a, c40559g.f146078a);
                    if (c39593aM165026s == null || (bitmapM160621d = c39593aM165026s.m160621d()) == null) {
                        return C40086e.m162956b(this.f147959a);
                    }
                    this.f147959a.m160682o(bitmapM160621d);
                    return C40086e.m162960f(this.f147959a);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(C40086e<C39597e> resource) {
            this.f147960b.setValue(resource);
            C40559g.this.m162934c();
        }
    }

    @Override // p996uq.AbstractC40553a
    /* renamed from: g */
    public LiveData<C40086e<C39597e>> mo164967g(C39597e pageInfo) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (pageInfo == null || m162933b()) {
            mutableLiveData.setValue(C40086e.m162955a(pageInfo));
            return mutableLiveData;
        }
        this.f146079b.m162946d(new a(pageInfo, mutableLiveData));
        return mutableLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0181  */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C39593a m165026s(C39597e pageInfo, C39599g bookStorage) throws Throwable {
        MuPDFCore muPDFCore;
        int i11;
        MuPDFCore muPDFCore2 = null;
        if (pageInfo.f143710b <= 0 || pageInfo.f143709a <= 0) {
            return null;
        }
        C39593a c39593a = new C39593a();
        int numberInFile = C40085d.m162949a().m162951c().getNumberInFile(pageInfo.f143709a, pageInfo.f143710b);
        pdzParser pdzparserM162951c = C40085d.m162949a().m162951c();
        int i12 = pageInfo.f143709a;
        ?? r72 = pageInfo.f143710b;
        int i13 = numberInFile - 1;
        try {
            try {
                String str = bookStorage.m160735q() + "/" + pdzparserM162951c.getInFileName(i12, r72) + BookFormat.FORMAT_PDF;
                File file = new File(str);
                if (!file.exists()) {
                    C40085d.m162949a().m162951c().preparePage(pageInfo.f143709a, pageInfo.f143710b);
                }
                if (!file.exists()) {
                    C40085d.m162949a().m162951c().SetBookAuth(C2795a.f2746f);
                    C40085d.m162949a().m162951c().preparePage(pageInfo.f143709a, pageInfo.f143710b);
                    if (file.exists()) {
                        C40085d.m162949a().m162951c().SetBookAuth(C2795a.f2746f);
                    } else {
                        C40085d.m162949a().m162951c().SetBookAuth(bookStorage.m160721c().getBookKey());
                    }
                }
                muPDFCore = new MuPDFCore(str);
                try {
                    MuPDFCore.setOutputWidth(pageInfo.m160671d().x * C39601i.m160753b().m160757c());
                    MuPDFCore.setOutputHeight(pageInfo.m160671d().y * C39601i.m160753b().m160757c());
                    muPDFCore.countPages();
                    int iM160763j = C39601i.m160753b().m160763j();
                    int iM160762h = C39601i.m160753b().m160762h();
                    c39593a.f143687e = new PointF(iM160763j * 2, iM160762h * 2);
                    PointF pageSize = muPDFCore.getPageSize(i13);
                    if (!pageInfo.m160676i()) {
                        m165027t(pageInfo, pageSize);
                        pageInfo.m160684q(true);
                    }
                    int outputWidth = (int) MuPDFCore.getOutputWidth();
                    float fMin = iM160763j > iM160762h ? outputWidth / pageSize.x : Math.min(outputWidth / pageSize.x, ((int) MuPDFCore.getOutputHeight()) / pageSize.y);
                    Point point = new Point((int) (pageSize.x * fMin), (int) (pageSize.y * fMin));
                    int i14 = point.x;
                    if (i14 > 0 && (i11 = point.y) > 0) {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i14, i11, Bitmap.Config.ARGB_8888);
                        int i15 = point.x;
                        int i16 = point.y;
                        muPDFCore.drawPage(i13, bitmapCreateBitmap, i15, i16, 0, 0, i15, i16);
                        c39593a.m160627j(bitmapCreateBitmap);
                    }
                    muPDFCore.onDestroy();
                    return c39593a;
                } catch (Exception e11) {
                    e = e11;
                    e.printStackTrace();
                    if (muPDFCore != null) {
                        muPDFCore.onDestroy();
                    }
                    return null;
                } catch (OutOfMemoryError e12) {
                    e = e12;
                    e.printStackTrace();
                    if (muPDFCore != null) {
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                muPDFCore2 = r72;
                if (muPDFCore2 != null) {
                    muPDFCore2.onDestroy();
                }
                throw th;
            }
        } catch (Exception e13) {
            e = e13;
            muPDFCore = null;
            e.printStackTrace();
            if (muPDFCore != null) {
            }
            return null;
        } catch (OutOfMemoryError e14) {
            e = e14;
            muPDFCore = null;
            e.printStackTrace();
            if (muPDFCore != null) {
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            if (muPDFCore2 != null) {
            }
            throw th;
        }
    }

    public C40559g(C39599g bookStorage) {
        super(bookStorage);
        this.f147958f = new Object();
    }

    @Override // p949sq.AbstractC40082a, p996uq.InterfaceC40555c
    public void destroy() {
        super.destroy();
    }

    /* renamed from: t */
    public final void m165027t(C39597e pageInfo, PointF size) {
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
}
