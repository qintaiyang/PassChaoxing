package com.fanzhou.bookstore.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.C25733b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TitleHorizonScrollView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public HorizontalScrollView f98800a;

    /* renamed from: b */
    public LinearLayout f98801b;

    /* renamed from: c */
    public TextView f98802c;

    /* renamed from: d */
    public ImageView f98803d;

    /* renamed from: e */
    public View f98804e;

    /* renamed from: f */
    public Button f98805f;

    /* renamed from: g */
    public C25733b f98806g;

    /* renamed from: h */
    public InterfaceC25805a f98807h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.view.TitleHorizonScrollView$a */
    public interface InterfaceC25805a {
        /* renamed from: c1 */
        void mo105198c1(C25733b hotBookInfo);
    }

    public TitleHorizonScrollView(Context context) {
        this(context, null);
    }

    public TitleHorizonScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public ImageView getBook_icon() {
        return this.f98803d;
    }

    public Button getBtnCheckMore() {
        return this.f98805f;
    }

    public C25733b getHotBookInfo() {
        return this.f98806g;
    }

    public View getLineDivider() {
        return this.f98804e;
    }

    public LinearLayout getLlcontainer() {
        return this.f98801b;
    }

    public TextView getTvTitle() {
        return this.f98802c;
    }

    public HorizontalScrollView getmHScrollView() {
        return this.f98800a;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        this.f98800a = (HorizontalScrollView) findViewById(C25727R.id.mHScrollView);
        this.f98801b = (LinearLayout) findViewById(C25727R.id.llcontainer);
        this.f98802c = (TextView) findViewById(C25727R.id.hot_name);
        this.f98803d = (ImageView) findViewById(C25727R.id.book_icon);
        this.f98805f = (Button) findViewById(C25727R.id.btnMore);
        this.f98804e = findViewById(C25727R.id.lineDivider);
        this.f98805f.setOnClickListener(this);
        super.onFinishInflate();
    }

    public void setBook_icon(ImageView book_icon) {
        this.f98803d = book_icon;
    }

    public void setBtnCheckMore(Button btnCheckMore) {
        this.f98805f = btnCheckMore;
    }

    public void setHotBookInfo(C25733b hotBookInfo) {
        this.f98806g = hotBookInfo;
    }

    public void setListener(InterfaceC25805a listener) {
        this.f98807h = listener;
    }

    public void setLlcontainer(LinearLayout llcontainer) {
        this.f98801b = llcontainer;
    }

    public void setTvTitle(TextView tvTitle) {
        this.f98802c = tvTitle;
    }

    public void setmHScrollView(HorizontalScrollView mHScrollView) {
        this.f98800a = mHScrollView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC25805a interfaceC25805a;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C25727R.id.btnMore && (interfaceC25805a = this.f98807h) != null) {
            interfaceC25805a.mo105198c1(this.f98806g);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        return super.onInterceptTouchEvent(ev2);
    }
}
