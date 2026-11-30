package a;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class wv0 implements hc1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ aw0 f692a;

    public wv0(aw0 aw0Var) {
        this.f692a = aw0Var;
    }

    @Override // a.hc1
    public final boolean a(RecyclerView recyclerView, MotionEvent motionEvent) {
        int findPointerIndex;
        aw0 aw0Var = this.f692a;
        aw0Var.x.B(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        xv0 xv0Var = null;
        if (actionMasked == 0) {
            aw0Var.l = motionEvent.getPointerId(0);
            aw0Var.d = motionEvent.getX();
            aw0Var.e = motionEvent.getY();
            VelocityTracker velocityTracker = aw0Var.s;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            aw0Var.s = VelocityTracker.obtain();
            if (aw0Var.c == null) {
                ArrayList arrayList = aw0Var.p;
                if (!arrayList.isEmpty()) {
                    View l = aw0Var.l(motionEvent);
                    int size = arrayList.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        xv0 xv0Var2 = (xv0) arrayList.get(size);
                        if (xv0Var2.e.f642a == l) {
                            xv0Var = xv0Var2;
                            break;
                        }
                        size--;
                    }
                }
                if (xv0Var != null) {
                    aw0Var.d -= xv0Var.i;
                    aw0Var.e -= xv0Var.j;
                    vc1 vc1Var = xv0Var.e;
                    aw0Var.k(vc1Var, true);
                    if (aw0Var.f34a.remove(vc1Var.f642a)) {
                        aw0Var.m.a(aw0Var.q, vc1Var);
                    }
                    aw0Var.q(vc1Var, xv0Var.f);
                    aw0Var.r(aw0Var.o, 0, motionEvent);
                }
            }
        } else if (actionMasked == 3 || actionMasked == 1) {
            aw0Var.l = -1;
            aw0Var.q(null, 0);
        } else {
            int i = aw0Var.l;
            if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                aw0Var.i(actionMasked, findPointerIndex, motionEvent);
            }
        }
        VelocityTracker velocityTracker2 = aw0Var.s;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return aw0Var.c != null;
    }

    @Override // a.hc1
    public final void b(RecyclerView recyclerView, MotionEvent motionEvent) {
        aw0 aw0Var = this.f692a;
        aw0Var.x.B(motionEvent);
        VelocityTracker velocityTracker = aw0Var.s;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (aw0Var.l == -1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        int findPointerIndex = motionEvent.findPointerIndex(aw0Var.l);
        if (findPointerIndex >= 0) {
            aw0Var.i(actionMasked, findPointerIndex, motionEvent);
        }
        vc1 vc1Var = aw0Var.c;
        if (vc1Var == null) {
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (findPointerIndex >= 0) {
                    aw0Var.r(aw0Var.o, findPointerIndex, motionEvent);
                    aw0Var.o(vc1Var);
                    RecyclerView recyclerView2 = aw0Var.q;
                    nf0 nf0Var = aw0Var.r;
                    recyclerView2.removeCallbacks(nf0Var);
                    nf0Var.run();
                    aw0Var.q.invalidate();
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    return;
                }
                int actionIndex = motionEvent.getActionIndex();
                if (motionEvent.getPointerId(actionIndex) == aw0Var.l) {
                    aw0Var.l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    aw0Var.r(aw0Var.o, actionIndex, motionEvent);
                    return;
                }
                return;
            }
            VelocityTracker velocityTracker2 = aw0Var.s;
            if (velocityTracker2 != null) {
                velocityTracker2.clear();
            }
        }
        aw0Var.q(null, 0);
        aw0Var.l = -1;
    }

    @Override // a.hc1
    public final void c(boolean z) {
        if (z) {
            this.f692a.q(null, 0);
        }
    }
}
