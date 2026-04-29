package p929rq;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rq.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39598f {

    /* renamed from: f */
    public static final String f143720f = "f";

    /* renamed from: g */
    public static final String f143721g = "ss_Config";

    /* renamed from: h */
    public static final int f143722h = 255;

    /* renamed from: a */
    public int f143723a = 0;

    /* renamed from: b */
    public int f143724b = 1;

    /* renamed from: c */
    public int f143725c = 0;

    /* renamed from: d */
    public int f143726d = 0;

    /* renamed from: e */
    public Context f143727e;

    /* renamed from: a */
    public int m160690a() {
        return this.f143726d;
    }

    /* renamed from: b */
    public final int m160691b(String key, int defaultValue) {
        return this.f143727e.getSharedPreferences("ss_Config", 0).getInt(key, defaultValue);
    }

    /* renamed from: c */
    public int m160692c() {
        return this.f143724b;
    }

    /* renamed from: d */
    public int m160693d() {
        return this.f143723a;
    }

    /* renamed from: e */
    public int m160694e() {
        return this.f143725c;
    }

    /* renamed from: f */
    public final void m160695f() {
        this.f143724b = m160691b("orientation", 1);
        this.f143725c = m160691b("ScreenCloseMode", 0);
        this.f143723a = m160691b("ReadModeDayNight", 0);
        this.f143726d = 255 - m160691b("Alpha", 85);
    }

    /* renamed from: g */
    public void m160696g(int alpha) {
        if (this.f143726d != alpha) {
            this.f143726d = alpha;
            m160697h("Alpha", 255 - alpha);
        }
    }

    /* renamed from: h */
    public final void m160697h(String key, int value) {
        SharedPreferences.Editor editorEdit = this.f143727e.getSharedPreferences("ss_Config", 0).edit();
        editorEdit.putInt(key, value);
        editorEdit.apply();
    }

    /* renamed from: i */
    public void m160698i(int orientation) {
        if (this.f143724b != orientation) {
            this.f143724b = orientation;
            m160697h("orientation", orientation);
        }
    }

    /* renamed from: j */
    public void m160699j(int readMode) {
        if (this.f143723a != readMode) {
            this.f143723a = readMode;
            m160697h("ReadModeDayNight", readMode);
        }
    }

    /* renamed from: k */
    public void m160700k(int screenCloseMode) {
        if (this.f143725c != screenCloseMode) {
            this.f143725c = screenCloseMode;
            m160697h("ScreenCloseMode", screenCloseMode);
        }
    }

    public C39598f(Context context) {
        this.f143727e = context;
        m160695f();
    }
}
