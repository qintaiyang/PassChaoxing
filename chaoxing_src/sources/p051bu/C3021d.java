package p051bu;

import android.app.Activity;
import com.chaoxing.libhtmleditor.p215ui.C7997n0;
import com.chaoxing.libhtmleditor.p215ui.C8000o0;
import com.chaoxing.libhtmleditor.p215ui.C8025w1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bu.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3021d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bu.d$a */
    public static class a implements InterfaceC3020c {

        /* renamed from: a */
        public String f3273a;

        @Override // p051bu.InterfaceC3020c
        /* renamed from: a */
        public C8000o0 mo4599a(Activity activity) {
            return new C8025w1(activity, this.f3273a);
        }

        public a(String objectName) {
            this.f3273a = objectName;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bu.d$b */
    public static class b implements InterfaceC3020c {

        /* renamed from: a */
        public String f3274a;

        @Override // p051bu.InterfaceC3020c
        /* renamed from: a */
        public C8000o0 mo4599a(Activity activity) {
            return new C7997n0(activity, this.f3274a);
        }

        public b(String objectName) {
            this.f3274a = objectName;
        }
    }

    /* renamed from: a */
    public static InterfaceC3020c m4600a(String objectName) {
        return new b(objectName);
    }

    /* renamed from: b */
    public static InterfaceC3020c m4601b(String objectName) {
        return new a(objectName);
    }
}
