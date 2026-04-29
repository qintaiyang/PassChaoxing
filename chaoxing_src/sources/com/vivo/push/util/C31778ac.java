package com.vivo.push.util;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.ac */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31778ac implements InterfaceC31786e {

    /* renamed from: a */
    private ContentResolver f121627a;

    @Override // com.vivo.push.util.InterfaceC31786e
    /* renamed from: a */
    public final boolean mo128038a(Context context) {
        if (!C31795n.m128110b()) {
            return false;
        }
        this.f121627a = context.getContentResolver();
        return true;
    }

    @Override // com.vivo.push.util.InterfaceC31786e
    /* renamed from: b */
    public final void mo128039b(String str, String str2) {
        try {
            Settings.System.putString(this.f121627a, str, str2);
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128143b("SettingsCache", "putString error by ".concat(String.valueOf(str)));
        }
    }

    @Override // com.vivo.push.util.InterfaceC31786e
    /* renamed from: a */
    public final String mo128037a(String str, String str2) {
        try {
            return Settings.System.getString(this.f121627a, str);
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128143b("SettingsCache", "getString error by ".concat(String.valueOf(str)));
            return str2;
        }
    }
}
