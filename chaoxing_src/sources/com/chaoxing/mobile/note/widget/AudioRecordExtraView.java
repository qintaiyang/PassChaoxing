package com.chaoxing.mobile.note.widget;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AudioRecordExtraView extends View {
    public AudioRecordExtraView(Context context) {
        super(context);
    }

    public AudioRecordExtraView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public AudioRecordExtraView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        Activity activityM30981o = C8104e.m30969l().m30981o(C8104e.m30969l().m30980n());
        if (activityM30981o != null) {
            if (activityM30981o instanceof WebAppViewerActivity) {
                return activityM30981o.dispatchTouchEvent(event);
            }
            if (activityM30981o instanceof WebAppCommonViewer) {
                return activityM30981o.dispatchTouchEvent(event);
            }
        }
        return super.dispatchTouchEvent(event);
    }

    public AudioRecordExtraView(Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }
}
