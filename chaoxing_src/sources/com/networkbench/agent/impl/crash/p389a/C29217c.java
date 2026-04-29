package com.networkbench.agent.impl.crash.p389a;

import android.content.SharedPreferences;
import android.util.Log;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.p408b.C29429a;
import com.networkbench.agent.impl.util.C29705p;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29217c {

    /* renamed from: a */
    public static int f110169a = 5242880;

    /* renamed from: b */
    private static final String f110170b = "nbs_custom_data_store_" + ConfigurationName.processName;

    /* renamed from: c */
    private static final String f110171c = "nbs_custom_data_store_copy" + ConfigurationName.processName;

    /* renamed from: a */
    public static synchronized void m117262a(String str, String str2) {
        try {
            System.currentTimeMillis();
            if (m117272h() < f110169a) {
                SharedPreferences.Editor editorEdit = C29705p.m119822v().m119833K().getSharedPreferences(f110170b, 0).edit();
                editorEdit.putString(str, str2);
                editorEdit.apply();
            }
        } catch (Throwable unused) {
            C29429a.m118448a().m118451a(C29429a.f111160a, 0, true);
        }
    }

    /* renamed from: b */
    public static synchronized void m117266b(String str, String str2) {
        try {
            if (m117273i() < f110169a) {
                SharedPreferences.Editor editorEdit = C29705p.m119822v().m119833K().getSharedPreferences(f110171c, 0).edit();
                editorEdit.putString(str, str2);
                editorEdit.apply();
            }
        } catch (Throwable unused) {
            C29429a.m118448a().m118451a(C29429a.f111160a, 0, true);
            Log.d("NBSAgent", "content==null, BusinessData error!");
        }
    }

    /* renamed from: c */
    public static synchronized int m117267c() {
        return C29705p.m119822v().m119833K().getSharedPreferences(f110170b, 0).getAll().size();
    }

    /* renamed from: d */
    public static synchronized Map<String, ?> m117268d() {
        return C29705p.m119822v().m119833K().getSharedPreferences(f110170b, 0).getAll();
    }

    /* renamed from: e */
    public static synchronized Map<String, ?> m117269e() {
        return C29705p.m119822v().m119833K().getSharedPreferences(f110171c, 0).getAll();
    }

    /* renamed from: f */
    public static synchronized void m117270f() {
        SharedPreferences.Editor editorEdit = C29705p.m119822v().m119833K().getSharedPreferences(f110170b, 0).edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    /* renamed from: g */
    public static synchronized long m117271g() {
        return m117272h() + m117273i();
    }

    /* renamed from: h */
    private static synchronized long m117272h() {
        File file = new File(m117274j());
        if (!file.exists()) {
            return -1L;
        }
        return file.length();
    }

    /* renamed from: i */
    private static synchronized long m117273i() {
        File file = new File(m117275k());
        if (!file.exists()) {
            return -1L;
        }
        return file.length();
    }

    /* renamed from: j */
    private static synchronized String m117274j() {
        return "/data/data/" + C29705p.m119822v().m119833K().getPackageName() + "/shared_prefs/" + f110170b + ".xml";
    }

    /* renamed from: k */
    private static synchronized String m117275k() {
        return "/data/data/" + C29705p.m119822v().m119833K().getPackageName() + "/shared_prefs/" + f110171c + ".xml";
    }

    /* renamed from: a */
    public static synchronized void m117261a() {
        SharedPreferences.Editor editorEdit = C29705p.m119822v().m119833K().getSharedPreferences(f110171c, 0).edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    /* renamed from: b */
    public static synchronized int m117265b() {
        return C29705p.m119822v().m119833K().getSharedPreferences(f110171c, 0).getAll().size();
    }

    /* renamed from: a */
    public static synchronized void m117264a(Queue<C29218d> queue) {
        SharedPreferences.Editor editorEdit = C29705p.m119822v().m119833K().getSharedPreferences(f110170b, 0).edit();
        Iterator<C29218d> it = queue.iterator();
        while (it.hasNext()) {
            editorEdit.remove(it.next().m117280d());
            editorEdit.apply();
        }
    }

    /* renamed from: a */
    public static synchronized void m117263a(List<String> list) {
        SharedPreferences.Editor editorEdit = C29705p.m119822v().m119833K().getSharedPreferences(f110170b, 0).edit();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            editorEdit.remove(it.next());
            editorEdit.apply();
        }
    }
}
