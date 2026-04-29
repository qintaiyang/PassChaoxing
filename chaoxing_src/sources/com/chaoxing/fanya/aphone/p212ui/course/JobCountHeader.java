package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class JobCountHeader extends RelativeLayout {

    /* renamed from: a */
    public View f22523a;

    /* renamed from: b */
    public TextView f22524b;

    /* renamed from: a */
    public void m26280a() {
        this.f22523a.setVisibility(8);
    }

    /* renamed from: b */
    public void m26281b() {
        this.f22523a.setVisibility(0);
    }

    public void setJobCount(int jobCount) {
        this.f22524b.setText(jobCount + "");
    }

    public JobCountHeader(Context context) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.job_count_header, (ViewGroup) this, true);
        this.f22523a = viewInflate.findViewById(C8207R.id.content_view);
        this.f22524b = (TextView) viewInflate.findViewById(C8207R.id.tv_job_count);
    }
}
