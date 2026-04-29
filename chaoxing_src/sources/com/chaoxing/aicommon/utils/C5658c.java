package com.chaoxing.aicommon.utils;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.utils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5658c {

    /* renamed from: a */
    public final Context f16823a;

    /* renamed from: b */
    public final ClipboardManager f16824b;

    /* renamed from: j */
    public void m18809j(@Nullable CharSequence text) {
        m18808i(ClipData.newPlainText(null, text));
    }

    /* renamed from: c */
    public static C5658c m18800c(@NonNull Context context) {
        return new C5658c(context);
    }

    /* renamed from: a */
    public void m18801a(@NonNull ClipboardManager.OnPrimaryClipChangedListener what) {
        try {
            this.f16824b.addPrimaryClipChangedListener(what);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @RequiresApi(api = 28)
    /* renamed from: b */
    public void m18802b() {
        try {
            this.f16824b.clearPrimaryClip();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Nullable
    /* renamed from: d */
    public ClipData m18803d() {
        try {
            return this.f16824b.getPrimaryClip();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Nullable
    /* renamed from: e */
    public ClipDescription m18804e() {
        try {
            return this.f16824b.getPrimaryClipDescription();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public boolean m18806g() {
        try {
            return this.f16824b.hasPrimaryClip();
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: h */
    public void m18807h(@NonNull ClipboardManager.OnPrimaryClipChangedListener what) {
        try {
            this.f16824b.removePrimaryClipChangedListener(what);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m18808i(@NonNull ClipData clip) {
        try {
            this.f16824b.setPrimaryClip(clip);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C5658c(@NonNull Context context) {
        this.f16823a = context.getApplicationContext();
        this.f16824b = (ClipboardManager) context.getApplicationContext().getSystemService("clipboard");
    }

    @Nullable
    /* renamed from: f */
    public CharSequence m18805f() {
        ClipData clipDataM18803d = m18803d();
        if (clipDataM18803d != null && clipDataM18803d.getItemCount() > 0) {
            return clipDataM18803d.getItemAt(0).coerceToText(this.f16823a);
        }
        return null;
    }
}
