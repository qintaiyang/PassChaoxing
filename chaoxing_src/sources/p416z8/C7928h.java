package p416z8;

import android.util.Log;
import com.chaoxing.aicore.coze.InterfaceC5166a;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import java.util.HashMap;
import p352t4.C7255b;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6808f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z8.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7928h {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z8.h$a */
    public class a implements InterfaceC6808f<CozeDataModel<String>> {
        @Override // retrofit2.InterfaceC6808f
        /* renamed from: a */
        public void mo1968a(InterfaceC6804d<CozeDataModel<String>> interfaceC6804d, Throwable th) {
            Log.d("CourseAnalysis", "sendReport failure");
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: b */
        public void mo1969b(InterfaceC6804d<CozeDataModel<String>> interfaceC6804d, C6807e0<CozeDataModel<String>> c6807e0) {
            Log.d("CourseAnalysis", "sendReport success");
        }
    }

    /* renamed from: a */
    public static void m26268a(String str, HashMap<String, String> map) {
        try {
            map.put("content", str);
            ((InterfaceC5166a) C7255b.m24272e(InterfaceC5166a.f15220b).m24603o(InterfaceC5166a.class)).m15826h(map).mo22261i(new a());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
