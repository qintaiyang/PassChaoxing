package p990uj;

import android.app.Dialog;
import android.content.Context;
import com.chaoxing.mobile.resource.flower.RatioData;
import com.chaoxing.mobile.resource.flower.SubFlowerData;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.chaoxing.study.account.model.Account;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uj.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC40527j {

    /* renamed from: a */
    public static final InterfaceC40527j f147898a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uj.j$b */
    public interface b {
        /* renamed from: a */
        void mo99449a(int loadResult);

        /* renamed from: b */
        void mo99450b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uj.j$c */
    public interface c {
        /* renamed from: a */
        void m164933a(String errorMsg);

        /* renamed from: b */
        void m164934b(List<SubFlowerData> subjectFlowers);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uj.j$d */
    public interface d {
        /* renamed from: a */
        void m164935a(String errorMsg);

        /* renamed from: b */
        void m164936b(List<UserFlower> userFlowers);
    }

    /* renamed from: a */
    Dialog mo63283a(Context context);

    /* renamed from: b */
    void mo63284b(Context mContext, final b listener);

    /* renamed from: c */
    void mo63285c();

    /* renamed from: d */
    void mo63286d(Dialog dialog, String title, UserFlowerData userStatisData, Account user, int friendStatus);

    /* renamed from: e */
    RatioData[] mo63287e(Context context, UserFlowerData flowerData);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uj.j$a */
    public static class a implements InterfaceC40527j {
        @Override // p990uj.InterfaceC40527j
        /* renamed from: a */
        public Dialog mo63283a(Context context) {
            return null;
        }

        @Override // p990uj.InterfaceC40527j
        /* renamed from: e */
        public RatioData[] mo63287e(Context context, UserFlowerData flowerData) {
            return new RatioData[0];
        }

        @Override // p990uj.InterfaceC40527j
        /* renamed from: c */
        public void mo63285c() {
        }

        @Override // p990uj.InterfaceC40527j
        /* renamed from: b */
        public void mo63284b(Context mContext, b listener) {
        }

        @Override // p990uj.InterfaceC40527j
        /* renamed from: d */
        public void mo63286d(Dialog dialog, String title, UserFlowerData userStatisData, Account user, int friendStatus) {
        }
    }
}
