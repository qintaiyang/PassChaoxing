package com.baidu.platform.comapi.map;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5225y extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a */
    private MapController f15203a;

    /* renamed from: b */
    private OnLongPressListener f15204b;

    /* renamed from: c */
    private volatile Set<GestureDetector.SimpleOnGestureListener> f15205c = new CopyOnWriteArraySet();

    /* renamed from: d */
    private Object f15206d = new Object();

    /* renamed from: a */
    public void m16515a(MapController mapController) {
        this.f15203a = mapController;
    }

    /* renamed from: a */
    public OnLongPressListener m16513a() {
        return this.f15204b;
    }

    /* renamed from: b */
    public void m16517b(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        synchronized (this.f15206d) {
            this.f15205c.remove(simpleOnGestureListener);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        synchronized (this.f15206d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f15205c;
                if (set != null) {
                    Iterator<GestureDetector.SimpleOnGestureListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onDoubleTap(motionEvent);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        MapController mapController = this.f15203a;
        if (mapController == null) {
            return true;
        }
        mapController.handleDoubleDownClick(motionEvent);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        MapController mapController;
        synchronized (this.f15206d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f15205c;
                if (set != null) {
                    Iterator<GestureDetector.SimpleOnGestureListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onDoubleTapEvent(motionEvent);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (motionEvent.getAction() == 1 && (mapController = this.f15203a) != null) {
            mapController.handleDoubleTouch(motionEvent);
        }
        return super.onDoubleTapEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        synchronized (this.f15206d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f15205c;
                if (set != null) {
                    Iterator<GestureDetector.SimpleOnGestureListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onDown(motionEvent);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return super.onDown(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        synchronized (this.f15206d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f15205c;
                if (set != null) {
                    Iterator<GestureDetector.SimpleOnGestureListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onFling(motionEvent, motionEvent2, f11, f12);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        MapController mapController = this.f15203a;
        if (mapController == null) {
            return false;
        }
        if (mapController.getMapControlMode() == MapController.MapControlMode.STREET) {
            this.f15203a.handleTouchUp(motionEvent2);
        }
        return this.f15203a.handleFling(motionEvent, motionEvent2, f11, f12);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        OnLongPressListener onLongPressListener;
        synchronized (this.f15206d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f15205c;
                if (set != null) {
                    for (GestureDetector.SimpleOnGestureListener simpleOnGestureListener : set) {
                        if (simpleOnGestureListener != null) {
                            simpleOnGestureListener.onLongPress(motionEvent);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        MapController mapController = this.f15203a;
        if (mapController == null || mapController.isEnableDMoveZoom() || this.f15203a.isNaviMode() || (onLongPressListener = this.f15204b) == null) {
            return;
        }
        onLongPressListener.onLongPress(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        synchronized (this.f15206d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f15205c;
                if (set != null) {
                    Iterator<GestureDetector.SimpleOnGestureListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onScroll(motionEvent, motionEvent2, f11, f12);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f11, f12);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        synchronized (this.f15206d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f15205c;
                if (set != null) {
                    for (GestureDetector.SimpleOnGestureListener simpleOnGestureListener : set) {
                        if (simpleOnGestureListener != null) {
                            simpleOnGestureListener.onShowPress(motionEvent);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        super.onShowPress(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        synchronized (this.f15206d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f15205c;
                if (set != null) {
                    for (GestureDetector.SimpleOnGestureListener simpleOnGestureListener : set) {
                        if (simpleOnGestureListener != null) {
                            simpleOnGestureListener.onSingleTapConfirmed(motionEvent);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        MapController mapController = this.f15203a;
        return mapController != null && mapController.handleTouchSingleClick(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        synchronized (this.f15206d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f15205c;
                if (set != null) {
                    Iterator<GestureDetector.SimpleOnGestureListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onSingleTapUp(motionEvent);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return super.onSingleTapUp(motionEvent);
    }

    /* renamed from: a */
    public void m16516a(OnLongPressListener onLongPressListener) {
        this.f15204b = onLongPressListener;
    }

    /* renamed from: a */
    public void m16514a(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        synchronized (this.f15206d) {
            this.f15205c.add(simpleOnGestureListener);
        }
    }
}
