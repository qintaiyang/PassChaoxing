package com.chaoxing.mobile.player.course.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.player.course.model.MarkData;
import p011aa.C0117a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoMarkView extends RelativeLayout {

    /* renamed from: a */
    public AppCompatTextView f75695a;

    /* renamed from: b */
    public AppCompatTextView f75696b;

    public VideoMarkView(Context context) {
        this(context, null);
    }

    public VideoMarkView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final void m81469a(Context context) {
        View.inflate(context, C8207R.layout.view_course_mark, this);
        this.f75695a = (AppCompatTextView) findViewById(C8207R.id.name);
        this.f75696b = (AppCompatTextView) findViewById(C8207R.id.number);
    }

    /* renamed from: b */
    public void m81470b(MarkData data, int oritation) {
        if (data == null) {
            return;
        }
        this.f75695a.setText(C0117a.m582d(data.getUname()) ? "" : data.getUname());
        this.f75696b.setText(C0117a.m582d(data.getLoginName()) ? "" : data.getLoginName());
        if (oritation != 1) {
            this.f75695a.setTextSize(16.0f);
            this.f75696b.setTextSize(16.0f);
        } else {
            this.f75695a.setTextSize(11.0f);
            this.f75696b.setTextSize(11.0f);
        }
    }

    public VideoMarkView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m81469a(context);
    }
}
