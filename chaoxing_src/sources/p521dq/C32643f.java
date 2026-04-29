package p521dq;

import ae.C0133a;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.util.C6511a;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.ocr.core.C23442a;
import com.chaoxing.ocr.core.RequestParams;
import com.chaoxing.ocr.core.bean.ImageOcrData;
import com.chaoxing.ocr.core.bean.ImageParams;
import com.chaoxing.ocr.model.ImageOcrResult;
import com.liulishuo.okdownload.core.download.C28841g;
import ie.C33960f;
import ie.C33964j;
import java.util.ArrayList;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1119yd.C41628a;
import p521dq.C32638a;
import q50.InterfaceC39210l;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dq.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32643f extends C32638a.a<ImageOcrResult> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dq.f$a */
    public class a implements InterfaceC39534f<DataModel<List<ImageOcrData>>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f126040a;

        public a(MutableLiveData mutableLiveData) {
            this.f126040a = mutableLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<DataModel<List<ImageOcrData>>> interfaceC39530d, Throwable th2) {
            ImageOcrResult imageOcrResult = new ImageOcrResult();
            imageOcrResult.setMsg(C41628a.m168537a(th2));
            this.f126040a.postValue(imageOcrResult);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<DataModel<List<ImageOcrData>>> interfaceC39530d, C39533e0<DataModel<List<ImageOcrData>>> c39533e0) {
            DataModel<List<ImageOcrData>> dataModelM160413a;
            ImageOcrResult imageOcrResult = new ImageOcrResult();
            if (c39533e0.m160417g() && (dataModelM160413a = c39533e0.m160413a()) != null) {
                imageOcrResult.setSuccess(dataModelM160413a.getResult() == 1);
                imageOcrResult.setMsg(dataModelM160413a.getErrorMsg());
                if (dataModelM160413a.getData() != null && !dataModelM160413a.getData().isEmpty()) {
                    imageOcrResult.setData(dataModelM160413a.getData().get(0));
                }
            }
            this.f126040a.postValue(imageOcrResult);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ RequestParams m132644e(CallData callData) {
        if (callData != null) {
            return (RequestParams) callData.getData();
        }
        return null;
    }

    @Override // p521dq.C32638a.a
    /* renamed from: a */
    public LiveData<ImageOcrResult> mo132640a() {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final LiveData<RequestParams> liveDataM132646g = m132646g(m132647h());
        mediatorLiveData.addSource(liveDataM132646g, new Observer() { // from class: dq.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C32643f.m132645f(this.f126034a, mediatorLiveData, liveDataM132646g, (RequestParams) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: g */
    public final LiveData<RequestParams> m132646g(final ImageParams imageParams) {
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: dq.c
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C32643f.m132643d(this.f126037a, imageParams);
            }
        }).execute(), new InterfaceC39210l() { // from class: dq.d
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C32643f.m132644e((CallData) obj);
            }
        });
    }

    /* renamed from: h */
    public final ImageParams m132647h() {
        ImageParams imageParams = new ImageParams();
        if (C33960f.m137137m(this.f126033d)) {
            ImageParams.OcrUser ocrUser = new ImageParams.OcrUser();
            ocrUser.account = this.f126033d;
            imageParams.setUser(ocrUser);
        }
        imageParams.setSecretId(C32638a.f126028a);
        imageParams.setNonce((int) (Math.random() * 100000.0d));
        imageParams.setTimestamp(System.currentTimeMillis());
        return imageParams;
    }

    /* renamed from: i */
    public final LiveData<ImageOcrResult> m132648i(RequestParams requestParams) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        C23442a.m94077c().m94080e(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), requestParams.getJson()), requestParams.getSignature()).mo160392i(new a(mutableLiveData));
        return mutableLiveData;
    }

    public C32643f(@NonNull Context context, @NonNull Uri uri) {
        super(context, uri);
    }

    /* renamed from: d */
    public static /* synthetic */ RequestParams m132643d(C32643f c32643f, ImageParams imageParams) throws Throwable {
        c32643f.getClass();
        ArrayList arrayList = new ArrayList();
        ImageParams.OcrImage ocrImage = new ImageParams.OcrImage();
        String scheme = c32643f.f126031b.getScheme();
        if (scheme != null && (scheme.toLowerCase().startsWith("http") || scheme.toLowerCase().startsWith("https"))) {
            ocrImage.data = c32643f.f126031b.toString();
            ocrImage.type = 1;
        } else {
            UriFile uriFileMo22838a = UriFile.factory().mo22838a(c32643f.f126030a, c32643f.f126031b);
            if (uriFileMo22838a == null) {
                return RequestParams.createError("找不到该图片");
            }
            if (uriFileMo22838a.length() > C28841g.f108546e) {
                return RequestParams.createError("图片大小不能超过5M");
            }
            String strM23589b = C6511a.m23589b(c32643f.f126030a, c32643f.f126031b);
            if (C33960f.m137127c(strM23589b)) {
                return RequestParams.createError("图片数据转换异常(B)");
            }
            ocrImage.data = strM23589b;
            ocrImage.type = 2;
        }
        ocrImage.dataId = c32643f.f126032c;
        arrayList.add(ocrImage);
        imageParams.setImages(arrayList);
        String strM642g = C0133a.m642g(imageParams);
        if (C33960f.m137127c(strM642g)) {
            return RequestParams.createError("图片数据转换异常(J)");
        }
        String strM137169c = C33964j.m137169c(strM642g + C32638a.f126029b);
        if (C33960f.m137127c(strM137169c)) {
            return RequestParams.createError("图片数据转换异常(M)");
        }
        return RequestParams.createSuccess(strM642g, strM137169c);
    }

    /* renamed from: f */
    public static /* synthetic */ void m132645f(C32643f c32643f, final MediatorLiveData mediatorLiveData, LiveData liveData, RequestParams requestParams) {
        String msg;
        c32643f.getClass();
        mediatorLiveData.removeSource(liveData);
        if (requestParams != null && requestParams.isSuccess()) {
            mediatorLiveData.addSource(c32643f.m132648i(requestParams), new Observer() { // from class: dq.e
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    mediatorLiveData.postValue((ImageOcrResult) obj);
                }
            });
            return;
        }
        ImageOcrResult imageOcrResult = new ImageOcrResult();
        if (requestParams != null) {
            msg = requestParams.getMsg();
        } else {
            msg = "图片数据转换异常";
        }
        imageOcrResult.setMsg(msg);
        mediatorLiveData.postValue(imageOcrResult);
    }
}
