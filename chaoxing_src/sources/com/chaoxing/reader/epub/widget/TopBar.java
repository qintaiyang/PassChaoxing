package com.chaoxing.reader.epub.widget;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.EpubViewModel;
import com.chaoxing.reader.util.C23881f;
import com.chaoxing.reader.util.C23883h;
import com.chaoxing.router.reader.bean.CBook;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import p863pq.C39125a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TopBar extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f88325a;

    /* renamed from: b */
    public ImageButton f88326b;

    /* renamed from: c */
    public View f88327c;

    /* renamed from: d */
    public TextView f88328d;

    /* renamed from: e */
    public ImageButton f88329e;

    /* renamed from: f */
    public ImageButton f88330f;

    /* renamed from: g */
    public EpubViewModel f88331g;

    /* renamed from: h */
    public View f88332h;

    /* renamed from: i */
    public View f88333i;

    /* renamed from: j */
    public boolean f88334j;

    /* renamed from: k */
    public int f88335k;

    /* renamed from: l */
    public InterfaceC23703a f88336l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.widget.TopBar$a */
    public interface InterfaceC23703a {
        /* renamed from: a */
        void mo95171a();

        /* renamed from: b */
        void mo95172b();
    }

    public TopBar(Context context) {
        this(context, null);
    }

    public TopBar(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public static /* synthetic */ void m95761a(TopBar topBar) {
        if (C23883h.m97088i(topBar.f88331g)) {
            C39125a.m159286a().m159288c(true);
            ((Activity) topBar.getContext()).setResult(0);
            ((Activity) topBar.getContext()).finish();
        }
    }

    /* renamed from: c */
    public void m95763c(View view) {
        this.f88332h = view;
    }

    /* renamed from: e */
    public TopBar m95765e(EpubViewModel viewModel) {
        this.f88331g = viewModel;
        return this;
    }

    /* renamed from: f */
    public void m95766f(boolean isAdded) {
        this.f88334j = isAdded;
        int i11 = this.f88335k == 3 ? C23502R.drawable.lib_reader_epub_topbar_bookmark_unadded_night : C23502R.drawable.lib_reader_epub_topbar_bookmark_unadded;
        ImageButton imageButton = this.f88329e;
        if (isAdded) {
            i11 = C23502R.drawable.lib_reader_epub_topbar_bookmark_added;
        }
        imageButton.setImageResource(i11);
    }

    /* renamed from: g */
    public void m95767g() {
        this.f88330f.setImageResource(this.f88335k == 3 ? C23502R.drawable.lib_reader_epub_topbar_share_night : C23502R.drawable.lib_reader_epub_topbar_share);
        this.f88330f.setVisibility(0);
        this.f88327c.setVisibility(0);
    }

    public View getTopToolBar() {
        return this.f88325a;
    }

    public void setTheme(int style) {
        this.f88335k = style;
        this.f88326b.setImageResource(C23502R.mipmap.lib_reader_ic_toolbar_back_left);
        if (style == 1) {
            this.f88328d.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_toolbar_text));
            this.f88325a.setBackgroundResource(C23502R.mipmap.lib_reader_toolbar_bg_1);
            this.f88332h.setBackgroundColor(getContext().getResources().getColor(C23502R.color.lib_reader_page_background_1));
        } else if (style == 2) {
            this.f88328d.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_toolbar_text));
            this.f88325a.setBackgroundResource(C23502R.mipmap.lib_reader_toolbar_bg_2);
            this.f88332h.setBackgroundColor(getContext().getResources().getColor(C23502R.color.lib_reader_page_background_2));
        } else if (style == 3) {
            this.f88328d.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_toolbar_text_night));
            this.f88325a.setBackgroundResource(C23502R.mipmap.lib_reader_toolbar_bg_night);
            this.f88332h.setBackgroundColor(getContext().getResources().getColor(C23502R.color.lib_reader_page_background_night));
            this.f88326b.setImageResource(C23502R.mipmap.lib_reader_ic_toolbar_back_left_night);
        } else {
            this.f88328d.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_toolbar_text));
            this.f88325a.setBackgroundResource(C23502R.mipmap.lib_reader_toolbar_bg);
            this.f88332h.setBackgroundColor(getContext().getResources().getColor(C23502R.color.lib_reader_page_background));
        }
        m95766f(this.f88334j);
        this.f88330f.setImageResource(style == 3 ? C23502R.drawable.lib_reader_epub_topbar_share_night : C23502R.drawable.lib_reader_epub_topbar_share);
    }

    public void setTopBarCallback(InterfaceC23703a callback) {
        this.f88336l = callback;
    }

    public void setTopTitle(String title) {
        this.f88328d.setText(title);
    }

    public TopBar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m95762b();
    }

    /* renamed from: b */
    public final void m95762b() {
        View.inflate(getContext(), C23502R.layout.lib_reader_activity_epub_toolbar, this);
        this.f88325a = findViewById(C23502R.id.toolbar);
        ImageButton imageButton = (ImageButton) findViewById(C23502R.id.ib_left);
        this.f88326b = imageButton;
        imageButton.setOnClickListener(this);
        this.f88327c = findViewById(C23502R.id.ib_left_placeholder);
        TextView textView = (TextView) findViewById(C23502R.id.tv_title);
        this.f88328d = textView;
        textView.setVisibility(8);
        ImageButton imageButton2 = (ImageButton) findViewById(C23502R.id.ib_bookmark);
        this.f88329e = imageButton2;
        imageButton2.setOnClickListener(this);
        ImageButton imageButton3 = (ImageButton) findViewById(C23502R.id.ib_right);
        this.f88330f = imageButton3;
        imageButton3.setOnClickListener(this);
        this.f88333i = findViewById(C23502R.id.place_holder_view);
    }

    /* renamed from: d */
    public void m95764d() {
        int iM97052k = C23881f.m97052k(getContext());
        ViewGroup.LayoutParams layoutParams = this.f88333i.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, iM97052k);
        }
        layoutParams.height = iM97052k;
        this.f88333i.setLayoutParams(layoutParams);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC23703a interfaceC23703a;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f88326b) {
            C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.reader.epub.widget.d
                @Override // ie.InterfaceC33958d
                public final void run() {
                    TopBar.m95761a(this.f88390a);
                }
            });
        } else if (v11 == this.f88330f) {
            CBook cBookM95567d = this.f88331g.m95276u().m95567d();
            int bookSource = cBookM95567d.getBookSource();
            String extras = cBookM95567d.getExtras();
            if (bookSource == 14 && !C33960f.m137127c(extras)) {
                CReader.get().share((Activity) v11.getContext(), cBookM95567d);
            }
        } else if (v11 == this.f88329e && (interfaceC23703a = this.f88336l) != null) {
            if (this.f88334j) {
                interfaceC23703a.mo95172b();
            } else {
                interfaceC23703a.mo95171a();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
