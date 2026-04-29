package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.Arrays;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;
import u70.InterfaceC40480a;
import v70.C40694a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class AdwHomeBadger implements InterfaceC40480a {

    /* renamed from: a */
    public static final String f139225a = "org.adw.launcher.counter.SEND";

    /* renamed from: b */
    public static final String f139226b = "PNAME";

    /* renamed from: c */
    public static final String f139227c = "CNAME";

    /* renamed from: d */
    public static final String f139228d = "COUNT";

    @Override // u70.InterfaceC40480a
    /* renamed from: a */
    public List<String> mo155257a() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }

    @Override // u70.InterfaceC40480a
    /* renamed from: b */
    public void mo155258b(Context context, ComponentName componentName, int i11) throws ShortcutBadgeException {
        Intent intent = new Intent(f139225a);
        intent.putExtra(f139226b, componentName.getPackageName());
        intent.putExtra(f139227c, componentName.getClassName());
        intent.putExtra(f139228d, i11);
        C40694a.m165535c(context, intent);
    }
}
