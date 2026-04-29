package com.chaoxing.mobile.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.widget.OverScroller;
import android.widget.Scroller;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.widget.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23407h {

    /* renamed from: a */
    public static C23407h f86565a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(9)
    /* renamed from: com.chaoxing.mobile.widget.h$a */
    public class a extends AbstractC23406g {

        /* renamed from: a */
        public OverScroller f86566a;

        /* renamed from: b */
        public boolean f86567b = false;

        public a(Context context) {
            this.f86566a = new OverScroller(context);
        }

        @Override // com.chaoxing.mobile.widget.AbstractC23406g
        /* renamed from: a */
        public boolean mo93915a() {
            if (this.f86567b) {
                this.f86566a.computeScrollOffset();
                this.f86567b = false;
            }
            return this.f86566a.computeScrollOffset();
        }

        @Override // com.chaoxing.mobile.widget.AbstractC23406g
        /* renamed from: b */
        public void mo93916b(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY) {
            this.f86566a.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY, overX, overY);
        }

        @Override // com.chaoxing.mobile.widget.AbstractC23406g
        /* renamed from: c */
        public void mo93917c(boolean finished) {
            this.f86566a.forceFinished(finished);
        }

        @Override // com.chaoxing.mobile.widget.AbstractC23406g
        /* renamed from: d */
        public int mo93918d() {
            return this.f86566a.getCurrX();
        }

        @Override // com.chaoxing.mobile.widget.AbstractC23406g
        /* renamed from: e */
        public int mo93919e() {
            return this.f86566a.getCurrY();
        }

        @Override // com.chaoxing.mobile.widget.AbstractC23406g
        /* renamed from: g */
        public boolean mo93920g() {
            return this.f86566a.isFinished();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(14)
    /* renamed from: com.chaoxing.mobile.widget.h$b */
    public class b extends a {
        public b(Context context) {
            super(context);
        }

        @Override // com.chaoxing.mobile.widget.C23407h.a, com.chaoxing.mobile.widget.AbstractC23406g
        /* renamed from: a */
        public boolean mo93915a() {
            return this.f86566a.computeScrollOffset();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.h$c */
    public class c extends AbstractC23406g {

        /* renamed from: a */
        public Scroller f86570a;

        @Override // com.chaoxing.mobile.widget.AbstractC23406g
        /* renamed from: b */
        public void mo93916b(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY) {
            this.f86570a.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
        }

        public c(Context context) {
            this.f86570a = new Scroller(context);
        }

        @Override // com.chaoxing.mobile.widget.AbstractC23406g
        /* renamed from: a */
        public boolean mo93915a() {
            return this.f86570a.computeScrollOffset();
        }

        @Override // com.chaoxing.mobile.widget.AbstractC23406g
        /* renamed from: c */
        public void mo93917c(boolean finished) {
            this.f86570a.forceFinished(finished);
        }

        @Override // com.chaoxing.mobile.widget.AbstractC23406g
        /* renamed from: d */
        public int mo93918d() {
            return this.f86570a.getCurrX();
        }

        @Override // com.chaoxing.mobile.widget.AbstractC23406g
        /* renamed from: e */
        public int mo93919e() {
            return this.f86570a.getCurrY();
        }

        @Override // com.chaoxing.mobile.widget.AbstractC23406g
        /* renamed from: g */
        public boolean mo93920g() {
            return this.f86570a.isFinished();
        }
    }

    /* renamed from: a */
    public static C23407h m93921a() {
        C23407h c23407h;
        synchronized (C23407h.class) {
            try {
                if (f86565a == null) {
                    f86565a = new C23407h();
                }
                c23407h = f86565a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c23407h;
    }

    /* renamed from: b */
    public AbstractC23406g m93922b(Context context) {
        return new b(context);
    }
}
