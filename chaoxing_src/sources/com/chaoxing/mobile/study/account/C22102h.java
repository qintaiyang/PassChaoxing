package com.chaoxing.mobile.study.account;

import android.net.Uri;
import com.chaoxing.mobile.activity.JumpActivity;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33966l;
import java.util.Map;
import p624he.C33630f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.account.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22102h {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.h$a */
    public class a implements InterfaceC33966l<Map<String, String>> {

        /* renamed from: a */
        public final /* synthetic */ Uri f81554a;

        public a(final Uri val$uri) {
            this.f81554a = val$uri;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, String> run() throws Throwable {
            String strM88048b = C22102h.m88048b(this.f81554a);
            if (C33960f.m137137m(strM88048b)) {
                return C33630f.m135969a(strM88048b);
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.h$b */
    public class b implements InterfaceC33966l<String> {

        /* renamed from: a */
        public final /* synthetic */ Uri f81555a;

        public b(final Uri val$uri) {
            this.f81555a = val$uri;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String run() throws Throwable {
            Uri uri = this.f81555a;
            if (uri == null) {
                return null;
            }
            String scheme = uri.getScheme();
            String string = this.f81555a.toString();
            if (!C33960f.m137137m(scheme)) {
                return null;
            }
            scheme.getClass();
            if (scheme.equals(JumpActivity.f26868c) && string.startsWith("cxstudy://cxstudy/login?")) {
                return string.substring(24);
            }
            return null;
        }
    }

    /* renamed from: b */
    public static String m88048b(final Uri uri) {
        return (String) C33968n.m137220a(null, new b(uri));
    }

    /* renamed from: c */
    public static Map<String, String> m88049c(final Uri uri) {
        return (Map) C33968n.m137220a(null, new a(uri));
    }

    /* renamed from: a */
    public static boolean m88047a(final Uri uri) {
        if (m88048b(uri) != null) {
            return true;
        }
        return false;
    }
}
