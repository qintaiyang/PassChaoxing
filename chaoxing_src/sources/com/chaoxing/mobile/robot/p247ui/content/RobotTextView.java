package com.chaoxing.mobile.robot.p247ui.content;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotTextView extends BaseContentView {

    /* renamed from: a */
    public TextView f80395a;

    public RobotTextView(Context context) {
        this(context, null);
    }

    public RobotTextView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public RobotTextView m86237b(int resId) {
        this.f80395a.setText(resId);
        return this;
    }

    /* renamed from: c */
    public RobotTextView m86238c(CharSequence content) {
        this.f80395a.setText(content);
        return this;
    }

    public RobotTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m86236a();
    }

    /* renamed from: a */
    private void m86236a() {
        View.inflate(getContext(), C8207R.layout.view_robot_text, this);
        this.f80395a = (TextView) findViewById(C8207R.id.content);
    }
}
