package cn.fly.tools.utils;

import cn.fly.FlySDK;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2870m;
import cn.fly.commons.C2883z;
import java.io.File;
import java.util.ArrayList;

/* renamed from: cn.fly.tools.utils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3001b {

    /* renamed from: a */
    private static final String f4391a = C2870m.m3590a("003Tjefmhh");

    /* renamed from: b */
    private static final String f4392b = C2870m.m3590a("005=ieffffgn5l");

    /* renamed from: c */
    private static final String f4393c = C2870m.m3590a("0092ghfffffj?eOfhhkfjjh");

    /* renamed from: d */
    private static final String f4394d = C2870m.m3590a("0130fhfmhhfj;eNfmfhfhfmJg4hkfjjh");

    /* renamed from: a */
    public static synchronized boolean m4941a() {
        try {
            File file = new File(new File(FlySDK.getContext().getFilesDir(), f4391a), f4394d);
            if (!file.exists() || file.length() <= 0) {
                return false;
            }
            File file2 = new File(FlySDK.getContext().getFilesDir(), f4392b);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            FileUtils.copyFile(file, new File(file2, f4393c));
            C2806ae.m3141b().m3155a((ArrayList<String>) null);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public static synchronized boolean m4942b() {
        File file = new File(new File(FlySDK.getContext().getFilesDir(), C2870m.m3590a("007Ijefmhhin.h]flhk")), C2870m.m3590a("008Dfhfmhhfjfe=j4fjjh"));
        if (!file.exists() || file.length() <= 56320) {
            return false;
        }
        C2883z.m3695a().m3699a(1);
        return true;
    }
}
