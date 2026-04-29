package com.chaoxing.study.mine;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.study.mine.QrcodeDialogFragment;
import de.C32518b;
import de.C32535s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class QrcodeViewModel extends AndroidViewModel {

    /* renamed from: a */
    public QrcodeDialogFragment.Params f93913a;

    /* renamed from: b */
    public QrcodeInfo f93914b;

    /* renamed from: a */
    public QrcodeDialogFragment.Params m100981a() {
        return this.f93913a;
    }

    /* renamed from: b */
    public QrcodeInfo m100982b() {
        return this.f93914b;
    }

    /* renamed from: c */
    public LiveData<C32518b<DataModel<QrcodeInfo>>> m100983c() {
        return ((InterfaceC24679a) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC24679a.class)).m101013h(this.f93913a.personalInfo.getPuid());
    }

    /* renamed from: d */
    public void m100984d(QrcodeInfo qrcodeInfo) {
        this.f93914b = qrcodeInfo;
    }

    public QrcodeViewModel(@NonNull Application application, @NonNull QrcodeDialogFragment.Params params) {
        super(application);
        this.f93913a = params;
    }
}
