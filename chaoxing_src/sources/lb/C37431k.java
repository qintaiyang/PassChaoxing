package lb;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.facedetection.bean.CollectFile;
import com.chaoxing.facedetection.sensetime.bean.SenseCaptureResult;
import com.chaoxing.facedetection.sensetime.bean.SenseImage;
import com.chaoxing.facedetection.sensetime.bean.SenseLiveResult;
import com.chaoxing.facedetection.sensetime.bean.SenseSDKConfig;
import com.chaoxing.facedetection.sensetime.bean.SenseSession;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C19747o;
import java.io.File;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p652ib.C33942b;
import p652ib.InterfaceC33951k;
import p713kb.C35296a;
import p766mb.C37724b;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lb.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37431k {
    /* renamed from: e */
    public static LiveData<CollectFile> m153753e(Context context, final C35296a c35296a) {
        final File file = new File(C37724b.m155199a(context), System.currentTimeMillis() + C19747o.f72588d);
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: lb.g
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C37431k.m153750b(c35296a, file);
            }
        }).execute(), new InterfaceC39210l() { // from class: lb.h
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return (CollectFile) ((CallData) obj).getData();
            }
        });
    }

    /* renamed from: f */
    public static LiveData<String> m153754f(Context context, final SenseImage senseImage) {
        final File file = new File(C37724b.m155199a(context), System.currentTimeMillis() + C19747o.f72588d);
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: lb.e
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C37724b.m155200b(senseImage, file);
            }
        }).execute(), new InterfaceC39210l() { // from class: lb.f
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return (String) ((CallData) obj).getData();
            }
        });
    }

    /* renamed from: b */
    public static /* synthetic */ CollectFile m153750b(C35296a c35296a, File file) {
        String strM155201c = C37724b.m155201c(c35296a, file);
        CollectFile collectFile = new CollectFile();
        collectFile.setPath(strM155201c);
        return collectFile;
    }

    /* renamed from: c */
    public static /* synthetic */ void m153751c(MediatorLiveData mediatorLiveData, LiveData liveData, SenseCaptureResult senseCaptureResult, String str) {
        mediatorLiveData.removeSource(liveData);
        senseCaptureResult.setPath(str);
        mediatorLiveData.postValue(senseCaptureResult);
    }

    /* renamed from: d */
    public static /* synthetic */ void m153752d(final MediatorLiveData mediatorLiveData, LiveData liveData, Context context, DataModel dataModel) {
        mediatorLiveData.removeSource(liveData);
        final SenseCaptureResult senseCaptureResult = new SenseCaptureResult();
        senseCaptureResult.setErrMsg(dataModel.getErrorMsg());
        if (dataModel.getResult() == 1 && dataModel.getData() != null) {
            SenseLiveResult senseLiveResult = (SenseLiveResult) dataModel.getData();
            senseCaptureResult.setLive(senseLiveResult.isLiveness());
            if (senseLiveResult.getQualityImages() != null && !senseLiveResult.getQualityImages().isEmpty()) {
                final LiveData<String> liveDataM153754f = m153754f(context, senseLiveResult.getQualityImages().get(0));
                mediatorLiveData.addSource(liveDataM153754f, new Observer() { // from class: lb.j
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C37431k.m153751c(mediatorLiveData, liveDataM153754f, senseCaptureResult, (String) obj);
                    }
                });
                return;
            } else {
                mediatorLiveData.postValue(senseCaptureResult);
                return;
            }
        }
        mediatorLiveData.postValue(senseCaptureResult);
    }

    /* renamed from: g */
    public static LiveData<DataModel<SenseSession>> m153755g(SenseSDKConfig senseSDKConfig) {
        InterfaceC33951k interfaceC33951kM137074a = C33942b.m137074a();
        if (interfaceC33951kM137074a == null) {
            MutableLiveData mutableLiveData = new MutableLiveData();
            mutableLiveData.postValue(new DataModel());
            return mutableLiveData;
        }
        return interfaceC33951kM137074a.mo137099b(senseSDKConfig);
    }

    /* renamed from: h */
    public static LiveData<SenseCaptureResult> m153756h(final Context context, SenseSession senseSession) {
        InterfaceC33951k interfaceC33951kM137074a = C33942b.m137074a();
        if (interfaceC33951kM137074a != null && senseSession != null) {
            final MediatorLiveData mediatorLiveData = new MediatorLiveData();
            final LiveData<DataModel<SenseLiveResult>> liveDataMo137098a = interfaceC33951kM137074a.mo137098a(senseSession.session_id);
            mediatorLiveData.addSource(liveDataMo137098a, new Observer() { // from class: lb.i
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C37431k.m153752d(mediatorLiveData, liveDataMo137098a, context, (DataModel) obj);
                }
            });
            return mediatorLiveData;
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.postValue(new SenseCaptureResult());
        return mutableLiveData;
    }
}
