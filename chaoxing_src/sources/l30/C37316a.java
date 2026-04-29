package l30;

import android.content.Context;
import com.chaoxing.mobile.C19747o;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l30.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C37316a {

    /* renamed from: a */
    public static final String f137891a = "yyyyMMddHHmmss";

    /* renamed from: a */
    public static void m153564a(Context context, String str) throws IOException {
        File file = new File(C39258a.m159706h(context).getDirectory().getAbsolutePath() + str);
        File file2 = new File(C39258a.m159706h(context).getDirectory().getAbsolutePath() + str + "/crop");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(file, ".nomedia");
        if (file3.exists()) {
            return;
        }
        try {
            file3.createNewFile();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public static File m153565b(Context context, String str) {
        String str2 = new SimpleDateFormat(f137891a, Locale.CHINA).format(new Date());
        File file = new File(C39258a.m159706h(context).getDirectory(), str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2 + C19747o.f72588d);
    }
}
