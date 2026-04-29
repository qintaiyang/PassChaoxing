package com.chaoxing.mobile.player.course.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AudioView extends RelativeLayout {

    /* renamed from: a */
    public TextView f75670a;

    /* renamed from: b */
    public InterfaceC20574b f75671b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.view.AudioView$a */
    public class ViewOnClickListenerC20573a implements View.OnClickListener {
        public ViewOnClickListenerC20573a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (AudioView.this.f75671b != null) {
                AudioView.this.f75671b.mo80941a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.view.AudioView$b */
    public interface InterfaceC20574b {
        /* renamed from: a */
        void mo80941a();
    }

    public AudioView(Context context) {
        this(context, null);
    }

    public AudioView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public final void m81459b(Context context) {
        View.inflate(context, C8207R.layout.view_audio, this);
        TextView textView = (TextView) findViewById(C8207R.id.tv_video_change);
        this.f75670a = textView;
        textView.setOnClickListener(new ViewOnClickListenerC20573a());
    }

    public void setClickListener(InterfaceC20574b clickListener) {
        this.f75671b = clickListener;
    }

    public AudioView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m81459b(context);
    }
}
