package com.chaoxing.mobile.login;

import android.content.Context;
import bw.C3029b;
import com.chaoxing.mobile.C19747o;
import java.io.File;
import tg.C40282a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.login.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16757e extends C40282a {

    /* renamed from: e */
    public static final String f59643e = "user_avatar_";

    /* renamed from: f */
    public static final String f59644f = "user_mini_avatar_";

    /* renamed from: k */
    public static String m64952k(Context context) {
        return C40282a.m163629f(context, C40282a.m163625b(context, "user_avatar_"), "");
    }

    /* renamed from: m */
    public static String m64954m(Context context) {
        return C40282a.m163629f(context, C40282a.m163625b(context, "user_mini_avatar_"), "");
    }

    /* renamed from: n */
    public static void m64955n(Context context, String avatarUrl) {
        C40282a.m163632i(context, C40282a.m163625b(context, "user_avatar_"), avatarUrl);
    }

    /* renamed from: o */
    public static void m64956o(Context context, String miniAvatarUrl) {
        C40282a.m163632i(context, C40282a.m163625b(context, "user_mini_avatar_"), miniAvatarUrl);
    }

    /* renamed from: j */
    public static String m64951j(Context context) {
        File fileM4686e = C3029b.m4691j().m4686e("images");
        if (!fileM4686e.exists()) {
            fileM4686e.mkdirs();
        }
        return new File(fileM4686e, C40282a.m163625b(context, "avatar_") + C19747o.f72588d).toString();
    }

    /* renamed from: l */
    public static String m64953l(Context context) {
        File fileM4686e = C3029b.m4691j().m4686e("images");
        if (!fileM4686e.exists()) {
            fileM4686e.mkdirs();
        }
        return new File(fileM4686e, C40282a.m163625b(context, "avatar_mini_") + C19747o.f72588d).toString();
    }
}
