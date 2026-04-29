package com.chaoxing.reader.note;

import android.R;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.core.internal.view.SupportMenu;
import com.artifex.mupdf.BlockInfo;
import com.artifex.mupdf.LineInfo;
import com.artifex.mupdf.PageWordInfo;
import com.artifex.mupdf.SpanInfo;
import com.artifex.mupdf.WordInfo;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.reader.InterfaceC23873u;
import com.chaoxing.reader.document.HighLightInfo;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.reader.util.C23876b;
import com.chaoxing.reader.util.C23884i;
import com.chaoxing.reader.util.C23891p;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.w3c.dom.DOMException;
import org.w3c.dom.Element;
import p540e9.C32778a;
import p637hx.C33715o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PdfNoteView extends View {

    /* renamed from: n2 */
    public static final String f88656n2 = "PdfNoteView";

    /* renamed from: A */
    public int f88657A;

    /* renamed from: A1 */
    public float f88658A1;

    /* renamed from: B */
    public RectF f88659B;

    /* renamed from: B1 */
    public TagEditorPdf f88660B1;

    /* renamed from: C */
    public RectF f88661C;

    /* renamed from: C0 */
    public ImageButton f88662C0;

    /* renamed from: C1 */
    public String f88663C1;

    /* renamed from: D */
    public Bitmap f88664D;

    /* renamed from: D1 */
    public boolean f88665D1;

    /* renamed from: E */
    public Bitmap f88666E;

    /* renamed from: E1 */
    public int f88667E1;

    /* renamed from: F */
    public final int f88668F;

    /* renamed from: F1 */
    public Bitmap f88669F1;

    /* renamed from: G */
    public Paint f88670G;

    /* renamed from: G1 */
    public int f88671G1;

    /* renamed from: H */
    public final int f88672H;

    /* renamed from: H1 */
    public PageInfo f88673H1;

    /* renamed from: I */
    public boolean f88674I;

    /* renamed from: I1 */
    public int f88675I1;

    /* renamed from: J */
    public boolean f88676J;

    /* renamed from: J1 */
    public int f88677J1;

    /* renamed from: K */
    public float f88678K;

    /* renamed from: K1 */
    public int f88679K1;

    /* renamed from: L */
    public int f88680L;

    /* renamed from: L1 */
    public int f88681L1;

    /* renamed from: M */
    public int f88682M;

    /* renamed from: M1 */
    public boolean f88683M1;

    /* renamed from: N */
    public int f88684N;

    /* renamed from: N1 */
    public float f88685N1;

    /* renamed from: O */
    public int f88686O;

    /* renamed from: O1 */
    public float f88687O1;

    /* renamed from: P */
    public float f88688P;

    /* renamed from: P0 */
    public ImageButton f88689P0;

    /* renamed from: P1 */
    public boolean f88690P1;

    /* renamed from: Q */
    public float f88691Q;

    /* renamed from: Q1 */
    public int f88692Q1;

    /* renamed from: R */
    public boolean f88693R;

    /* renamed from: R1 */
    public boolean f88694R1;

    /* renamed from: S */
    public boolean f88695S;

    /* renamed from: S1 */
    public Thread f88696S1;

    /* renamed from: T */
    public boolean f88697T;

    /* renamed from: T1 */
    public PageInfo f88698T1;

    /* renamed from: U */
    public boolean f88699U;

    /* renamed from: U1 */
    public boolean f88700U1;

    /* renamed from: V */
    public boolean f88701V;

    /* renamed from: V0 */
    public ImageButton f88702V0;

    /* renamed from: V1 */
    public boolean f88703V1;

    /* renamed from: W */
    public PageWordInfo f88704W;

    /* renamed from: W0 */
    public ImageButton f88705W0;

    /* renamed from: W1 */
    public NotePopViewContainer f88706W1;

    /* renamed from: X0 */
    public PopupWindow f88707X0;

    /* renamed from: X1 */
    public Handler f88708X1;

    /* renamed from: Y0 */
    public Button f88709Y0;

    /* renamed from: Y1 */
    public float f88710Y1;

    /* renamed from: Z0 */
    public Button f88711Z0;

    /* renamed from: Z1 */
    public float f88712Z1;

    /* renamed from: a */
    public Context f88713a;

    /* renamed from: a0 */
    public RectF f88714a0;

    /* renamed from: a1 */
    public Button f88715a1;

    /* renamed from: a2 */
    public float f88716a2;

    /* renamed from: b */
    public int f88717b;

    /* renamed from: b0 */
    public PopupWindow f88718b0;

    /* renamed from: b1 */
    public Button f88719b1;

    /* renamed from: b2 */
    public float f88720b2;

    /* renamed from: c */
    public PageInfo f88721c;

    /* renamed from: c0 */
    public ImageButton f88722c0;

    /* renamed from: c1 */
    public Button f88723c1;

    /* renamed from: c2 */
    public final int f88724c2;

    /* renamed from: d */
    public int f88725d;

    /* renamed from: d1 */
    public Button f88726d1;

    /* renamed from: d2 */
    public final int f88727d2;

    /* renamed from: e */
    public Paint f88728e;

    /* renamed from: e1 */
    public Button f88729e1;

    /* renamed from: e2 */
    public float f88730e2;

    /* renamed from: f */
    public float f88731f;

    /* renamed from: f1 */
    public Button f88732f1;

    /* renamed from: f2 */
    public float f88733f2;

    /* renamed from: g */
    public float f88734g;

    /* renamed from: g1 */
    public EditText f88735g1;

    /* renamed from: g2 */
    public Bitmap f88736g2;

    /* renamed from: h */
    public float f88737h;

    /* renamed from: h1 */
    public C23891p f88738h1;

    /* renamed from: h2 */
    public int f88739h2;

    /* renamed from: i */
    public float f88740i;

    /* renamed from: i1 */
    public int f88741i1;

    /* renamed from: i2 */
    public boolean f88742i2;

    /* renamed from: j */
    public float f88743j;

    /* renamed from: j1 */
    public C23876b f88744j1;

    /* renamed from: j2 */
    public int f88745j2;

    /* renamed from: k */
    public float f88746k;

    /* renamed from: k1 */
    public Element f88747k1;

    /* renamed from: k2 */
    public LinearLayout f88748k2;

    /* renamed from: l */
    public float f88749l;

    /* renamed from: l1 */
    public Element f88750l1;

    /* renamed from: l2 */
    public InterfaceC23873u f88751l2;

    /* renamed from: m */
    public float f88752m;

    /* renamed from: m1 */
    public int f88753m1;

    /* renamed from: m2 */
    public C23884i f88754m2;

    /* renamed from: n */
    public float f88755n;

    /* renamed from: n1 */
    public String f88756n1;

    /* renamed from: o */
    public float f88757o;

    /* renamed from: o1 */
    public int f88758o1;

    /* renamed from: p */
    public float f88759p;

    /* renamed from: p1 */
    public RectF f88760p1;

    /* renamed from: q */
    public float f88761q;

    /* renamed from: q1 */
    public RectF f88762q1;

    /* renamed from: r */
    public float f88763r;

    /* renamed from: r1 */
    public RectF f88764r1;

    /* renamed from: s */
    public float f88765s;

    /* renamed from: s1 */
    public float f88766s1;

    /* renamed from: t */
    public int f88767t;

    /* renamed from: t1 */
    public float f88768t1;

    /* renamed from: u */
    public ArrayList<HighLightInfo> f88769u;

    /* renamed from: u1 */
    public float f88770u1;

    /* renamed from: v */
    public RectF[] f88771v;

    /* renamed from: v1 */
    public float f88772v1;

    /* renamed from: w */
    public RectF[] f88773w;

    /* renamed from: w1 */
    public float f88774w1;

    /* renamed from: x */
    public int f88775x;

    /* renamed from: x1 */
    public Object f88776x1;

    /* renamed from: y */
    public int f88777y;

    /* renamed from: y1 */
    public final int f88778y1;

    /* renamed from: z */
    public int f88779z;

    /* renamed from: z1 */
    public float f88780z1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.PdfNoteView$a */
    public class DialogInterfaceOnClickListenerC23746a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC23746a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialoginterface, int i11) {
            PdfNoteView.this.f88747k1 = null;
            PdfNoteView.this.postInvalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.PdfNoteView$b */
    public class DialogInterfaceOnClickListenerC23747b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC23747b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialoginterface, int i11) {
            PdfNoteView.this.m96069e0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.PdfNoteView$c */
    public class C23748c extends Thread {
        public C23748c(String name) {
            super(name);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            synchronized (PdfNoteView.this.f88769u) {
                PdfNoteView pdfNoteView = PdfNoteView.this;
                pdfNoteView.m96092p1(pdfNoteView.f88721c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.PdfNoteView$d */
    public class ViewOnClickListenerC23749d implements View.OnClickListener {
        public ViewOnClickListenerC23749d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PdfNoteView.this.m96061a0();
            PdfNoteView.this.m96096r1();
            PdfNoteView.this.m96102z0();
            PdfNoteView.this.f88717b = 0;
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.PdfNoteView$e */
    public class ViewOnClickListenerC23750e implements View.OnClickListener {
        public ViewOnClickListenerC23750e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (PdfNoteView.this.f88738h1 != null) {
                PdfNoteView.this.f88741i1 = 1;
                PdfNoteView.this.f88767t = 6;
                PdfNoteView.this.m96102z0();
                int i11 = PdfNoteView.this.f88775x;
                int i12 = PdfNoteView.this.f88777y;
                PdfNoteView pdfNoteView = PdfNoteView.this;
                pdfNoteView.f88679K1 = pdfNoteView.f88698T1.pageType;
                PdfNoteView pdfNoteView2 = PdfNoteView.this;
                pdfNoteView2.f88681L1 = pdfNoteView2.f88698T1.pageNo;
                HighLightInfo highLightInfo = new HighLightInfo();
                highLightInfo.pageType = PdfNoteView.this.f88698T1.pageType;
                highLightInfo.pageNo = PdfNoteView.this.f88698T1.pageNo;
                highLightInfo.imgWidth = i11;
                highLightInfo.imgHeight = i12;
                if (PdfNoteView.this.f88771v != null) {
                    highLightInfo.boxes = PdfNoteView.this.f88771v;
                } else if (PdfNoteView.this.f88714a0 != null) {
                    highLightInfo.boxes = new RectF[]{new RectF(PdfNoteView.this.f88714a0.left, PdfNoteView.this.f88714a0.top, PdfNoteView.this.f88714a0.right, PdfNoteView.this.f88714a0.bottom)};
                }
                synchronized (PdfNoteView.this.f88769u) {
                    try {
                        PdfNoteView.this.f88769u.size();
                        PdfNoteView.this.f88769u.add(highLightInfo);
                        PdfNoteView.this.f88771v = null;
                        PdfNoteView.this.f88773w = null;
                        PdfNoteView.this.postInvalidate();
                        PdfNoteView.this.f88738h1.m97196b(highLightInfo, Integer.toString(PdfNoteView.this.f88698T1.pageNo), Integer.toString(PdfNoteView.this.f88698T1.pageType), String.valueOf(i11), String.valueOf(i12));
                        PdfNoteView.this.f88717b = 0;
                        PdfNoteView pdfNoteView3 = PdfNoteView.this;
                        pdfNoteView3.f88760p1 = null;
                        pdfNoteView3.f88762q1 = null;
                    } catch (Throwable th2) {
                        NBSActionInstrumentation.onClickEventExit();
                        throw th2;
                    }
                }
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.PdfNoteView$f */
    public class ViewOnClickListenerC23751f implements View.OnClickListener {
        public ViewOnClickListenerC23751f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PdfNoteView.this.f88741i1 = 2;
            PdfNoteView.this.f88660B1.setVisibility(0);
            PdfNoteView.this.f88660B1.f88804a.setEnabled(true);
            PdfNoteView.this.m96102z0();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.PdfNoteView$g */
    public class ViewOnClickListenerC23752g implements View.OnClickListener {
        public ViewOnClickListenerC23752g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PdfNoteView.this.m96097s1();
            PdfNoteView.this.m96102z0();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.PdfNoteView$h */
    public class ViewOnClickListenerC23753h implements View.OnClickListener {
        public ViewOnClickListenerC23753h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PdfNoteView.this.m96072f1();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.PdfNoteView$i */
    public class ViewOnClickListenerC23754i implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.reader.note.PdfNoteView$i$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                if (which == 0) {
                    PdfNoteView.this.m96056X0(0);
                } else if (which == 1) {
                    PdfNoteView.this.m96056X0(1);
                } else {
                    if (which != 2) {
                        return;
                    }
                    PdfNoteView.this.m96056X0(2);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.reader.note.PdfNoteView$i$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ String[] f88790a;

            public b(final String[] val$arrayOfWeb) {
                this.f88790a = val$arrayOfWeb;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                PdfNoteView.this.m96058Y0(this.f88790a[which].toString());
                PdfNoteView.this.m96102z0();
            }
        }

        public ViewOnClickListenerC23754i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (PdfNoteView.this.f88754m2 != null && PdfNoteView.this.f88754m2.m97094a() != 0) {
                LinkedList<String> linkedListM97095b = PdfNoteView.this.f88754m2.m97095b();
                String[] strArr = new String[linkedListM97095b.size()];
                Iterator<String> it = linkedListM97095b.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    strArr[i11] = it.next();
                    i11++;
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(PdfNoteView.this.f88713a);
                builder.setTitle(PdfNoteView.this.f88713a.getString(C25727R.string.search_web_title));
                builder.setItems(strArr, new b(strArr));
                C6778g.m24682d().m24683a(builder.show());
            } else {
                Resources resources = PdfNoteView.this.f88713a.getResources();
                String[] strArr2 = {resources.getString(C25727R.string.search_web_zhizhen), resources.getString(C25727R.string.search_web_baidu), resources.getString(C25727R.string.search_web_google)};
                AlertDialog.Builder builder2 = new AlertDialog.Builder(PdfNoteView.this.f88713a);
                builder2.setTitle(resources.getString(C25727R.string.search_web_title));
                builder2.setItems(strArr2, new a());
                C6778g.m24682d().m24683a(builder2.show());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.PdfNoteView$j */
    public class ViewOnClickListenerC23755j implements View.OnClickListener {
        public ViewOnClickListenerC23755j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PdfNoteView.this.m96102z0();
            PdfNoteView.this.m96067d0();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.PdfNoteView$k */
    public class ViewOnClickListenerC23756k implements View.OnClickListener {
        public ViewOnClickListenerC23756k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            float f11 = PdfNoteView.this.f88775x;
            float f12 = PdfNoteView.this.f88777y;
            PdfNoteView.this.f88731f = r11.f88779z + 0.0f;
            PdfNoteView.this.f88734g = r11.f88657A + 0.0f;
            PdfNoteView.this.f88737h = r11.f88779z + f11;
            PdfNoteView.this.f88740i = r11.f88657A + f12;
            PdfNoteView pdfNoteView = PdfNoteView.this;
            pdfNoteView.f88771v = pdfNoteView.f88744j1.m96958b(PdfNoteView.this.f88725d - 1, 0.0f, 0.0f, f11, f12, PdfNoteView.this.f88775x, PdfNoteView.this.f88777y, PdfNoteView.this.f88698T1);
            if (PdfNoteView.this.f88771v != null) {
                PdfNoteView.this.f88692Q1 = 0;
                PdfNoteView.this.f88767t = 3;
                PdfNoteView.this.f88690P1 = true;
            } else {
                PdfNoteView.this.f88717b = 0;
                PdfNoteView.this.m96102z0();
            }
            PdfNoteView.this.invalidate();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.PdfNoteView$l */
    public class ViewOnClickListenerC23757l implements View.OnClickListener {
        public ViewOnClickListenerC23757l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            PdfNoteView.this.m96060Z0();
            if (C25727R.id.mNoteColorDlgToRed == id2) {
                PdfNoteView.this.f88722c0.setBackgroundResource(C25727R.drawable.stocke_red_bg_xml);
                PdfNoteView.this.f88758o1 = -2130771968;
            } else if (C25727R.id.mNoteColorDlgToGrn == id2) {
                PdfNoteView.this.f88662C0.setBackgroundResource(C25727R.drawable.stocke_grn_bg_xml);
                PdfNoteView.this.f88758o1 = -2143944893;
            } else if (C25727R.id.mNoteColorDlgToBlu == id2) {
                PdfNoteView.this.f88689P0.setBackgroundResource(C25727R.drawable.stocke_blue_bg_xml);
                PdfNoteView.this.f88758o1 = -2147483393;
            } else if (C25727R.id.mNoteColorDlgToBlk == id2) {
                PdfNoteView.this.f88702V0.setBackgroundResource(C25727R.drawable.stocke_blk_bg_xml);
                PdfNoteView.this.f88758o1 = Integer.MIN_VALUE;
            } else if (C25727R.id.mNoteColorDlgToYel == id2) {
                PdfNoteView.this.f88705W0.setBackgroundResource(C25727R.drawable.stocke_yel_bg_xml);
                PdfNoteView.this.f88758o1 = -2130706688;
            }
            if (PdfNoteView.this.f88769u != null && PdfNoteView.this.f88747k1 != null) {
                synchronized (PdfNoteView.this.f88769u) {
                    try {
                        Iterator it = PdfNoteView.this.f88769u.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            HighLightInfo highLightInfo = (HighLightInfo) it.next();
                            if (highLightInfo.mXmlSelf == PdfNoteView.this.f88747k1) {
                                highLightInfo.color = PdfNoteView.this.f88758o1;
                                PdfNoteView.this.f88738h1.m97220z(PdfNoteView.this.f88750l1, PdfNoteView.this.f88747k1, PdfNoteView.this.f88758o1);
                                PdfNoteView.this.postInvalidate();
                                break;
                            }
                        }
                    } catch (Throwable th2) {
                        NBSActionInstrumentation.onClickEventExit();
                        throw th2;
                    }
                }
            }
            if (PdfNoteView.this.f88718b0 != null && PdfNoteView.this.f88718b0.isShowing()) {
                PdfNoteView.this.f88718b0.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public PdfNoteView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f88717b = 0;
        this.f88767t = 0;
        this.f88775x = 0;
        this.f88777y = 0;
        this.f88779z = 0;
        this.f88657A = 0;
        this.f88668F = 2;
        this.f88672H = 1;
        this.f88674I = false;
        this.f88676J = false;
        this.f88693R = false;
        this.f88695S = false;
        this.f88697T = false;
        this.f88699U = false;
        this.f88701V = false;
        this.f88744j1 = null;
        this.f88760p1 = null;
        this.f88762q1 = null;
        this.f88764r1 = null;
        this.f88766s1 = 0.0f;
        this.f88768t1 = 0.0f;
        this.f88770u1 = 0.0f;
        this.f88772v1 = 0.0f;
        this.f88774w1 = 10.0f;
        this.f88778y1 = 50;
        this.f88780z1 = 0.0f;
        this.f88658A1 = 0.0f;
        this.f88675I1 = -1;
        this.f88677J1 = -1;
        this.f88679K1 = -1;
        this.f88681L1 = -1;
        this.f88683M1 = true;
        this.f88685N1 = 0.0f;
        this.f88687O1 = 0.0f;
        this.f88690P1 = false;
        this.f88692Q1 = 0;
        this.f88694R1 = false;
        this.f88700U1 = false;
        this.f88703V1 = false;
        this.f88724c2 = 100;
        this.f88727d2 = 45;
        this.f88730e2 = 0.0f;
        this.f88733f2 = 0.0f;
        this.f88736g2 = null;
        this.f88739h2 = 0;
        this.f88742i2 = false;
        this.f88745j2 = 0;
        this.f88751l2 = null;
        this.f88713a = context;
        m96029A0();
    }

    /* renamed from: t0 */
    public static Bitmap m96021t0(View view) {
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawingCache);
        view.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }

    /* renamed from: H0 */
    public void m96036H0() {
        this.f88767t = 0;
        PageInfo pageInfo = this.f88698T1;
        m96090o1(pageInfo.pageType, pageInfo.pageNo);
    }

    /* renamed from: J0 */
    public final boolean m96038J0(RectF[] boxes, float x11, float y11) {
        if (boxes == null || boxes.length == 0) {
            return false;
        }
        boolean z11 = false;
        float f11 = 0.0f;
        for (RectF rectF : boxes) {
            if (f11 == 0.0f || rectF.top < f11) {
                f11 = rectF.top;
                this.f88749l = rectF.left + this.f88779z;
                this.f88752m = this.f88657A + f11;
            }
            if (rectF.contains(x11, y11)) {
                z11 = true;
            }
        }
        return z11;
    }

    /* renamed from: P0 */
    public final RectF m96044P0(float x11, float y11) {
        int i11 = 0;
        while (i11 < 3) {
            RectF rectFM96043O0 = m96043O0(x11, i11 == 0 ? y11 : i11 == 1 ? 10.0f + y11 : i11 == 2 ? y11 - 10.0f : 0.0f);
            if (rectFM96043O0 != null) {
                return rectFM96043O0;
            }
            i11++;
        }
        return null;
    }

    /* renamed from: R0 */
    public boolean m96046R0(float x11, float y11) {
        this.f88767t = 1;
        this.f88671G1 = -1;
        this.f88665D1 = false;
        this.f88692Q1 = 0;
        this.f88725d = this.f88698T1.pageNo;
        this.f88714a0 = null;
        this.f88731f = 0.0f;
        this.f88734g = 0.0f;
        this.f88737h = 0.0f;
        this.f88740i = 0.0f;
        this.f88663C1 = "";
        this.f88690P1 = false;
        return m96045Q0(x11 - this.f88779z, y11 - this.f88657A);
    }

    /* renamed from: S0 */
    public final RectF m96047S0(WordInfo[] wis, float x11, float y11) {
        int i11;
        RectF rectF = null;
        if (wis != null) {
            int length = wis.length;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            for (WordInfo wordInfo : wis) {
                i13++;
                RectF rectF2 = new RectF(wordInfo.f9947x0, wordInfo.f9949y0, wordInfo.f9948x1, wordInfo.f9950y1);
                if (rectF == null || i14 >= 3) {
                    boolean zContains = rectF2.contains(x11, y11);
                    if (rectF == null && zContains) {
                        rectF = new RectF(rectF2);
                        i12 = i13;
                    }
                } else {
                    i14++;
                    rectF.union(rectF2);
                }
            }
            if (i12 > 0 && length >= i12 && (i11 = (length - i12) + 1) < 4) {
                if (length >= 4) {
                    for (int i15 = (i12 - (4 - i11)) - 1; i15 < i12 - 1; i15++) {
                        WordInfo wordInfo2 = wis[i15];
                        RectF rectF3 = new RectF(wordInfo2.f9947x0, wordInfo2.f9949y0, wordInfo2.f9948x1, wordInfo2.f9950y1);
                        if (rectF != null) {
                            rectF.union(rectF3);
                        }
                    }
                } else {
                    for (WordInfo wordInfo3 : wis) {
                        RectF rectF4 = new RectF(wordInfo3.f9947x0, wordInfo3.f9949y0, wordInfo3.f9948x1, wordInfo3.f9950y1);
                        if (rectF != null) {
                            rectF.union(rectF4);
                        }
                    }
                }
            }
        }
        return rectF;
    }

    /* renamed from: T0 */
    public final RectF m96048T0(WordInfo[] wis, float x11, float y11) {
        int i11 = 0;
        while (i11 < 3) {
            RectF rectFM96047S0 = m96047S0(wis, i11 == 0 ? x11 : i11 == 1 ? 2.0f + x11 : i11 == 2 ? x11 - 2.0f : 0.0f, y11);
            if (rectFM96047S0 != null) {
                return rectFM96047S0;
            }
            i11++;
        }
        return null;
    }

    /* renamed from: U0 */
    public RectF m96050U0(WordInfo[] wis, float x11, float y11) {
        RectF rectF = null;
        if (wis != null) {
            for (WordInfo wordInfo : wis) {
                RectF rectF2 = new RectF(wordInfo.f9947x0, wordInfo.f9949y0, wordInfo.f9948x1, wordInfo.f9950y1);
                boolean zContains = rectF2.contains(x11, y11);
                if (rectF == null && zContains) {
                    rectF = new RectF(rectF2);
                }
            }
        }
        return rectF;
    }

    /* renamed from: W */
    public void m96053W() {
        this.f88773w = null;
        this.f88671G1 = -1;
        if (this.f88767t == 0) {
            return;
        }
        this.f88767t = 0;
        this.f88771v = null;
        this.f88747k1 = null;
        this.f88750l1 = null;
        m96102z0();
        postInvalidate();
    }

    /* renamed from: i1 */
    public void m96078i1(float x11, float y11) {
        this.f88767t = 1;
        this.f88671G1 = -1;
        this.f88665D1 = false;
        this.f88692Q1 = 0;
        this.f88725d = this.f88698T1.pageNo;
        this.f88714a0 = null;
        this.f88731f = 0.0f;
        this.f88734g = 0.0f;
        this.f88737h = 0.0f;
        this.f88740i = 0.0f;
        this.f88663C1 = "";
        this.f88690P1 = false;
        if (!m96045Q0(x11 - this.f88779z, y11 - this.f88657A)) {
            this.f88659B.setEmpty();
            this.f88661C.setEmpty();
            if (this.f88704W != null) {
                this.f88714a0 = m96044P0(x11 - this.f88779z, y11 - this.f88657A);
            }
            RectF rectF = this.f88714a0;
            if (rectF == null) {
                this.f88731f = this.f88779z;
                this.f88734g = this.f88657A;
                this.f88737h = r1 + this.f88775x;
                this.f88740i = r3 + this.f88777y;
                this.f88760p1 = null;
                this.f88762q1 = null;
                m96096r1();
                this.f88749l = x11;
                this.f88752m = y11;
                this.f88692Q1 = 1;
                if (!this.f88700U1) {
                    m96074g1(2);
                }
            } else {
                this.f88755n = x11;
                this.f88757o = y11;
                float f11 = rectF.left;
                int i11 = this.f88779z;
                this.f88731f = i11 + f11;
                float f12 = rectF.top;
                int i12 = this.f88657A;
                this.f88734g = i12 + f12;
                this.f88737h = rectF.right + i11;
                this.f88740i = rectF.bottom + i12;
                this.f88760p1 = rectF;
                this.f88762q1 = rectF;
                RectF rectF2 = this.f88659B;
                float f13 = f11 - 1.0f;
                rectF2.left = f13;
                rectF2.right = f13 + this.f88680L;
                int i13 = this.f88682M;
                float f14 = (f12 - i13) - 1.0f;
                rectF2.top = f14;
                rectF2.bottom = f14 + i13;
            }
        }
        postInvalidate();
    }

    /* renamed from: j1 */
    public void m96080j1(MotionEvent e11) {
        this.f88700U1 = false;
        this.f88703V1 = false;
        this.f88699U = true;
        this.f88706W1.m95934f();
        RectF rectF = this.f88714a0;
        if (rectF != null) {
            this.f88733f2 = rectF.height();
            this.f88730e2 = this.f88714a0.width();
        }
        m96078i1(this.f88710Y1, this.f88712Z1);
        if (this.f88714a0 != null) {
            m96074g1(0);
        } else {
            m96074g1(2);
        }
        setMode(1);
    }

    /* renamed from: o0 */
    public final void m96089o0(float x11, float y11) {
        this.f88767t = 1;
        this.f88671G1 = -1;
        this.f88665D1 = false;
        this.f88692Q1 = 0;
        this.f88725d = this.f88698T1.pageNo;
        this.f88714a0 = null;
        this.f88690P1 = false;
        if (m96045Q0(x11 - this.f88779z, y11 - this.f88657A)) {
            return;
        }
        if (this.f88704W != null) {
            this.f88714a0 = m96044P0(x11 - this.f88779z, y11 - this.f88657A);
        }
        if (this.f88714a0 != null) {
            postInvalidate();
        }
    }

    /* renamed from: o1 */
    public synchronized void m96090o1(int pageType, int pageNo) {
        Thread thread = this.f88696S1;
        if (thread != null) {
            try {
                thread.join();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            this.f88696S1 = null;
            if (this.f88771v == null && this.f88714a0 == null) {
                m96102z0();
            }
            PageInfo pageInfo = new PageInfo();
            pageInfo.pageNo = pageNo;
            pageInfo.pageType = pageType;
            this.f88721c = pageInfo;
            C23748c c23748c = new C23748c("updatePdfNoteThread");
            this.f88696S1 = c23748c;
            c23748c.start();
        } else {
            if (this.f88771v == null) {
                m96102z0();
            }
            PageInfo pageInfo2 = new PageInfo();
            pageInfo2.pageNo = pageNo;
            pageInfo2.pageType = pageType;
            this.f88721c = pageInfo2;
            C23748c c23748c2 = new C23748c("updatePdfNoteThread");
            this.f88696S1 = c23748c2;
            c23748c2.start();
        }
    }

    /* renamed from: s1 */
    public final void m96097s1() {
        this.f88665D1 = true;
        this.f88660B1.setText(this.f88756n1);
        this.f88660B1.setVisibility(0);
        if (this.f88683M1) {
            this.f88660B1.f88804a.setEnabled(true);
        } else {
            this.f88660B1.f88804a.setEnabled(false);
        }
    }

    /* renamed from: s0 */
    public static Bitmap m96019s0(Bitmap bitmap, float roundPX) {
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, roundPX, roundPX, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    /* renamed from: w0 */
    public static int m96025w0(View v11) {
        Rect rect = new Rect();
        v11.getRootView().getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        if (i11 < 0) {
            return 0;
        }
        return i11;
    }

    /* renamed from: A0 */
    public final void m96029A0() {
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(this.f88713a.getResources(), C25727R.drawable.pstart);
        this.f88664D = bitmapDecodeResource;
        this.f88680L = bitmapDecodeResource.getWidth();
        this.f88682M = this.f88664D.getHeight();
        Bitmap bitmapDecodeResource2 = NBSBitmapFactoryInstrumentation.decodeResource(this.f88713a.getResources(), C25727R.drawable.pend);
        this.f88666E = bitmapDecodeResource2;
        this.f88684N = bitmapDecodeResource2.getWidth();
        this.f88686O = this.f88666E.getHeight();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 4;
        this.f88669F1 = NBSBitmapFactoryInstrumentation.decodeResource(this.f88713a.getResources(), C25727R.drawable.note_tag_icon_yel, options);
        this.f88728e = new Paint();
        Paint paint = new Paint();
        this.f88670G = paint;
        paint.setColor(-15368745);
        this.f88659B = new RectF();
        this.f88661C = new RectF();
        this.f88741i1 = 0;
        this.f88769u = new ArrayList<>();
        this.f88665D1 = false;
        this.f88753m1 = 0;
        this.f88756n1 = "";
        this.f88747k1 = null;
        this.f88750l1 = null;
        this.f88758o1 = -2130706688;
        this.f88776x1 = new Object();
        this.f88671G1 = -1;
        this.f88673H1 = new PageInfo();
        this.f88675I1 = -1;
        this.f88677J1 = -1;
        this.f88692Q1 = 0;
        try {
            this.f88754m2 = new C23884i(this.f88713a);
        } catch (FileNotFoundException unused) {
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: B0 */
    public boolean m96030B0() {
        PopupWindow popupWindow = this.f88707X0;
        return popupWindow != null && popupWindow.isShowing();
    }

    /* renamed from: C0 */
    public boolean m96031C0(float x11, float y11) {
        return m96042N0(x11 - this.f88779z, y11 - this.f88657A);
    }

    /* renamed from: D0 */
    public boolean m96032D0(float x11, float y11) {
        if (this.f88717b != 1 || this.f88747k1 == null) {
            return false;
        }
        this.f88694R1 = true;
        this.f88759p = x11;
        this.f88761q = y11;
        postInvalidate();
        return true;
    }

    /* renamed from: F0 */
    public void m96034F0(MotionEvent e11) throws DOMException {
        Element element;
        if (this.f88767t == 1) {
            if (this.f88714a0 != null) {
                m96074g1(0);
                return;
            }
            if (this.f88694R1) {
                ArrayList<HighLightInfo> arrayList = this.f88769u;
                if (arrayList != null && arrayList.size() > 0) {
                    Iterator<HighLightInfo> it = this.f88769u.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        HighLightInfo next = it.next();
                        if (next != null && (element = this.f88747k1) != null && element == next.mXmlSelf) {
                            float f11 = next.imgWidth / this.f88775x;
                            float f12 = (this.f88759p - this.f88779z) * f11;
                            next.startX = f12;
                            float f13 = (this.f88761q - this.f88657A) * f11;
                            next.startY = f13;
                            this.f88738h1.m97194A(this.f88750l1, element, f12, f13);
                            break;
                        }
                    }
                }
                this.f88750l1 = null;
                this.f88747k1 = null;
                this.f88694R1 = false;
                this.f88717b = 0;
            }
        }
    }

    /* renamed from: G0 */
    public void m96035G0(MotionEvent e11) {
        Rect rect = new Rect(((int) this.f88710Y1) - 50, ((int) this.f88712Z1) - 50, ((int) this.f88716a2) + 50, ((int) this.f88720b2) + 50);
        this.f88710Y1 = (int) e11.getX();
        this.f88712Z1 = (int) e11.getY();
        float f11 = this.f88710Y1;
        this.f88716a2 = f11;
        this.f88720b2 = f11;
        rect.union(((int) f11) - 50, ((int) r1) - 50, ((int) f11) + 50, ((int) f11) + 50);
        invalidate(rect);
        if (this.f88700U1) {
            m96089o0(e11.getX(), e11.getY());
        }
    }

    /* renamed from: I0 */
    public final boolean m96037I0(float x11, float y11) {
        ArrayList<HighLightInfo> arrayList = this.f88769u;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        Iterator<HighLightInfo> it = this.f88769u.iterator();
        while (it.hasNext()) {
            HighLightInfo next = it.next();
            RectF[] rectFArrDealBoxesSpace = next.dealBoxesSpace((int) C6514d.m23592a(this.f88713a, 8.0f));
            if (rectFArrDealBoxesSpace != null && m96038J0(rectFArrDealBoxesSpace, x11, y11)) {
                this.f88753m1 = next.noteType;
                this.f88756n1 = next.noteText;
                this.f88747k1 = next.mXmlSelf;
                this.f88750l1 = next.mXmlParent;
                return true;
            }
        }
        return false;
    }

    /* renamed from: K0 */
    public final boolean m96039K0(float x11, float y11) {
        ArrayList<HighLightInfo> arrayList = this.f88769u;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        Iterator<HighLightInfo> it = this.f88769u.iterator();
        while (it.hasNext()) {
            RectF[] rectFArrDealBoxesSpace = it.next().dealBoxesSpace((int) C6514d.m23592a(this.f88713a, 8.0f));
            if (rectFArrDealBoxesSpace != null && m96038J0(rectFArrDealBoxesSpace, x11, y11)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: L0 */
    public final RectF m96040L0(float x11, float y11) {
        BlockInfo[] blockInfoArr;
        LineInfo[] lineInfoArr;
        PageWordInfo pageWordInfo = this.f88704W;
        if (pageWordInfo == null || (blockInfoArr = pageWordInfo.blocks) == null) {
            return null;
        }
        for (BlockInfo blockInfo : blockInfoArr) {
            float f11 = blockInfo.f9933x0;
            int i11 = this.f88779z;
            float f12 = f11 + i11;
            float f13 = blockInfo.f9935y0;
            int i12 = this.f88657A;
            if (new RectF(f12, f13 + i12, blockInfo.f9934x1 + i11, blockInfo.f9936y1 + i12).contains(x11, y11) && (lineInfoArr = blockInfo.lines) != null) {
                for (LineInfo lineInfo : lineInfoArr) {
                    float f14 = lineInfo.f9937x0;
                    int i13 = this.f88779z;
                    float f15 = lineInfo.f9939y0;
                    int i14 = this.f88657A;
                    RectF rectF = new RectF(f14 + i13, f15 + i14, lineInfo.f9938x1 + i13, lineInfo.f9940y1 + i14);
                    if (rectF.contains(x11, y11)) {
                        return rectF;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: M0 */
    public final boolean m96041M0(float x11, float y11) {
        ArrayList<HighLightInfo> arrayList = this.f88769u;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        Iterator<HighLightInfo> it = this.f88769u.iterator();
        while (it.hasNext()) {
            HighLightInfo next = it.next();
            RectF rectF = next.noteTagRect;
            if (rectF != null && rectF.contains(x11, y11)) {
                this.f88753m1 = next.noteType;
                this.f88756n1 = next.noteText;
                this.f88747k1 = next.mXmlSelf;
                this.f88750l1 = next.mXmlParent;
                return true;
            }
        }
        return false;
    }

    /* renamed from: N0 */
    public final boolean m96042N0(float x11, float y11) {
        ArrayList<HighLightInfo> arrayList = this.f88769u;
        boolean z11 = false;
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<HighLightInfo> it = this.f88769u.iterator();
            while (it.hasNext()) {
                RectF rectF = it.next().noteTagRect;
                if (rectF != null && rectF.contains(x11, y11)) {
                    z11 = true;
                }
            }
        }
        return !z11 ? m96039K0(x11, y11) : z11;
    }

    /* renamed from: O0 */
    public final RectF m96043O0(float x11, float y11) {
        BlockInfo[] blockInfoArr;
        LineInfo[] lineInfoArr;
        SpanInfo[] spanInfoArr;
        WordInfo[] wordInfoArr;
        PageWordInfo pageWordInfo = this.f88704W;
        if (pageWordInfo == null || (blockInfoArr = pageWordInfo.blocks) == null) {
            return null;
        }
        int length = blockInfoArr.length;
        int i11 = 0;
        while (i11 < length) {
            BlockInfo blockInfo = blockInfoArr[i11];
            if (new RectF(blockInfo.f9933x0, blockInfo.f9935y0, blockInfo.f9934x1, blockInfo.f9936y1).contains(x11, y11) && (lineInfoArr = blockInfo.lines) != null) {
                int length2 = lineInfoArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    LineInfo lineInfo = lineInfoArr[i12];
                    if (new RectF(lineInfo.f9937x0, lineInfo.f9939y0, lineInfo.f9938x1, lineInfo.f9940y1).contains(x11, y11) && (spanInfoArr = lineInfo.spans) != null) {
                        int length3 = spanInfoArr.length;
                        int i13 = 0;
                        while (i13 < length3) {
                            SpanInfo spanInfo = spanInfoArr[i13];
                            BlockInfo[] blockInfoArr2 = blockInfoArr;
                            int i14 = length;
                            if (new RectF(spanInfo.f9943x0, spanInfo.f9945y0, spanInfo.f9944x1, spanInfo.f9946y1).contains(x11, y11) && (wordInfoArr = spanInfo.words) != null) {
                                return !this.f88703V1 ? m96048T0(wordInfoArr, x11, y11) : m96050U0(wordInfoArr, x11, y11);
                            }
                            i13++;
                            blockInfoArr = blockInfoArr2;
                            length = i14;
                        }
                    }
                    i12++;
                    blockInfoArr = blockInfoArr;
                    length = length;
                }
            }
            i11++;
            blockInfoArr = blockInfoArr;
            length = length;
        }
        return null;
    }

    /* renamed from: Q0 */
    public final boolean m96045Q0(float x11, float y11) {
        ArrayList<HighLightInfo> arrayList = this.f88769u;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        Iterator<HighLightInfo> it = this.f88769u.iterator();
        while (it.hasNext()) {
            HighLightInfo next = it.next();
            RectF rectF = next.noteTagRect;
            if (next.endX < 0.0f && next.endY < 0.0f && rectF != null && rectF.contains(x11, y11)) {
                this.f88753m1 = next.noteType;
                this.f88756n1 = next.noteText;
                this.f88747k1 = next.mXmlSelf;
                this.f88750l1 = next.mXmlParent;
                return true;
            }
        }
        return false;
    }

    /* renamed from: U */
    public final void m96049U(int width, int height) {
        int size = this.f88769u.size();
        if (size <= 0 || width <= 0) {
            return;
        }
        for (int i11 = 0; i11 < size; i11++) {
            HighLightInfo highLightInfo = this.f88769u.get(i11);
            int i12 = highLightInfo.imgWidth;
            float f11 = highLightInfo.endX;
            if (f11 > 0.0f) {
                float f12 = highLightInfo.endY;
                if (f12 > 0.0f) {
                    float f13 = width / i12;
                    float f14 = (highLightInfo.startX * f13) + 1.0f;
                    float f15 = (highLightInfo.startY * f13) + 1.0f;
                    float f16 = (f11 * f13) - 1.0f;
                    float f17 = (f12 * f13) - 1.0f;
                    if (this.f88667E1 == 100) {
                        this.f88725d = this.f88673H1.pageNo;
                    } else {
                        C23876b c23876b = this.f88744j1;
                        PageInfo pageInfo = this.f88673H1;
                        this.f88725d = c23876b.m96983j0(pageInfo.pageType, pageInfo.pageNo);
                    }
                    RectF[] rectFArrM96958b = this.f88744j1.m96958b(this.f88725d - 1, f14, f15, f16, f17, width, height, this.f88721c);
                    if (rectFArrM96958b != null) {
                        highLightInfo.boxes = rectFArrM96958b;
                    }
                }
            }
        }
        PageInfo pageInfo2 = this.f88698T1;
        if (pageInfo2 != null) {
            int i13 = pageInfo2.pageType;
            PageInfo pageInfo3 = this.f88673H1;
            int i14 = pageInfo3.pageType;
            if (i13 == i14) {
                int i15 = pageInfo2.pageNo;
                int i16 = pageInfo3.pageNo;
                if (i15 == i16) {
                    this.f88679K1 = i14;
                    this.f88681L1 = i16;
                    if (this.f88717b == 0) {
                        this.f88767t = 6;
                        return;
                    }
                    return;
                }
            }
        }
        this.f88769u.clear();
    }

    /* renamed from: V */
    public void m96051V() {
        ArrayList<HighLightInfo> arrayList = this.f88769u;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f88769u.clear();
            }
        }
    }

    /* renamed from: V0 */
    public void m96052V0(String noteText) {
        ArrayList<HighLightInfo> arrayList = this.f88769u;
        if (arrayList == null) {
            return;
        }
        synchronized (arrayList) {
            try {
                if (this.f88738h1 != null && noteText != null) {
                    this.f88663C1 = noteText;
                    if (this.f88665D1) {
                        ArrayList<HighLightInfo> arrayList2 = this.f88769u;
                        if (arrayList2 != null && this.f88747k1 != null) {
                            Iterator<HighLightInfo> it = arrayList2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                HighLightInfo next = it.next();
                                Element element = next.mXmlSelf;
                                Element element2 = this.f88747k1;
                                if (element == element2) {
                                    next.noteText = noteText;
                                    this.f88738h1.m97195B(this.f88750l1, element2, noteText);
                                    break;
                                }
                            }
                        }
                        this.f88747k1 = null;
                        this.f88750l1 = null;
                        this.f88665D1 = false;
                    } else {
                        int i11 = this.f88775x;
                        int i12 = this.f88777y;
                        PageInfo pageInfo = this.f88698T1;
                        this.f88679K1 = pageInfo.pageType;
                        this.f88681L1 = pageInfo.pageNo;
                        HighLightInfo highLightInfo = new HighLightInfo();
                        highLightInfo.noteType = 2;
                        highLightInfo.noteText = noteText;
                        PageInfo pageInfo2 = this.f88698T1;
                        highLightInfo.pageType = pageInfo2.pageType;
                        highLightInfo.pageNo = pageInfo2.pageNo;
                        highLightInfo.imgWidth = i11;
                        highLightInfo.imgHeight = i12;
                        RectF[] rectFArr = this.f88771v;
                        if (rectFArr != null) {
                            highLightInfo.boxes = rectFArr;
                        } else if (this.f88714a0 != null) {
                            RectF rectF = this.f88714a0;
                            highLightInfo.boxes = new RectF[]{new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom)};
                        }
                        this.f88769u.size();
                        this.f88769u.add(highLightInfo);
                        this.f88771v = null;
                        this.f88773w = null;
                        this.f88738h1.m97196b(highLightInfo, Integer.toString(this.f88698T1.pageNo), Integer.toString(this.f88698T1.pageType), String.valueOf(i11), String.valueOf(i12));
                        this.f88717b = 0;
                        this.f88760p1 = null;
                        this.f88762q1 = null;
                    }
                    this.f88767t = 6;
                    postInvalidate();
                    m96102z0();
                    this.f88692Q1 = 0;
                }
            } finally {
            }
        }
    }

    /* renamed from: X */
    public final void m96055X(RectF rect) {
        RectF rectF = this.f88760p1;
        if (rectF == null) {
            this.f88760p1 = rect;
            return;
        }
        float f11 = rectF.top - rect.top;
        if (f11 > 0.0f) {
            if (f11 > 5.0f) {
                this.f88760p1 = rect;
                return;
            } else {
                if (rectF.left > rect.left) {
                    this.f88760p1 = rect;
                    return;
                }
                return;
            }
        }
        if (f11 >= 0.0f) {
            if (rectF.left > rect.left) {
                this.f88760p1 = rect;
            }
        } else {
            if (Math.abs(f11) > 5.0f || this.f88760p1.left <= rect.left) {
                return;
            }
            this.f88760p1 = rect;
        }
    }

    /* renamed from: Y */
    public final void m96057Y(RectF rect) {
        RectF rectF = this.f88762q1;
        if (rectF == null) {
            this.f88762q1 = rect;
            return;
        }
        float f11 = rect.bottom - rectF.bottom;
        if (f11 > 0.0f) {
            if (f11 > 5.0f) {
                this.f88762q1 = rect;
                return;
            } else {
                if (rectF.right < rect.right) {
                    this.f88762q1 = rect;
                    return;
                }
                return;
            }
        }
        if (f11 >= 0.0f) {
            if (rectF.right < rect.right) {
                this.f88762q1 = rect;
            }
        } else {
            if (Math.abs(f11) > 5.0f || this.f88762q1.right >= rect.right) {
                return;
            }
            this.f88762q1 = rect;
        }
    }

    /* renamed from: Z */
    public final void m96059Z() {
        PageInfo pageInfo = this.f88698T1;
        int i11 = pageInfo.pageNo;
        this.f88725d = i11;
        this.f88678K = this.f88775x / this.f88744j1.m97007r0(i11 - 1, pageInfo).x;
    }

    /* renamed from: Z0 */
    public final void m96060Z0() {
        this.f88702V0.setBackgroundColor(-16777216);
        this.f88722c0.setBackgroundColor(SupportMenu.CATEGORY_MASK);
        this.f88705W0.setBackgroundColor(-256);
        this.f88662C0.setBackgroundColor(-16711936);
        this.f88689P0.setBackgroundColor(-16776961);
    }

    /* renamed from: a1 */
    public void m96062a1(int pageType, int pageNum) {
        if (this.f88698T1 == null) {
            this.f88698T1 = new PageInfo();
        }
        PageInfo pageInfo = this.f88698T1;
        pageInfo.pageType = pageType;
        pageInfo.pageNo = pageNum;
        invalidate();
    }

    /* renamed from: b0 */
    public void m96063b0(HighLightInfo hli) {
        ArrayList<HighLightInfo> arrayList = this.f88769u;
        if (arrayList == null) {
            return;
        }
        synchronized (arrayList) {
            try {
                ArrayList<HighLightInfo> arrayList2 = this.f88769u;
                if (arrayList2 == null) {
                    return;
                }
                Iterator<HighLightInfo> it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (it.next().mXmlSelf == hli.mXmlSelf) {
                        it.remove();
                        postInvalidate();
                        break;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b1 */
    public void m96064b1(int left, int top2, int width, int height, PageInfo pageInfo) {
        boolean z11;
        if (this.f88775x == width && this.f88777y == height) {
            z11 = false;
        } else {
            this.f88775x = width;
            this.f88777y = height;
            z11 = true;
        }
        if (pageInfo != null && !pageInfo.equals(this.f88673H1)) {
            m96062a1(pageInfo.pageType, pageInfo.pageNo);
            m96090o1(pageInfo.pageType, pageInfo.pageNo);
        } else {
            if (z11 && this.f88769u != null) {
                m96049U(width, height);
            }
            m96066c1(left, top2);
        }
    }

    /* renamed from: c0 */
    public void m96065c0() {
        ArrayList<HighLightInfo> arrayList = this.f88769u;
        if (arrayList == null) {
            return;
        }
        synchronized (arrayList) {
            try {
                ArrayList<HighLightInfo> arrayList2 = this.f88769u;
                if (arrayList2 == null) {
                    return;
                }
                arrayList2.clear();
                postInvalidate();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c1 */
    public void m96066c1(int left, int top2) {
        this.f88779z = left;
        this.f88657A = top2;
    }

    /* renamed from: d0 */
    public void m96067d0() {
        if (this.f88769u == null || this.f88747k1 == null) {
            return;
        }
        this.f88665D1 = false;
        String str = this.f88756n1;
        if (str == null || str.length() <= 0) {
            m96069e0();
        } else {
            C6778g.m24682d().m24683a(new AlertDialog.Builder(getContext()).setTitle(C25727R.string.warning).setMessage(C25727R.string.delete_pdf_note_tip).setPositiveButton(R.string.yes, new DialogInterfaceOnClickListenerC23747b()).setNegativeButton(R.string.no, new DialogInterfaceOnClickListenerC23746a()).show());
        }
    }

    /* renamed from: e0 */
    public final void m96069e0() {
        ArrayList<HighLightInfo> arrayList = this.f88769u;
        if (arrayList == null || this.f88747k1 == null) {
            return;
        }
        synchronized (arrayList) {
            try {
                Iterator<HighLightInfo> it = this.f88769u.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    HighLightInfo next = it.next();
                    Element element = next.mXmlSelf;
                    if (element == this.f88747k1) {
                        this.f88738h1.m97211q(next.mXmlParent, element);
                        it.remove();
                        this.f88747k1 = null;
                        postInvalidate();
                        break;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e1 */
    public void m96070e1() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.f88713a.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this.f88735g1, 0);
        }
    }

    /* renamed from: f0 */
    public void m96071f0() {
        Bitmap bitmap = this.f88736g2;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f88736g2.recycle();
        this.f88736g2 = null;
    }

    /* renamed from: f1 */
    public final void m96072f1() {
        PopupWindow popupWindow = this.f88718b0;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.f88718b0.dismiss();
            return;
        }
        View viewInflate = LayoutInflater.from(this.f88713a).inflate(C25727R.layout.note_color_dlg, (ViewGroup) null);
        this.f88722c0 = (ImageButton) viewInflate.findViewById(C25727R.id.mNoteColorDlgToRed);
        this.f88705W0 = (ImageButton) viewInflate.findViewById(C25727R.id.mNoteColorDlgToYel);
        this.f88689P0 = (ImageButton) viewInflate.findViewById(C25727R.id.mNoteColorDlgToBlu);
        this.f88662C0 = (ImageButton) viewInflate.findViewById(C25727R.id.mNoteColorDlgToGrn);
        this.f88702V0 = (ImageButton) viewInflate.findViewById(C25727R.id.mNoteColorDlgToBlk);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C25727R.id.note_color_win_back);
        this.f88748k2 = linearLayout;
        if (this.f88745j2 == 1) {
            linearLayout.setBackgroundResource(C25727R.drawable.epub_lum_back_nightmode);
        } else {
            linearLayout.setBackgroundResource(C25727R.drawable.epub_lum_back);
        }
        ViewOnClickListenerC23757l viewOnClickListenerC23757l = new ViewOnClickListenerC23757l();
        this.f88702V0.setOnClickListener(viewOnClickListenerC23757l);
        this.f88722c0.setOnClickListener(viewOnClickListenerC23757l);
        this.f88689P0.setOnClickListener(viewOnClickListenerC23757l);
        this.f88662C0.setOnClickListener(viewOnClickListenerC23757l);
        this.f88705W0.setOnClickListener(viewOnClickListenerC23757l);
        this.f88718b0 = new PopupWindow(viewInflate, -2, -2);
        this.f88718b0.setBackgroundDrawable(new ColorDrawable(686869));
        this.f88718b0.setFocusable(true);
        if (this.f88707X0 == null) {
            return;
        }
        this.f88718b0.showAtLocation(this, 0, (int) this.f88749l, ((int) this.f88752m) - 60);
        C6778g.m24682d().m24684b(this.f88718b0);
    }

    /* renamed from: g0 */
    public final void m96073g0(Canvas canvas) {
        RectF rectF = this.f88714a0;
        float f11 = rectF.left;
        int i11 = this.f88779z;
        float f12 = rectF.top;
        int i12 = this.f88657A;
        float f13 = rectF.right + i11;
        float f14 = rectF.bottom + i12;
        float f15 = f14 + 1.0f;
        canvas.drawRect(new RectF(f13 - 1.0f, f14 - ((rectF.height() * 3.0f) / 4.0f), f13 + 1.0f, f15), this.f88670G);
        canvas.drawBitmap(this.f88666E, (f13 - this.f88684N) + 1.0f, f15, this.f88728e);
        RectF rectF2 = this.f88661C;
        int i13 = this.f88684N;
        float f16 = (f13 - i13) + 1.0f;
        rectF2.left = f16;
        rectF2.right = f16 + i13;
        rectF2.top = f15;
        rectF2.bottom = f15 + this.f88686O;
        this.f88743j = f13;
        this.f88746k = f14;
    }

    /* renamed from: g1 */
    public void m96074g1(int type) {
        int iM23592a;
        float fM23592a;
        float fM23592a2;
        int i11;
        float f11;
        float fM23592a3;
        this.f88671G1 = type;
        PopupWindow popupWindow = this.f88707X0;
        if (popupWindow != null) {
            popupWindow.dismiss();
            this.f88707X0 = null;
        }
        View viewInflate = ((LayoutInflater) this.f88713a.getSystemService("layout_inflater")).inflate(C25727R.layout.book_note_menu_popup_pdf, (ViewGroup) null);
        this.f88709Y0 = (Button) viewInflate.findViewById(C25727R.id.btn_copy);
        this.f88711Z0 = (Button) viewInflate.findViewById(C25727R.id.btn_highlight);
        this.f88715a1 = (Button) viewInflate.findViewById(C25727R.id.btn_note_text);
        this.f88719b1 = (Button) viewInflate.findViewById(C25727R.id.btn_search);
        this.f88723c1 = (Button) viewInflate.findViewById(C25727R.id.btn_select_all);
        this.f88726d1 = (Button) viewInflate.findViewById(C25727R.id.btn_view_note_text);
        this.f88729e1 = (Button) viewInflate.findViewById(C25727R.id.btn_color);
        this.f88732f1 = (Button) viewInflate.findViewById(C25727R.id.btn_delete);
        this.f88707X0 = new PopupWindow(viewInflate, -2, -2);
        if (type == 1) {
            this.f88709Y0.setVisibility(8);
            this.f88711Z0.setVisibility(8);
            this.f88715a1.setVisibility(8);
            this.f88719b1.setVisibility(8);
            this.f88729e1.setVisibility(0);
            this.f88732f1.setVisibility(0);
            this.f88726d1.setVisibility(0);
            if (!this.f88683M1) {
                this.f88729e1.setVisibility(8);
                this.f88732f1.setVisibility(8);
                String string = this.f88713a.getString(C25727R.string.view_note_text_no_edit);
                if (string != null && string.length() > 0) {
                    this.f88726d1.setText(string);
                }
            }
            iM23592a = (int) this.f88749l;
            f11 = (int) this.f88752m;
            fM23592a3 = C6514d.m23592a(this.f88713a, 60.0f);
        } else {
            if (type != 2) {
                if (this.f88699U) {
                    iM23592a = (int) (((int) this.f88755n) - C6514d.m23592a(this.f88713a, 95.0f));
                    fM23592a = ((int) this.f88757o) - C6514d.m23592a(this.f88713a, 60.0f);
                    fM23592a2 = this.f88682M;
                } else {
                    iM23592a = (int) (((int) this.f88659B.left) - C6514d.m23592a(this.f88713a, 95.0f));
                    fM23592a = (int) this.f88659B.top;
                    fM23592a2 = C6514d.m23592a(this.f88713a, 60.0f);
                }
                i11 = (int) (fM23592a - fM23592a2);
                if (iM23592a < 0) {
                    iM23592a = 0;
                }
                if (i11 < 0) {
                    i11 = 0;
                }
                this.f88699U = false;
                this.f88707X0.showAtLocation(this, 0, iM23592a, i11);
                C6778g.m24682d().m24684b(this.f88707X0);
                this.f88709Y0.setOnClickListener(new ViewOnClickListenerC23749d());
                this.f88711Z0.setOnClickListener(new ViewOnClickListenerC23750e());
                this.f88715a1.setOnClickListener(new ViewOnClickListenerC23751f());
                this.f88726d1.setOnClickListener(new ViewOnClickListenerC23752g());
                this.f88729e1.setOnClickListener(new ViewOnClickListenerC23753h());
                this.f88719b1.setOnClickListener(new ViewOnClickListenerC23754i());
                this.f88732f1.setOnClickListener(new ViewOnClickListenerC23755j());
                this.f88723c1.setOnClickListener(new ViewOnClickListenerC23756k());
            }
            this.f88709Y0.setVisibility(8);
            this.f88711Z0.setVisibility(8);
            this.f88715a1.setVisibility(0);
            this.f88719b1.setVisibility(8);
            this.f88729e1.setVisibility(8);
            this.f88732f1.setVisibility(8);
            this.f88723c1.setVisibility(0);
            this.f88726d1.setVisibility(8);
            iM23592a = (int) (((int) this.f88749l) - C6514d.m23592a(this.f88713a, 40.0f));
            f11 = (int) this.f88752m;
            fM23592a3 = C6514d.m23592a(this.f88713a, 70.0f);
        }
        i11 = (int) (f11 - fM23592a3);
        this.f88707X0.showAtLocation(this, 0, iM23592a, i11);
        C6778g.m24682d().m24684b(this.f88707X0);
        this.f88709Y0.setOnClickListener(new ViewOnClickListenerC23749d());
        this.f88711Z0.setOnClickListener(new ViewOnClickListenerC23750e());
        this.f88715a1.setOnClickListener(new ViewOnClickListenerC23751f());
        this.f88726d1.setOnClickListener(new ViewOnClickListenerC23752g());
        this.f88729e1.setOnClickListener(new ViewOnClickListenerC23753h());
        this.f88719b1.setOnClickListener(new ViewOnClickListenerC23754i());
        this.f88732f1.setOnClickListener(new ViewOnClickListenerC23755j());
        this.f88723c1.setOnClickListener(new ViewOnClickListenerC23756k());
    }

    public int getColor() {
        return this.f88758o1;
    }

    public PointF getEndPos() {
        float f11 = this.f88737h - this.f88779z;
        float f12 = this.f88740i - this.f88657A;
        if (this.f88692Q1 == 1) {
            f11 = -1.0f;
            f12 = -1.0f;
        }
        return new PointF(f11, f12);
    }

    public int getImgHeight() {
        return this.f88777y;
    }

    public int getImgWidth() {
        return this.f88775x;
    }

    public int getMode() {
        return this.f88717b;
    }

    public NotePopViewContainer getNotePopViewContainer() {
        return this.f88706W1;
    }

    public String getNoteText() {
        return this.f88663C1;
    }

    public int getNoteType() {
        return this.f88741i1;
    }

    public String getSelectedText() {
        if (this.f88692Q1 != 0) {
            return null;
        }
        float f11 = this.f88731f;
        int i11 = this.f88779z;
        float f12 = (f11 - i11) + 1.0f;
        float f13 = this.f88734g;
        int i12 = this.f88657A;
        return this.f88744j1.m96961c(this.f88725d - 1, f12, (f13 - i12) + 1.0f, (this.f88737h - i11) - 1.0f, (this.f88740i - i12) - 1.0f, this.f88775x, this.f88777y, this.f88698T1);
    }

    public PointF getStartPos() {
        float f11 = this.f88731f;
        int i11 = this.f88779z;
        float f12 = f11 - i11;
        float f13 = this.f88734g;
        int i12 = this.f88657A;
        float f14 = f13 - i12;
        if (this.f88692Q1 == 1) {
            f12 = this.f88749l - i11;
            f14 = this.f88752m - i12;
        }
        return new PointF(f12, f14);
    }

    public void getbmp() {
        Bitmap bitmap = this.f88736g2;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f88736g2.recycle();
            this.f88736g2 = null;
        }
        InterfaceC23873u interfaceC23873u = this.f88751l2;
        if (interfaceC23873u == null || interfaceC23873u.m96834c() != 1) {
            this.f88736g2 = m96021t0(getRootView());
        } else {
            Bitmap bitmapM96835d = this.f88751l2.m96835d();
            this.f88736g2 = bitmapM96835d;
            if (bitmapM96835d == null) {
                this.f88736g2 = m96021t0(getRootView());
            }
        }
        if (this.f88736g2 == null) {
            return;
        }
        this.f88703V1 = true;
        C23876b c23876b = this.f88744j1;
        PageInfo pageInfo = this.f88698T1;
        this.f88704W = c23876b.m97010s0(pageInfo.pageNo - 1, this.f88775x, this.f88777y, pageInfo);
        m96089o0(this.f88710Y1, this.f88712Z1);
        this.f88700U1 = true;
    }

    /* renamed from: h0 */
    public final void m96075h0(Canvas canvas) {
        Canvas canvas2;
        Canvas canvas3;
        Paint paint = new Paint();
        paint.setColor(-2147431169);
        RectF[] rectFArr = this.f88771v;
        if (rectFArr != null) {
            this.f88760p1 = null;
            this.f88762q1 = null;
            int length = rectFArr.length;
            int i11 = 0;
            while (i11 < length) {
                RectF rectF = rectFArr[i11];
                if (rectF == null) {
                    canvas3 = canvas;
                } else {
                    m96057Y(rectF);
                    m96055X(rectF);
                    float f11 = rectF.right;
                    int i12 = this.f88779z;
                    float f12 = i12 + f11;
                    float f13 = rectF.left + i12;
                    float f14 = rectF.top;
                    int i13 = this.f88657A;
                    float f15 = f14 + i13;
                    float f16 = i13 + rectF.bottom;
                    canvas3 = canvas;
                    canvas3.drawRect(f13, f15, f12, f16, paint);
                }
                i11++;
                canvas = canvas3;
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            RectF rectF2 = this.f88714a0;
            if (rectF2 != null) {
                float f17 = rectF2.left;
                int i14 = this.f88779z;
                float f18 = rectF2.top;
                int i15 = this.f88657A;
                canvas2.drawRect(f17 + i14, f18 + i15, rectF2.right + i14, rectF2.bottom + i15, paint);
            }
        }
        RectF rectF3 = this.f88760p1;
        if (rectF3 != null) {
            float f19 = rectF3.left + this.f88779z;
            float f21 = rectF3.top + this.f88657A;
            float f22 = rectF3.right;
            float f23 = rectF3.bottom;
            float f24 = f19 - 1.0f;
            float f25 = f21 - 1.0f;
            canvas2.drawRect(new RectF(f24, f25, f19 + 1.0f, ((rectF3.height() * 3.0f) / 4.0f) + f25), this.f88670G);
            canvas2.drawBitmap(this.f88664D, f24, (f21 - this.f88682M) - 1.0f, this.f88728e);
            RectF rectF4 = this.f88659B;
            rectF4.left = f24;
            rectF4.right = f24 + this.f88680L;
            int i16 = this.f88682M;
            float f26 = (f21 - i16) - 1.0f;
            rectF4.top = f26;
            rectF4.bottom = f26 + i16;
        }
        RectF rectF5 = this.f88762q1;
        if (rectF5 != null) {
            float f27 = rectF5.left;
            int i17 = this.f88779z;
            float f28 = rectF5.top;
            int i18 = this.f88657A;
            float f29 = rectF5.right + i17;
            float f31 = rectF5.bottom + i18;
            float f32 = f31 + 1.0f;
            canvas2.drawRect(new RectF(f29 - 1.0f, f31 - ((rectF5.height() * 3.0f) / 4.0f), f29 + 1.0f, f32), this.f88670G);
            canvas2.drawBitmap(this.f88666E, (f29 - this.f88684N) + 1.0f, f32, this.f88728e);
            RectF rectF6 = this.f88661C;
            int i19 = this.f88684N;
            float f33 = (f29 - i19) + 1.0f;
            rectF6.left = f33;
            rectF6.right = f33 + i19;
            rectF6.top = f32;
            rectF6.bottom = f32 + this.f88686O;
        }
        if (this.f88690P1) {
            this.f88690P1 = false;
            m96074g1(0);
        }
    }

    /* renamed from: h1 */
    public void m96076h1(String url) {
        if (url == null || url.length() <= 0) {
            return;
        }
        this.f88713a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
    }

    /* renamed from: i0 */
    public final void m96077i0(Canvas canvas) {
        Bitmap bitmap;
        RectF rectF;
        Bitmap bitmap2;
        Element element;
        ArrayList<HighLightInfo> arrayList = this.f88769u;
        if (arrayList == null) {
            return;
        }
        synchronized (arrayList) {
            try {
                if (this.f88769u.size() > 0) {
                    Paint paint = new Paint();
                    Iterator<HighLightInfo> it = this.f88769u.iterator();
                    while (it.hasNext()) {
                        HighLightInfo next = it.next();
                        if (next != null) {
                            int i11 = next.pageType;
                            int i12 = next.pageNo;
                            PageInfo pageInfo = this.f88698T1;
                            if (pageInfo.pageType != i11 && pageInfo.pageNo != i12) {
                                m96053W();
                                return;
                            }
                            String str = next.noteText;
                            RectF[] rectFArr = next.boxes;
                            paint.setColor(next.color);
                            if (rectFArr != null) {
                                Element element2 = this.f88747k1;
                                float f11 = 0.0f;
                                if (element2 == null || element2 != next.mXmlSelf) {
                                    paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                                } else {
                                    paint.setShadowLayer(5.0f, 3.0f, 3.0f, -1608573153);
                                }
                                int length = rectFArr.length;
                                RectF rectF2 = null;
                                float f12 = 0.0f;
                                float f13 = 0.0f;
                                int i13 = 0;
                                while (i13 < length) {
                                    RectF rectF3 = rectFArr[i13];
                                    if (f12 == f11 || rectF3.top < f12) {
                                        f12 = rectF3.top;
                                        rectF = rectF3;
                                    } else {
                                        rectF = rectF2;
                                    }
                                    float f14 = f12;
                                    if (f13 == f11 || rectF3.right > f13) {
                                        f13 = rectF3.right;
                                    }
                                    float f15 = f13;
                                    float f16 = rectF3.left;
                                    int i14 = this.f88779z;
                                    float f17 = rectF3.top;
                                    int i15 = this.f88657A;
                                    canvas.drawRect(f16 + i14, f17 + i15, rectF3.right + i14, rectF3.bottom + i15, paint);
                                    i13++;
                                    f12 = f14;
                                    rectF2 = rectF;
                                    f13 = f15;
                                    f11 = 0.0f;
                                }
                                if (str != null && str.length() > 0 && rectF2 != null && (bitmap = this.f88669F1) != null) {
                                    int width = bitmap.getWidth();
                                    int height = this.f88669F1.getHeight();
                                    float f18 = ((this.f88779z + this.f88775x) - width) - 10;
                                    float f19 = rectF2.top + this.f88657A;
                                    canvas.drawBitmap(this.f88669F1, f18, f19, (Paint) null);
                                    int i16 = this.f88779z;
                                    int i17 = this.f88657A;
                                    next.noteTagRect = new RectF(f18 - i16, f19 - i17, (f18 + width) - i16, (f19 + height) - i17);
                                }
                            } else if (str != null && str.length() > 0 && (bitmap2 = this.f88669F1) != null) {
                                float f21 = this.f88775x / next.imgWidth;
                                int width2 = bitmap2.getWidth();
                                int height2 = this.f88669F1.getHeight();
                                float f22 = (next.startX * f21) + this.f88779z;
                                float f23 = (next.startY * f21) + this.f88657A;
                                if (this.f88694R1 && (element = this.f88747k1) != null && element == next.mXmlSelf) {
                                    f22 = this.f88759p;
                                    f23 = this.f88761q;
                                }
                                canvas.drawBitmap(this.f88669F1, f22, f23, (Paint) null);
                                int i18 = this.f88779z;
                                int i19 = this.f88657A;
                                next.noteTagRect = new RectF(f22 - i18, f23 - i19, (f22 + width2) - i18, (f23 + height2) - i19);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k0 */
    public final void m96081k0(Canvas canvas) {
        BlockInfo[] blockInfoArr;
        Paint paint = new Paint();
        paint.setColor(-2147431169);
        PageWordInfo pageWordInfo = this.f88704W;
        if (pageWordInfo == null || (blockInfoArr = pageWordInfo.blocks) == null) {
            return;
        }
        int length = blockInfoArr.length;
        int i11 = 0;
        while (i11 < length) {
            LineInfo[] lineInfoArr = blockInfoArr[i11].lines;
            if (lineInfoArr != null) {
                for (LineInfo lineInfo : lineInfoArr) {
                    float f11 = lineInfo.f9937x0;
                    int i12 = this.f88779z;
                    canvas.drawRect(f11 + i12, lineInfo.f9939y0, i12 + lineInfo.f9938x1, lineInfo.f9940y1, paint);
                }
            }
            i11++;
            canvas = canvas;
        }
    }

    /* renamed from: k1 */
    public final void m96082k1(float x11, float y11) {
        this.f88695S = true;
        this.f88701V = true;
        if (this.f88676J) {
            this.f88767t = 2;
            float f11 = x11 + this.f88780z1;
            float f12 = y11 - this.f88658A1;
            if (Math.abs(f12 - this.f88765s) <= this.f88762q1.height()) {
                f12 = this.f88765s;
            }
            RectF rectF = this.f88760p1;
            if (rectF != null) {
                int i11 = this.f88657A;
                float f13 = f12 - i11;
                float f14 = rectF.bottom;
                if (f13 < f14 - 5.0f || (f11 - this.f88779z < rectF.left && f12 - i11 <= f14)) {
                    this.f88767t = 3;
                    invalidate();
                    return;
                }
            }
            this.f88737h = f11;
            this.f88740i = f12;
            float f15 = this.f88731f;
            int i12 = this.f88779z;
            float f16 = (f15 - i12) + 1.0f;
            float f17 = this.f88734g;
            int i13 = this.f88657A;
            RectF[] rectFArrM96955a = this.f88744j1.m96955a(this.f88725d - 1, f16, (f17 - i13) + 1.0f, (f11 - i12) - 1.0f, (f12 - i13) - 1.0f, this.f88775x, this.f88777y, this.f88698T1);
            this.f88771v = rectFArrM96955a;
            if (rectFArrM96955a != null) {
                this.f88767t = 3;
            }
            invalidate();
            return;
        }
        if (this.f88674I) {
            this.f88767t = 2;
            float f18 = x11 - this.f88780z1;
            float f19 = y11 + this.f88658A1;
            if (Math.abs(f19 - this.f88765s) <= this.f88760p1.height()) {
                f19 = this.f88765s;
            }
            RectF rectF2 = this.f88762q1;
            if (rectF2 != null) {
                int i14 = this.f88657A;
                float f21 = f19 - i14;
                float f22 = rectF2.top;
                if (f21 > 5.0f + f22 || (f18 - this.f88779z > rectF2.right && f19 - i14 >= f22)) {
                    this.f88767t = 3;
                    invalidate();
                    return;
                }
            }
            this.f88731f = f18;
            this.f88734g = f19;
            int i15 = this.f88779z;
            float f23 = (f18 - i15) + 1.0f;
            int i16 = this.f88657A;
            RectF[] rectFArrM96955a2 = this.f88744j1.m96955a(this.f88725d - 1, f23, (f19 - i16) + 1.0f, (this.f88737h - i15) - 1.0f, (this.f88740i - i16) - 1.0f, this.f88775x, this.f88777y, this.f88698T1);
            this.f88771v = rectFArrM96955a2;
            if (rectFArrM96955a2 != null) {
                this.f88767t = 3;
            }
            invalidate();
        }
    }

    /* renamed from: l0 */
    public final void m96083l0(Canvas canvas) {
        Paint paint = new Paint();
        float f11 = this.f88678K;
        if (this.f88773w != null) {
            paint.setColor(-2147431169);
            for (RectF rectF : this.f88773w) {
                float f12 = rectF.left * f11;
                int i11 = this.f88779z;
                float f13 = rectF.top * f11;
                int i12 = this.f88657A;
                canvas.drawRect(f12 + i11, f13 + i12, (rectF.right * f11) + i11, (rectF.bottom * f11) + i12, paint);
            }
        }
    }

    /* renamed from: l1 */
    public final void m96084l1(float x11, float y11) {
        this.f88744j1.m96976h(this.f88698T1);
        this.f88685N1 = x11;
        this.f88687O1 = y11;
        m96102z0();
        this.f88693R = true;
        this.f88701V = false;
        this.f88695S = false;
        this.f88697T = false;
        this.f88674I = this.f88659B.contains(x11, y11);
        boolean zContains = this.f88661C.contains(x11, y11);
        this.f88676J = zContains;
        this.f88780z1 = 0.0f;
        this.f88658A1 = 0.0f;
        if (zContains) {
            float fWidth = this.f88661C.width();
            RectF rectF = this.f88661C;
            float f11 = fWidth - ((x11 - rectF.left) - 1.0f);
            this.f88780z1 = f11;
            float f12 = (y11 - rectF.top) - 1.0f;
            this.f88658A1 = f12;
            this.f88763r = x11 + f11;
            this.f88765s = y11 - f12;
            this.f88742i2 = true;
            return;
        }
        if (this.f88674I) {
            this.f88659B.width();
            RectF rectF2 = this.f88659B;
            float f13 = (x11 - rectF2.left) + 1.0f;
            this.f88780z1 = f13;
            float f14 = (rectF2.bottom - y11) + 1.0f;
            this.f88658A1 = f14;
            this.f88763r = x11 + f13;
            this.f88765s = y11 + f14;
            this.f88742i2 = true;
        }
    }

    /* renamed from: m0 */
    public final void m96085m0(Canvas canvas) {
        if (this.f88714a0 == null) {
            return;
        }
        Paint paint = new Paint();
        paint.setColor(-2147431169);
        RectF rectF = this.f88714a0;
        float f11 = rectF.left;
        int i11 = this.f88779z;
        float f12 = rectF.top;
        int i12 = this.f88657A;
        canvas.drawRect(f11 + i11, f12 + i12, rectF.right + i11, rectF.bottom + i12, paint);
        if (this.f88700U1) {
            return;
        }
        m96087n0(canvas);
        m96073g0(canvas);
    }

    /* renamed from: m1 */
    public final void m96086m1(float x11, float y11) {
        this.f88744j1.m96997o();
        this.f88694R1 = false;
        this.f88742i2 = false;
        this.f88706W1.m95934f();
        float fAbs = Math.abs(x11 - this.f88685N1);
        float fAbs2 = Math.abs(y11 - this.f88687O1);
        if (fAbs < 5.0f && fAbs2 < 5.0f && this.f88701V) {
            this.f88701V = false;
        }
        this.f88697T = true;
        if (this.f88701V) {
            m96074g1(0);
        } else {
            this.f88717b = 0;
            m96096r1();
        }
        this.f88674I = false;
        this.f88676J = false;
        this.f88741i1 = 0;
        this.f88685N1 = 0.0f;
        this.f88687O1 = 0.0f;
    }

    /* renamed from: n0 */
    public final void m96087n0(Canvas canvas) {
        RectF rectF = this.f88714a0;
        float f11 = rectF.left + this.f88779z;
        float f12 = rectF.top + this.f88657A;
        float f13 = rectF.right;
        float f14 = rectF.bottom;
        float f15 = f11 - 1.0f;
        float f16 = f12 - 1.0f;
        canvas.drawRect(new RectF(f15, f16, f11 + 1.0f, ((rectF.height() * 3.0f) / 4.0f) + f16), this.f88670G);
        canvas.drawBitmap(this.f88664D, f15, (f12 - this.f88682M) - 1.0f, this.f88728e);
        RectF rectF2 = this.f88659B;
        rectF2.left = f15;
        rectF2.right = f15 + this.f88680L;
        int i11 = this.f88682M;
        float f17 = (f12 - i11) - 1.0f;
        rectF2.top = f17;
        rectF2.bottom = f17 + i11;
    }

    /* renamed from: n1 */
    public final boolean m96088n1(float x11, float y11) {
        if (this.f88717b == 0) {
            this.f88753m1 = 0;
            this.f88756n1 = "";
            this.f88747k1 = null;
            this.f88750l1 = null;
            m96102z0();
            if (m96037I0(x11, y11)) {
                if (this.f88683M1 || this.f88756n1.length() > 0) {
                    m96074g1(1);
                    postInvalidate();
                    return true;
                }
                this.f88753m1 = 0;
                this.f88756n1 = "";
                this.f88747k1 = null;
                this.f88750l1 = null;
                return true;
            }
            if (m96041M0(x11, y11)) {
                this.f88671G1 = 1;
                m96097s1();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f88767t == 1) {
            m96077i0(canvas);
            m96085m0(canvas);
        }
        if (this.f88767t == 3) {
            m96077i0(canvas);
            m96075h0(canvas);
        }
        if (this.f88767t == 4) {
            m96083l0(canvas);
        }
        if (this.f88767t == 5) {
            m96081k0(canvas);
        }
        if (this.f88767t == 6) {
            m96077i0(canvas);
            if (this.f88771v != null) {
                m96075h0(canvas);
            }
        }
        if (this.f88700U1 || this.f88742i2) {
            int i11 = (int) (this.f88710Y1 - 50.0f);
            int i12 = ((int) this.f88712Z1) - 22;
            C6335d.m22919d().mo22909i(f88656n2, "" + i11 + ", " + i12 + ", 100, 45");
            Bitmap bitmapM96100x0 = m96100x0(i11, i12, 100, 45);
            if (bitmapM96100x0 != null) {
                this.f88706W1.m95940l(bitmapM96100x0, (int) this.f88710Y1, (int) this.f88712Z1);
            }
        }
    }

    /* renamed from: p1 */
    public final void m96092p1(PageInfo pageInfo) {
        if (this.f88738h1 == null || pageInfo == null) {
            return;
        }
        this.f88679K1 = -1;
        this.f88681L1 = -1;
        int i11 = this.f88775x;
        int i12 = this.f88777y;
        if (i11 <= 0 || i12 <= 0) {
            this.f88673H1 = pageInfo;
            return;
        }
        if (!pageInfo.equals(this.f88673H1)) {
            this.f88673H1 = pageInfo;
            int i13 = pageInfo.pageNo;
            int i14 = pageInfo.pageType;
            ArrayList<HighLightInfo> arrayList = this.f88769u;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.f88738h1.m97210p(this.f88769u, Integer.toString(i13), Integer.toString(i14));
        }
        this.f88767t = 0;
        if (this.f88769u != null) {
            m96049U(i11, i12);
            postInvalidate();
        }
    }

    /* renamed from: q1 */
    public void m96094q1(String noteText) {
        ArrayList<HighLightInfo> arrayList = this.f88769u;
        if (arrayList == null || this.f88747k1 == null) {
            return;
        }
        synchronized (arrayList) {
            try {
                this.f88665D1 = false;
                Iterator<HighLightInfo> it = this.f88769u.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    HighLightInfo next = it.next();
                    Element element = next.mXmlSelf;
                    if (element == this.f88747k1) {
                        this.f88738h1.m97195B(next.mXmlParent, element, noteText);
                        next.noteText = "";
                        this.f88747k1 = null;
                        postInvalidate();
                        break;
                    }
                }
                this.f88692Q1 = 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RectF m96095r0(RectF rectf, int x11, int y11, int width, int height) {
        float f11;
        float f12;
        float f13 = rectf.left;
        int i11 = this.f88779z;
        float f14 = x11;
        float f15 = (f13 + i11) - f14;
        float f16 = (rectf.right + i11) - f14;
        float f17 = rectf.top;
        int i12 = this.f88657A;
        float f18 = y11;
        if (i12 + f17 >= f18) {
            float f19 = rectf.bottom;
            if (i12 + f19 <= y11 + height) {
                f11 = (f17 + i12) - f18;
                f12 = (f19 + i12) - f18;
            } else if (i12 + f17 < f18) {
                f12 = (rectf.bottom + i12) - f18;
                f11 = 0.0f;
            } else if (rectf.bottom + i12 > y11 + height) {
                f11 = (f17 + i12) - f18;
                f12 = height;
            } else {
                f11 = 0.0f;
                f12 = 0.0f;
            }
        }
        return new RectF(f15, f11, f16, f12);
    }

    /* renamed from: r1 */
    public void m96096r1() {
        ArrayList<HighLightInfo> arrayList = this.f88769u;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f88671G1 = -1;
                    if (this.f88769u.size() > 0) {
                        this.f88767t = 6;
                    } else {
                        this.f88767t = 0;
                    }
                    this.f88773w = null;
                    this.f88771v = null;
                    this.f88747k1 = null;
                    this.f88750l1 = null;
                    m96102z0();
                    postInvalidate();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void setBitmapManager(C23876b bmManager) {
        this.f88744j1 = bmManager;
    }

    public void setBookType(int bookType) {
        this.f88667E1 = bookType;
    }

    public void setColor(int color) {
        this.f88758o1 = color;
    }

    public void setDrawState(int drawState) {
        this.f88767t = drawState;
    }

    public void setMode(int mode) {
        this.f88717b = mode;
        if (mode == 0) {
            m96102z0();
            this.f88771v = null;
            this.f88767t = 6;
            postInvalidate();
        }
    }

    public void setMyNote(boolean myNote) {
        this.f88683M1 = myNote;
    }

    public void setNotePopViewContainer(NotePopViewContainer notePopViewContainer) {
        this.f88706W1 = notePopViewContainer;
    }

    public void setNoteXmlParser(C23891p parser) {
        this.f88738h1 = parser;
    }

    public void setNumberInFile(int page) {
        this.f88725d = page;
    }

    public void setReadMode(int readMode) {
        this.f88745j2 = readMode;
    }

    public void setScreenProvider(InterfaceC23873u provider) {
        this.f88751l2 = provider;
    }

    public void setSearchBoxes(RectF[] searchBoxes) {
        this.f88773w = searchBoxes;
        postInvalidate();
    }

    public void setSourceScale(float sourceScale) {
        this.f88678K = sourceScale;
    }

    public void setTagEditor(TagEditorPdf editor) {
        this.f88660B1 = editor;
    }

    /* renamed from: u0 */
    public final String m96098u0(String searchKey, int web) throws UnsupportedEncodingException {
        String strEncode;
        String strEncode2;
        if (searchKey == null || searchKey.length() <= 0) {
            return null;
        }
        if (searchKey.length() > 8) {
            searchKey = searchKey.substring(0, 8);
        }
        try {
            strEncode = URLEncoder.encode(searchKey, C33715o.f129071g);
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            strEncode = "";
        }
        if (web == 0) {
            try {
                strEncode2 = URLEncoder.encode(searchKey, "UTF-8");
            } catch (UnsupportedEncodingException e12) {
                e12.printStackTrace();
                strEncode2 = "";
            }
            return String.format("http://www.zhizhen.com/s?sw=%s&x=0_1", strEncode2);
        }
        if (web == 1) {
            return ("https://www.baidu.com/s?wd=") + strEncode;
        }
        if (web != 2) {
            return "";
        }
        return ("https://www.google.com.hk/search?q=") + strEncode;
    }

    /* renamed from: v0 */
    public final String m96099v0(String searchKey, String linktitle) throws UnsupportedEncodingException {
        if (searchKey == null || searchKey.length() <= 0) {
            return null;
        }
        if (searchKey.length() > 8) {
            searchKey = searchKey.substring(0, 8);
        }
        try {
            return String.format(this.f88754m2.m97096c(linktitle, "linkHref"), URLEncoder.encode(searchKey, this.f88754m2.m97096c(linktitle, "linkEcode")));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap m96100x0(int x11, int y11, int width, int height) {
        PdfNoteView pdfNoteView;
        int i11;
        int i12;
        int i13;
        RectF rectF;
        RectF rectF2;
        Bitmap bitmap = this.f88736g2;
        if (bitmap == null) {
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, x11, y11 - this.f88739h2, width, height);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            paint.setColor(-2147431169);
            RectF rectF3 = this.f88714a0;
            if (rectF3 != null) {
                try {
                    if (this.f88700U1) {
                        float f11 = x11;
                        float f12 = rectF3.left;
                        int i14 = this.f88779z;
                        if (f11 > f12 + i14 || x11 + width < rectF3.right + i14) {
                            pdfNoteView = this;
                            i11 = x11;
                            i12 = width;
                            i13 = height;
                        } else {
                            try {
                                RectF rectFM96095r0 = m96095r0(rectF3, x11, y11 - this.f88739h2, width, height);
                                pdfNoteView = this;
                                i11 = x11;
                                i12 = width;
                                i13 = height;
                                canvas.drawRect(rectFM96095r0, paint);
                            } catch (Exception unused) {
                                return null;
                            }
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            if (pdfNoteView.f88742i2 && pdfNoteView.f88676J && (rectF2 = pdfNoteView.f88762q1) != null) {
                float f13 = i11;
                float f14 = rectF2.right;
                int i15 = pdfNoteView.f88779z;
                if (f13 < f14 + i15 && i11 + i12 > rectF2.left + i15) {
                    canvas.drawRect(pdfNoteView.m96093q0(rectF2, i11, y11 - pdfNoteView.f88739h2, i12, i13), paint);
                }
            }
            if (pdfNoteView.f88742i2 && pdfNoteView.f88674I && (rectF = pdfNoteView.f88760p1) != null) {
                float f15 = i11;
                float f16 = rectF.right;
                int i16 = pdfNoteView.f88779z;
                if (f15 < f16 + i16 && i11 + i12 > rectF.left + i16) {
                    canvas.drawRect(pdfNoteView.m96091p0(rectF, i11, y11 - pdfNoteView.f88739h2, i12, i13), paint);
                }
            }
            return m96019s0(bitmapCreateBitmap, 12.0f);
        } catch (Exception unused3) {
        }
    }

    /* renamed from: y0 */
    public void m96101y0() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.f88713a.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.f88735g1.getWindowToken(), 0);
        }
    }

    /* renamed from: z0 */
    public final void m96102z0() {
        PopupWindow popupWindow = this.f88707X0;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* renamed from: E0 */
    public boolean m96033E0(MotionEvent e11) {
        float x11 = e11.getX();
        float y11 = e11.getY();
        this.f88771v = null;
        this.f88773w = null;
        if (this.f88747k1 != null) {
            m96096r1();
            return true;
        }
        if (m96088n1(x11 - this.f88779z, y11 - this.f88657A)) {
            return true;
        }
        return false;
    }

    /* renamed from: W0 */
    public void m96054W0(String key) {
        m96059Z();
        RectF[] rectFArrM96957a1 = this.f88744j1.m96957a1(this.f88725d - 1, key, this.f88698T1);
        this.f88773w = rectFArrM96957a1;
        if (rectFArrM96957a1 != null) {
            this.f88767t = 4;
            postInvalidate();
        }
    }

    /* renamed from: X0 */
    public final void m96056X0(int web) {
        String selectedText = getSelectedText();
        if (selectedText == null) {
            return;
        }
        m96076h1(m96098u0(selectedText, web));
    }

    /* renamed from: Y0 */
    public final void m96058Y0(String linktitle) {
        String selectedText = getSelectedText();
        if (selectedText == null) {
            return;
        }
        m96076h1(m96099v0(selectedText, linktitle));
    }

    /* renamed from: a0 */
    public final void m96061a0() {
        String selectedText = getSelectedText();
        if (selectedText == null) {
            return;
        }
        C32778a.m133243c(this.f88713a).m133251i(ClipData.newPlainText(null, selectedText));
        C6518a.m23605j(this.f88713a, C25727R.string.sel_text_copied).m23623s();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        float x11 = event.getX();
        float y11 = event.getY();
        if (this.f88717b == 0) {
            InterfaceC23873u interfaceC23873u = this.f88751l2;
            if (interfaceC23873u != null) {
                interfaceC23873u.m96833b(event);
            }
            return super.onTouchEvent(event);
        }
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    Rect rect = new Rect(((int) this.f88710Y1) - 50, ((int) this.f88712Z1) - 50, ((int) this.f88716a2) + 50, ((int) this.f88720b2) + 50);
                    if (this.f88676J) {
                        this.f88710Y1 = this.f88730e2 + x11;
                        this.f88712Z1 = y11 - (this.f88733f2 / 2.0f);
                    } else if (this.f88674I) {
                        this.f88710Y1 = x11 - this.f88730e2;
                        this.f88712Z1 = y11;
                    }
                    float f11 = this.f88710Y1;
                    this.f88716a2 = f11;
                    float f12 = this.f88712Z1;
                    this.f88720b2 = f12;
                    rect.union(((int) f11) - 50, ((int) f12) - 50, ((int) f11) + 50, ((int) f12) + 50);
                    invalidate(rect);
                    m96082k1(x11, y11);
                }
            } else {
                m96086m1(x11, y11);
            }
        } else {
            m96084l1(x11, y11);
            this.f88710Y1 = x11;
            this.f88712Z1 = y11;
            this.f88716a2 = x11;
            this.f88720b2 = x11;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RectF m96091p0(RectF rectf, int x11, int y11, int width, int height) {
        float f11;
        float f12;
        float f13;
        float f14;
        if (rectf.width() <= 50.0f) {
            f11 = (rectf.right + this.f88779z) - x11;
        } else {
            f11 = width;
        }
        float f15 = rectf.top;
        int i11 = this.f88657A;
        float f16 = y11;
        if (i11 + f15 > f16) {
            float f17 = rectf.bottom;
            if (i11 + f17 < y11 + height) {
                f13 = (rectf.left + this.f88779z) - x11;
                f14 = (f15 + i11) - f16;
                f12 = (f17 + i11) - f16;
            } else if (i11 + f15 > f16 && rectf.bottom + i11 >= y11 + height) {
                f14 = (f15 + i11) - f16;
                f13 = (rectf.left + this.f88779z) - x11;
                f12 = height;
            } else {
                f12 = 0.0f;
                if (f15 + i11 <= f16) {
                    float f18 = rectf.bottom;
                    if (i11 + f18 < y11 + height) {
                        f13 = (rectf.left + this.f88779z) - x11;
                        f12 = (f18 + i11) - f16;
                    } else {
                        f13 = 0.0f;
                    }
                    f14 = 0.0f;
                }
            }
        }
        return new RectF(f13, f14, f11, f12);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RectF m96093q0(RectF rectf, int x11, int y11, int width, int height) {
        float f11;
        float f12;
        float f13;
        float f14 = 0.0f;
        if (rectf.width() <= 50.0f) {
            float f15 = rectf.left;
            int i11 = this.f88779z;
            float f16 = x11;
            if (i11 + f15 > f16) {
                f11 = (f15 + i11) - f16;
            } else {
                f11 = 0.0f;
            }
        }
        float f17 = rectf.top;
        int i12 = this.f88657A;
        float f18 = y11;
        if (i12 + f17 > f18) {
            float f19 = rectf.bottom;
            if (i12 + f19 < y11 + height) {
                f14 = (f17 + i12) - f18;
                f12 = (rectf.right + this.f88779z) - x11;
                f13 = (f19 + i12) - f18;
            } else if (i12 + f17 > f18 && rectf.bottom + i12 >= y11 + height) {
                f14 = (f17 + i12) - f18;
                f12 = (rectf.right + this.f88779z) - x11;
                f13 = height;
            } else if (f17 + i12 <= f18) {
                float f21 = rectf.bottom;
                if (i12 + f21 < y11 + height) {
                    f12 = (rectf.right + this.f88779z) - x11;
                    f13 = (f21 + i12) - f18;
                } else {
                    f12 = 0.0f;
                    f13 = 0.0f;
                }
            }
        }
        return new RectF(f11, f14, f12, f13);
    }

    /* renamed from: j0 */
    public final void m96079j0(Canvas canvas) {
    }

    /* renamed from: d1 */
    public void m96068d1(float x11, float y11) {
    }

    public PdfNoteView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f88717b = 0;
        this.f88767t = 0;
        this.f88775x = 0;
        this.f88777y = 0;
        this.f88779z = 0;
        this.f88657A = 0;
        this.f88668F = 2;
        this.f88672H = 1;
        this.f88674I = false;
        this.f88676J = false;
        this.f88693R = false;
        this.f88695S = false;
        this.f88697T = false;
        this.f88699U = false;
        this.f88701V = false;
        this.f88744j1 = null;
        this.f88760p1 = null;
        this.f88762q1 = null;
        this.f88764r1 = null;
        this.f88766s1 = 0.0f;
        this.f88768t1 = 0.0f;
        this.f88770u1 = 0.0f;
        this.f88772v1 = 0.0f;
        this.f88774w1 = 10.0f;
        this.f88778y1 = 50;
        this.f88780z1 = 0.0f;
        this.f88658A1 = 0.0f;
        this.f88675I1 = -1;
        this.f88677J1 = -1;
        this.f88679K1 = -1;
        this.f88681L1 = -1;
        this.f88683M1 = true;
        this.f88685N1 = 0.0f;
        this.f88687O1 = 0.0f;
        this.f88690P1 = false;
        this.f88692Q1 = 0;
        this.f88694R1 = false;
        this.f88700U1 = false;
        this.f88703V1 = false;
        this.f88724c2 = 100;
        this.f88727d2 = 45;
        this.f88730e2 = 0.0f;
        this.f88733f2 = 0.0f;
        this.f88736g2 = null;
        this.f88739h2 = 0;
        this.f88742i2 = false;
        this.f88745j2 = 0;
        this.f88751l2 = null;
        this.f88713a = context;
        m96029A0();
    }

    public PdfNoteView(Context context) {
        super(context);
        this.f88717b = 0;
        this.f88767t = 0;
        this.f88775x = 0;
        this.f88777y = 0;
        this.f88779z = 0;
        this.f88657A = 0;
        this.f88668F = 2;
        this.f88672H = 1;
        this.f88674I = false;
        this.f88676J = false;
        this.f88693R = false;
        this.f88695S = false;
        this.f88697T = false;
        this.f88699U = false;
        this.f88701V = false;
        this.f88744j1 = null;
        this.f88760p1 = null;
        this.f88762q1 = null;
        this.f88764r1 = null;
        this.f88766s1 = 0.0f;
        this.f88768t1 = 0.0f;
        this.f88770u1 = 0.0f;
        this.f88772v1 = 0.0f;
        this.f88774w1 = 10.0f;
        this.f88778y1 = 50;
        this.f88780z1 = 0.0f;
        this.f88658A1 = 0.0f;
        this.f88675I1 = -1;
        this.f88677J1 = -1;
        this.f88679K1 = -1;
        this.f88681L1 = -1;
        this.f88683M1 = true;
        this.f88685N1 = 0.0f;
        this.f88687O1 = 0.0f;
        this.f88690P1 = false;
        this.f88692Q1 = 0;
        this.f88694R1 = false;
        this.f88700U1 = false;
        this.f88703V1 = false;
        this.f88724c2 = 100;
        this.f88727d2 = 45;
        this.f88730e2 = 0.0f;
        this.f88733f2 = 0.0f;
        this.f88736g2 = null;
        this.f88739h2 = 0;
        this.f88742i2 = false;
        this.f88745j2 = 0;
        this.f88751l2 = null;
        this.f88713a = context;
        m96029A0();
    }
}
