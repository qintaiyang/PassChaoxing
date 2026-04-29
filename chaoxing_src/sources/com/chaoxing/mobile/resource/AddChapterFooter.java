package com.chaoxing.mobile.resource;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AddChapterFooter extends RelativeLayout {

    /* renamed from: a */
    public View f76290a;

    /* renamed from: a */
    public void m82165a() {
        this.f76290a.setVisibility(8);
    }

    /* renamed from: b */
    public void m82166b() {
        this.f76290a.setVisibility(0);
    }

    public AddChapterFooter(Context context) {
        super(context);
        this.f76290a = LayoutInflater.from(context).inflate(C8207R.layout.add_subject_chapter_footer, (ViewGroup) this, true).findViewById(C8207R.id.content_view);
    }
}
