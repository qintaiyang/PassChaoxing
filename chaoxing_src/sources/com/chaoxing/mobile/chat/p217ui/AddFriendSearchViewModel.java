package com.chaoxing.mobile.chat.p217ui;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TDataList;
import de.C32535s;
import java.util.List;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AddFriendSearchViewModel extends AndroidViewModel {

    /* renamed from: c */
    public static final int f29664c = 1;

    /* renamed from: d */
    public static final int f29665d = 20;

    /* renamed from: a */
    public MediatorLiveData<ContactPersonInfo> f29666a;

    /* renamed from: b */
    public InterfaceC39530d f29667b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.AddFriendSearchViewModel$a */
    public class C8823a implements InterfaceC39534f<TDataList<ContactPersonInfo>> {
        public C8823a() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TDataList<ContactPersonInfo>> call, Throwable t11) {
            C6335d.m22919d().mo22935D("onFailure = " + t11.getMessage());
            AddFriendSearchViewModel.this.f29666a.postValue(null);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo849b(InterfaceC39530d<TDataList<ContactPersonInfo>> call, C39533e0<TDataList<ContactPersonInfo>> response) {
            ContactPersonInfo contactPersonInfo;
            TDataList<ContactPersonInfo> tDataListM160413a;
            C6335d.m22919d().mo22935D("onResponse");
            if (response != null && response.m160413a() != null && (tDataListM160413a = response.m160413a()) != null && tDataListM160413a.getData() != null && tDataListM160413a.getData().getList() != null) {
                List<ContactPersonInfo> list = tDataListM160413a.getData().getList();
                if (list.size() > 0 && list.get(0) != null) {
                    contactPersonInfo = list.get(0);
                }
            } else {
                contactPersonInfo = null;
            }
            AddFriendSearchViewModel.this.f29666a.postValue(contactPersonInfo);
        }
    }

    /* renamed from: b */
    public MediatorLiveData<ContactPersonInfo> m34442b() {
        return this.f29666a;
    }

    /* renamed from: c */
    public void m34443c(String kw2) {
        InterfaceC39530d interfaceC39530d = this.f29667b;
        if (interfaceC39530d != null) {
            interfaceC39530d.cancel();
        }
        InterfaceC39530d<TDataList<ContactPersonInfo>> interfaceC39530dM168591s = ((InterfaceC41629a) C32535s.m132430b().m135168c("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168591s(kw2, 1, 20);
        this.f29667b = interfaceC39530dM168591s;
        interfaceC39530dM168591s.mo160392i(new C8823a());
    }

    public AddFriendSearchViewModel(@NonNull Application application) {
        super(application);
        this.f29666a = new MediatorLiveData<>();
    }
}
