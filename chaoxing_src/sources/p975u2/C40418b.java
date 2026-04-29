package p975u2;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONObject;
import p1108y2.InterfaceC41512a;
import p871q2.C39172b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40418b {

    /* renamed from: a */
    public File f147366a;

    /* renamed from: b */
    public InterfaceC41512a f147367b;

    /* renamed from: d */
    public final synchronized void m164293d() {
        try {
            File file = this.f147366a;
            if (file == null) {
                return;
            }
            if (file.exists() && this.f147366a.isDirectory() && this.f147366a.list().length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f147366a.list()) {
                    arrayList.add(str);
                }
                Collections.sort(arrayList);
                String str2 = (String) arrayList.get(arrayList.size() - 1);
                int size = arrayList.size();
                if (str2.equals(new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log")) {
                    if (arrayList.size() < 2) {
                        return;
                    }
                    str2 = (String) arrayList.get(arrayList.size() - 2);
                    size--;
                }
                if (!this.f147367b.logCollect(m164290a(C39172b.m159580a(this.f147366a.getAbsolutePath(), str2)))) {
                    size--;
                }
                for (int i11 = 0; i11 < size; i11++) {
                    new File(this.f147366a, (String) arrayList.get(i11)).delete();
                }
            }
        } finally {
        }
    }

    /* renamed from: a */
    public static String m164290a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "id");
            jSONObject.put("error", str);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b */
    public final void m164292b() {
        new Thread(new RunnableC40419c(this)).start();
    }

    public C40418b(String str, InterfaceC41512a interfaceC41512a) {
        this.f147366a = null;
        this.f147367b = null;
        this.f147366a = new File(str);
        this.f147367b = interfaceC41512a;
    }
}
