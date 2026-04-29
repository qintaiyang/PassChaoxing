package p652ib;

import androidx.lifecycle.LiveData;
import com.chaoxing.facedetection.sensetime.bean.SenseLiveResult;
import com.chaoxing.facedetection.sensetime.bean.SenseSDKConfig;
import com.chaoxing.facedetection.sensetime.bean.SenseSession;
import com.chaoxing.library.data.DataModel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ib.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC33951k {
    /* renamed from: a */
    LiveData<DataModel<SenseLiveResult>> mo137098a(String str);

    /* renamed from: b */
    LiveData<DataModel<SenseSession>> mo137099b(SenseSDKConfig senseSDKConfig);
}
