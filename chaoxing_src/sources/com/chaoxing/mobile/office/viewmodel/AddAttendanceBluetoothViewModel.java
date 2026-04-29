package com.chaoxing.mobile.office.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.office.apiresponse.BluetoothListResponse;
import com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.viewmodel.AddAttendanceBluetoothViewModel;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import pk.C39002a2;
import sk.C40062a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AddAttendanceBluetoothViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C40062a f73985a;

    /* renamed from: b */
    public final MediatorLiveData<BluetoothListResponse> f73986b;

    /* renamed from: c */
    public final MediatorLiveData<WiFiBaseResponse> f73987c;

    /* renamed from: d */
    public final MediatorLiveData<WiFiBaseResponse> f73988d;

    /* renamed from: d */
    public void m79556d(String dateTime, String idListStr, String md5Str) {
        final LiveData<C32518b<WiFiBaseResponse>> liveDataM162810a = this.f73985a.m162810a(C39002a2.m159036a(), AccountManager.m97946E().m97969F().getPuid(), idListStr, dateTime, md5Str);
        this.f73988d.addSource(liveDataM162810a, new Observer() { // from class: tk.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AddAttendanceBluetoothViewModel.m79554b(this.f146880a, liveDataM162810a, (C32518b) obj);
            }
        });
    }

    /* renamed from: e */
    public void m79557e(String datetime, String enc) {
        final LiveData<C32518b<BluetoothListResponse>> liveDataM162811b = this.f73985a.m162811b(AccountManager.m97946E().m97969F().getPuid(), datetime, enc);
        this.f73986b.addSource(liveDataM162811b, new Observer() { // from class: tk.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AddAttendanceBluetoothViewModel.m79555c(this.f146876a, liveDataM162811b, (C32518b) obj);
            }
        });
    }

    /* renamed from: f */
    public MediatorLiveData<WiFiBaseResponse> m79558f() {
        return this.f73988d;
    }

    /* renamed from: g */
    public MediatorLiveData<BluetoothListResponse> m79559g() {
        return this.f73986b;
    }

    /* renamed from: h */
    public MediatorLiveData<WiFiBaseResponse> m79560h() {
        return this.f73987c;
    }

    /* renamed from: i */
    public void m79561i(String bluetoothJson, String dateTime, String md5Str) {
        final LiveData<C32518b<WiFiBaseResponse>> liveDataM162812d = this.f73985a.m162812d(C39002a2.m159036a(), AccountManager.m97946E().m97969F().getPuid(), bluetoothJson, dateTime, md5Str);
        this.f73987c.addSource(liveDataM162812d, new Observer() { // from class: tk.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AddAttendanceBluetoothViewModel.m79553a(this.f146878a, liveDataM162812d, (C32518b) obj);
            }
        });
    }

    public AddAttendanceBluetoothViewModel(@NonNull Application application) {
        super(application);
        this.f73986b = new MediatorLiveData<>();
        this.f73987c = new MediatorLiveData<>();
        this.f73988d = new MediatorLiveData<>();
        this.f73985a = C40062a.m162809c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m79553a(AddAttendanceBluetoothViewModel addAttendanceBluetoothViewModel, LiveData liveData, C32518b c32518b) {
        addAttendanceBluetoothViewModel.getClass();
        if (!C20086d1.m79259b(c32518b) || !c32518b.m132375f()) {
            addAttendanceBluetoothViewModel.f73987c.removeSource(liveData);
            if (C20086d1.m79259b(c32518b)) {
                addAttendanceBluetoothViewModel.f73987c.setValue((WiFiBaseResponse) c32518b.f125855c);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m79554b(AddAttendanceBluetoothViewModel addAttendanceBluetoothViewModel, LiveData liveData, C32518b c32518b) {
        addAttendanceBluetoothViewModel.getClass();
        if (!C20086d1.m79259b(c32518b) || !c32518b.m132375f()) {
            addAttendanceBluetoothViewModel.f73988d.removeSource(liveData);
            if (C20086d1.m79259b(c32518b)) {
                addAttendanceBluetoothViewModel.f73988d.setValue((WiFiBaseResponse) c32518b.f125855c);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m79555c(AddAttendanceBluetoothViewModel addAttendanceBluetoothViewModel, LiveData liveData, C32518b c32518b) {
        addAttendanceBluetoothViewModel.getClass();
        if (!C20086d1.m79259b(c32518b) || !c32518b.m132375f()) {
            addAttendanceBluetoothViewModel.f73986b.removeSource(liveData);
            if (C20086d1.m79259b(c32518b)) {
                addAttendanceBluetoothViewModel.f73986b.setValue((BluetoothListResponse) c32518b.f125855c);
            }
        }
    }
}
