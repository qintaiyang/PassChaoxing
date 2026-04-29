package com.yarolegovich.discretescrollview;

import android.graphics.Point;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum DSVOrientation {
    HORIZONTAL { // from class: com.yarolegovich.discretescrollview.DSVOrientation.1
        @Override // com.yarolegovich.discretescrollview.DSVOrientation
        public InterfaceC32269a createHelper() {
            return new C32270b();
        }
    },
    VERTICAL { // from class: com.yarolegovich.discretescrollview.DSVOrientation.2
        @Override // com.yarolegovich.discretescrollview.DSVOrientation
        public InterfaceC32269a createHelper() {
            return new C32271c();
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yarolegovich.discretescrollview.DSVOrientation$a */
    public interface InterfaceC32269a {
        /* renamed from: a */
        int mo131519a(int i11);

        /* renamed from: a */
        int mo131520a(int i11, int i12);

        /* renamed from: a */
        boolean mo131521a();

        /* renamed from: b */
        int mo131522b(int i11);

        /* renamed from: b */
        int mo131523b(int i11, int i12);

        /* renamed from: b */
        boolean mo131524b();

        /* renamed from: c */
        void mo131525c(int i11, C32280c c32280c);

        /* renamed from: d */
        void mo131526d(Point point, int i11, Point point2);

        /* renamed from: e */
        float mo131527e(Point point, int i11, int i12);

        /* renamed from: f */
        boolean mo131528f(C32278a c32278a);

        /* renamed from: g */
        void mo131529g(Direction direction, int i11, Point point);

        /* renamed from: h */
        int mo131530h(int i11, int i12);

        /* renamed from: i */
        boolean mo131531i(Point point, int i11, int i12, int i13, int i14);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yarolegovich.discretescrollview.DSVOrientation$b */
    public static class C32270b implements InterfaceC32269a {
        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: a */
        public int mo131519a(int i11) {
            return 0;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: b */
        public int mo131522b(int i11) {
            return i11;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: a */
        public int mo131520a(int i11, int i12) {
            return i11;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: b */
        public boolean mo131524b() {
            return false;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: d */
        public void mo131526d(Point point, int i11, Point point2) {
            point2.set(point.x - i11, point.y);
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: e */
        public float mo131527e(Point point, int i11, int i12) {
            return i11 - point.x;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: g */
        public void mo131529g(Direction direction, int i11, Point point) {
            point.set(point.x + direction.applyTo(i11), point.y);
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: i */
        public boolean mo131531i(Point point, int i11, int i12, int i13, int i14) {
            int i15 = point.x;
            return i15 - i11 < i13 + i14 && i15 + i11 > (-i14);
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: a */
        public boolean mo131521a() {
            return true;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: b */
        public int mo131523b(int i11, int i12) {
            return i11;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: c */
        public void mo131525c(int i11, C32280c c32280c) {
            c32280c.m131579f(i11);
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: f */
        public boolean mo131528f(C32278a c32278a) {
            boolean z11;
            boolean z12;
            View viewM131566r = c32278a.m131566r();
            View viewM131556E = c32278a.m131556E();
            int i11 = -c32278a.f124520f;
            int width = c32278a.getWidth() + c32278a.f124520f;
            if (c32278a.getDecoratedLeft(viewM131566r) > i11 && c32278a.getPosition(viewM131566r) > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c32278a.getDecoratedRight(viewM131556E) < width && c32278a.getPosition(viewM131556E) < c32278a.getItemCount() - 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z11 && !z12) {
                return false;
            }
            return true;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: h */
        public int mo131530h(int i11, int i12) {
            return i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yarolegovich.discretescrollview.DSVOrientation$c */
    public static class C32271c implements InterfaceC32269a {
        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: a */
        public int mo131519a(int i11) {
            return i11;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: b */
        public int mo131522b(int i11) {
            return 0;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: a */
        public int mo131520a(int i11, int i12) {
            return i12;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: b */
        public boolean mo131524b() {
            return true;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: d */
        public void mo131526d(Point point, int i11, Point point2) {
            point2.set(point.x, point.y - i11);
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: e */
        public float mo131527e(Point point, int i11, int i12) {
            return i12 - point.y;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: g */
        public void mo131529g(Direction direction, int i11, Point point) {
            point.set(point.x, point.y + direction.applyTo(i11));
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: i */
        public boolean mo131531i(Point point, int i11, int i12, int i13, int i14) {
            int i15 = point.y;
            return i15 - i12 < i13 + i14 && i15 + i12 > (-i14);
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: a */
        public boolean mo131521a() {
            return false;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: b */
        public int mo131523b(int i11, int i12) {
            return i12;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: c */
        public void mo131525c(int i11, C32280c c32280c) {
            c32280c.m131588o(i11);
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: f */
        public boolean mo131528f(C32278a c32278a) {
            boolean z11;
            boolean z12;
            View viewM131566r = c32278a.m131566r();
            View viewM131556E = c32278a.m131556E();
            int i11 = -c32278a.f124520f;
            int height = c32278a.getHeight() + c32278a.f124520f;
            if (c32278a.getDecoratedTop(viewM131566r) > i11 && c32278a.getPosition(viewM131566r) > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c32278a.getDecoratedBottom(viewM131556E) < height && c32278a.getPosition(viewM131556E) < c32278a.getItemCount() - 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z11 && !z12) {
                return false;
            }
            return true;
        }

        @Override // com.yarolegovich.discretescrollview.DSVOrientation.InterfaceC32269a
        /* renamed from: h */
        public int mo131530h(int i11, int i12) {
            return i12;
        }
    }

    public abstract InterfaceC32269a createHelper();
}
