package com.chaoxing.mobile.office.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.TypedValue;
import com.chaoxing.mobile.office.calendarview.BaseCalendarView;
import com.chaoxing.mobile.office.calendarview.CalendarModel;
import p501d1.InterfaceC32369r;
import p888qk.C39293a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.calendarview.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C19993b extends BaseCalendarView {

    /* renamed from: l */
    public final float f73550l;

    /* renamed from: m */
    public final float f73551m;

    /* renamed from: n */
    public final float f73552n;

    /* renamed from: o */
    public final float f73553o;

    /* renamed from: k */
    public final Paint m79066k(int color, boolean fillAndStoke) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setFakeBoldText(false);
        paint.setColor(color);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(0.0f);
        if (fillAndStoke) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            return paint;
        }
        paint.setStrokeWidth(2.0f);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    public C19993b(Context context, BaseCalendarView.MODEL model) {
        super(context, model);
        this.f73550l = (float) (getResources().getDisplayMetrics().density * 2.5d);
        this.f73551m = TypedValue.applyDimension(2, 12.0f, getResources().getDisplayMetrics());
        this.f73552n = TypedValue.applyDimension(2, 7.5f, getResources().getDisplayMetrics());
        this.f73553o = TypedValue.applyDimension(2, 7.5f, getResources().getDisplayMetrics());
    }

    @Override // com.chaoxing.mobile.office.calendarview.BaseCalendarView
    /* renamed from: g */
    public void mo79036g(Canvas canvas, CalendarModel calendarModel, int width, int height, int cx2, int cy2) {
        if (calendarModel.isToady()) {
            if (calendarModel.isSelect()) {
                canvas.drawCircle(cx2, cy2, Math.min(width, height) * 0.38f, m79066k(C39293a.f142897e, true));
                return;
            } else {
                canvas.drawCircle(cx2, cy2, Math.min(width, height) * 0.38f, m79066k(C39293a.f142897e, false));
                return;
            }
        }
        if (calendarModel.isSelect()) {
            canvas.drawCircle(cx2, cy2, Math.min(width, height) * 0.38f, m79066k(C39293a.f142897e, true));
        }
    }

    @Override // com.chaoxing.mobile.office.calendarview.BaseCalendarView
    /* renamed from: h */
    public void mo79037h(Canvas canvas, CalendarModel calendarModel, int left, int top2, int itemWidth, int itemHeight) {
        CalendarModel.SchemeModel schemeModel = calendarModel.getSchemeModel();
        if (schemeModel != null) {
            if (schemeModel.isSignSymbol()) {
                canvas.drawCircle(left + (itemWidth * 0.5f), top2 + (itemHeight * 0.95f), this.f73550l, C39293a.m159907a(schemeModel.getSignSymbolColor()));
            }
            if (schemeModel.isSignText()) {
                Paint paintM159910d = C39293a.m159910d(C39293a.f142897e, this.f73553o);
                paintM159910d.setFakeBoldText(true);
                canvas.drawText(schemeModel.getSignText(), left + (itemWidth * 0.82f), top2 + (itemHeight * 0.18f) + ((paintM159910d.getFontMetrics().bottom - paintM159910d.getFontMetrics().top) * 0.3f), paintM159910d);
            }
        }
    }

    @Override // com.chaoxing.mobile.office.calendarview.BaseCalendarView
    /* renamed from: i */
    public void mo79038i(Canvas canvas, CalendarModel calendarModel, int left, int top2, int cx2, int cy2) {
        int i11;
        int i12 = -1;
        if (calendarModel.isToady()) {
            if (!calendarModel.isSelect()) {
                i12 = C39293a.f142896d;
            }
        } else if (!calendarModel.isSelect()) {
            if (calendarModel.isFuture()) {
                i12 = C39293a.f142898f;
            } else {
                if (calendarModel.isCurMonth()) {
                    i11 = C39293a.f142896d;
                } else {
                    i11 = C39293a.f142898f;
                }
                i12 = i11;
            }
        }
        Paint paintM159910d = C39293a.m159910d(i12, this.f73551m);
        Paint.FontMetrics fontMetrics = paintM159910d.getFontMetrics();
        float f11 = cx2;
        float f12 = cy2;
        canvas.drawText(String.valueOf(calendarModel.getDay()), f11, f12 - ((fontMetrics.bottom - fontMetrics.top) * 0.08f), paintM159910d);
        Paint paintM159910d2 = C39293a.m159910d(i12, this.f73552n);
        paintM159910d2.setAlpha(InterfaceC32369r.f125149I0);
        Paint.FontMetrics fontMetrics2 = paintM159910d2.getFontMetrics();
        canvas.drawText(calendarModel.getLunar(), f11, f12 + ((fontMetrics2.bottom - fontMetrics2.top) * 0.9f), paintM159910d2);
    }
}
