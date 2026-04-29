package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;
import u70.InterfaceC40480a;
import v70.C40694a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DefaultBadger implements InterfaceC40480a {

    /* renamed from: a */
    public static final String f139249a = "android.intent.action.BADGE_COUNT_UPDATE";

    /* renamed from: b */
    public static final String f139250b = "badge_count";

    /* renamed from: c */
    public static final String f139251c = "badge_count_package_name";

    /* renamed from: d */
    public static final String f139252d = "badge_count_class_name";

    @Override // u70.InterfaceC40480a
    /* renamed from: a */
    public List<String> mo155257a() {
        return Arrays.asList("fr.neamar.kiss", "com.quaap.launchtime", "com.quaap.launchtime_official");
    }

    @Override // u70.InterfaceC40480a
    /* renamed from: b */
    public void mo155258b(Context context, ComponentName componentName, int i11) throws ShortcutBadgeException {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i11);
        intent.putExtra("badge_count_package_name", componentName.getPackageName());
        intent.putExtra("badge_count_class_name", componentName.getClassName());
        C40694a.m165534b(context, intent);
    }

    /* renamed from: c */
    public boolean m155265c(Context context) {
        if (C40694a.m165533a(context, new Intent("android.intent.action.BADGE_COUNT_UPDATE")).size() <= 0) {
            return Build.VERSION.SDK_INT >= 26 && C40694a.m165533a(context, new Intent(IntentConstants.f139258b)).size() > 0;
        }
        return true;
    }
}
