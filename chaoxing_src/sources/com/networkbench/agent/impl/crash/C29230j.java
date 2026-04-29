package com.networkbench.agent.impl.crash;

import android.content.Context;
import android.content.SharedPreferences;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29703n;
import com.networkbench.agent.impl.util.C29705p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29230j implements InterfaceC29228h {

    /* renamed from: b */
    private static final InterfaceC29242e f110261b = C29243f.m117462a();

    /* renamed from: a */
    private String f110262a;

    @Override // com.networkbench.agent.impl.crash.InterfaceC29228h
    /* renamed from: a */
    public void mo117377a(String str, String str2) {
        try {
            Context contextM119833K = C29705p.m119822v().m119833K();
            synchronized (this) {
                try {
                    SharedPreferences.Editor editorEdit = contextM119833K.getSharedPreferences(this.f110262a, 0).edit();
                    while (mo117380c() >= 5) {
                        C29245h.m117490q("data count>5");
                        String strM119810c = C29703n.m119810c(mo117382e());
                        if (strM119810c != null) {
                            mo117379b(strM119810c);
                            C29245h.m117490q("delete the oldest data ,oldestTimeStamp is" + strM119810c);
                        }
                    }
                    editorEdit.putString(C29703n.m119809b(str), C29703n.m119809b(str2));
                    editorEdit.commit();
                    C29245h.m117490q("saved data,timeStamp is " + str);
                } finally {
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void m117385b(String str, String str2) {
        try {
            Context contextM119833K = C29705p.m119822v().m119833K();
            synchronized (this) {
                SharedPreferences.Editor editorEdit = contextM119833K.getSharedPreferences(this.f110262a, 0).edit();
                editorEdit.putString(C29703n.m119809b(str), C29703n.m119809b(str2));
                editorEdit.apply();
                C29245h.m117490q("saved data,timeStamp is " + str);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public void m117386c(String str) {
        this.f110262a = str;
    }

    /* renamed from: d */
    public String m117387d(String str) {
        String string;
        try {
            Context contextM119833K = C29705p.m119822v().m119833K();
            synchronized (this) {
                string = contextM119833K.getSharedPreferences(this.f110262a, 0).getString(C29703n.m119809b(str), "");
            }
            return string;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: e */
    public String m117388e(String str) {
        String string;
        try {
            Context contextM119833K = C29705p.m119822v().m119833K();
            synchronized (this) {
                string = contextM119833K.getSharedPreferences(this.f110262a, 0).getString(str, "");
            }
            return string;
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.networkbench.agent.impl.crash.InterfaceC29228h
    /* renamed from: c */
    public int mo117380c() {
        try {
            return C29705p.m119822v().m119833K().getSharedPreferences(this.f110262a, 0).getAll().size();
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* renamed from: f */
    public String m117389f() {
        return this.f110262a;
    }

    public C29230j(Context context, String str) {
        this.f110262a = str;
    }

    @Override // com.networkbench.agent.impl.crash.InterfaceC29228h
    /* renamed from: d */
    public void mo117381d() {
        try {
            Context contextM119833K = C29705p.m119822v().m119833K();
            synchronized (this) {
                SharedPreferences.Editor editorEdit = contextM119833K.getSharedPreferences(this.f110262a, 0).edit();
                editorEdit.clear();
                editorEdit.apply();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.networkbench.agent.impl.crash.InterfaceC29228h
    /* renamed from: e */
    public String mo117382e() {
        try {
            SharedPreferences sharedPreferences = C29705p.m119822v().m119833K().getSharedPreferences(this.f110262a, 0);
            ArrayList arrayList = new ArrayList();
            for (String str : sharedPreferences.getAll().keySet()) {
                if (str instanceof String) {
                    arrayList.add(str);
                }
            }
            if (arrayList.size() < 1) {
                f110261b.mo117460d("get the oldest Crash has problem");
                return null;
            }
            Collections.sort(arrayList, new Comparator<String>() { // from class: com.networkbench.agent.impl.crash.j.1
                @Override // java.util.Comparator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(String str2, String str3) {
                    return str2.compareTo(str3);
                }
            });
            return (String) arrayList.get(0);
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.networkbench.agent.impl.crash.InterfaceC29228h
    /* renamed from: b */
    public Map<String, ?> mo117378b() {
        Map<String, ?> all;
        try {
            SharedPreferences sharedPreferences = C29705p.m119822v().m119833K().getSharedPreferences(this.f110262a, 0);
            synchronized (this) {
                all = sharedPreferences.getAll();
            }
            return all;
        } catch (Throwable unused) {
            return new HashMap();
        }
    }

    @Override // com.networkbench.agent.impl.crash.InterfaceC29228h
    /* renamed from: a */
    public List<String> mo117375a() {
        try {
            Context contextM119833K = C29705p.m119822v().m119833K();
            ArrayList arrayList = new ArrayList();
            SharedPreferences sharedPreferences = contextM119833K.getSharedPreferences(this.f110262a, 0);
            synchronized (this) {
                try {
                    for (Object obj : sharedPreferences.getAll().values()) {
                        if (obj instanceof String) {
                            arrayList.add((String) obj);
                        }
                    }
                } finally {
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return new ArrayList();
        }
    }

    @Override // com.networkbench.agent.impl.crash.InterfaceC29228h
    /* renamed from: b */
    public void mo117379b(String str) {
        try {
            Context contextM119833K = C29705p.m119822v().m119833K();
            synchronized (this) {
                SharedPreferences.Editor editorEdit = contextM119833K.getSharedPreferences(this.f110262a, 0).edit();
                editorEdit.remove(C29703n.m119809b(str));
                editorEdit.commit();
                C29245h.m117490q("delete crash success, data timeStamp is " + str);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.networkbench.agent.impl.crash.InterfaceC29228h
    /* renamed from: a */
    public void mo117376a(String str) {
        try {
            Context contextM119833K = C29705p.m119822v().m119833K();
            synchronized (this) {
                SharedPreferences.Editor editorEdit = contextM119833K.getSharedPreferences(this.f110262a, 0).edit();
                editorEdit.remove(C29703n.m119809b(str));
                editorEdit.apply();
                C29245h.m117490q("delete crash success, data timeStamp is " + str);
            }
        } catch (Throwable unused) {
        }
    }
}
