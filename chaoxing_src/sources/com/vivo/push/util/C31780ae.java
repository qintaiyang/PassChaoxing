package com.vivo.push.util;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.ae */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31780ae implements InterfaceC31786e {

    /* renamed from: a */
    private static String f121629a = "SpCache";

    /* renamed from: b */
    private static String f121630b = "com.vivo.push.cache";

    /* renamed from: c */
    private SharedPreferences f121631c;

    @Override // com.vivo.push.util.InterfaceC31786e
    /* renamed from: a */
    public final boolean mo128038a(Context context) {
        if (this.f121631c != null) {
            return true;
        }
        this.f121631c = context.getSharedPreferences(f121630b, 0);
        return true;
    }

    @Override // com.vivo.push.util.InterfaceC31786e
    /* renamed from: b */
    public final void mo128039b(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f121631c.edit();
        if (editorEdit == null) {
            C31802u.m128143b(f121629a, "putString error by ".concat(String.valueOf(str)));
            return;
        }
        editorEdit.putString(str, str2);
        C31784c.m128076a(editorEdit);
        C31802u.m128151d(f121629a, "putString by ".concat(String.valueOf(str)));
    }

    @Override // com.vivo.push.util.InterfaceC31786e
    /* renamed from: a */
    public final String mo128037a(String str, String str2) {
        String string = this.f121631c.getString(str, str2);
        C31802u.m128151d(f121629a, "getString " + str + " is " + string);
        return string;
    }

    /* renamed from: a */
    public final void m128045a() {
        SharedPreferences.Editor editorEdit = this.f121631c.edit();
        if (editorEdit != null) {
            editorEdit.clear();
            C31784c.m128076a(editorEdit);
        }
        C31802u.m128151d(f121629a, "system cache is cleared");
    }
}
