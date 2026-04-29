package me.leolin.shortcutbadger.impl;

import android.content.AsyncQueryHandler;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Looper;
import java.util.Arrays;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;
import u70.InterfaceC40480a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SonyHomeBadger implements InterfaceC40480a {

    /* renamed from: c */
    public static final String f139282c = "com.sonyericsson.home.action.UPDATE_BADGE";

    /* renamed from: d */
    public static final String f139283d = "com.sonyericsson.home.intent.extra.badge.PACKAGE_NAME";

    /* renamed from: e */
    public static final String f139284e = "com.sonyericsson.home.intent.extra.badge.ACTIVITY_NAME";

    /* renamed from: f */
    public static final String f139285f = "com.sonyericsson.home.intent.extra.badge.MESSAGE";

    /* renamed from: g */
    public static final String f139286g = "com.sonyericsson.home.intent.extra.badge.SHOW_MESSAGE";

    /* renamed from: h */
    public static final String f139287h = "content://com.sonymobile.home.resourceprovider/badge";

    /* renamed from: i */
    public static final String f139288i = "badge_count";

    /* renamed from: j */
    public static final String f139289j = "package_name";

    /* renamed from: k */
    public static final String f139290k = "activity_name";

    /* renamed from: l */
    public static final String f139291l = "com.sonymobile.home.resourceprovider";

    /* renamed from: a */
    public final Uri f139292a = Uri.parse(f139287h);

    /* renamed from: b */
    public AsyncQueryHandler f139293b;

    /* renamed from: c */
    private ContentValues m155269c(int i11, ComponentName componentName) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("badge_count", Integer.valueOf(i11));
        contentValues.put("package_name", componentName.getPackageName());
        contentValues.put("activity_name", componentName.getClassName());
        return contentValues;
    }

    /* renamed from: d */
    private static void m155270d(Context context, ComponentName componentName, int i11) {
        Intent intent = new Intent("com.sonyericsson.home.action.UPDATE_BADGE");
        intent.putExtra("com.sonyericsson.home.intent.extra.badge.PACKAGE_NAME", componentName.getPackageName());
        intent.putExtra("com.sonyericsson.home.intent.extra.badge.ACTIVITY_NAME", componentName.getClassName());
        intent.putExtra("com.sonyericsson.home.intent.extra.badge.MESSAGE", String.valueOf(i11));
        intent.putExtra("com.sonyericsson.home.intent.extra.badge.SHOW_MESSAGE", i11 > 0);
        context.sendBroadcast(intent);
    }

    /* renamed from: e */
    private void m155271e(Context context, ComponentName componentName, int i11) {
        if (i11 < 0) {
            return;
        }
        ContentValues contentValuesM155269c = m155269c(i11, componentName);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            m155273g(context, contentValuesM155269c);
            return;
        }
        if (this.f139293b == null) {
            this.f139293b = new AsyncQueryHandler(context.getApplicationContext().getContentResolver()) { // from class: me.leolin.shortcutbadger.impl.SonyHomeBadger.1
            };
        }
        m155272f(contentValuesM155269c);
    }

    /* renamed from: f */
    private void m155272f(ContentValues contentValues) {
        this.f139293b.startInsert(0, null, this.f139292a, contentValues);
    }

    @Override // u70.InterfaceC40480a
    /* renamed from: a */
    public List<String> mo155257a() {
        return Arrays.asList("com.sonyericsson.home", "com.sonymobile.home");
    }

    /* renamed from: g */
    private void m155273g(Context context, ContentValues contentValues) {
        context.getApplicationContext().getContentResolver().insert(this.f139292a, contentValues);
    }

    /* renamed from: h */
    public static boolean m155274h(Context context) {
        if (context.getPackageManager().resolveContentProvider(f139291l, 0) == null) {
            return false;
        }
        return true;
    }

    @Override // u70.InterfaceC40480a
    /* renamed from: b */
    public void mo155258b(Context context, ComponentName componentName, int i11) throws ShortcutBadgeException {
        if (m155274h(context)) {
            m155271e(context, componentName, i11);
        } else {
            m155270d(context, componentName, i11);
        }
    }
}
