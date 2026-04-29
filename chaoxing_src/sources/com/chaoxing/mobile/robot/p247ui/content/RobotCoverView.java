package com.chaoxing.mobile.robot.p247ui.content;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotCoverView extends BaseContentView {
    public RobotCoverView(Context context) {
        this(context, null);
    }

    public RobotCoverView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public RobotCoverView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m86227a();
    }

    /* renamed from: a */
    public final void m86227a() {
        View.inflate(getContext(), C8207R.layout.view_robot_cover, this);
        ((TextView) findViewById(C8207R.id.cover)).setText(getResources().getString(C8207R.string.robot_cover_tip));
    }
}
