package p199e9;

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
public class C5807a {

    /* renamed from: a */
    public final Context f18227a;

    /* renamed from: b */
    public final ClipboardManager f18228b;

    /* renamed from: j */
    public void m19565j(@Nullable CharSequence text) {
        m19564i(ClipData.newPlainText(null, text));
    }

    /* renamed from: c */
    public static C5807a m19556c(@NonNull Context context) {
        return new C5807a(context);
    }

    /* renamed from: a */
    public void m19557a(@NonNull ClipboardManager.OnPrimaryClipChangedListener what) {
        try {
            this.f18228b.addPrimaryClipChangedListener(what);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @RequiresApi(api = 28)
    /* renamed from: b */
    public void m19558b() {
        try {
            this.f18228b.clearPrimaryClip();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Nullable
    /* renamed from: d */
    public ClipData m19559d() {
        try {
            return this.f18228b.getPrimaryClip();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Nullable
    /* renamed from: e */
    public ClipDescription m19560e() {
        try {
            return this.f18228b.getPrimaryClipDescription();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public boolean m19562g() {
        try {
            return this.f18228b.hasPrimaryClip();
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* renamed from: h */
    public void m19563h(@NonNull ClipboardManager.OnPrimaryClipChangedListener what) {
        try {
            this.f18228b.removePrimaryClipChangedListener(what);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m19564i(@NonNull ClipData clip) {
        try {
            this.f18228b.setPrimaryClip(clip);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public C5807a(@NonNull Context context) {
        this.f18227a = context.getApplicationContext();
        this.f18228b = (ClipboardManager) context.getApplicationContext().getSystemService("clipboard");
    }

    @Nullable
    /* renamed from: f */
    public CharSequence m19561f() {
        ClipData clipDataM19559d = m19559d();
        if (clipDataM19559d != null && clipDataM19559d.getItemCount() > 0) {
            return clipDataM19559d.getItemAt(0).coerceToText(this.f18227a);
        }
        return null;
    }
}
