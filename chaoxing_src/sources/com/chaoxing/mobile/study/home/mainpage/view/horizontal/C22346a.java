package com.chaoxing.mobile.study.home.mainpage.view.horizontal;

import android.graphics.Point;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22346a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.a$a */
    public interface a {
        /* renamed from: a */
        int mo89014a(int recyclerWidth, int recyclerHeight);

        /* renamed from: b */
        void mo89015b(int shiftAmount, Point outCenter);

        /* renamed from: c */
        void mo89016c(Point recyclerCenter, int scrolled, Point outPoint);

        /* renamed from: d */
        float mo89017d(Point center, int viewCenterX, int viewCenterY);

        /* renamed from: e */
        int mo89018e(int pendingScroll);

        /* renamed from: f */
        boolean mo89019f(HLayoutManager lm2);

        /* renamed from: g */
        int mo89020g(int pendingScroll);

        /* renamed from: h */
        boolean mo89021h(Point center, int halfWidth, int halfHeight, int endBound, int extraSpace);

        /* renamed from: i */
        int mo89022i(int childWidth, int childHeight);

        /* renamed from: j */
        int mo89023j(int velocityX, int velocityY);

        /* renamed from: k */
        boolean mo89024k();

        /* renamed from: l */
        boolean mo89025l();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.a$b */
    public static class b implements a {
        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.C22346a.a
        /* renamed from: e */
        public int mo89018e(int pendingScroll) {
            return 0;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.C22346a.a
        /* renamed from: k */
        public boolean mo89024k() {
            return false;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.C22346a.a
        /* renamed from: l */
        public boolean mo89025l() {
            return true;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.C22346a.a
        /* renamed from: b */
        public void mo89015b(int shiftAmount, Point outCenter) {
            outCenter.set(outCenter.x + shiftAmount, outCenter.y);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.C22346a.a
        /* renamed from: c */
        public void mo89016c(Point recyclerCenter, int scrolled, Point outPoint) {
            outPoint.set(recyclerCenter.x - scrolled, recyclerCenter.y);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.C22346a.a
        /* renamed from: d */
        public float mo89017d(Point center, int viewCenterX, int viewCenterY) {
            return viewCenterX - center.x;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.C22346a.a
        /* renamed from: h */
        public boolean mo89021h(Point viewCenter, int halfWidth, int halfHeight, int endBound, int extraSpace) {
            int i11 = viewCenter.x;
            return i11 - halfWidth < endBound + extraSpace && i11 + halfWidth > (-extraSpace);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.C22346a.a
        /* renamed from: f */
        public boolean mo89019f(HLayoutManager lm2) {
            boolean z11;
            boolean z12;
            View viewM88980z = lm2.m88980z();
            View viewM88943B = lm2.m88943B();
            int i11 = -lm2.m88979y();
            int width = lm2.getWidth() + lm2.m88979y();
            if (lm2.getDecoratedLeft(viewM88980z) > i11 && lm2.getPosition(viewM88980z) > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (lm2.getDecoratedRight(viewM88943B) < width && lm2.getPosition(viewM88943B) < lm2.getItemCount() - 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z11 && !z12) {
                return false;
            }
            return true;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.C22346a.a
        /* renamed from: g */
        public int mo89020g(int pendingScroll) {
            return pendingScroll;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.C22346a.a
        /* renamed from: a */
        public int mo89014a(int recyclerWidth, int recyclerHeight) {
            return recyclerWidth;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.C22346a.a
        /* renamed from: i */
        public int mo89022i(int childWidth, int childHeight) {
            return childWidth;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.C22346a.a
        /* renamed from: j */
        public int mo89023j(int velocityX, int velocityY) {
            return velocityX;
        }
    }

    /* renamed from: a */
    public static a m89013a() {
        return new b();
    }
}
