package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AddChapterFooter extends RelativeLayout {

    /* renamed from: a */
    public View f22156a;

    /* renamed from: a */
    public void m26003a() {
        this.f22156a.setVisibility(8);
    }

    /* renamed from: b */
    public void m26004b() {
        this.f22156a.setVisibility(0);
    }

    public AddChapterFooter(Context context) {
        super(context);
        this.f22156a = LayoutInflater.from(context).inflate(C8207R.layout.add_chapter_footer, (ViewGroup) this, true).findViewById(C8207R.id.content_view);
    }
}
