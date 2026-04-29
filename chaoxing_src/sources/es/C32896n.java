package es;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.android.cxhttp.PagingData;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.study.common.httpclient.PagingList;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.chaoxing.study.common.httpclient.ResponseMsg;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Response;
import p678j9.C35109t;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: es.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32896n {
    /* renamed from: d */
    public static <T> LiveData<C35109t<ResponseData<PagingData<T, Void>>>> m133716d(@NonNull LiveData<C35109t<ResponseData<PagingList<T>>>> liveData) {
        return Transformations.map(liveData, new InterfaceC39210l() { // from class: es.k
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C32896n.m133713a((C35109t) obj);
            }
        });
    }

    /* renamed from: e */
    public static <T> LiveData<C35109t<ResponseData<T>>> m133717e(@NonNull LiveData<C35109t<ResponseData2<T>>> liveData) {
        return Transformations.map(liveData, new InterfaceC39210l() { // from class: es.l
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C32896n.m133715c((C35109t) obj);
            }
        });
    }

    /* renamed from: f */
    public static <T> LiveData<C35109t<ResponseData<T>>> m133718f(@NonNull LiveData<C35109t<ResponseMsg<T>>> liveData) {
        return Transformations.map(liveData, new InterfaceC39210l() { // from class: es.m
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C32896n.m133714b((C35109t) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C35109t m133713a(C35109t c35109t) {
        List arrayList;
        if (c35109t.isSuccessful()) {
            if (((ResponseData) c35109t.m139286g()).data != 0) {
                arrayList = ((PagingList) ((ResponseData) c35109t.m139286g()).data).getList();
            } else {
                arrayList = null;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            return C35109t.m139285p(c35109t.m139288j(), new ResponseData(((ResponseData) c35109t.m139286g()).status, new PagingData(arrayList, null), ((ResponseData) c35109t.m139286g()).message));
        }
        return C35109t.m139284i(c35109t.m139288j(), c35109t.m139289q());
    }

    /* renamed from: b */
    public static /* synthetic */ C35109t m133714b(C35109t c35109t) {
        if (c35109t.isSuccessful()) {
            return C35109t.m139285p(c35109t.m139288j(), new ResponseData(((ResponseMsg) c35109t.m139286g()).getResult(), ((ResponseMsg) c35109t.m139286g()).getMsg(), ((ResponseMsg) c35109t.m139286g()).getErrorMsg()));
        }
        return C35109t.m139284i(c35109t.m139288j(), c35109t.m139289q());
    }

    /* renamed from: c */
    public static /* synthetic */ C35109t m133715c(C35109t c35109t) {
        String msg;
        if (c35109t.isSuccessful()) {
            Response responseM139288j = c35109t.m139288j();
            int result = ((ResponseData2) c35109t.m139286g()).getResult();
            Object data = ((ResponseData2) c35109t.m139286g()).getData();
            int result2 = ((ResponseData2) c35109t.m139286g()).getResult();
            ResponseData2 responseData2 = (ResponseData2) c35109t.m139286g();
            if (result2 == 0) {
                msg = responseData2.getErrorMsg();
            } else {
                msg = responseData2.getMsg();
            }
            return C35109t.m139285p(responseM139288j, new ResponseData(result, data, msg));
        }
        return C35109t.m139284i(c35109t.m139288j(), c35109t.m139289q());
    }
}
