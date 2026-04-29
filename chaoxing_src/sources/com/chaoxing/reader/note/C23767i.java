package com.chaoxing.reader.note;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.reader.C23865q;
import com.chaoxing.reader.InterfaceC23866s;
import com.chaoxing.reader.document.HighLightInfo;
import com.chaoxing.reader.util.C23889n;
import com.chaoxing.reader.util.C23891p;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.w3c.dom.DOMException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.note.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23767i {

    /* renamed from: A */
    public PdfNoteView f88946A;

    /* renamed from: E */
    public TextView f88950E;

    /* renamed from: F */
    public TextView f88951F;

    /* renamed from: G */
    public LinearLayout f88952G;

    /* renamed from: H */
    public Button f88953H;

    /* renamed from: I */
    public InterfaceC23866s f88954I;

    /* renamed from: a */
    public Context f88958a;

    /* renamed from: b */
    public PopupWindow f88959b;

    /* renamed from: c */
    public C23865q f88960c;

    /* renamed from: d */
    public List<Map<String, Object>> f88961d;

    /* renamed from: e */
    public List<Map<String, Object>> f88962e;

    /* renamed from: f */
    public View f88963f;

    /* renamed from: g */
    public ListView f88964g;

    /* renamed from: h */
    public ListView f88965h;

    /* renamed from: i */
    public Button f88966i;

    /* renamed from: j */
    public Button f88967j;

    /* renamed from: k */
    public Button f88968k;

    /* renamed from: l */
    public Button f88969l;

    /* renamed from: m */
    public CheckBox f88970m;

    /* renamed from: n */
    public TextView f88971n;

    /* renamed from: o */
    public C23891p f88972o;

    /* renamed from: p */
    public C23889n f88973p;

    /* renamed from: q */
    public C23759a f88974q;

    /* renamed from: r */
    public C23761c f88975r;

    /* renamed from: s */
    public j f88976s;

    /* renamed from: t */
    public Handler f88977t;

    /* renamed from: u */
    public i f88978u;

    /* renamed from: v */
    public C23770l f88979v;

    /* renamed from: w */
    public ArrayList<String> f88980w;

    /* renamed from: x */
    public String f88981x;

    /* renamed from: y */
    public String f88982y;

    /* renamed from: z */
    public int f88983z;

    /* renamed from: B */
    public boolean f88947B = false;

    /* renamed from: D */
    public int f88949D = 0;

    /* renamed from: J */
    public boolean f88955J = true;

    /* renamed from: K */
    public View.OnClickListener f88956K = new e();

    /* renamed from: L */
    public CompoundButton.OnCheckedChangeListener f88957L = new f();

    /* renamed from: C */
    public int f88948C = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.i$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if ((C23767i.this.f88961d != null && C23767i.this.f88961d.size() > 0) || (C23767i.this.f88962e != null && C23767i.this.f88962e.size() > 0)) {
                C23767i c23767i = C23767i.this;
                Dialog dialogM96244E = c23767i.m96244E(c23767i.f88958a.getString(C25727R.string.note_sure_to_delete_all), -1);
                dialogM96244E.show();
                C6778g.m24682d().m24683a(dialogM96244E);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.i$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C23767i.this.f88977t.obtainMessage(4, C23767i.this.f88981x).sendToTarget();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.i$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C23767i.this.f88948C = 0;
            C23767i.this.f88965h.setVisibility(8);
            C23767i.this.f88967j.setVisibility(8);
            C23767i.this.f88966i.setVisibility(0);
            if (C23767i.this.f88982y != null && C23767i.this.f88982y.length() > 0 && !C23767i.this.f88982y.equalsIgnoreCase("unRegister")) {
                C23767i.this.m96269d0(0);
            } else {
                C23767i.this.m96269d0(8);
            }
            if (C23767i.this.f88949D == 1) {
                C23767i.this.f88968k.setBackgroundResource(C25727R.drawable.btn_right_normal_night);
                C23767i.this.f88969l.setBackgroundResource(C25727R.drawable.btn_left_press_night);
            } else {
                C23767i.this.f88968k.setBackgroundResource(C25727R.drawable.btn_right_normal);
                C23767i.this.f88969l.setBackgroundResource(C25727R.drawable.btn_left_press);
            }
            C23767i.this.f88977t.obtainMessage(3).sendToTarget();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.i$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C23767i.this.f88948C = 1;
            C23767i.this.f88965h.setVisibility(0);
            C23767i.this.f88967j.setVisibility(0);
            C23767i.this.f88966i.setVisibility(8);
            C23767i.this.m96269d0(8);
            if (C23767i.this.f88949D == 1) {
                C23767i.this.f88969l.setBackgroundResource(C25727R.drawable.btn_left_normal_night);
                C23767i.this.f88968k.setBackgroundResource(C25727R.drawable.btn_right_press_night);
            } else {
                C23767i.this.f88969l.setBackgroundResource(C25727R.drawable.btn_left_normal);
                C23767i.this.f88968k.setBackgroundResource(C25727R.drawable.btn_right_press);
            }
            C23767i.this.m96243D();
            if (C23767i.this.f88981x != null) {
                C23767i.this.f88977t.obtainMessage(2, C23767i.this.f88981x).sendToTarget();
                C23767i.this.m96265Z();
            } else {
                if (C23767i.this.f88983z != 51 && C23767i.this.f88983z != 2 && C23767i.this.f88983z != 100) {
                    if (C23767i.this.f88961d != null) {
                        C23767i.this.f88961d.clear();
                    }
                } else {
                    if (C23767i.this.f88961d != null) {
                        C23767i.this.f88961d.clear();
                    }
                    if (C23767i.this.f88962e != null) {
                        C23767i.this.f88962e.clear();
                    }
                }
                C23767i.this.f88976s.obtainMessage(0).sendToTarget();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.i$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C23767i.this.f88955J) {
                C23767i.this.f88955J = false;
                C23767i.this.f88953H.setText(C25727R.string.view_note);
                Message message = new Message();
                message.what = 1;
                message.arg1 = 0;
                C23767i.this.f88954I.m96818x(message);
            } else {
                C23767i.this.f88955J = true;
                C23767i.this.f88953H.setText(C25727R.string.hide_note);
                Message message2 = new Message();
                message2.what = 1;
                message2.arg1 = 1;
                C23767i.this.f88954I.m96818x(message2);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.i$f */
    public class f implements CompoundButton.OnCheckedChangeListener {
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                C23767i.this.f88977t.obtainMessage(0, 1, 0).sendToTarget();
            } else {
                C23767i.this.f88977t.obtainMessage(0, 0, 0).sendToTarget();
            }
        }

        public f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.i$g */
    public class g implements PopupWindow.OnDismissListener {
        public g() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C23767i.this.f88978u != null) {
                C23767i.this.f88978u.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.i$h */
    public class h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f88991a;

        public h(final int val$position) {
            this.f88991a = val$position;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws DOMException, NumberFormatException {
            C23767i.this.m96245F(this.f88991a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.i$i */
    public class i extends Thread {
        private List<HighLightInfo> hlist;
        private boolean isRunning = true;
        private Bitmap mNoteBmp;
        private Paint mPaint;
        private Handler m_handler;
        private List<Map<String, Object>> m_listHighLts;
        private List<Map<String, Object>> m_listLiberalLs;
        private List<Map<String, Object>> m_listLines;
        private List<Map<String, Object>> m_listLinks;
        private List<Map<String, Object>> m_listNotes;
        private List<Map<String, Object>> m_noteList;
        private float zoomValue;

        public void finish() {
            this.isRunning = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            for (int i11 = 0; i11 < this.m_noteList.size() && this.isRunning; i11++) {
                Map map = this.m_noteList.get(i11);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(77, 103, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                if (((Boolean) map.get("haszoomimg")).booleanValue()) {
                    this.m_listLines = (List) map.get("lines");
                    this.m_listLiberalLs = (List) map.get("liberalLs");
                    this.m_listHighLts = (List) map.get("highLts");
                    this.m_listNotes = (List) map.get("notes");
                    this.m_listLinks = (List) map.get(SocializeProtocolConstants.LINKS);
                    this.zoomValue = ((Float) this.m_noteList.get(i11).get("zoomValue")).floatValue();
                    drawLine(canvas);
                    drawLiberalLine(canvas);
                    drawHighLight(canvas);
                    drawLinks(canvas);
                    drawNotes(canvas);
                }
                if (map.get("t_HIGH") != null) {
                    this.zoomValue = ((Float) this.m_noteList.get(i11).get("zoomValue")).floatValue();
                    this.hlist = (List) map.get("t_HIGH");
                    drawTxtHighLight(canvas);
                    drawTxtNotes(canvas);
                }
                map.put("bitmap", bitmapCreateBitmap);
                Handler handler = this.m_handler;
                if (handler != null) {
                    handler.sendEmptyMessage(0);
                }
            }
        }

        public i(List<Map<String, Object>> noteList, Handler handler) {
            this.m_noteList = noteList;
            this.m_handler = handler;
            Paint paint = new Paint();
            this.mPaint = paint;
            paint.setAntiAlias(true);
            this.mPaint.setDither(false);
            this.mPaint.setStrokeJoin(Paint.Join.ROUND);
            this.mPaint.setStyle(Paint.Style.FILL);
            this.mNoteBmp = NBSBitmapFactoryInstrumentation.decodeResource(C23767i.this.f88958a.getResources(), C25727R.drawable.note_tag_icon_yel);
        }

        private void drawHighLight(Canvas canvas) {
            this.mPaint.setStyle(Paint.Style.FILL);
            this.mPaint.setStrokeCap(Paint.Cap.ROUND);
            this.mPaint.setStrokeWidth(1.0f);
            for (int i11 = 0; i11 < this.m_listHighLts.size(); i11++) {
                Map<String, Object> map = this.m_listHighLts.get(i11);
                float fFloatValue = ((Float) map.get("sx")).floatValue();
                float fFloatValue2 = ((Float) map.get("sy")).floatValue();
                float fFloatValue3 = ((Float) map.get("ex")).floatValue();
                float fFloatValue4 = ((Float) map.get("ey")).floatValue();
                this.mPaint.setColor(((Integer) map.get("penColor")).intValue());
                float f11 = this.zoomValue;
                canvas.drawRect(fFloatValue * f11, fFloatValue2 * f11, fFloatValue3 * f11, fFloatValue4 * f11, this.mPaint);
            }
        }

        private void drawLiberalLine(Canvas canvas) {
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeCap(Paint.Cap.ROUND);
            this.mPaint.setStrokeWidth(1.0f);
            for (int i11 = 0; i11 < this.m_listLiberalLs.size(); i11++) {
                Map<String, Object> map = this.m_listLiberalLs.get(i11);
                C23764f c23764f = (C23764f) map.get("liberalL");
                this.mPaint.setColor(((Integer) map.get("penColor")).intValue());
                c23764f.m96150d(canvas, this.mPaint, c23764f.m96161o(), this.zoomValue);
            }
        }

        private void drawLine(Canvas canvas) {
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeCap(Paint.Cap.ROUND);
            this.mPaint.setStrokeWidth(1.0f);
            for (int i11 = 0; i11 < this.m_listLines.size(); i11++) {
                Map<String, Object> map = this.m_listLines.get(i11);
                float fFloatValue = ((Float) map.get("sx")).floatValue();
                float fFloatValue2 = ((Float) map.get("sy")).floatValue();
                float fFloatValue3 = ((Float) map.get("ex")).floatValue();
                float fFloatValue4 = ((Float) map.get("ey")).floatValue();
                this.mPaint.setColor(((Integer) map.get("penColor")).intValue());
                float f11 = this.zoomValue;
                canvas.drawLine(fFloatValue * f11, fFloatValue2 * f11, fFloatValue3 * f11, fFloatValue4 * f11, this.mPaint);
            }
        }

        private void drawLinks(Canvas canvas) {
            this.mPaint.setStrokeCap(Paint.Cap.ROUND);
            this.mPaint.setStrokeWidth(1.0f);
            for (int i11 = 0; i11 < this.m_listLinks.size(); i11++) {
                Map<String, Object> map = this.m_listLinks.get(i11);
                float fFloatValue = ((Float) map.get("sx")).floatValue();
                float fFloatValue2 = ((Float) map.get("sy")).floatValue();
                float fFloatValue3 = ((Float) map.get("ex")).floatValue();
                float fFloatValue4 = ((Float) map.get("ey")).floatValue();
                this.mPaint.setColor(((Integer) map.get("penColor")).intValue());
                this.mPaint.setStyle(Paint.Style.STROKE);
                float f11 = this.zoomValue;
                canvas.drawRect(fFloatValue * f11, fFloatValue2 * f11, fFloatValue3 * f11, fFloatValue4 * f11, this.mPaint);
                this.mPaint.setColor(553647872);
                this.mPaint.setStyle(Paint.Style.FILL);
                float f12 = this.zoomValue;
                canvas.drawRect(fFloatValue * f12, fFloatValue2 * f12, fFloatValue3 * f12, fFloatValue4 * f12, this.mPaint);
            }
        }

        private void drawNotes(Canvas canvas) {
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeCap(Paint.Cap.ROUND);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.mNoteBmp, (int) (r0.getWidth() * this.zoomValue), (int) (this.mNoteBmp.getHeight() * this.zoomValue), false);
            this.mPaint.setStrokeWidth(1.0f);
            for (int i11 = 0; i11 < this.m_listNotes.size(); i11++) {
                Map<String, Object> map = this.m_listNotes.get(i11);
                float fFloatValue = ((Float) map.get("sx")).floatValue();
                float fFloatValue2 = ((Float) map.get("sy")).floatValue();
                ((Float) map.get("ex")).getClass();
                ((Float) map.get("ey")).getClass();
                this.mPaint.setColor(((Integer) map.get("penColor")).intValue());
                float f11 = this.zoomValue;
                canvas.drawBitmap(bitmapCreateScaledBitmap, fFloatValue * f11, f11 * fFloatValue2, this.mPaint);
                float f12 = this.zoomValue;
                canvas.drawText("…", (fFloatValue + 10.0f) * f12, (fFloatValue2 + 60.0f) * f12, this.mPaint);
            }
        }

        private void drawTxtHighLight(Canvas canvas) {
            this.mPaint.setStyle(Paint.Style.FILL);
            this.mPaint.setStrokeCap(Paint.Cap.ROUND);
            this.mPaint.setStrokeWidth(1.0f);
            for (int i11 = 0; i11 < this.hlist.size(); i11++) {
                HighLightInfo highLightInfo = this.hlist.get(i11);
                int i12 = highLightInfo.noteType;
                if (i12 == 1 || (i12 == 2 && !highLightInfo.noteText.equals(highLightInfo.tipText))) {
                    float f11 = highLightInfo.startX;
                    float f12 = highLightInfo.startY;
                    float f13 = highLightInfo.endX;
                    float f14 = highLightInfo.endY;
                    this.mPaint.setColor(highLightInfo.color);
                    int i13 = ((int) (((int) f14) - f12)) / 15;
                    float f15 = this.zoomValue;
                    if (f11 * f15 > 77.0f) {
                        f11 = 75.0f / f15;
                    }
                    if (f13 * f15 > 77.0f) {
                        f13 = 75.0f / f15;
                    }
                    if (i13 <= 1) {
                        canvas.drawRect(f11 * f15, f12 * f15, f13 * f15, f14 * f15, this.mPaint);
                    } else if (i13 > 1) {
                        for (int i14 = 0; i14 < i13; i14++) {
                            if (i14 == 0) {
                                float f16 = this.zoomValue;
                                if (f11 * f16 <= 64.166664f) {
                                    canvas.drawRect(f11 * f16, f12 * f16, 64.166664f, (15.0f + f12) * f16, this.mPaint);
                                }
                            } else if (i14 >= i13 - 1 || i14 <= 0) {
                                float f17 = this.zoomValue;
                                if (f13 * f17 > 12.833333f) {
                                    canvas.drawRect(12.833333f, ((i14 * 15) + f12) * f17, f13 * f17, (((i14 + 1) * 15) + f12) * f17, this.mPaint);
                                }
                            } else {
                                float f18 = this.zoomValue;
                                canvas.drawRect(12.833333f, ((i14 * 15) + f12) * f18, 64.166664f, (((i14 + 1) * 15) + f12) * f18, this.mPaint);
                            }
                        }
                    }
                }
            }
        }

        private void drawTxtNotes(Canvas canvas) {
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeCap(Paint.Cap.ROUND);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.mNoteBmp, (int) (r0.getWidth() * this.zoomValue), (int) (this.mNoteBmp.getHeight() * this.zoomValue), false);
            this.mPaint.setStrokeWidth(1.0f);
            for (int i11 = 0; i11 < this.hlist.size(); i11++) {
                HighLightInfo highLightInfo = this.hlist.get(i11);
                if (highLightInfo.noteType == 2) {
                    float f11 = highLightInfo.startX;
                    float f12 = highLightInfo.startY;
                    if (highLightInfo.noteText.equals(highLightInfo.tipText)) {
                        float f13 = this.zoomValue;
                        canvas.drawBitmap(bitmapCreateScaledBitmap, f11 * f13, f12 * f13, this.mPaint);
                    } else {
                        float width = this.mNoteBmp.getWidth();
                        float f14 = this.zoomValue;
                        canvas.drawBitmap(bitmapCreateScaledBitmap, 75.0f - (width * f14), f12 * f14, this.mPaint);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.i$j */
    public class j extends Handler {
        public static final int REFRESH_NOTELIST = 0;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public j() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 0) {
                if (C23767i.this.f88983z != 51 && C23767i.this.f88983z != 2 && C23767i.this.f88983z != 100) {
                    if (C23767i.this.f88974q != null) {
                        C23767i.this.f88974q.notifyDataSetChanged();
                    }
                } else if (C23767i.this.f88975r != null) {
                    C23767i.this.f88975r.notifyDataSetChanged();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.i$k */
    public class k implements Comparator<Map<String, Object>> {
        public k() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Map<String, Object> note1, Map<String, Object> note2) throws NumberFormatException {
            String str = (String) note1.get("pageNum");
            String str2 = (String) note2.get("pageNum");
            int iIntValue = ((Integer) note1.get("pageType")).intValue();
            int iIntValue2 = ((Integer) note2.get("pageType")).intValue();
            if (iIntValue > iIntValue2) {
                return 1;
            }
            if (iIntValue < iIntValue2) {
                return -1;
            }
            int i11 = Integer.parseInt(str);
            int i12 = Integer.parseInt(str2);
            if (i11 > i12) {
                return 1;
            }
            return i11 < i12 ? -1 : 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.i$l */
    public class l implements AdapterView.OnItemClickListener {
        public l() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) throws NumberFormatException {
            int iIntValue;
            int i11;
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C23767i.this.f88983z != 51 && C23767i.this.f88983z != 2 && C23767i.this.f88983z != 100) {
                i11 = Integer.parseInt((String) ((Map) C23767i.this.f88961d.get(position)).get("pageNum"));
                iIntValue = ((Integer) ((Map) C23767i.this.f88961d.get(position)).get("pageType")).intValue();
            } else if (C23767i.this.f88962e != null) {
                i11 = Integer.parseInt(((Map) C23767i.this.f88962e.get(position)).get("pageNum").toString());
                iIntValue = Integer.parseInt(((Map) C23767i.this.f88962e.get(position)).get("pageType").toString());
            } else {
                iIntValue = 6;
                i11 = 1;
            }
            C23767i.this.f88977t.obtainMessage(1, iIntValue, i11).sendToTarget();
            C23767i.this.f88960c.m95827b();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.i$m */
    public class m implements AdapterView.OnItemLongClickListener {
        public m() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            Dialog dialogM96244E = C23767i.this.m96244E(C23767i.this.f88958a.getString(C25727R.string.note_sure_to_delete_page), position);
            dialogM96244E.show();
            C6778g.m24682d().m24683a(dialogM96244E);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.i$n */
    public class n implements Comparator<Map<String, Object>> {
        public n() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Map<String, Object> note1, Map<String, Object> note2) throws NumberFormatException {
            String str = (String) note1.get("pageNum");
            String str2 = (String) note2.get("pageNum");
            int i11 = Integer.parseInt(note1.get("pageNum").toString());
            int i12 = Integer.parseInt(note2.get("pageNum").toString());
            if (i11 > i12) {
                return 1;
            }
            if (i11 < i12) {
                return -1;
            }
            int i13 = Integer.parseInt(str);
            int i14 = Integer.parseInt(str2);
            if (i13 > i14) {
                return 1;
            }
            return i13 < i14 ? -1 : 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.i$o */
    public class o implements AdapterView.OnItemClickListener {
        public o() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            C23767i c23767i = C23767i.this;
            c23767i.f88981x = (String) c23767i.f88980w.get(position);
            C23767i.this.f88977t.obtainMessage(2, C23767i.this.f88981x).sendToTarget();
            for (int i11 = 0; i11 < parent.getChildCount(); i11++) {
                if (C23767i.this.f88949D == 1) {
                    parent.getChildAt(i11).setBackgroundColor(Color.argb(255, 51, 51, 51));
                } else {
                    parent.getChildAt(i11).setBackgroundColor(Color.argb(255, 243, 243, 238));
                }
            }
            if (C23767i.this.f88949D == 1) {
                view.setBackgroundColor(Color.rgb(71, 71, 71));
            } else {
                view.setBackgroundColor(-1);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* renamed from: G */
    public final void m96246G(int position) throws DOMException, NumberFormatException {
        if (position == -1) {
            this.f88973p.m97117B();
            this.f88961d.clear();
            this.f88974q.notifyDataSetChanged();
        } else {
            this.f88973p.m97118C(String.valueOf(Integer.parseInt((String) this.f88961d.get(position).get("pageNum"))), String.valueOf(((Integer) this.f88961d.get(position).get("pageType")).intValue()));
            this.f88961d.remove(position);
            this.f88974q.notifyDataSetChanged();
        }
    }

    /* renamed from: H */
    public final void m96247H(int position) throws DOMException, NumberFormatException {
        if (position == -1) {
            this.f88972o.m97212r();
            this.f88973p.m97117B();
            this.f88961d.clear();
            this.f88962e.clear();
            this.f88975r.notifyDataSetChanged();
            PdfNoteView pdfNoteView = this.f88946A;
            if (pdfNoteView != null) {
                pdfNoteView.m96065c0();
                return;
            }
            return;
        }
        Map<String, Object> map = this.f88962e.get(position);
        if (((Boolean) map.get("txtNote")).booleanValue()) {
            for (HighLightInfo highLightInfo : (List) map.get("t_HIGH")) {
                this.f88972o.m97211q(highLightInfo.mXmlParent, highLightInfo.mXmlSelf);
                PdfNoteView pdfNoteView2 = this.f88946A;
                if (pdfNoteView2 != null) {
                    pdfNoteView2.m96063b0(highLightInfo);
                }
            }
        }
        if (((Boolean) map.get("haszoomimg")).booleanValue()) {
            this.f88973p.m97118C(String.valueOf(Integer.parseInt((String) map.get("pageNum"))), String.valueOf(((Integer) map.get("pageType")).intValue()));
        }
        this.f88962e.remove(position);
        this.f88975r.notifyDataSetChanged();
    }

    /* renamed from: Z */
    public final void m96265Z() {
        for (int i11 = 0; i11 < this.f88965h.getChildCount(); i11++) {
            if (this.f88980w.get(i11).equals(this.f88981x)) {
                if (this.f88949D == 1) {
                    this.f88965h.getChildAt(i11).setBackgroundColor(Color.rgb(71, 71, 71));
                } else {
                    this.f88965h.getChildAt(i11).setBackgroundColor(-1);
                }
            } else if (this.f88949D == 1) {
                this.f88965h.getChildAt(i11).setBackgroundColor(Color.argb(255, 51, 51, 51));
            } else {
                this.f88965h.getChildAt(i11).setBackgroundColor(Color.argb(255, 243, 243, 238));
            }
        }
    }

    /* renamed from: C */
    public final void m96242C() throws Resources.NotFoundException {
        if (this.f88955J) {
            this.f88953H.setText(C25727R.string.hide_note);
        } else {
            this.f88953H.setText(C25727R.string.view_note);
        }
        if (this.f88949D == 1) {
            int color = this.f88958a.getResources().getColor(C25727R.color.night_mode_text_color);
            this.f88950E.setTextColor(color);
            this.f88951F.setTextColor(color);
            this.f88965h.setBackgroundResource(C25727R.drawable.shape_bg_listview_night);
            this.f88952G.setBackgroundResource(C25727R.drawable.epub_lum_back_nightmode);
            this.f88966i.setTextColor(color);
            this.f88966i.setBackgroundResource(C25727R.drawable.popup_btn_night);
            this.f88967j.setTextColor(color);
            this.f88967j.setBackgroundResource(C25727R.drawable.popup_btn_night);
            this.f88969l.setTextColor(color);
            this.f88968k.setTextColor(color);
            this.f88953H.setTextColor(color);
            this.f88953H.setBackgroundResource(C25727R.drawable.popup_btn_night);
            int i11 = this.f88948C;
            if (i11 == 0) {
                this.f88968k.setBackgroundResource(C25727R.drawable.btn_right_normal_night);
                this.f88969l.setBackgroundResource(C25727R.drawable.btn_left_press_night);
                return;
            } else {
                if (i11 == 1) {
                    this.f88968k.setBackgroundResource(C25727R.drawable.btn_right_press_night);
                    this.f88969l.setBackgroundResource(C25727R.drawable.btn_left_normal_night);
                    return;
                }
                return;
            }
        }
        int color2 = this.f88958a.getResources().getColor(C25727R.color.read_set_text_color);
        this.f88950E.setTextColor(color2);
        this.f88951F.setTextColor(color2);
        this.f88965h.setBackgroundResource(C25727R.drawable.shape_bg_listview);
        this.f88952G.setBackgroundResource(C25727R.drawable.epub_lum_back);
        this.f88966i.setTextColor(color2);
        this.f88966i.setBackgroundResource(C25727R.drawable.popup_btn);
        this.f88967j.setTextColor(color2);
        this.f88967j.setBackgroundResource(C25727R.drawable.popup_btn);
        this.f88969l.setTextColor(color2);
        this.f88968k.setTextColor(color2);
        this.f88953H.setTextColor(color2);
        this.f88953H.setBackgroundResource(C25727R.drawable.popup_btn);
        int i12 = this.f88948C;
        if (i12 == 0) {
            this.f88968k.setBackgroundResource(C25727R.drawable.btn_right_normal);
            this.f88969l.setBackgroundResource(C25727R.drawable.btn_left_press);
        } else if (i12 == 1) {
            this.f88968k.setBackgroundResource(C25727R.drawable.btn_right_press);
            this.f88969l.setBackgroundResource(C25727R.drawable.btn_left_normal);
        }
    }

    /* renamed from: D */
    public final void m96243D() {
        List<Map<String, Object>> list = this.f88961d;
        if (list != null) {
            list.clear();
            this.f88961d = null;
        }
        List<Map<String, Object>> list2 = this.f88962e;
        if (list2 != null) {
            list2.clear();
            this.f88962e = null;
        }
    }

    /* renamed from: E */
    public Dialog m96244E(String msg, final int position) {
        return new AlertDialog.Builder(this.f88958a).setTitle(C25727R.string.note_alert).setMessage(msg).setPositiveButton(C25727R.string.note_ok, new h(position)).setNegativeButton(C25727R.string.note_cancle, (DialogInterface.OnClickListener) null).create();
    }

    /* renamed from: F */
    public final void m96245F(int position) throws DOMException, NumberFormatException {
        int i11 = this.f88983z;
        if (i11 == 51 || i11 == 2 || i11 == 100) {
            m96247H(position);
        } else {
            m96246G(position);
        }
    }

    /* renamed from: I */
    public C23891p m96248I() {
        return this.f88972o;
    }

    /* renamed from: J */
    public C23889n m96249J() {
        return this.f88973p;
    }

    /* renamed from: K */
    public void m96250K() {
        View viewInflate = LayoutInflater.from(this.f88958a).inflate(C25727R.layout.book_note_list_popup, (ViewGroup) null);
        this.f88963f = viewInflate;
        this.f88964g = (ListView) viewInflate.findViewById(C25727R.id.note_list_lv_list);
        this.f88965h = (ListView) this.f88963f.findViewById(C25727R.id.note_list_lv_users);
        this.f88966i = (Button) this.f88963f.findViewById(C25727R.id.btn_delete_all_note);
        this.f88967j = (Button) this.f88963f.findViewById(C25727R.id.btn_note_refresh);
        this.f88968k = (Button) this.f88963f.findViewById(C25727R.id.btnOthersNote);
        this.f88969l = (Button) this.f88963f.findViewById(C25727R.id.btnMyNote);
        this.f88970m = (CheckBox) this.f88963f.findViewById(C25727R.id.cbShareMyNote);
        this.f88971n = (TextView) this.f88963f.findViewById(C25727R.id.tvShareMyNote);
        this.f88950E = (TextView) this.f88963f.findViewById(C25727R.id.note_list_tv_title);
        this.f88951F = (TextView) this.f88963f.findViewById(C25727R.id.tvShareMyNote);
        this.f88952G = (LinearLayout) this.f88963f.findViewById(C25727R.id.note_list_ll_list);
        this.f88953H = (Button) this.f88963f.findViewById(C25727R.id.btn_view_hide_note);
    }

    /* renamed from: L */
    public List<Map<String, Object>> m96251L(List<Map<String, Object>> pdfnolist) throws NumberFormatException {
        ArrayList arrayList = new ArrayList();
        List<Map<String, Object>> list = this.f88961d;
        if (list != null && pdfnolist != null) {
            if (list.size() == 0 && pdfnolist.size() > 0) {
                for (Map<String, Object> map : pdfnolist) {
                    map.put("haszoomimg", Boolean.FALSE);
                    map.put("txtNote", Boolean.TRUE);
                    arrayList.add(map);
                }
            } else if (this.f88961d.size() > 0 && pdfnolist.size() == 0) {
                for (Map<String, Object> map2 : this.f88961d) {
                    map2.put("txtNote", Boolean.FALSE);
                    arrayList.add(map2);
                }
            } else if (this.f88961d.size() > 0 && pdfnolist.size() > 0) {
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (i11 >= this.f88961d.size() && i12 >= pdfnolist.size()) {
                        break;
                    }
                    Map<String, Object> map3 = i11 < this.f88961d.size() ? this.f88961d.get(i11) : null;
                    Map<String, Object> map4 = i12 < pdfnolist.size() ? pdfnolist.get(i12) : null;
                    if (map3 != null && map4 != null) {
                        int i13 = Integer.parseInt(map3.get("pageNum").toString());
                        int i14 = Integer.parseInt(map4.get("pageNum").toString());
                        if (i13 == i14) {
                            map3.put("t_HIGH", map4.get("t_HIGH"));
                            map3.put("txtNote", Boolean.TRUE);
                            arrayList.add(map3);
                            i11++;
                        } else if (i13 > i14) {
                            map4.put("haszoomimg", Boolean.FALSE);
                            map4.put("txtNote", Boolean.TRUE);
                            arrayList.add(map4);
                        } else {
                            map3.put("txtNote", Boolean.FALSE);
                            arrayList.add(map3);
                            i11++;
                        }
                        i12++;
                    } else if (map3 == null && map4 != null) {
                        map4.put("haszoomimg", Boolean.FALSE);
                        map4.put("txtNote", Boolean.TRUE);
                        arrayList.add(map4);
                        i12++;
                    } else if (map3 != null && map4 == null) {
                        map3.put("txtNote", Boolean.FALSE);
                        arrayList.add(map3);
                        i11++;
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: M */
    public void m96252M() throws NumberFormatException {
        int i11 = this.f88983z;
        if (i11 == 51 || i11 == 2 || i11 == 100) {
            m96254O();
        } else {
            m96253N();
        }
    }

    /* renamed from: N */
    public void m96253N() throws NumberFormatException {
        if (this.f88973p == null) {
            return;
        }
        i iVar = this.f88978u;
        if (iVar != null) {
            iVar.finish();
        }
        List<Map<String, Object>> list = this.f88961d;
        if (list != null) {
            list.clear();
            this.f88961d = null;
        }
        this.f88961d = new ArrayList();
        k kVar = new k();
        this.f88973p.m97146s(this.f88961d, this.f88976s);
        Collections.sort(this.f88961d, kVar);
        C23759a c23759a = new C23759a(this.f88958a, this.f88961d, C25727R.layout.book_note_list_item);
        this.f88974q = c23759a;
        c23759a.m96120b(this.f88949D);
        this.f88964g.setAdapter((ListAdapter) this.f88974q);
        this.f88976s.sendEmptyMessage(0);
        i iVar2 = new i(this.f88961d, this.f88976s);
        this.f88978u = iVar2;
        iVar2.start();
    }

    /* renamed from: O */
    public void m96254O() throws NumberFormatException {
        if (this.f88972o == null || this.f88973p == null) {
            return;
        }
        List<Map<String, Object>> list = this.f88961d;
        if (list != null) {
            list.clear();
            this.f88961d = null;
        }
        List<Map<String, Object>> list2 = this.f88962e;
        if (list2 != null) {
            list2.clear();
            this.f88962e = null;
        }
        this.f88961d = new ArrayList();
        k kVar = new k();
        this.f88973p.m97146s(this.f88961d, null);
        Collections.sort(this.f88961d, kVar);
        List<Map<String, Object>> listM97204j = this.f88972o.m97204j();
        n nVar = new n();
        if (listM97204j != null) {
            Collections.sort(listM97204j, nVar);
        }
        this.f88962e = m96251L(listM97204j);
        C23761c c23761c = new C23761c(this.f88958a, this.f88962e);
        this.f88975r = c23761c;
        c23761c.m96124d(this.f88949D);
        this.f88964g.setAdapter((ListAdapter) this.f88975r);
        this.f88976s.sendEmptyMessage(0);
        i iVar = new i(this.f88962e, this.f88976s);
        this.f88978u = iVar;
        iVar.start();
    }

    /* renamed from: P */
    public void m96255P(int booktype) {
        this.f88983z = booktype;
    }

    /* renamed from: Q */
    public final void m96256Q() {
        this.f88966i.setOnClickListener(new a());
        this.f88967j.setOnClickListener(new b());
        this.f88969l.setOnClickListener(new c());
        this.f88968k.setOnClickListener(new d());
        this.f88953H.setOnClickListener(this.f88956K);
    }

    /* renamed from: R */
    public void m96257R(boolean oldNote) {
        this.f88947B = oldNote;
    }

    /* renamed from: S */
    public void m96258S(boolean isShared) {
        CheckBox checkBox = this.f88970m;
        if (checkBox != null) {
            checkBox.setChecked(isShared);
        }
    }

    /* renamed from: T */
    public void m96259T(PdfNoteView pdfNoteView) {
        this.f88946A = pdfNoteView;
    }

    /* renamed from: U */
    public void m96260U(C23891p mPdfNoteXmlParser) {
        this.f88972o = mPdfNoteXmlParser;
    }

    /* renamed from: V */
    public void m96261V(int readMode) {
        this.f88949D = readMode;
    }

    /* renamed from: W */
    public void m96262W(InterfaceC23866s listener) {
        this.f88954I = listener;
    }

    /* renamed from: X */
    public void m96263X(String shareList) {
        try {
            JSONArray jSONArray = new JSONArray(shareList);
            this.f88980w.clear();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string = jSONArray.getJSONObject(i11).getString("user_name");
                if (string != null && !string.equalsIgnoreCase(this.f88982y)) {
                    this.f88980w.add(string);
                }
            }
            this.f88979v.notifyDataSetChanged();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Y */
    public void m96264Y(String userName) {
        this.f88982y = userName;
    }

    /* renamed from: a0 */
    public void m96266a0(boolean vis) {
        this.f88955J = vis;
    }

    /* renamed from: b0 */
    public void m96267b0(C23889n mNoteXmlParser) {
        this.f88973p = mNoteXmlParser;
    }

    /* renamed from: c0 */
    public void m96268c0(View v11) throws Resources.NotFoundException, NumberFormatException {
        String str;
        if (this.f88960c == null) {
            C23865q c23865q = new C23865q(v11, this.f88963f);
            this.f88960c = c23865q;
            c23865q.m95836k(1);
            this.f88960c.m95837l(20);
            this.f88960c.m95838m(new g());
        }
        m96252M();
        if (this.f88948C == 1 && ((str = this.f88981x) == null || str.length() <= 0)) {
            m96243D();
        }
        this.f88979v.m96311b(this.f88949D);
        m96242C();
        this.f88960c.m96780x(this.f88949D);
        this.f88960c.m96781y();
    }

    /* renamed from: d0 */
    public void m96269d0(int visibility) {
        CheckBox checkBox = this.f88970m;
        if (checkBox != null) {
            checkBox.setVisibility(visibility);
        }
        TextView textView = this.f88971n;
        if (textView != null) {
            textView.setVisibility(visibility);
        }
    }

    public C23767i(Context context, Handler noteHandler, C23889n noteXmlParser) {
        this.f88958a = context;
        this.f88977t = noteHandler;
        this.f88973p = noteXmlParser;
        m96250K();
        this.f88976s = new j();
        this.f88964g.setOnItemClickListener(new l());
        this.f88964g.setOnItemLongClickListener(new m());
        m96256Q();
        this.f88970m.setOnCheckedChangeListener(this.f88957L);
        this.f88980w = new ArrayList<>();
        C23770l c23770l = new C23770l(context, C25727R.layout.note_user_list_item, this.f88980w);
        this.f88979v = c23770l;
        this.f88965h.setAdapter((ListAdapter) c23770l);
        this.f88965h.setOnItemClickListener(new o());
    }
}
