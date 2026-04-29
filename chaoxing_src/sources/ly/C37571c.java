package ly;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ly.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C37571c {
    @Deprecated
    /* renamed from: a */
    public static Intent m154494a(Intent intent) {
        Intent intent2 = new Intent();
        String action = intent.getAction();
        if (action.equals("android.intent.action.SEND_MULTIPLE")) {
            intent2.putParcelableArrayListExtra("uris", (ArrayList) intent.getExtras().get("android.intent.extra.STREAM"));
            return intent2;
        }
        if (action.equals("android.intent.action.SEND")) {
            intent2.setData((Uri) intent.getExtras().get("android.intent.extra.STREAM"));
        }
        return intent2;
    }

    /* renamed from: b */
    public static Intent m154495b(Intent intent) {
        Intent intent2 = new Intent();
        String action = intent.getAction();
        if (action.equals("android.intent.action.SEND_MULTIPLE")) {
            intent2.putParcelableArrayListExtra("uris", (ArrayList) intent.getExtras().get("android.intent.extra.STREAM"));
            return intent2;
        }
        if (action.equals("android.intent.action.SEND")) {
            intent2.setData((Uri) intent.getExtras().get("android.intent.extra.STREAM"));
        }
        return intent2;
    }
}
