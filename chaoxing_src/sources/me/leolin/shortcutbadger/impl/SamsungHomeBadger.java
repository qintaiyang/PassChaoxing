package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;
import u70.InterfaceC40480a;
import v70.C40695b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SamsungHomeBadger implements InterfaceC40480a {

    /* renamed from: b */
    public static final String f139279b = "content://com.sec.badge/apps?notify=true";

    /* renamed from: c */
    public static final String[] f139280c = {"_id", "class"};

    /* renamed from: a */
    public DefaultBadger f139281a = new DefaultBadger();

    @Override // u70.InterfaceC40480a
    /* renamed from: a */
    public List<String> mo155257a() {
        return Arrays.asList("com.sec.android.app.launcher", "com.sec.android.app.twlauncher");
    }

    @Override // u70.InterfaceC40480a
    /* renamed from: b */
    public void mo155258b(Context context, ComponentName componentName, int i11) throws ShortcutBadgeException {
        DefaultBadger defaultBadger = this.f139281a;
        if (defaultBadger != null && defaultBadger.m155265c(context)) {
            this.f139281a.mo155258b(context, componentName, i11);
            return;
        }
        Uri uri = Uri.parse(f139279b);
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, f139280c, "package=?", new String[]{componentName.getPackageName()}, null);
            if (cursorQuery != null) {
                String className = componentName.getClassName();
                boolean z11 = false;
                while (cursorQuery.moveToNext()) {
                    contentResolver.update(uri, m155268c(componentName, i11, false), "_id=?", new String[]{String.valueOf(cursorQuery.getInt(0))});
                    if (className.equals(cursorQuery.getString(cursorQuery.getColumnIndex("class")))) {
                        z11 = true;
                    }
                }
                if (!z11) {
                    contentResolver.insert(uri, m155268c(componentName, i11, true));
                }
            }
            C40695b.m165536a(cursorQuery);
        } catch (Throwable th2) {
            C40695b.m165536a(cursorQuery);
            throw th2;
        }
    }

    /* renamed from: c */
    public final ContentValues m155268c(ComponentName componentName, int i11, boolean z11) {
        ContentValues contentValues = new ContentValues();
        if (z11) {
            contentValues.put("package", componentName.getPackageName());
            contentValues.put("class", componentName.getClassName());
        }
        contentValues.put("badgecount", Integer.valueOf(i11));
        return contentValues;
    }
}
