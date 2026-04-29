package sk;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.office.apiresponse.WiFiReminder;
import de.C32518b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sk.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40068g extends C40067f {

    /* renamed from: e */
    public static final String f146031e = "g";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.g$a */
    public class a extends AbstractC40069h<String, WiFiReminder> {

        /* renamed from: d */
        public final /* synthetic */ Context f146032d;

        /* renamed from: e */
        public final /* synthetic */ String f146033e;

        public a(final Context val$context, final String val$puid) {
            this.f146032d = val$context;
            this.f146033e = val$puid;
        }

        @Override // sk.AbstractC40069h
        @NonNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C32518b<WiFiReminder> mo162840c(String s11) {
            try {
                WiFiReminder wiFiReminder = new WiFiReminder();
                wiFiReminder.setRemindInfoList(C40072k.m162909d(this.f146032d).m162915g(this.f146033e));
                return C32518b.m132372k(wiFiReminder);
            } catch (Throwable th2) {
                C6335d.m22919d().mo22908e(C40068g.f146031e, (String) null, th2);
                return C32518b.m132367b(th2, null);
            }
        }
    }

    /* renamed from: h */
    public LiveData<C32518b<WiFiReminder>> m162839h(Context context, String puid) {
        a aVar = new a(context, puid);
        m162831a(aVar);
        return aVar.m162843b(puid);
    }
}
