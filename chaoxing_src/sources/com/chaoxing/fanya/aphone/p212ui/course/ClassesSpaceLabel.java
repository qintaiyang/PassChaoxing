package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ClassesSpaceLabel extends FrameLayout {

    /* renamed from: a */
    public View f22174a;

    public ClassesSpaceLabel(@NonNull Context context) {
        super(context);
        m26014b();
    }

    /* renamed from: a */
    public void m26013a() {
        View view = this.f22174a;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public ClassesSpaceLabel(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m26014b();
    }

    /* renamed from: b */
    public final void m26014b() {
        this.f22174a = View.inflate(getContext(), C8207R.layout.classes_space_label, this).findViewById(C8207R.id.rootView);
    }

    public ClassesSpaceLabel(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m26014b();
    }

    public ClassesSpaceLabel(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        m26014b();
    }
}
