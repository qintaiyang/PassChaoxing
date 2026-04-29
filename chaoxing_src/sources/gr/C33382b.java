package gr;

import android.net.Uri;
import android.os.Environment;
import com.chaoxing.reader.CReader;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gr.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33382b {
    /* renamed from: a */
    public static Uri m135256a() {
        return Uri.parse(CommonUtility.PREFIX_URI + m135261f() + "/books");
    }

    /* renamed from: b */
    public static Uri m135257b() {
        return Uri.parse(CommonUtility.PREFIX_URI + m135261f() + "/book/");
    }

    /* renamed from: c */
    public static Uri m135258c() {
        return Uri.parse(CommonUtility.PREFIX_URI + m135261f() + "/shelf/simple/book/");
    }

    /* renamed from: f */
    public static String m135261f() {
        return m135260e() + ".dao";
    }

    /* renamed from: g */
    public static Uri m135262g() {
        return Uri.parse(CommonUtility.PREFIX_URI + m135261f() + "/recents");
    }

    /* renamed from: d */
    public static File m135259d() {
        File fileM163797a = CReader.get().getCallback().getCReaderConfig().m163797a();
        if (fileM163797a == null) {
            return new File(Environment.getExternalStorageDirectory(), "chaoxing/chaoxingmobile");
        }
        return fileM163797a;
    }

    /* renamed from: e */
    public static String m135260e() {
        return CReader.get().getCallback().getCReaderConfig().m163798b();
    }

    /* renamed from: h */
    public static int m135263h() {
        return CReader.get().getCallback().getCReaderConfig().m163800d();
    }

    /* renamed from: i */
    public static String m135264i() {
        return CReader.get().getCallback().getCReaderConfig().m163799c();
    }
}
