package me.leolin.shortcutbadger.impl;

import android.annotation.TargetApi;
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
public class ZukHomeBadger implements InterfaceC40480a {

    /* renamed from: a */
    public final Uri f139305a = Uri.parse(OPPOHomeBader.f139272b);

    @Override // u70.InterfaceC40480a
    /* renamed from: a */
    public List<String> mo155257a() {
        return Collections.singletonList("com.zui.launcher");
    }

    @Override // u70.InterfaceC40480a
    @TargetApi(11)
    /* renamed from: b */
    public void mo155258b(Context context, ComponentName componentName, int i11) throws ShortcutBadgeException {
        Bundle bundle = new Bundle();
        bundle.putInt(OPPOHomeBader.f139277g, i11);
        context.getContentResolver().call(this.f139305a, "setAppBadgeCount", (String) null, bundle);
    }
}
