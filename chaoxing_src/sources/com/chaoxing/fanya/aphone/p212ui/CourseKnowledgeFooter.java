package com.chaoxing.fanya.aphone.p212ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseKnowledgeFooter extends RelativeLayout {

    /* renamed from: a */
    public View f21852a;

    public CourseKnowledgeFooter(Context context) {
        this(context, null);
    }

    public CourseKnowledgeFooter(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m25684a() {
        if (this.f21852a.getVisibility() != 8) {
            this.f21852a.setVisibility(8);
        }
    }

    /* renamed from: b */
    public void m25685b() {
        if (this.f21852a.getVisibility() != 0) {
            this.f21852a.setVisibility(0);
        }
    }

    public CourseKnowledgeFooter(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(getContext(), C8207R.layout.course_knowledge_footer, this);
        this.f21852a = findViewById(C8207R.id.content_view);
    }
}
