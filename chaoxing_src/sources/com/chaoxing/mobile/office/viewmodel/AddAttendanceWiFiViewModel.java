package com.chaoxing.mobile.office.viewmodel;

import android.app.Application;
import android.net.wifi.ScanResult;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse;
import com.chaoxing.mobile.office.apiresponse.WiFiListBeanResponse;
import com.chaoxing.mobile.office.viewmodel.AddAttendanceWiFiViewModel;
import de.C32518b;
import java.util.List;
import q50.InterfaceC39210l;
import sk.C40064c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AddAttendanceWiFiViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C40064c f73989a;

    /* renamed from: b */
    public final MutableLiveData<Object[]> f73990b;

    /* renamed from: c */
    public final LiveData<C32518b<WiFiListBeanResponse>> f73991c;

    /* renamed from: d */
    public final MutableLiveData<Object[]> f73992d;

    /* renamed from: e */
    public final LiveData<C32518b<WiFiBaseResponse>> f73993e;

    /* renamed from: c */
    public void m79564c(String datetime, String enc, List<ScanResult> list) {
        this.f73990b.postValue(new Object[]{datetime, enc, list});
    }

    /* renamed from: f */
    public void m79567f(String dateTime, String wifiJson, String md5Str) {
        this.f73992d.postValue(new Object[]{dateTime, wifiJson, md5Str});
    }

    /* renamed from: d */
    public LiveData<C32518b<WiFiBaseResponse>> m79565d() {
        return this.f73993e;
    }

    /* renamed from: e */
    public LiveData<C32518b<WiFiListBeanResponse>> m79566e() {
        return this.f73991c;
    }

    public AddAttendanceWiFiViewModel(@NonNull Application application) {
        super(application);
        MutableLiveData<Object[]> mutableLiveData = new MutableLiveData<>();
        this.f73990b = mutableLiveData;
        MutableLiveData<Object[]> mutableLiveData2 = new MutableLiveData<>();
        this.f73992d = mutableLiveData2;
        this.f73989a = C40064c.m162814d();
        this.f73991c = Transformations.switchMap(mutableLiveData, new InterfaceC39210l() { // from class: tk.d
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                AddAttendanceWiFiViewModel addAttendanceWiFiViewModel = this.f146882a;
                Object[] objArr = (Object[]) obj;
                return addAttendanceWiFiViewModel.f73989a.m162816c(addAttendanceWiFiViewModel.getApplication().getApplicationContext(), (String) objArr[0], (String) objArr[1], (List) objArr[2]);
            }
        });
        this.f73993e = Transformations.switchMap(mutableLiveData2, new InterfaceC39210l() { // from class: tk.e
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                Object[] objArr = (Object[]) obj;
                return this.f146883a.f73989a.m162818f((String) objArr[0], (String) objArr[1], (String) objArr[2]);
            }
        });
    }
}
