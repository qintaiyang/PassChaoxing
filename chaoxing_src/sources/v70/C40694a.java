package v70;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.util.Collections;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;
import me.leolin.shortcutbadger.impl.IntentConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C40694a {
    /* renamed from: b */
    public static void m165534b(Context context, Intent intent) throws ShortcutBadgeException {
        if (Build.VERSION.SDK_INT >= 26) {
            Intent intent2 = new Intent(intent);
            intent2.setAction(IntentConstants.f139258b);
            try {
                m165535c(context, intent2);
                return;
            } catch (ShortcutBadgeException unused) {
            }
        }
        m165535c(context, intent);
    }

    /* renamed from: a */
    public static List<ResolveInfo> m165533a(Context context, Intent intent) {
        List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null) {
            return listQueryBroadcastReceivers;
        }
        return Collections.EMPTY_LIST;
    }

    /* renamed from: c */
    public static void m165535c(Context context, Intent intent) throws ShortcutBadgeException {
        List<ResolveInfo> listM165533a = m165533a(context, intent);
        if (listM165533a.size() != 0) {
            for (ResolveInfo resolveInfo : listM165533a) {
                Intent intent2 = new Intent(intent);
                if (resolveInfo != null) {
                    intent2.setPackage(resolveInfo.resolvePackageName);
                    context.sendBroadcast(intent2);
                }
            }
            return;
        }
        throw new ShortcutBadgeException("unable to resolve intent: " + intent.toString());
    }
}
