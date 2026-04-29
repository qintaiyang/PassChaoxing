package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationNotificationHeaderView extends LinearLayout {

    /* renamed from: a */
    public TextView f34007a;

    /* renamed from: b */
    public ImageView f34008b;

    public ConversationNotificationHeaderView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m38665a() {
        setOrientation(0);
        setGravity(16);
        LayoutInflater.from(getContext()).inflate(C8207R.layout.header_conversation_notification, this);
        this.f34007a = (TextView) findViewById(C8207R.id.tvNotificationItem);
        this.f34008b = (ImageView) findViewById(C8207R.id.vNotificationItemClose);
    }

    public ConversationNotificationHeaderView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m38665a();
    }
}
