package ht;

import com.chaoxing.android.log.C6335d;
import lt.C37562f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ht.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33689d {

    /* renamed from: a */
    public static final String f128981a = "SearchData";

    /* renamed from: b */
    public synchronized int m136345b(final String url) {
        C37562f c37562f;
        try {
            try {
                c37562f = new C37562f();
                c37562f.m154449e(url);
                int iM154450f = c37562f.m154450f();
                if (iM154450f != 0) {
                    if (iM154450f == -1) {
                        C6335d.m22919d().mo22905d(f128981a, "初始化失败！- get-DataCountOfServer");
                    } else if (iM154450f == 1) {
                        C6335d.m22919d().mo22905d(f128981a, "下载失败！- get-DataCountOfServer");
                    } else if (iM154450f == 2) {
                        C6335d.m22919d().mo22905d(f128981a, "数据长度为0 - get-DataCountOfServer");
                    } else {
                        C6335d.m22919d().mo22905d(f128981a, "解析失败！- get-DataCountOfServer");
                    }
                }
                wait();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
                return -1;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c37562f.m154451g();
    }

    /* renamed from: a */
    public int m136344a(String url) {
        C37562f c37562f = new C37562f();
        c37562f.m154449e(url);
        int iM154450f = c37562f.m154450f();
        if (iM154450f == 0) {
            return c37562f.m154453i().size();
        }
        if (iM154450f == -1) {
            C6335d.m22919d().mo22905d(f128981a, "初始化失败！-get-CategoryData");
        } else if (iM154450f == 1) {
            C6335d.m22919d().mo22905d(f128981a, "下载失败！-get-CategoryData");
        } else if (iM154450f == 2) {
            C6335d.m22919d().mo22905d(f128981a, "数据长度为0-get-CategoryData");
        } else {
            C6335d.m22919d().mo22905d(f128981a, "解析失败！-get-CategoryData");
        }
        return -1;
    }

    /* renamed from: c */
    public C37562f m136346c(String url) {
        C37562f c37562f = new C37562f();
        c37562f.m154449e(url);
        int iM154450f = c37562f.m154450f();
        if (iM154450f == 0) {
            return c37562f;
        }
        if (iM154450f == -1) {
            C6335d.m22919d().mo22905d(f128981a, "初始化失败！- get-DataCountOfServer");
            return null;
        }
        if (iM154450f == 1) {
            C6335d.m22919d().mo22905d(f128981a, "下载失败！- get-DataCountOfServer");
            return null;
        }
        if (iM154450f == 2) {
            C6335d.m22919d().mo22905d(f128981a, "数据长度为0 - get-DataCountOfServer");
            return null;
        }
        C6335d.m22919d().mo22905d(f128981a, "解析失败！- get-DataCountOfServer");
        return null;
    }
}
