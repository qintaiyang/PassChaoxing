package me.leolin.shortcutbadger.impl;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;
import u70.InterfaceC40480a;
import v70.C40694a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class OPPOHomeBader implements InterfaceC40480a {

    /* renamed from: b */
    public static final String f139272b = "content://com.android.badge/badge";

    /* renamed from: c */
    public static final String f139273c = "com.oppo.unsettledevent";

    /* renamed from: d */
    public static final String f139274d = "pakeageName";

    /* renamed from: e */
    public static final String f139275e = "number";

    /* renamed from: f */
    public static final String f139276f = "upgradeNumber";

    /* renamed from: g */
    public static final String f139277g = "app_badge_count";

    /* renamed from: a */
    public int f139278a = -1;

    /* renamed from: c */
    private void m155266c(Context context, ComponentName componentName, int i11) throws ShortcutBadgeException {
        if (i11 == 0) {
            i11 = -1;
        }
        Intent intent = new Intent(f139273c);
        intent.putExtra(f139274d, componentName.getPackageName());
        intent.putExtra(f139275e, i11);
        intent.putExtra(f139276f, i11);
        C40694a.m165535c(context, intent);
    }

    @Override // u70.InterfaceC40480a
    /* renamed from: a */
    public List<String> mo155257a() {
        return Collections.singletonList("com.oppo.launcher");
    }

    @Override // u70.InterfaceC40480a
    /* renamed from: b */
    public void mo155258b(Context context, ComponentName componentName, int i11) throws ShortcutBadgeException {
        if (this.f139278a == i11) {
            return;
        }
        this.f139278a = i11;
        m155267d(context, i11);
    }

    @TargetApi(11)
    /* renamed from: d */
    public final void m155267d(Context context, int i11) throws ShortcutBadgeException {
        Bundle bundle = new Bundle();
        bundle.putInt(f139277g, i11);
        context.getContentResolver().call(Uri.parse(f139272b), "setAppBadgeCount", (String) null, bundle);
    }
}
