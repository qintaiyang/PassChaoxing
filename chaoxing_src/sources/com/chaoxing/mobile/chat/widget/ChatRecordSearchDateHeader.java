package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecordSearchDateHeader extends AppCompatTextView {
    public ChatRecordSearchDateHeader(Context context) {
        this(context, null);
    }

    public ChatRecordSearchDateHeader(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m38504e();
    }

    /* renamed from: e */
    private void m38504e() {
        setTextSize(14.0f);
        setTextColor(getResources().getColor(C8207R.color.color_chat_attachment));
        setBackgroundColor(getResources().getColor(C8207R.color.color_f5f6f8));
        setPadding((int) C6514d.m23592a(getContext(), 15.0f), (int) C6514d.m23592a(getContext(), 8.0f), (int) C6514d.m23592a(getContext(), 3.0f), (int) C6514d.m23592a(getContext(), 8.0f));
    }
}
