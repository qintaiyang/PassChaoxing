package com.fanzhou.bookstore.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.util.C6514d;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.AbstractC25732a;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26104j;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p1135yv.C41778e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NewBookView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f98792a;

    /* renamed from: b */
    public ImageView f98793b;

    /* renamed from: c */
    public AbstractC25732a f98794c;

    /* renamed from: d */
    public TextView f98795d;

    /* renamed from: e */
    public InterfaceC25804b f98796e;

    /* renamed from: f */
    public int f98797f;

    /* renamed from: g */
    public int f98798g;

    /* renamed from: h */
    public C25836a f98799h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.bookstore.view.NewBookView$a */
    public class RunnableC25803a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC25803a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewBookView.this.f98793b.setVisibility(4);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.view.NewBookView$b */
    public interface InterfaceC25804b {
        /* renamed from: Q0 */
        void mo105197Q0(AbstractC25732a bookInfo);
    }

    public NewBookView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f98799h = C25836a.m105597h();
        this.f98797f = (int) C6514d.m23592a(getContext(), 116.0f);
        this.f98798g = (int) C6514d.m23592a(getContext(), 86.0f);
    }

    public ImageView getCoverView() {
        return this.f98792a;
    }

    public TextView getTvtitle() {
        return this.f98795d;
    }

    public void setBookInfo(AbstractC25732a bookInfo) {
        this.f98794c = bookInfo;
        this.f98795d.setText(bookInfo.getTitle());
        Bitmap bitmapM105614s = this.f98799h.m105614s(C3030c.m4699h(String.valueOf(C26104j.m106658d(bookInfo.getBookCover()))), new C41778e(this.f98798g, this.f98797f));
        if (bitmapM105614s != null) {
            this.f98792a.setImageBitmap(bitmapM105614s);
        }
    }

    public void setOnBookViewClickListener(InterfaceC25804b onBookViewClickListener) {
        this.f98796e = onBookViewClickListener;
    }

    /* renamed from: b */
    public void m105369b(int width, int height) {
        this.f98798g = (int) C6514d.m23592a(getContext(), width);
        this.f98797f = (int) C6514d.m23592a(getContext(), height);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        this.f98793b.setVisibility(0);
        this.f98793b.postDelayed(new RunnableC25803a(), 200L);
        InterfaceC25804b interfaceC25804b = this.f98796e;
        if (interfaceC25804b != null) {
            interfaceC25804b.mo105197Q0(this.f98794c);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f98792a = (ImageView) findViewById(C25727R.id.book_cover);
        this.f98795d = (TextView) findViewById(C25727R.id.hot_book_title);
        this.f98793b = (ImageView) findViewById(C25727R.id.selectbg);
        this.f98792a.setOnClickListener(this);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        return super.onInterceptTouchEvent(ev2);
    }

    public NewBookView(Context context) {
        this(context, null);
    }
}
