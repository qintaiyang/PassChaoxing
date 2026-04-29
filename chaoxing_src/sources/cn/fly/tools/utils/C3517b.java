package cn.fly.tools.utils;

import cn.fly.FlySDK;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3386m;
import cn.fly.commons.C3399z;
import java.io.File;
import java.util.ArrayList;

/* renamed from: cn.fly.tools.utils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3517b {

    /* renamed from: a */
    private static final String f6098a = C3386m.m6881a("003Tjefmhh");

    /* renamed from: b */
    private static final String f6099b = C3386m.m6881a("005=ieffffgn5l");

    /* renamed from: c */
    private static final String f6100c = C3386m.m6881a("0092ghfffffj?eOfhhkfjjh");

    /* renamed from: d */
    private static final String f6101d = C3386m.m6881a("0130fhfmhhfj;eNfmfhfhfmJg4hkfjjh");

    /* renamed from: a */
    public static synchronized boolean m8232a() {
        try {
            File file = new File(new File(FlySDK.getContext().getFilesDir(), f6098a), f6101d);
            if (!file.exists() || file.length() <= 0) {
                return false;
            }
            File file2 = new File(FlySDK.getContext().getFilesDir(), f6099b);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            FileUtils.copyFile(file, new File(file2, f6100c));
            C3322ae.m6432b().m6446a((ArrayList<String>) null);
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public static synchronized boolean m8233b() {
        File file = new File(new File(FlySDK.getContext().getFilesDir(), C3386m.m6881a("007Ijefmhhin.h]flhk")), C3386m.m6881a("008Dfhfmhhfjfe=j4fjjh"));
        if (!file.exists() || file.length() <= 56320) {
            return false;
        }
        C3399z.m6986a().m6990a(1);
        return true;
    }
}
