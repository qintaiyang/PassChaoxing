package com.chaoxing.reader.bookreader;

import android.app.Activity;
import android.content.SharedPreferences;
import android.provider.Settings;
import com.chaoxing.core.util.C6774c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.bookreader.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23511d {

    /* renamed from: n */
    public static final String f87364n = "d";

    /* renamed from: o */
    public static final int f87365o = 255;

    /* renamed from: a */
    public Activity f87366a;

    /* renamed from: b */
    public int f87367b = 0;

    /* renamed from: c */
    public int f87368c = 0;

    /* renamed from: d */
    public int f87369d = 0;

    /* renamed from: e */
    public int f87370e = 1;

    /* renamed from: f */
    public int f87371f = 2;

    /* renamed from: g */
    public int f87372g = 0;

    /* renamed from: h */
    public int f87373h = 16119544;

    /* renamed from: i */
    public int f87374i = 16119544;

    /* renamed from: j */
    public int f87375j = 0;

    /* renamed from: k */
    public int f87376k = 0;

    /* renamed from: l */
    public int f87377l = 1;

    /* renamed from: m */
    public boolean f87378m;

    /* renamed from: a */
    public int m94674a() {
        return this.f87376k;
    }

    /* renamed from: b */
    public int m94675b(String key, int defaultValue) {
        return this.f87366a.getSharedPreferences("ss_Config", 0).getInt(key, defaultValue);
    }

    /* renamed from: c */
    public int m94676c() {
        return this.f87375j;
    }

    /* renamed from: d */
    public int m94677d() {
        return m94675b("EpubReadModeColor", this.f87374i);
    }

    /* renamed from: e */
    public int m94678e() {
        return this.f87372g;
    }

    /* renamed from: f */
    public int m94679f() {
        return this.f87377l;
    }

    /* renamed from: g */
    public int m94680g() {
        return this.f87378m ? this.f87370e : this.f87377l == 0 ? this.f87371f : this.f87369d;
    }

    /* renamed from: h */
    public int m94681h() {
        return this.f87368c;
    }

    /* renamed from: i */
    public int m94682i() {
        return m94675b("ReadModeColor", this.f87373h);
    }

    /* renamed from: j */
    public int m94683j() {
        return this.f87367b;
    }

    /* renamed from: k */
    public void m94684k(boolean isEpub) {
        int i11;
        this.f87378m = isEpub;
        if (isEpub) {
            this.f87377l = 1;
        } else {
            this.f87377l = m94675b("orientation", 1);
        }
        this.f87370e = m94675b("ReadModeEp", 0);
        this.f87371f = m94675b("ReadModeLan", 2);
        this.f87369d = m94675b("ReadMode", 0);
        this.f87367b = m94675b("ScreenCloseMode", 0);
        this.f87368c = m94675b("ReadModeDayNight", 0);
        this.f87375j = m94675b("EpubReadModeDayNight", 0);
        this.f87374i = m94675b("EpubReadModeColor", this.f87374i);
        this.f87373h = m94675b("ReadModeColor", this.f87373h);
        this.f87372g = m94675b("fontSize", 0);
        try {
            i11 = 255 - Settings.System.getInt(this.f87366a.getContentResolver(), C6774c.f20997b);
        } catch (Exception unused) {
            i11 = 85;
        }
        this.f87376k = 255 - m94675b("Alpha", i11);
    }

    /* renamed from: l */
    public boolean m94685l() {
        return this.f87377l == 1;
    }

    /* renamed from: m */
    public void m94686m(int alpha) {
        if (this.f87376k != alpha) {
            this.f87376k = alpha;
            m94687n("Alpha", 255 - alpha);
        }
    }

    /* renamed from: n */
    public void m94687n(String key, int value) {
        SharedPreferences.Editor editorEdit = this.f87366a.getSharedPreferences("ss_Config", 0).edit();
        editorEdit.putInt(key, value);
        editorEdit.commit();
    }

    /* renamed from: o */
    public void m94688o(int readMode, int color) {
        this.f87375j = readMode;
        m94687n("EpubReadModeDayNight", readMode);
        m94687n("EpubReadModeColor", color);
    }

    /* renamed from: p */
    public void m94689p(int fontSize) {
        this.f87372g = fontSize;
        m94687n("fontSize", fontSize);
    }

    /* renamed from: q */
    public void m94690q(int orientation) {
        if (this.f87377l != orientation) {
            this.f87377l = orientation;
            m94687n("orientation", orientation);
        }
    }

    /* renamed from: r */
    public void m94691r(int pageMode) {
        if (this.f87378m) {
            if (this.f87370e != pageMode) {
                this.f87370e = pageMode;
                m94687n("ReadModeEp", pageMode);
                return;
            }
            return;
        }
        if (this.f87377l == 0) {
            if (this.f87371f != pageMode) {
                this.f87371f = pageMode;
                m94687n("ReadModeLan", pageMode);
                return;
            }
            return;
        }
        if (this.f87369d != pageMode) {
            this.f87369d = pageMode;
            m94687n("ReadMode", pageMode);
        }
    }

    /* renamed from: s */
    public void m94692s(int readMode) {
        if (this.f87368c != readMode) {
            this.f87368c = readMode;
            m94687n("ReadModeDayNight", readMode);
        }
    }

    /* renamed from: t */
    public void m94693t(int readMode, int color) {
        this.f87368c = readMode;
        m94687n("ReadModeDayNight", readMode);
        m94687n("ReadModeColor", color);
    }

    /* renamed from: u */
    public void m94694u(int screenCloseMode) {
        if (this.f87367b != screenCloseMode) {
            this.f87367b = screenCloseMode;
            m94687n("ScreenCloseMode", screenCloseMode);
        }
    }

    /* renamed from: v */
    public void m94695v() {
        int i11 = this.f87372g + 1;
        this.f87372g = i11;
        m94687n("fontSize", i11);
    }

    /* renamed from: w */
    public void m94696w(int size) {
        this.f87372g = size;
        m94687n("fontSize", size);
    }

    /* renamed from: x */
    public void m94697x() {
        int i11 = this.f87372g - 1;
        this.f87372g = i11;
        m94687n("fontSize", i11);
    }

    /* renamed from: y */
    public void m94698y(int size) {
        this.f87372g = size;
        m94687n("fontSize", size);
    }

    public C23511d(Activity mActivity) {
        this.f87366a = mActivity;
    }
}
