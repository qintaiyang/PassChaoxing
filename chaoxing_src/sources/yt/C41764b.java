package yt;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.android.widget.C6518a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yt.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41764b {

    /* renamed from: a */
    public static final String f151469a = "GSYVideoPlayer";

    /* renamed from: b */
    public static boolean f151470b;

    /* renamed from: b */
    public static void m168897b() {
        f151470b = false;
    }

    /* renamed from: c */
    public static void m168898c() {
        f151470b = true;
    }

    /* renamed from: a */
    public static void m168896a(Activity activity, String log) {
        if (!f151470b || TextUtils.isEmpty(log)) {
            return;
        }
        C6518a.m23606k(activity, log).m23623s();
    }

    /* renamed from: d */
    public static boolean m168899d() {
        return f151470b;
    }

    /* renamed from: e */
    public static void m168900e(String log) {
        if (!f151470b || TextUtils.isEmpty(log)) {
            return;
        }
        Log.e(f151469a, log);
    }

    /* renamed from: f */
    public static void m168901f(String log, Exception e11) {
        if (f151470b) {
            if (!TextUtils.isEmpty(log)) {
                Log.e(f151469a, log);
            }
            e11.printStackTrace();
        }
    }

    /* renamed from: g */
    public static void m168902g(String Tag, String log) {
        if (!f151470b || TextUtils.isEmpty(log)) {
            return;
        }
        Log.e(Tag, log);
    }

    /* renamed from: h */
    public static void m168903h(String log) {
        m168904i(f151469a, log);
    }

    /* renamed from: i */
    public static void m168904i(String tag, String log) {
        if (!f151470b || log == null || TextUtils.isEmpty(log)) {
            return;
        }
        Log.i(tag, log);
    }

    /* renamed from: j */
    public static void m168905j(String log) {
        m168906k(f151469a, log);
    }

    /* renamed from: k */
    public static void m168906k(String tag, String log) {
        if (!f151470b || log == null || TextUtils.isEmpty(log)) {
            return;
        }
        Log.w(tag, log);
    }
}
