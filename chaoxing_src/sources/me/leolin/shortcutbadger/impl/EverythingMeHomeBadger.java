package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;
import u70.InterfaceC40480a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class EverythingMeHomeBadger implements InterfaceC40480a {

    /* renamed from: a */
    public static final String f139253a = "content://me.everything.badger/apps";

    /* renamed from: b */
    public static final String f139254b = "package_name";

    /* renamed from: c */
    public static final String f139255c = "activity_name";

    /* renamed from: d */
    public static final String f139256d = "count";

    @Override // u70.InterfaceC40480a
    /* renamed from: a */
    public List<String> mo155257a() {
        return Arrays.asList("me.everything.launcher");
    }

    @Override // u70.InterfaceC40480a
    /* renamed from: b */
    public void mo155258b(Context context, ComponentName componentName, int i11) throws ShortcutBadgeException {
        ContentValues contentValues = new ContentValues();
        contentValues.put("package_name", componentName.getPackageName());
        contentValues.put("activity_name", componentName.getClassName());
        contentValues.put("count", Integer.valueOf(i11));
        context.getContentResolver().insert(Uri.parse(f139253a), contentValues);
    }
}
