package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;
import u70.InterfaceC40480a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class YandexLauncherBadger implements InterfaceC40480a {

    /* renamed from: a */
    public static final String f139298a = "com.yandex.launcher";

    /* renamed from: b */
    public static final String f139299b = "com.yandex.launcher.badges_external";

    /* renamed from: c */
    public static final Uri f139300c = Uri.parse("content://com.yandex.launcher.badges_external");

    /* renamed from: d */
    public static final String f139301d = "setBadgeNumber";

    /* renamed from: e */
    public static final String f139302e = "class";

    /* renamed from: f */
    public static final String f139303f = "package";

    /* renamed from: g */
    public static final String f139304g = "badges_count";

    @Override // u70.InterfaceC40480a
    /* renamed from: a */
    public List<String> mo155257a() {
        return Collections.singletonList(f139298a);
    }

    @Override // u70.InterfaceC40480a
    /* renamed from: b */
    public void mo155258b(Context context, ComponentName componentName, int i11) throws ShortcutBadgeException {
        Bundle bundle = new Bundle();
        bundle.putString("class", componentName.getClassName());
        bundle.putString("package", componentName.getPackageName());
        bundle.putString(f139304g, String.valueOf(i11));
        context.getContentResolver().call(f139300c, f139301d, (String) null, bundle);
    }

    /* renamed from: c */
    public static boolean m155276c(Context context) {
        try {
            context.getContentResolver().call(f139300c, "", (String) null, (Bundle) null);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }
}
