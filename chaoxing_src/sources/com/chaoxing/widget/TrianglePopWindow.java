package com.chaoxing.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"NewApi"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TrianglePopWindow extends RelativeLayout {
    private String bookName;
    private String bookNo;
    private Context mContext;
    private int mHeight;
    private int mWidth;
    private int offY;
    private int readMode;
    private RectF rect;
    private int rectHeight;
    private int rectWidth;
    private int round;
    private int t_height;
    private int t_width;
    private int textColor;
    private int topMargin;
    private int topPadding;
    private TriangleView triangleView;
    private TextView tvBookName;
    private TextView tvBookNo;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TriangleView extends View {
        private int mode;
        private int pointX;
        private int pointY;
        private int r_bottom;
        private int r_left;
        private int r_right;
        private int r_top;

        public TriangleView(Context context) {
            super(context);
            this.pointX = 0;
            this.pointY = 0;
            this.r_left = 0;
            this.r_right = 0;
            this.r_top = 0;
            this.r_bottom = 0;
            this.mode = 0;
            if (Integer.parseInt(Build.VERSION.SDK) >= 11) {
                setLayerType(1, null);
            }
        }

        private void initRect() {
            this.r_left = this.pointX - (TrianglePopWindow.this.rectWidth / 2);
            this.r_right = this.pointX + (TrianglePopWindow.this.rectWidth / 2);
            this.r_bottom = this.pointY - TrianglePopWindow.this.offY;
            this.r_top = (this.pointY - TrianglePopWindow.this.offY) - TrianglePopWindow.this.rectHeight;
            if (this.pointX < TrianglePopWindow.this.rectWidth / 2) {
                this.r_left = 0;
                this.r_right = TrianglePopWindow.this.rectWidth;
            }
            if (this.pointX + (TrianglePopWindow.this.rectWidth / 2) > TrianglePopWindow.this.mWidth) {
                this.r_right = TrianglePopWindow.this.mWidth;
                this.r_left = TrianglePopWindow.this.mWidth - TrianglePopWindow.this.rectWidth;
            }
            TrianglePopWindow.this.rect = new RectF(this.r_left, this.r_top, this.r_right, this.r_bottom);
        }

        public int getMode() {
            return this.mode;
        }

        public int getR_bottom() {
            return this.r_bottom;
        }

        public int getR_left() {
            return this.r_left;
        }

        public int getR_top() {
            return this.r_top;
        }

        public void setMode(int mode) {
            this.mode = mode;
        }

        public void setPoint(int x11, int y11) {
            this.pointX = x11;
            this.pointY = y11;
            initRect();
            invalidate();
            TrianglePopWindow.this.addBookName();
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) throws Resources.NotFoundException {
            int color;
            int color2;
            super.onDraw(canvas);
            if (this.pointX != 0 && this.pointY != 0) {
                int i11 = this.mode;
                int i12 = 200;
                if (i11 == 0) {
                    color = TrianglePopWindow.this.mContext.getResources().getColor(C25727R.color.normal_reader_bg);
                    color2 = TrianglePopWindow.this.mContext.getResources().getColor(C25727R.color.normal_reader_border);
                } else if (i11 == 1) {
                    color = TrianglePopWindow.this.mContext.getResources().getColor(C25727R.color.night_reader_bg);
                    color2 = TrianglePopWindow.this.mContext.getResources().getColor(C25727R.color.night_reader_border);
                } else {
                    i12 = 0;
                    color = 0;
                    color2 = 0;
                }
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setColor(color);
                paint.setAlpha(i12);
                canvas.drawRoundRect(TrianglePopWindow.this.rect, TrianglePopWindow.this.round, TrianglePopWindow.this.round, paint);
                Paint paint2 = new Paint();
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setAntiAlias(true);
                paint2.setColor(color2);
                canvas.drawRoundRect(TrianglePopWindow.this.rect, TrianglePopWindow.this.round, TrianglePopWindow.this.round, paint2);
                Path path = new Path();
                Path path2 = new Path();
                if (this.pointX - (TrianglePopWindow.this.t_width / 2) < TrianglePopWindow.this.round) {
                    this.pointX = (TrianglePopWindow.this.t_width / 2) + TrianglePopWindow.this.round;
                }
                if ((TrianglePopWindow.this.mWidth - this.pointX) - (TrianglePopWindow.this.t_width / 2) < TrianglePopWindow.this.round) {
                    this.pointX = (TrianglePopWindow.this.mWidth - (TrianglePopWindow.this.t_width / 2)) - TrianglePopWindow.this.round;
                }
                path.moveTo(this.pointX - (TrianglePopWindow.this.t_width / 2), this.r_bottom - 1);
                path.lineTo(this.pointX + (TrianglePopWindow.this.t_width / 2), this.r_bottom - 1);
                path.lineTo(this.pointX, this.r_bottom + TrianglePopWindow.this.t_height);
                path.close();
                path2.moveTo(this.pointX - (TrianglePopWindow.this.t_width / 2), this.r_bottom);
                path2.lineTo(this.pointX, this.r_bottom + TrianglePopWindow.this.t_height);
                path2.lineTo(this.pointX + (TrianglePopWindow.this.t_width / 2), this.r_bottom);
                paint.setAlpha(255);
                canvas.drawPath(path, paint);
                canvas.drawPath(path2, paint2);
            }
        }
    }

    public TrianglePopWindow(Context context, AttributeSet attrs, int screenIches) {
        super(context, attrs);
        this.round = 16;
        this.t_width = 36;
        this.t_height = 16;
        this.readMode = 0;
        this.mContext = context;
        if (screenIches == 0) {
            this.rectWidth = 250;
            this.rectHeight = 80;
            this.offY = 70;
            this.topPadding = 10;
            this.topMargin = 26;
        } else {
            this.rectWidth = 300;
            this.rectHeight = 100;
            this.offY = 50;
            this.topPadding = 15;
            this.topMargin = 30;
        }
        this.mWidth = C6515e.m23597b(C6515e.m23600e(context)).getWidth();
        this.mHeight = C6515e.m23597b(C6515e.m23600e(context)).getHeight();
        this.rectWidth = (int) C6514d.m23592a(context, this.rectWidth);
        this.rectHeight = (int) C6514d.m23592a(context, this.rectHeight);
        TriangleView triangleView = new TriangleView(context);
        this.triangleView = triangleView;
        addView(triangleView);
        this.tvBookName = new TextView(context);
        this.tvBookNo = new TextView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addBookName() {
        String str = this.bookNo;
        if (str == null || str.equals("")) {
            return;
        }
        int i11 = this.readMode;
        if (i11 == 0) {
            this.textColor = this.mContext.getResources().getColor(C25727R.color.normal_reader_text);
        } else if (i11 == 1) {
            this.textColor = this.mContext.getResources().getColor(C25727R.color.night_mode_text_color);
        }
        removeView(this.tvBookName);
        removeView(this.tvBookNo);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.rectWidth, (int) (this.rectHeight - C6514d.m23592a(this.mContext, 26.0f)));
        layoutParams.leftMargin = this.triangleView.getR_left();
        layoutParams.topMargin = this.triangleView.getR_top();
        this.tvBookName.setLayoutParams(layoutParams);
        this.tvBookName.setGravity(17);
        this.tvBookName.setPadding((int) C6514d.m23592a(this.mContext, 15.0f), (int) C6514d.m23592a(this.mContext, this.topPadding), (int) C6514d.m23592a(this.mContext, 15.0f), (int) C6514d.m23592a(this.mContext, 5.0f));
        this.tvBookName.setGravity(17);
        this.tvBookName.setMaxLines(2);
        this.tvBookName.setTextSize(15.0f);
        this.tvBookName.setTextColor(this.textColor);
        this.tvBookName.setText(this.bookName);
        addView(this.tvBookName);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(this.rectWidth, -2);
        layoutParams2.leftMargin = this.triangleView.getR_left();
        layoutParams2.topMargin = (int) (this.triangleView.getR_bottom() - C6514d.m23592a(this.mContext, this.topMargin));
        this.tvBookNo.setLayoutParams(layoutParams2);
        this.tvBookNo.setPadding(30, 0, 30, 0);
        this.tvBookNo.setGravity(17);
        this.tvBookNo.setSingleLine();
        this.tvBookNo.setTextSize(14.0f);
        this.tvBookNo.setTextColor(this.textColor);
        this.tvBookNo.setText(this.bookNo);
        addView(this.tvBookNo);
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public void setBookNo(String bookNo) {
        this.bookNo = bookNo;
    }

    public void setPoint(int x11, int y11) {
        this.triangleView.setPoint(x11, y11);
    }

    public void setReadMode(int mode) {
        this.readMode = mode;
        this.triangleView.setMode(mode);
    }

    public TrianglePopWindow(Context context, int screenIches) {
        this(context, null, screenIches);
    }
}
