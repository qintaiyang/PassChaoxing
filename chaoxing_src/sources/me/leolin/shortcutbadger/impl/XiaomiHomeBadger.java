package me.leolin.shortcutbadger.impl;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;
import org.android.agoo.xiaomi.MiPushRegistar;
import u70.InterfaceC40480a;
import v70.C40694a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class XiaomiHomeBadger implements InterfaceC40480a {

    /* renamed from: b */
    public static final String f139294b = "android.intent.action.APPLICATION_MESSAGE_UPDATE";

    /* renamed from: c */
    public static final String f139295c = "android.intent.extra.update_application_component_name";

    /* renamed from: d */
    public static final String f139296d = "android.intent.extra.update_application_message_text";

    /* renamed from: a */
    public ResolveInfo f139297a;

    @Override // u70.InterfaceC40480a
    /* renamed from: a */
    public List<String> mo155257a() {
        return Arrays.asList("com.miui.miuilite", "com.miui.home", "com.miui.miuihome", "com.miui.miuihome2", "com.miui.mihome", "com.miui.mihome2", "com.i.miui.launcher");
    }

    @Override // u70.InterfaceC40480a
    /* renamed from: b */
    public void mo155258b(Context context, ComponentName componentName, int i11) throws IllegalAccessException, ShortcutBadgeException, NoSuchFieldException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object objValueOf;
        try {
            Object objNewInstance = Class.forName("android.app.MiuiNotification").newInstance();
            Field declaredField = objNewInstance.getClass().getDeclaredField("messageCount");
            declaredField.setAccessible(true);
            if (i11 == 0) {
                objValueOf = "";
            } else {
                try {
                    objValueOf = Integer.valueOf(i11);
                } catch (Exception unused) {
                    declaredField.set(objNewInstance, Integer.valueOf(i11));
                }
            }
            declaredField.set(objNewInstance, String.valueOf(objValueOf));
        } catch (Exception unused2) {
            Intent intent = new Intent(f139294b);
            intent.putExtra(f139295c, componentName.getPackageName() + "/" + componentName.getClassName());
            intent.putExtra(f139296d, String.valueOf(i11 != 0 ? Integer.valueOf(i11) : ""));
            try {
                C40694a.m165535c(context, intent);
            } catch (ShortcutBadgeException unused3) {
            }
        }
        if (Build.MANUFACTURER.equalsIgnoreCase(MiPushRegistar.XIAOMI)) {
            m155275c(context, i11);
        }
    }

    @TargetApi(16)
    /* renamed from: c */
    public final void m155275c(Context context, int i11) throws IllegalAccessException, ShortcutBadgeException, IllegalArgumentException, InvocationTargetException {
        if (this.f139297a == null) {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            this.f139297a = context.getPackageManager().resolveActivity(intent, 65536);
        }
        if (this.f139297a != null) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            Notification notificationBuild = new Notification.Builder(context).setContentTitle("").setContentText("").setSmallIcon(this.f139297a.getIconResource()).build();
            try {
                Object obj = notificationBuild.getClass().getDeclaredField("extraNotification").get(notificationBuild);
                obj.getClass().getDeclaredMethod("setMessageCount", Integer.TYPE).invoke(obj, Integer.valueOf(i11));
                notificationManager.notify(0, notificationBuild);
            } catch (Exception e11) {
                throw new ShortcutBadgeException("not able to set badge", e11);
            }
        }
    }
}
