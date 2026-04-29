package p042e9;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.chaoxing.aicommon.utils.b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2864a {

    /* renamed from: a */
    public final Context f3819a;

    /* renamed from: b */
    public final ClipboardManager f3820b;

    /* renamed from: j */
    public void m4117j(@Nullable CharSequence text) {
        m4116i(ClipData.newPlainText(null, text));
    }

    /* renamed from: c */
    public static C2864a m4108c(@NonNull Context context) {
        return new C2864a(context);
    }

    /* renamed from: a */
    public void m4109a(@NonNull ClipboardManager.OnPrimaryClipChangedListener what) {
        try {
            this.f3820b.addPrimaryClipChangedListener(what);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @RequiresApi(api = 28)
    /* renamed from: b */
    public void m4110b() {
        try {
            b.a(this.f3820b);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Nullable
    /* renamed from: d */
    public ClipData m4111d() {
        try {
            return this.f3820b.getPrimaryClip();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Nullable
    /* renamed from: e */
    public ClipDescription m4112e() {
        try {
            return this.f3820b.getPrimaryClipDescription();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public boolean m4114g() {
        try {
            return this.f3820b.hasPrimaryClip();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: h */
    public void m4115h(@NonNull ClipboardManager.OnPrimaryClipChangedListener what) {
        try {
            this.f3820b.removePrimaryClipChangedListener(what);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m4116i(@NonNull ClipData clip) {
        try {
            this.f3820b.setPrimaryClip(clip);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public C2864a(@NonNull Context context) {
        this.f3819a = context.getApplicationContext();
        this.f3820b = (ClipboardManager) context.getApplicationContext().getSystemService("clipboard");
    }

    @Nullable
    /* renamed from: f */
    public CharSequence m4113f() {
        ClipData clipDataM4111d = m4111d();
        if (clipDataM4111d != null && clipDataM4111d.getItemCount() > 0) {
            return clipDataM4111d.getItemAt(0).coerceToText(this.f3819a);
        }
        return null;
    }
}
