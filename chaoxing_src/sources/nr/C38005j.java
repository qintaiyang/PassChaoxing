package nr;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nr.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38005j {

    /* renamed from: a */
    public SharedPreferences f140416a;

    /* renamed from: b */
    public SharedPreferences.Editor f140417b;

    /* renamed from: d */
    public boolean m156563d(String str) {
        return m156564e(str, false);
    }

    /* renamed from: h */
    public int m156567h(String str) {
        return m156568i(str, -1);
    }

    /* renamed from: l */
    public String m156571l(String str) {
        return m156572m(str, null);
    }

    /* renamed from: a */
    public void m156560a() {
        this.f140417b.clear().apply();
    }

    /* renamed from: b */
    public boolean m156561b(String str) {
        return this.f140416a.contains(str);
    }

    /* renamed from: c */
    public Map<String, ?> m156562c() {
        return this.f140416a.getAll();
    }

    /* renamed from: e */
    public boolean m156564e(String str, boolean z11) {
        return this.f140416a.getBoolean(str, z11);
    }

    /* renamed from: f */
    public float m156565f(String str) {
        return m156566g(str, -1.0f);
    }

    /* renamed from: g */
    public float m156566g(String str, float f11) {
        return this.f140416a.getFloat(str, f11);
    }

    /* renamed from: i */
    public int m156568i(String str, int i11) {
        return this.f140416a.getInt(str, i11);
    }

    /* renamed from: j */
    public long m156569j(String str) {
        return m156570k(str, -1L);
    }

    /* renamed from: k */
    public long m156570k(String str, long j11) {
        return this.f140416a.getLong(str, j11);
    }

    /* renamed from: m */
    public String m156572m(String str, String str2) {
        return this.f140416a.getString(str, str2);
    }

    /* renamed from: n */
    public void m156573n(String str, float f11) {
        this.f140417b.putFloat(str, f11).apply();
    }

    /* renamed from: o */
    public void m156574o(String str, int i11) {
        this.f140417b.putInt(str, i11).apply();
    }

    /* renamed from: p */
    public void m156575p(String str, long j11) {
        this.f140417b.putLong(str, j11).apply();
    }

    /* renamed from: q */
    public void m156576q(String str, String str2) {
        this.f140417b.putString(str, str2).apply();
    }

    /* renamed from: r */
    public void m156577r(String str, boolean z11) {
        this.f140417b.putBoolean(str, z11).apply();
    }

    /* renamed from: s */
    public void m156578s(String str) {
        this.f140417b.remove(str).apply();
    }

    public C38005j(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.f140416a = sharedPreferences;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        this.f140417b = editorEdit;
        editorEdit.apply();
    }
}
