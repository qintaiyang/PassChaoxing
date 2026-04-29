package p581fp;

import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.imageeditlibrary.watermark.bean.WaterMarkUploadResult;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFontData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10808c;
import com.fanzhou.loader.Result;
import de.C32518b;
import de.C32535s;
import java.io.File;
import java.util.Map;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fp.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33128e {

    /* renamed from: a */
    public static volatile C33128e f127369a;

    /* renamed from: a */
    public static /* synthetic */ void m134510a(MutableLiveData mutableLiveData, Object obj) {
        CloudDiskFile1 cloudDiskFile1;
        WaterMarkUploadResult waterMarkUploadResult = new WaterMarkUploadResult();
        try {
            if (obj instanceof Result) {
                Result result = (Result) obj;
                if (result.getStatus() == 1 && (cloudDiskFile1 = (CloudDiskFile1) result.getData()) != null) {
                    waterMarkUploadResult.setResult(1);
                    waterMarkUploadResult.setObjectId(cloudDiskFile1.getObjectId());
                }
                waterMarkUploadResult.setMessage(result.getMessage());
            }
        } catch (Throwable th2) {
            waterMarkUploadResult.setMessage(C41628a.m168537a(th2));
        }
        mutableLiveData.postValue(waterMarkUploadResult);
    }

    /* renamed from: c */
    public static C33128e m134511c() {
        if (f127369a == null) {
            synchronized (C33128e.class) {
                try {
                    if (f127369a == null) {
                        f127369a = new C33128e();
                    }
                } finally {
                }
            }
        }
        return f127369a;
    }

    /* renamed from: b */
    public LiveData<C32518b<DataModel>> m134512b(Map<String, Object> params) {
        return ((InterfaceC33124a) C32535s.m132434f(InterfaceC33124a.f127366a).m160426g(InterfaceC33124a.class)).m134506a(params);
    }

    /* renamed from: d */
    public LiveData<C32518b<DataModel<WatermarkFontData>>> m134513d(String puid) {
        return ((InterfaceC33124a) C32535s.m132434f(InterfaceC33124a.f127366a).m160426g(InterfaceC33124a.class)).m134507b(puid);
    }

    /* renamed from: e */
    public LiveData<WaterMarkUploadResult> m134514e(LifecycleOwner owner, File file) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        C10808c.m41099q().m41102C(owner, Uri.fromFile(file), new Observer() { // from class: fp.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C33128e.m134510a(mutableLiveData, obj);
            }
        });
        return mutableLiveData;
    }
}
