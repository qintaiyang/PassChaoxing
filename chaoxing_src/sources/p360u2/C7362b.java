package p360u2;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import p319q2.C6672b;
import p400y2.InterfaceC7801a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7362b {

    /* renamed from: a */
    public File f22929a;

    /* renamed from: b */
    public InterfaceC7801a f22930b;

    /* renamed from: d */
    public final synchronized void m24575d() {
        try {
            File file = this.f22929a;
            if (file == null) {
                return;
            }
            if (file.exists() && this.f22929a.isDirectory() && this.f22929a.list().length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f22929a.list()) {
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
                if (!this.f22930b.logCollect(m24572a(C6672b.m22042a(this.f22929a.getAbsolutePath(), str2)))) {
                    size--;
                }
                for (int i9 = 0; i9 < size; i9++) {
                    new File(this.f22929a, (String) arrayList.get(i9)).delete();
                }
            }
        } finally {
        }
    }

    /* renamed from: a */
    public static String m24572a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "id");
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, str);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b */
    public final void m24574b() {
        new Thread(new RunnableC7363c(this)).start();
    }

    public C7362b(String str, InterfaceC7801a interfaceC7801a) {
        this.f22929a = null;
        this.f22930b = null;
        this.f22929a = new File(str);
        this.f22930b = interfaceC7801a;
    }
}
