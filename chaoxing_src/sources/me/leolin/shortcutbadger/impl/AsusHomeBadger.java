package me.leolin.shortcutbadger.impl;

import android.annotation.TargetApi;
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
public class AsusHomeBadger implements InterfaceC40480a {

    /* renamed from: c */
    public static final String f139233c = "android.intent.action.BADGE_COUNT_UPDATE";

    /* renamed from: d */
    public static final String f139234d = "badge_count";

    /* renamed from: e */
    public static final String f139235e = "badge_count_package_name";

    /* renamed from: f */
    public static final String f139236f = "badge_count_class_name";

    /* renamed from: g */
    public static final String f139237g = "content://com.android.badge/";

    /* renamed from: h */
    public static final String f139238h = "badge_count";

    /* renamed from: i */
    public static final String f139239i = "package_name";

    /* renamed from: j */
    public static final String f139240j = "activity_name";

    /* renamed from: k */
    public static final String f139241k = "com.android.badge";

    /* renamed from: l */
    public static final String f139242l = "com.sonyericsson.home.action.UPDATE_BADGE";

    /* renamed from: m */
    public static final String f139243m = "com.sonyericsson.home.intent.extra.badge.PACKAGE_NAME";

    /* renamed from: n */
    public static final String f139244n = "com.sonyericsson.home.intent.extra.badge.ACTIVITY_NAME";

    /* renamed from: o */
    public static final String f139245o = "com.sonyericsson.home.intent.extra.badge.MESSAGE";

    /* renamed from: p */
    public static final String f139246p = "com.sonyericsson.home.intent.extra.badge.SHOW_MESSAGE";

    /* renamed from: a */
    public final Uri f139247a = Uri.parse(f139237g);

    /* renamed from: b */
    public AsyncQueryHandler f139248b;

    @Override // u70.InterfaceC40480a
    /* renamed from: a */
    public List<String> mo155257a() {
        return Arrays.asList("com.asus.launcher");
    }

    /* renamed from: d */
    public final ContentValues m155260d(int i11, ComponentName componentName) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("badge_count", Integer.valueOf(i11));
        contentValues.put("package_name", componentName.getPackageName());
        contentValues.put("activity_name", componentName.getClassName());
        return contentValues;
    }

    /* renamed from: e */
    public final void m155261e(Context context, ComponentName componentName, int i11) {
        Intent intent = new Intent("com.sonyericsson.home.action.UPDATE_BADGE");
        intent.putExtra("com.sonyericsson.home.intent.extra.badge.PACKAGE_NAME", componentName.getPackageName());
        intent.putExtra("com.sonyericsson.home.intent.extra.badge.ACTIVITY_NAME", componentName.getClassName());
        intent.putExtra("com.sonyericsson.home.intent.extra.badge.MESSAGE", String.valueOf(i11));
        intent.putExtra("com.sonyericsson.home.intent.extra.badge.SHOW_MESSAGE", i11 > 0);
        context.sendBroadcast(intent);
    }

    @TargetApi(11)
    /* renamed from: f */
    public final void m155262f(Context context, ComponentName componentName, int i11) {
        if (i11 < 0) {
            return;
        }
        ContentValues contentValuesM155260d = m155260d(i11, componentName);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            m155264h(context, contentValuesM155260d);
            return;
        }
        if (this.f139248b == null) {
            this.f139248b = new AsyncQueryHandler(context.getApplicationContext().getContentResolver()) { // from class: me.leolin.shortcutbadger.impl.AsusHomeBadger.1
            };
        }
        m155263g(contentValuesM155260d);
    }

    /* renamed from: g */
    public final void m155263g(ContentValues contentValues) {
        this.f139248b.startInsert(0, null, this.f139247a, contentValues);
    }

    /* renamed from: c */
    public static boolean m155259c(Context context) {
        if (context.getPackageManager().resolveContentProvider(f139241k, 0) == null) {
            return false;
        }
        return true;
    }

    @Override // u70.InterfaceC40480a
    /* renamed from: b */
    public void mo155258b(Context context, ComponentName componentName, int i11) throws ShortcutBadgeException {
        m155261e(context, componentName, i11);
    }

    /* renamed from: h */
    public final void m155264h(Context context, ContentValues contentValues) {
        context.getApplicationContext().getContentResolver().insert(this.f139247a, contentValues);
    }
}
