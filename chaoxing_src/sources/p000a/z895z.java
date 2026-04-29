package p000a;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.iflytek.msc.MSC;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class z895z {

    /* renamed from: a */
    private static final String f3a;

    /* renamed from: b */
    private static final String f4b;

    /* renamed from: c */
    private static HashMap<String, Drawable> f5c;

    /* renamed from: d */
    private static HashMap<String, Drawable> f6d;

    /* renamed from: e */
    public static int f7e;

    /* renamed from: f */
    public static int f8f;

    /* renamed from: g */
    public static int f9g;

    /* renamed from: h */
    public static int f10h;

    /* renamed from: a */
    public static int[] m11a() {
        return new int[]{-1579033, -9933198};
    }

    /* renamed from: b */
    public static int[] m13b() {
        return new int[]{20, 16};
    }

    /* renamed from: a */
    public static View m10a(Context context, String str, ViewGroup viewGroup) throws Exception {
        return ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(context.getAssets().openXmlResourceParser(f4b + str + ".xml"), viewGroup);
    }

    /* renamed from: b */
    public static synchronized Drawable m12b(Context context, String str) throws Exception {
        Drawable drawableM9a;
        drawableM9a = f5c.get(str);
        if (drawableM9a == null) {
            drawableM9a = m9a(context, str);
            f5c.put(str, drawableM9a);
        }
        return drawableM9a;
    }

    static {
        String str;
        if (MSC.isIflyVersion()) {
            str = "iflytek/";
        } else {
            str = "cmcc/";
        }
        f3a = str;
        f4b = "assets/" + str;
        f5c = new HashMap<>();
        f6d = new HashMap<>();
        f7e = 3;
        f8f = 4;
        f9g = 7;
        f10h = 8;
    }

    /* renamed from: c */
    private static InputStream m14c(Context context, String str) throws IOException {
        return context.getAssets().open(str);
    }

    /* renamed from: a */
    private static Drawable m9a(Context context, String str) throws Exception {
        Drawable drawableCreateFromResourceStream;
        InputStream inputStreamM14c = m14c(context, f3a + str + ".png");
        TypedValue typedValue = new TypedValue();
        typedValue.density = 240;
        if (Build.VERSION.SDK_INT > f7e) {
            drawableCreateFromResourceStream = z235z.m2a(context.getResources(), typedValue, inputStreamM14c, str, (BitmapFactory.Options) null);
        } else {
            drawableCreateFromResourceStream = Drawable.createFromResourceStream(context.getResources(), typedValue, inputStreamM14c, str);
        }
        if (inputStreamM14c != null) {
            inputStreamM14c.close();
        }
        return drawableCreateFromResourceStream;
    }
}
