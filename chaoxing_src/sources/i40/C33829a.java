package i40;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import k40.C35258i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33829a implements InterfaceC33832d {

    /* renamed from: a */
    public final C35258i f129215a;

    /* renamed from: b */
    public final InterfaceC33831c f129216b;

    /* renamed from: c */
    public final String f129217c;

    @NonNull
    /* renamed from: b */
    public static C33829a m136889b(@NonNull C35258i c35258i, @NonNull InterfaceC33831c interfaceC33831c) {
        return new C33829a(c35258i, interfaceC33831c, null);
    }

    @NonNull
    /* renamed from: c */
    public static C33829a m136890c(@NonNull C35258i c35258i, @NonNull InterfaceC33831c interfaceC33831c, @Nullable String str) {
        return new C33829a(c35258i, interfaceC33831c, str);
    }

    @Nullable
    /* renamed from: d */
    public String m136892d() {
        return this.f129217c;
    }

    @NonNull
    /* renamed from: e */
    public CharSequence m136893e(@NonNull String str, @NonNull C35258i.a aVar, @NonNull String str2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        new C33830b(str, this.f129216b, spannableStringBuilder).mo140266a(this.f129215a.m140319n(str2, aVar));
        return spannableStringBuilder;
    }

    @NonNull
    /* renamed from: g */
    public CharSequence m136895g(@NonNull String str, @NonNull String str2) {
        C35258i.a aVarM140317a = this.f129215a.m140317a(str);
        if (aVarM140317a == null && !TextUtils.isEmpty(this.f129217c)) {
            str = this.f129217c;
            aVarM140317a = this.f129215a.m140317a(str);
        }
        return aVarM140317a != null ? m136893e(str, aVarM140317a, str2) : str2;
    }

    @NonNull
    /* renamed from: h */
    public C35258i m136896h() {
        return this.f129215a;
    }

    @NonNull
    /* renamed from: i */
    public InterfaceC33831c m136897i() {
        return this.f129216b;
    }

    public C33829a(@NonNull C35258i c35258i, @NonNull InterfaceC33831c interfaceC33831c, @Nullable String str) {
        this.f129215a = c35258i;
        this.f129216b = interfaceC33831c;
        this.f129217c = str;
    }

    @Override // i40.InterfaceC33832d
    @NonNull
    /* renamed from: a */
    public CharSequence mo136891a(@Nullable String str, @NonNull String str2) {
        if (str2.isEmpty()) {
            return str2;
        }
        if (str == null) {
            return m136894f(str2);
        }
        return m136895g(str, str2);
    }

    @NonNull
    /* renamed from: f */
    public CharSequence m136894f(@NonNull String str) {
        return str;
    }
}
