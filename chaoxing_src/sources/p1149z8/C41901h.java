package p1149z8;

import android.util.Log;
import com.chaoxing.aicore.coze.InterfaceC5692a;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import java.util.HashMap;
import p956t4.C40159b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z8.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41901h {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z8.h$a */
    public class a implements InterfaceC39534f<CozeDataModel<String>> {
        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CozeDataModel<String>> interfaceC39530d, Throwable th2) {
            Log.d("CourseAnalysis", "sendReport failure");
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CozeDataModel<String>> interfaceC39530d, C39533e0<CozeDataModel<String>> c39533e0) {
            Log.d("CourseAnalysis", "sendReport success");
        }
    }

    /* renamed from: a */
    public static void m169431a(String str, HashMap<String, String> map) {
        try {
            map.put("content", str);
            ((InterfaceC5692a) C40159b.m163172e("https://mooc1-api.chaoxing.com/").m164369o(InterfaceC5692a.class)).m19086h(map).mo160392i(new a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
