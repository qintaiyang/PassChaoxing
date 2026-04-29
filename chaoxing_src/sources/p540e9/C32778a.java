package p540e9;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C32778a {

    /* renamed from: a */
    public final Context f126368a;

    /* renamed from: b */
    public final ClipboardManager f126369b;

    /* renamed from: j */
    public void m133252j(@Nullable CharSequence text) {
        m133251i(ClipData.newPlainText(null, text));
    }

    /* renamed from: c */
    public static C32778a m133243c(@NonNull Context context) {
        return new C32778a(context);
    }

    /* renamed from: a */
    public void m133244a(@NonNull ClipboardManager.OnPrimaryClipChangedListener what) {
        try {
            this.f126369b.addPrimaryClipChangedListener(what);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @RequiresApi(api = 28)
    /* renamed from: b */
    public void m133245b() {
        try {
            this.f126369b.clearPrimaryClip();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Nullable
    /* renamed from: d */
    public ClipData m133246d() {
        try {
            return this.f126369b.getPrimaryClip();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Nullable
    /* renamed from: e */
    public ClipDescription m133247e() {
        try {
            return this.f126369b.getPrimaryClipDescription();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public boolean m133249g() {
        try {
            return this.f126369b.hasPrimaryClip();
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: h */
    public void m133250h(@NonNull ClipboardManager.OnPrimaryClipChangedListener what) {
        try {
            this.f126369b.removePrimaryClipChangedListener(what);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m133251i(@NonNull ClipData clip) {
        try {
            this.f126369b.setPrimaryClip(clip);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C32778a(@NonNull Context context) {
        this.f126368a = context.getApplicationContext();
        this.f126369b = (ClipboardManager) context.getApplicationContext().getSystemService("clipboard");
    }

    @Nullable
    /* renamed from: f */
    public CharSequence m133248f() {
        ClipData clipDataM133246d = m133246d();
        if (clipDataM133246d != null && clipDataM133246d.getItemCount() > 0) {
            return clipDataM133246d.getItemAt(0).coerceToText(this.f126368a);
        }
        return null;
    }
}
