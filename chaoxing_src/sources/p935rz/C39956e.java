package p935rz;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.necer.C29087R;
import com.necer.calendar.InterfaceC29093c;
import com.necer.entity.CalendarDate;
import com.necer.utils.C29098a;
import com.necer.utils.C29100c;
import com.necer.utils.C29101d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.joda.time.LocalDate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rz.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39956e implements InterfaceC39955d {

    /* renamed from: a */
    public C29098a f145726a;

    /* renamed from: b */
    public Paint f145727b;

    /* renamed from: c */
    public int f145728c = 255;

    /* renamed from: d */
    public List<LocalDate> f145729d;

    /* renamed from: e */
    public List<LocalDate> f145730e;

    /* renamed from: f */
    public List<LocalDate> f145731f;

    /* renamed from: g */
    public Map<LocalDate, String> f145732g;

    /* renamed from: h */
    public Map<LocalDate, Integer> f145733h;

    /* renamed from: i */
    public Map<LocalDate, String> f145734i;

    /* renamed from: j */
    public InterfaceC29093c f145735j;

    /* renamed from: k */
    public Drawable f145736k;

    /* renamed from: l */
    public Drawable f145737l;

    /* renamed from: m */
    public Drawable f145738m;

    /* renamed from: n */
    public Drawable f145739n;

    /* renamed from: o */
    public Drawable f145740o;

    /* renamed from: p */
    public Drawable f145741p;

    /* renamed from: q */
    public Context f145742q;

    /* renamed from: e */
    public void m162442e(List<String> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            try {
                LocalDate localDate = new LocalDate(list.get(i11));
                if (!this.f145731f.contains(localDate)) {
                    this.f145731f.add(localDate);
                }
            } catch (Exception unused) {
                throw new RuntimeException("setPointList的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        this.f145735j.mo116672j();
    }

    /* renamed from: l */
    public final int[] m162449l(float f11, float f12) {
        int[] iArr = new int[2];
        C29098a c29098a = this.f145726a;
        switch (c29098a.f109656C) {
            case 401:
                float f13 = c29098a.f109655B;
                iArr[0] = (int) (f11 - f13);
                iArr[1] = (int) (f12 - (f13 / 2.0f));
                break;
            case 402:
                float f14 = c29098a.f109655B;
                iArr[0] = (int) (f11 + f14);
                iArr[1] = (int) (f12 + (f14 / 2.0f));
                break;
            case 403:
                float f15 = c29098a.f109655B;
                iArr[0] = (int) (f11 - f15);
                iArr[1] = (int) (f12 + (f15 / 2.0f));
                break;
            default:
                float f16 = c29098a.f109655B;
                iArr[0] = (int) (f11 + f16);
                iArr[1] = (int) (f12 - (f16 / 2.0f));
                break;
        }
        return iArr;
    }

    @Override // p935rz.InterfaceC39955d
    /* renamed from: c */
    public void mo162440c(Canvas canvas, RectF rectF, LocalDate localDate) {
        C29098a c29098a = this.f145726a;
        m162447j(canvas, rectF, localDate, c29098a.f109690f, c29098a.f109681a0);
        C29098a c29098a2 = this.f145726a;
        m162445h(canvas, rectF, localDate, c29098a2.f109669P, c29098a2.f109681a0);
        m162446i(canvas, rectF, localDate, this.f145739n, this.f145726a.f109681a0);
        C29098a c29098a3 = this.f145726a;
        m162444g(canvas, rectF, localDate, c29098a3.f109710r, c29098a3.f109714v, c29098a3.f109660G, c29098a3.f109664K, c29098a3.f109681a0);
        m162448k(canvas, rectF, this.f145726a.f109681a0, localDate);
    }

    /* renamed from: g */
    public final void m162444g(Canvas canvas, RectF rectF, LocalDate localDate, Drawable drawable, Drawable drawable2, int i11, int i12, int i13) {
        if (this.f145726a.f109715w) {
            int[] iArrM162449l = m162449l(rectF.centerX(), rectF.centerY());
            if (this.f145729d.contains(localDate)) {
                if (drawable == null) {
                    this.f145727b.setTextSize(this.f145726a.f109718z);
                    this.f145727b.setColor(i11);
                    canvas.drawText(TextUtils.isEmpty(this.f145726a.f109716x) ? this.f145742q.getString(C29087R.string.N_holidayText) : this.f145726a.f109716x, iArrM162449l[0], m162450m(iArrM162449l[1]), this.f145727b);
                    return;
                } else {
                    drawable.setBounds(C29101d.m116737a(iArrM162449l[0], iArrM162449l[1], drawable));
                    drawable.setAlpha(i13);
                    drawable.draw(canvas);
                    return;
                }
            }
            if (this.f145730e.contains(localDate)) {
                if (drawable2 != null) {
                    drawable2.setBounds(C29101d.m116737a(iArrM162449l[0], iArrM162449l[1], drawable2));
                    drawable2.setAlpha(i13);
                    drawable2.draw(canvas);
                } else {
                    this.f145727b.setTextSize(this.f145726a.f109718z);
                    this.f145727b.setColor(i12);
                    this.f145727b.setFakeBoldText(this.f145726a.f109654A);
                    canvas.drawText(TextUtils.isEmpty(this.f145726a.f109717y) ? this.f145742q.getString(C29087R.string.N_workdayText) : this.f145726a.f109717y, iArrM162449l[0], m162450m(iArrM162449l[1]), this.f145727b);
                }
            }
        }
    }

    /* renamed from: h */
    public final void m162445h(Canvas canvas, RectF rectF, LocalDate localDate, int i11, int i12) {
        if (this.f145726a.f109665L) {
            CalendarDate calendarDateM116724a = C29100c.m116724a(localDate);
            String str = this.f145732g.get(calendarDateM116724a.localDate);
            if (TextUtils.isEmpty(str)) {
                str = !TextUtils.isEmpty(calendarDateM116724a.lunarHoliday) ? calendarDateM116724a.lunarHoliday : !TextUtils.isEmpty(calendarDateM116724a.solarTerm) ? calendarDateM116724a.solarTerm : !TextUtils.isEmpty(calendarDateM116724a.solarHoliday) ? calendarDateM116724a.solarHoliday : calendarDateM116724a.lunar.lunarOnDrawStr;
            }
            Integer num = this.f145733h.get(calendarDateM116724a.localDate);
            Paint paint = this.f145727b;
            if (num != null) {
                i11 = num.intValue();
            }
            paint.setColor(i11);
            this.f145727b.setTextSize(this.f145726a.f109670Q);
            this.f145727b.setAlpha(i12);
            this.f145727b.setFakeBoldText(this.f145726a.f109671R);
            canvas.drawText(str, rectF.centerX(), rectF.centerY() + this.f145726a.f109672S, this.f145727b);
        }
    }

    /* renamed from: i */
    public final void m162446i(Canvas canvas, RectF rectF, LocalDate localDate, Drawable drawable, int i11) {
        if (this.f145731f.contains(localDate)) {
            drawable.setBounds(C29101d.m116737a((int) rectF.centerX(), (int) (this.f145726a.f109704m == 201 ? rectF.centerY() + this.f145726a.f109706n : rectF.centerY() - this.f145726a.f109706n), drawable));
            drawable.setAlpha(i11);
            drawable.draw(canvas);
        }
    }

    /* renamed from: j */
    public final void m162447j(Canvas canvas, RectF rectF, LocalDate localDate, int i11, int i12) {
        this.f145727b.setColor(i11);
        this.f145727b.setAlpha(i12);
        this.f145727b.setTextSize(this.f145726a.f109692g);
        this.f145727b.setFakeBoldText(this.f145726a.f109694h);
        String str = localDate.getDayOfMonth() + "";
        float fCenterX = rectF.centerX();
        boolean z11 = this.f145726a.f109665L;
        float fCenterY = rectF.centerY();
        if (!z11) {
            fCenterY = m162450m(fCenterY);
        }
        canvas.drawText(str, fCenterX, fCenterY, this.f145727b);
    }

    /* renamed from: m */
    public final float m162450m(float f11) {
        Paint.FontMetrics fontMetrics = this.f145727b.getFontMetrics();
        float f12 = fontMetrics.bottom;
        float f13 = fontMetrics.top;
        return (f11 - ((f12 - f13) / 2.0f)) - f13;
    }

    /* renamed from: n */
    public void m162451n(List<String> list, List<String> list2) {
        this.f145729d.clear();
        this.f145730e.clear();
        for (int i11 = 0; i11 < list.size(); i11++) {
            try {
                this.f145729d.add(new LocalDate(list.get(i11)));
            } catch (Exception unused) {
                throw new RuntimeException("setLegalHolidayList集合中的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        for (int i12 = 0; i12 < list2.size(); i12++) {
            try {
                this.f145730e.add(new LocalDate(list2.get(i12)));
            } catch (Exception unused2) {
                throw new RuntimeException("setLegalHolidayList集合中的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        this.f145735j.mo116672j();
    }

    /* renamed from: o */
    public void m162452o(List<String> list) {
        this.f145731f.clear();
        for (int i11 = 0; i11 < list.size(); i11++) {
            try {
                this.f145731f.add(new LocalDate(list.get(i11)));
            } catch (Exception unused) {
                throw new RuntimeException("setPointList的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        this.f145735j.mo116672j();
    }

    /* renamed from: p */
    public void m162453p(Map<String, Integer> map) {
        this.f145733h.clear();
        for (String str : map.keySet()) {
            try {
                this.f145733h.put(new LocalDate(str), map.get(str));
            } catch (Exception unused) {
                throw new RuntimeException("setReplaceLunarColorMap的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        this.f145735j.mo116672j();
    }

    /* renamed from: q */
    public void m162454q(Map<String, String> map) {
        this.f145732g.clear();
        for (String str : map.keySet()) {
            try {
                this.f145732g.put(new LocalDate(str), map.get(str));
            } catch (Exception unused) {
                throw new RuntimeException("setReplaceLunarStrMap的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        this.f145735j.mo116672j();
    }

    /* renamed from: r */
    public void m162455r(Map<String, String> map) {
        this.f145734i.clear();
        for (String str : map.keySet()) {
            try {
                this.f145734i.put(new LocalDate(str), map.get(str));
            } catch (Exception unused) {
                throw new RuntimeException("setStretchStrMap的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        this.f145735j.mo116672j();
    }

    public C39956e(Context context, InterfaceC29093c interfaceC29093c) {
        this.f145726a = interfaceC29093c.getAttrs();
        this.f145742q = context;
        this.f145735j = interfaceC29093c;
        Paint paint = new Paint();
        this.f145727b = paint;
        paint.setAntiAlias(true);
        this.f145727b.setTextAlign(Paint.Align.CENTER);
        this.f145731f = new ArrayList();
        this.f145729d = new ArrayList();
        this.f145730e = new ArrayList();
        this.f145732g = new HashMap();
        this.f145733h = new HashMap();
        this.f145734i = new HashMap();
        this.f145736k = ContextCompat.getDrawable(context, this.f145726a.f109682b);
        this.f145737l = ContextCompat.getDrawable(context, this.f145726a.f109680a);
        this.f145738m = ContextCompat.getDrawable(context, this.f145726a.f109700k);
        this.f145739n = ContextCompat.getDrawable(context, this.f145726a.f109702l);
        this.f145740o = ContextCompat.getDrawable(context, this.f145726a.f109696i);
        this.f145741p = ContextCompat.getDrawable(context, this.f145726a.f109698j);
        List<String> listM116725b = C29100c.m116725b();
        for (int i11 = 0; i11 < listM116725b.size(); i11++) {
            this.f145729d.add(new LocalDate(listM116725b.get(i11)));
        }
        List<String> listM116732i = C29100c.m116732i();
        for (int i12 = 0; i12 < listM116732i.size(); i12++) {
            this.f145730e.add(new LocalDate(listM116732i.get(i12)));
        }
    }

    @Override // p935rz.InterfaceC39955d
    /* renamed from: a */
    public void mo162438a(Canvas canvas, RectF rectF, LocalDate localDate, List<LocalDate> list) {
        if (list.contains(localDate)) {
            m162443f(canvas, this.f145737l, rectF, this.f145728c);
            m162447j(canvas, rectF, localDate, this.f145726a.f109684c, this.f145728c);
            m162445h(canvas, rectF, localDate, this.f145726a.f109666M, this.f145728c);
            m162446i(canvas, rectF, localDate, this.f145740o, this.f145728c);
            C29098a c29098a = this.f145726a;
            m162444g(canvas, rectF, localDate, c29098a.f109707o, c29098a.f109711s, c29098a.f109657D, c29098a.f109661H, this.f145728c);
        } else {
            m162447j(canvas, rectF, localDate, this.f145726a.f109686d, this.f145728c);
            m162445h(canvas, rectF, localDate, this.f145726a.f109667N, this.f145728c);
            m162446i(canvas, rectF, localDate, this.f145741p, this.f145728c);
            C29098a c29098a2 = this.f145726a;
            m162444g(canvas, rectF, localDate, c29098a2.f109708p, c29098a2.f109712t, c29098a2.f109658E, c29098a2.f109662I, this.f145728c);
        }
        m162448k(canvas, rectF, this.f145728c, localDate);
    }

    @Override // p935rz.InterfaceC39955d
    /* renamed from: b */
    public void mo162439b(Canvas canvas, RectF rectF, LocalDate localDate, List<LocalDate> list) {
        if (list.contains(localDate)) {
            m162443f(canvas, this.f145736k, rectF, this.f145726a.f109673T);
            C29098a c29098a = this.f145726a;
            m162447j(canvas, rectF, localDate, c29098a.f109688e, c29098a.f109673T);
            C29098a c29098a2 = this.f145726a;
            m162445h(canvas, rectF, localDate, c29098a2.f109668O, c29098a2.f109673T);
            m162446i(canvas, rectF, localDate, this.f145738m, this.f145726a.f109673T);
            C29098a c29098a3 = this.f145726a;
            m162444g(canvas, rectF, localDate, c29098a3.f109709q, c29098a3.f109713u, c29098a3.f109659F, c29098a3.f109663J, c29098a3.f109673T);
        } else {
            C29098a c29098a4 = this.f145726a;
            m162447j(canvas, rectF, localDate, c29098a4.f109690f, c29098a4.f109673T);
            C29098a c29098a5 = this.f145726a;
            m162445h(canvas, rectF, localDate, c29098a5.f109669P, c29098a5.f109673T);
            m162446i(canvas, rectF, localDate, this.f145739n, this.f145726a.f109673T);
            C29098a c29098a6 = this.f145726a;
            m162444g(canvas, rectF, localDate, c29098a6.f109710r, c29098a6.f109714v, c29098a6.f109660G, c29098a6.f109664K, c29098a6.f109673T);
        }
        m162448k(canvas, rectF, this.f145726a.f109673T, localDate);
    }

    @Override // p935rz.InterfaceC39955d
    /* renamed from: d */
    public void mo162441d(Canvas canvas, RectF rectF, LocalDate localDate, List<LocalDate> list) {
        if (list.contains(localDate)) {
            m162443f(canvas, this.f145736k, rectF, this.f145728c);
            m162447j(canvas, rectF, localDate, this.f145726a.f109688e, this.f145728c);
            m162445h(canvas, rectF, localDate, this.f145726a.f109668O, this.f145728c);
            m162446i(canvas, rectF, localDate, this.f145738m, this.f145728c);
            C29098a c29098a = this.f145726a;
            m162444g(canvas, rectF, localDate, c29098a.f109709q, c29098a.f109713u, c29098a.f109659F, c29098a.f109663J, this.f145728c);
        } else {
            m162447j(canvas, rectF, localDate, this.f145726a.f109690f, this.f145728c);
            m162445h(canvas, rectF, localDate, this.f145726a.f109669P, this.f145728c);
            m162446i(canvas, rectF, localDate, this.f145739n, this.f145728c);
            C29098a c29098a2 = this.f145726a;
            m162444g(canvas, rectF, localDate, c29098a2.f109710r, c29098a2.f109714v, c29098a2.f109660G, c29098a2.f109664K, this.f145728c);
        }
        m162448k(canvas, rectF, this.f145728c, localDate);
    }

    /* renamed from: f */
    public final void m162443f(Canvas canvas, Drawable drawable, RectF rectF, int i11) {
        drawable.setBounds(C29101d.m116737a((int) rectF.centerX(), (int) rectF.centerY(), drawable));
        drawable.setAlpha(i11);
        drawable.draw(canvas);
    }

    /* renamed from: k */
    public final void m162448k(Canvas canvas, RectF rectF, int i11, LocalDate localDate) {
        if (rectF.centerY() + this.f145726a.f109691f0 <= rectF.bottom) {
            String str = this.f145734i.get(localDate);
            if (!TextUtils.isEmpty(str)) {
                this.f145727b.setTextSize(this.f145726a.f109685c0);
                this.f145727b.setColor(this.f145726a.f109689e0);
                this.f145727b.setAlpha(i11);
                this.f145727b.setFakeBoldText(this.f145726a.f109687d0);
                canvas.drawText(str, rectF.centerX(), rectF.centerY() + this.f145726a.f109691f0, this.f145727b);
            }
        }
    }
}
