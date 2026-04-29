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
public class C5132c {

    /* renamed from: a */
    public final Context f15096a;

    /* renamed from: b */
    public final ClipboardManager f15097b;

    /* renamed from: j */
    public void m15539j(@Nullable CharSequence text) {
        m15538i(ClipData.newPlainText(null, text));
    }

    /* renamed from: c */
    public static C5132c m15530c(@NonNull Context context) {
        return new C5132c(context);
    }

    /* renamed from: a */
    public void m15531a(@NonNull ClipboardManager.OnPrimaryClipChangedListener what) {
        try {
            this.f15097b.addPrimaryClipChangedListener(what);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @RequiresApi(api = 28)
    /* renamed from: b */
    public void m15532b() {
        try {
            this.f15097b.clearPrimaryClip();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Nullable
    /* renamed from: d */
    public ClipData m15533d() {
        try {
            return this.f15097b.getPrimaryClip();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Nullable
    /* renamed from: e */
    public ClipDescription m15534e() {
        try {
            return this.f15097b.getPrimaryClipDescription();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public boolean m15536g() {
        try {
            return this.f15097b.hasPrimaryClip();
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* renamed from: h */
    public void m15537h(@NonNull ClipboardManager.OnPrimaryClipChangedListener what) {
        try {
            this.f15097b.removePrimaryClipChangedListener(what);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m15538i(@NonNull ClipData clip) {
        try {
            this.f15097b.setPrimaryClip(clip);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public C5132c(@NonNull Context context) {
        this.f15096a = context.getApplicationContext();
        this.f15097b = (ClipboardManager) context.getApplicationContext().getSystemService("clipboard");
    }

    @Nullable
    /* renamed from: f */
    public CharSequence m15535f() {
        ClipData clipDataM15533d = m15533d();
        if (clipDataM15533d != null && clipDataM15533d.getItemCount() > 0) {
            return clipDataM15533d.getItemAt(0).coerceToText(this.f15096a);
        }
        return null;
    }
}
