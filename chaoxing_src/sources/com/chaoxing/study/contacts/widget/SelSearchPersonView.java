package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.chaoxing.core.widget.HorizontalListView;
import com.chaoxing.study.contacts.C24133R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SelSearchPersonView extends LinearLayout {

    /* renamed from: a */
    public HorizontalListView f93338a;

    public SelSearchPersonView(Context context) {
        super(context);
        m100303a();
    }

    /* renamed from: a */
    public final void m100303a() {
        LayoutInflater.from(getContext()).inflate(C24133R.layout.view_sel_search_person, this);
        this.f93338a = (HorizontalListView) findViewById(C24133R.id.lv_search_person);
    }
}
