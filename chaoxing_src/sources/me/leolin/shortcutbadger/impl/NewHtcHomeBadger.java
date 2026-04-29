package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.Collections;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;
import u70.InterfaceC40480a;
import v70.C40694a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class NewHtcHomeBadger implements InterfaceC40480a {

    /* renamed from: a */
    public static final String f139263a = "com.htc.launcher.action.UPDATE_SHORTCUT";

    /* renamed from: b */
    public static final String f139264b = "com.htc.launcher.action.SET_NOTIFICATION";

    /* renamed from: c */
    public static final String f139265c = "packagename";

    /* renamed from: d */
    public static final String f139266d = "count";

    /* renamed from: e */
    public static final String f139267e = "com.htc.launcher.extra.COMPONENT";

    /* renamed from: f */
    public static final String f139268f = "com.htc.launcher.extra.COUNT";

    @Override // u70.InterfaceC40480a
    /* renamed from: a */
    public List<String> mo155257a() {
        return Collections.singletonList("com.htc.launcher");
    }

    @Override // u70.InterfaceC40480a
    /* renamed from: b */
    public void mo155258b(Context context, ComponentName componentName, int i11) throws ShortcutBadgeException {
        boolean z11;
        Intent intent = new Intent(f139264b);
        intent.putExtra(f139267e, componentName.flattenToShortString());
        intent.putExtra(f139268f, i11);
        Intent intent2 = new Intent(f139263a);
        intent2.putExtra(f139265c, componentName.getPackageName());
        intent2.putExtra("count", i11);
        boolean z12 = false;
        try {
            C40694a.m165535c(context, intent);
            z11 = true;
        } catch (ShortcutBadgeException unused) {
            z11 = false;
        }
        try {
            C40694a.m165535c(context, intent2);
            z12 = true;
        } catch (ShortcutBadgeException unused2) {
        }
        if (z11 || z12) {
            return;
        }
        throw new ShortcutBadgeException("unable to resolve intent: " + intent2.toString());
    }
}
