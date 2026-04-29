package u10;

import a10.C0054c;
import android.graphics.Bitmap;
import j10.InterfaceC35026a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import l00.C37291c;
import l00.InterfaceC37290b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u10.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC40412b {

    /* renamed from: a */
    public static int f147351a = 130;

    /* renamed from: a */
    public static double m164278a(String str, String str2) throws JSONException {
        JSONArray jSONArray = new JSONArray(str);
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            if (jSONObject.has("type") && jSONObject.getString("type").equals(str2) && jSONObject.has("audioLevel")) {
                return jSONObject.getDouble("audioLevel");
            }
        }
        return -1.0d;
    }

    /* renamed from: c */
    public static int m164280c(int i11) {
        if (i11 < f147351a) {
            return 0;
        }
        return (int) Math.round(((i11 - r0) * 255.0d) / (255 - r0));
    }

    /* renamed from: d */
    public static long m164281d(long j11, long j12) {
        if (j11 <= j12) {
            return ((j12 - j11) * 10) / j12;
        }
        return 0L;
    }

    /* renamed from: e */
    public static C0054c m164282e(double d11, String str, InterfaceC37290b interfaceC37290b) {
        if (d11 < 0.0d) {
            return null;
        }
        int iM164279b = m164279b(d11);
        int iM164284g = m164284g(d11);
        int iM164280c = m164280c(iM164284g);
        interfaceC37290b.mo153259d("RKCloudRTCEngineTools", "--parseVolume: userId == " + str + " , audioLevel==" + d11 + " , db = " + iM164279b + " , originVolume = " + iM164284g + " , volume = " + iM164280c);
        if (iM164280c > 0) {
            return new C0054c(str, iM164280c);
        }
        return null;
    }

    /* renamed from: h */
    public static long m164285h(long j11, long j12) {
        if (j11 > j12) {
            return 10L;
        }
        return (j11 * 10) / j12;
    }

    /* renamed from: b */
    public static int m164279b(double d11) {
        return (int) Math.round(Math.max(-127.0d, Math.log10(d11) * 20.0d));
    }

    /* renamed from: f */
    public static void m164283f(Bitmap bitmap, String str, InterfaceC35026a interfaceC35026a) throws IOException {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        File file = new File(str);
        if (file.exists()) {
            if (interfaceC35026a != null) {
                interfaceC35026a.mo139049a(width, height, -1);
            }
            C37291c.m153265g("RKCloudRTCEngineTools", "saveBitMap--: " + str + " isExist ");
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            bitmap.recycle();
            if (interfaceC35026a != null) {
                interfaceC35026a.mo139049a(width, height, 0);
            }
        } catch (IOException e11) {
            C37291c.m153265g("RKCloudRTCEngineTools", "saveBitMap--: " + e11.getMessage());
            if (interfaceC35026a != null) {
                interfaceC35026a.mo139049a(width, height, -1);
            }
        }
    }

    /* renamed from: g */
    public static int m164284g(double d11) {
        return (int) Math.round(((m164279b(d11) * 255.0d) / 127.0d) + 255.0d);
    }
}
