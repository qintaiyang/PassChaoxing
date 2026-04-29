package com.fanzhou.refresh;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.fanzhou.refresh.internal.LoadingLayout;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.refresh.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25874c implements InterfaceC25872a {

    /* renamed from: a */
    public final HashSet<LoadingLayout> f98960a = new HashSet<>();

    /* renamed from: a */
    public void m105688a(LoadingLayout layout) {
        if (layout != null) {
            this.f98960a.add(layout);
        }
    }

    @Override // com.fanzhou.refresh.InterfaceC25872a
    public void setLastUpdatedLabel(CharSequence label) {
        Iterator<LoadingLayout> it = this.f98960a.iterator();
        while (it.hasNext()) {
            it.next().setLastUpdatedLabel(label);
        }
    }

    @Override // com.fanzhou.refresh.InterfaceC25872a
    public void setLoadingDrawable(Drawable drawable) {
        Iterator<LoadingLayout> it = this.f98960a.iterator();
        while (it.hasNext()) {
            it.next().setLoadingDrawable(drawable);
        }
    }

    @Override // com.fanzhou.refresh.InterfaceC25872a
    public void setPullLabel(CharSequence label) {
        Iterator<LoadingLayout> it = this.f98960a.iterator();
        while (it.hasNext()) {
            it.next().setPullLabel(label);
        }
    }

    @Override // com.fanzhou.refresh.InterfaceC25872a
    public void setRefreshingLabel(CharSequence refreshingLabel) {
        Iterator<LoadingLayout> it = this.f98960a.iterator();
        while (it.hasNext()) {
            it.next().setRefreshingLabel(refreshingLabel);
        }
    }

    @Override // com.fanzhou.refresh.InterfaceC25872a
    public void setReleaseLabel(CharSequence label) {
        Iterator<LoadingLayout> it = this.f98960a.iterator();
        while (it.hasNext()) {
            it.next().setReleaseLabel(label);
        }
    }

    @Override // com.fanzhou.refresh.InterfaceC25872a
    public void setTextTypeface(Typeface tf2) {
        Iterator<LoadingLayout> it = this.f98960a.iterator();
        while (it.hasNext()) {
            it.next().setTextTypeface(tf2);
        }
    }
}
