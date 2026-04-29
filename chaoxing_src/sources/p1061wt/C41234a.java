package p1061wt;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.videoplayer.subtitles.format.FatalParsingException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p1098xt.C41474b;
import p1098xt.C41475c;
import p1098xt.C41476d;
import p1098xt.C41477e;
import p1098xt.C41478f;
import p1098xt.C41483k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wt.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41234a {

    /* renamed from: a */
    public static String f149721a = "srt";

    /* renamed from: b */
    public static String f149722b = "ass";

    /* renamed from: c */
    public static String f149723c = "scc";

    /* renamed from: d */
    public static String f149724d = "stl";

    /* renamed from: e */
    public static String f149725e = "ttml";

    /* renamed from: b */
    public static C41483k m166746b(InputStream inputStream, String fileName) throws Throwable {
        String strSubstring = fileName.substring(fileName.lastIndexOf(C3734b.f7400h) + 1, fileName.length());
        try {
            if (TextUtils.equals(f149721a, strSubstring)) {
                C41483k c41483kMo167865a = new C41476d().mo167865a(fileName, inputStream);
                inputStream.close();
                return c41483kMo167865a;
            }
            if (TextUtils.equals(f149722b, strSubstring)) {
                C41483k c41483kMo167865a2 = new C41474b().mo167865a(fileName, inputStream);
                inputStream.close();
                return c41483kMo167865a2;
            }
            if (TextUtils.equals(f149723c, strSubstring)) {
                C41483k c41483kMo167865a3 = new C41475c().mo167865a(fileName, inputStream);
                inputStream.close();
                return c41483kMo167865a3;
            }
            if (TextUtils.equals(f149724d, strSubstring)) {
                C41483k c41483kMo167865a4 = new C41477e().mo167865a(fileName, inputStream);
                inputStream.close();
                return c41483kMo167865a4;
            }
            if (TextUtils.equals(f149725e, strSubstring)) {
                C41483k c41483kMo167865a5 = new C41478f().mo167865a(fileName, inputStream);
                inputStream.close();
                return c41483kMo167865a5;
            }
            C41483k c41483kMo167865a6 = new C41476d().mo167865a(fileName, inputStream);
            inputStream.close();
            return c41483kMo167865a6;
        } catch (FatalParsingException e11) {
            e11.printStackTrace();
            return null;
        } catch (FileNotFoundException e12) {
            e12.printStackTrace();
            return null;
        } catch (IOException e13) {
            e13.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static C41483k m166747c(String filePath) {
        File file = new File(filePath);
        String name = file.getName();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            if (file.exists()) {
                return m166746b(fileInputStream, name);
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static C41483k m166745a(Context context, String fileName) {
        AssetManager assets = context.getAssets();
        try {
            if (fileName.length() > 9) {
                fileName = fileName.substring(9);
            }
            return m166746b(assets.open(fileName), fileName);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
