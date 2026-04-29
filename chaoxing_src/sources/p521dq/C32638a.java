package p521dq;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32638a {

    /* renamed from: a */
    public static final String f126028a = "Inner_40731a6efece4c2e992c0d670222e6da";

    /* renamed from: b */
    public static final String f126029b = "43e7a66431b14c8f856a8e889070c19b";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dq.a$a */
    public static abstract class a<T> {

        /* renamed from: a */
        public Context f126030a;

        /* renamed from: b */
        public Uri f126031b;

        /* renamed from: c */
        public String f126032c;

        /* renamed from: d */
        public String f126033d;

        /* renamed from: a */
        public abstract LiveData<T> mo132640a();

        /* renamed from: b */
        public a<T> m132641b(String str) {
            this.f126032c = str;
            return this;
        }

        /* renamed from: c */
        public a<T> m132642c(String str) {
            this.f126033d = str;
            return this;
        }

        public a(@NonNull Context context, @NonNull Uri uri) {
            this.f126030a = context.getApplicationContext();
            this.f126031b = uri;
        }
    }

    /* renamed from: a */
    public static C32643f m132639a(@NonNull Context context, @NonNull Uri uri) {
        return new C32643f(context, uri);
    }
}
