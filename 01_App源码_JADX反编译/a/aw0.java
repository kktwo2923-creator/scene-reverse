package a;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class aw0 extends cc1 {
    public Rect A;
    public long B;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public final yv0 m;
    public int o;
    public RecyclerView q;
    public VelocityTracker s;
    public ArrayList t;
    public ArrayList u;
    public ux0 x;
    public zv0 y;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f34a = new ArrayList();
    public final float[] b = new float[2];
    public vc1 c = null;
    public int l = -1;
    public int n = 0;
    public final ArrayList p = new ArrayList();
    public final nf0 r = new nf0(1, this);
    public View v = null;
    public int w = -1;
    public final wv0 z = new wv0(this);

    public aw0(uk1 uk1Var) {
        this.m = uk1Var;
    }

    public static boolean n(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    @Override // a.cc1
    public final void d(Rect rect, View view) {
        rect.setEmpty();
    }

    @Override // a.cc1
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        float f;
        float f2;
        this.w = -1;
        if (this.c != null) {
            float[] fArr = this.b;
            m(fArr);
            f = fArr[0];
            f2 = fArr[1];
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        vc1 vc1Var = this.c;
        ArrayList arrayList = this.p;
        this.m.getClass();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xv0 xv0Var = (xv0) arrayList.get(i);
            float f3 = xv0Var.f728a;
            float f4 = xv0Var.c;
            vc1 vc1Var2 = xv0Var.e;
            if (f3 == f4) {
                xv0Var.i = vc1Var2.f642a.getTranslationX();
            } else {
                xv0Var.i = dl1.c(f4, f3, xv0Var.m, f3);
            }
            float f5 = xv0Var.b;
            float f6 = xv0Var.d;
            if (f5 == f6) {
                xv0Var.j = vc1Var2.f642a.getTranslationY();
            } else {
                xv0Var.j = dl1.c(f6, f5, xv0Var.m, f5);
            }
            int save = canvas.save();
            yv0.f(recyclerView, vc1Var2, xv0Var.i, xv0Var.j, false);
            canvas.restoreToCount(save);
        }
        if (vc1Var != null) {
            int save2 = canvas.save();
            yv0.f(recyclerView, vc1Var, f, f2, true);
            canvas.restoreToCount(save2);
        }
    }

    @Override // a.cc1
    public final void f(Canvas canvas, RecyclerView recyclerView, rc1 rc1Var) {
        boolean z = false;
        if (this.c != null) {
            float[] fArr = this.b;
            m(fArr);
            float f = fArr[0];
            float f2 = fArr[1];
        }
        vc1 vc1Var = this.c;
        ArrayList arrayList = this.p;
        this.m.getClass();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xv0 xv0Var = (xv0) arrayList.get(i);
            int save = canvas.save();
            View view = xv0Var.e.f642a;
            canvas.restoreToCount(save);
        }
        if (vc1Var != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            xv0 xv0Var2 = (xv0) arrayList.get(i2);
            boolean z2 = xv0Var2.l;
            if (z2 && !xv0Var2.h) {
                arrayList.remove(i2);
            } else if (!z2) {
                z = true;
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    public final void g(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.q;
        if (recyclerView2 == recyclerView) {
            return;
        }
        wv0 wv0Var = this.z;
        if (recyclerView2 != null) {
            recyclerView2.d0(this);
            RecyclerView recyclerView3 = this.q;
            recyclerView3.s.remove(wv0Var);
            if (recyclerView3.t == wv0Var) {
                recyclerView3.t = null;
            }
            ArrayList arrayList = this.q.E;
            if (arrayList != null) {
                arrayList.remove(this);
            }
            ArrayList arrayList2 = this.p;
            int size = arrayList2.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                xv0 xv0Var = (xv0) arrayList2.get(0);
                xv0Var.g.cancel();
                this.m.a(this.q, xv0Var.e);
            }
            arrayList2.clear();
            this.v = null;
            this.w = -1;
            VelocityTracker velocityTracker = this.s;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.s = null;
            }
            zv0 zv0Var = this.y;
            if (zv0Var != null) {
                zv0Var.f780a = false;
                this.y = null;
            }
            if (this.x != null) {
                this.x = null;
            }
        }
        this.q = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_velocity);
            this.g = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_max_velocity);
            ViewConfiguration.get(this.q.getContext()).getScaledTouchSlop();
            this.q.i(this);
            this.q.s.add(wv0Var);
            RecyclerView recyclerView4 = this.q;
            if (recyclerView4.E == null) {
                recyclerView4.E = new ArrayList();
            }
            recyclerView4.E.add(this);
            this.y = new zv0(this);
            this.x = new ux0(this.q.getContext(), this.y);
        }
    }

    public final int h(int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.s;
        yv0 yv0Var = this.m;
        if (velocityTracker != null && this.l > -1) {
            float f = this.g;
            yv0Var.getClass();
            velocityTracker.computeCurrentVelocity(1000, f);
            float xVelocity = this.s.getXVelocity(this.l);
            float yVelocity = this.s.getYVelocity(this.l);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float abs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && abs >= this.f && abs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float width = this.q.getWidth();
        yv0Var.getClass();
        float f2 = width * 0.5f;
        if ((i & i2) == 0 || Math.abs(this.h) <= f2) {
            return 0;
        }
        return i2;
    }

    public final void i(int i, int i2, MotionEvent motionEvent) {
        tk1 tk1Var;
        if (this.c != null || i != 2 || this.n == 2 || (tk1Var = ((uk1) this.m).e) == null) {
            return;
        }
        tk1Var.b();
    }

    public final int j(int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.s;
        yv0 yv0Var = this.m;
        if (velocityTracker != null && this.l > -1) {
            float f = this.g;
            yv0Var.getClass();
            velocityTracker.computeCurrentVelocity(1000, f);
            float xVelocity = this.s.getXVelocity(this.l);
            float yVelocity = this.s.getYVelocity(this.l);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float abs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && abs >= this.f && abs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float height = this.q.getHeight();
        yv0Var.getClass();
        float f2 = height * 0.5f;
        if ((i & i2) == 0 || Math.abs(this.i) <= f2) {
            return 0;
        }
        return i2;
    }

    public final void k(vc1 vc1Var, boolean z) {
        ArrayList arrayList = this.p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xv0 xv0Var = (xv0) arrayList.get(size);
            if (xv0Var.e == vc1Var) {
                xv0Var.k |= z;
                if (!xv0Var.l) {
                    xv0Var.g.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View l(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        vc1 vc1Var = this.c;
        if (vc1Var != null) {
            float f = this.j + this.h;
            float f2 = this.k + this.i;
            View view = vc1Var.f642a;
            if (n(view, x, y, f, f2)) {
                return view;
            }
        }
        ArrayList arrayList = this.p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xv0 xv0Var = (xv0) arrayList.get(size);
            View view2 = xv0Var.e.f642a;
            if (n(view2, x, y, xv0Var.i, xv0Var.j)) {
                return view2;
            }
        }
        return this.q.E(x, y);
    }

    public final void m(float[] fArr) {
        if ((this.o & 12) != 0) {
            fArr[0] = (this.j + this.h) - this.c.f642a.getLeft();
        } else {
            fArr[0] = this.c.f642a.getTranslationX();
        }
        if ((this.o & 3) != 0) {
            fArr[1] = (this.k + this.i) - this.c.f642a.getTop();
        } else {
            fArr[1] = this.c.f642a.getTranslationY();
        }
    }

    public final void o(vc1 vc1Var) {
        int i;
        int i2;
        int bottom;
        int abs;
        int top;
        int abs2;
        int left;
        int abs3;
        int abs4;
        androidx.recyclerview.widget.a aVar;
        int i3;
        int i4;
        int i5;
        char c;
        if (!this.q.isLayoutRequested() && this.n == 2) {
            yv0 yv0Var = this.m;
            yv0Var.getClass();
            int i6 = (int) (this.j + this.h);
            int i7 = (int) (this.k + this.i);
            float abs5 = Math.abs(i7 - vc1Var.f642a.getTop());
            View view = vc1Var.f642a;
            if (abs5 >= view.getHeight() * 0.5f || Math.abs(i6 - view.getLeft()) >= view.getWidth() * 0.5f) {
                ArrayList arrayList = this.t;
                if (arrayList == null) {
                    this.t = new ArrayList();
                    this.u = new ArrayList();
                } else {
                    arrayList.clear();
                    this.u.clear();
                }
                int round = Math.round(this.j + this.h);
                int round2 = Math.round(this.k + this.i);
                int width = view.getWidth() + round;
                int height = view.getHeight() + round2;
                int i8 = (round + width) / 2;
                int i9 = (round2 + height) / 2;
                androidx.recyclerview.widget.a layoutManager = this.q.getLayoutManager();
                int G = layoutManager.G();
                int i10 = 0;
                while (i10 < G) {
                    View F = layoutManager.F(i10);
                    if (F == view) {
                        i3 = round;
                        i4 = round2;
                        i5 = width;
                        aVar = layoutManager;
                    } else {
                        aVar = layoutManager;
                        if (F.getBottom() < round2 || F.getTop() > height || F.getRight() < round || F.getLeft() > width) {
                            i3 = round;
                            i4 = round2;
                            i5 = width;
                        } else {
                            vc1 M = this.q.M(F);
                            c = 2;
                            int abs6 = Math.abs(i8 - ((F.getRight() + F.getLeft()) / 2));
                            int abs7 = Math.abs(i9 - ((F.getBottom() + F.getTop()) / 2));
                            int i11 = (abs7 * abs7) + (abs6 * abs6);
                            i3 = round;
                            int size = this.t.size();
                            i4 = round2;
                            i5 = width;
                            int i12 = 0;
                            int i13 = 0;
                            while (i12 < size) {
                                int i14 = size;
                                if (i11 <= ((Integer) this.u.get(i12)).intValue()) {
                                    break;
                                }
                                i13++;
                                i12++;
                                size = i14;
                            }
                            this.t.add(i13, M);
                            this.u.add(i13, Integer.valueOf(i11));
                            i10++;
                            layoutManager = aVar;
                            round = i3;
                            round2 = i4;
                            width = i5;
                        }
                    }
                    c = 2;
                    i10++;
                    layoutManager = aVar;
                    round = i3;
                    round2 = i4;
                    width = i5;
                }
                ArrayList arrayList2 = this.t;
                if (arrayList2.size() == 0) {
                    return;
                }
                int width2 = view.getWidth() + i6;
                int height2 = view.getHeight() + i7;
                int left2 = i6 - view.getLeft();
                int top2 = i7 - view.getTop();
                int size2 = arrayList2.size();
                vc1 vc1Var2 = null;
                int i15 = -1;
                int i16 = 0;
                while (i16 < size2) {
                    vc1 vc1Var3 = (vc1) arrayList2.get(i16);
                    ArrayList arrayList3 = arrayList2;
                    if (left2 > 0) {
                        int right = vc1Var3.f642a.getRight() - width2;
                        i = width2;
                        if (right < 0) {
                            i2 = size2;
                            if (vc1Var3.f642a.getRight() > view.getRight() && (abs4 = Math.abs(right)) > i15) {
                                i15 = abs4;
                                vc1Var2 = vc1Var3;
                            }
                            if (left2 < 0 && (left = vc1Var3.f642a.getLeft() - i6) > 0 && vc1Var3.f642a.getLeft() < view.getLeft() && (abs3 = Math.abs(left)) > i15) {
                                i15 = abs3;
                                vc1Var2 = vc1Var3;
                            }
                            if (top2 < 0 && (top = vc1Var3.f642a.getTop() - i7) > 0 && vc1Var3.f642a.getTop() < view.getTop() && (abs2 = Math.abs(top)) > i15) {
                                i15 = abs2;
                                vc1Var2 = vc1Var3;
                            }
                            if (top2 > 0 && (bottom = vc1Var3.f642a.getBottom() - height2) < 0 && vc1Var3.f642a.getBottom() > view.getBottom() && (abs = Math.abs(bottom)) > i15) {
                                i15 = abs;
                                vc1Var2 = vc1Var3;
                            }
                            i16++;
                            arrayList2 = arrayList3;
                            width2 = i;
                            size2 = i2;
                        }
                    } else {
                        i = width2;
                    }
                    i2 = size2;
                    if (left2 < 0) {
                        i15 = abs3;
                        vc1Var2 = vc1Var3;
                    }
                    if (top2 < 0) {
                        i15 = abs2;
                        vc1Var2 = vc1Var3;
                    }
                    if (top2 > 0) {
                        i15 = abs;
                        vc1Var2 = vc1Var3;
                    }
                    i16++;
                    arrayList2 = arrayList3;
                    width2 = i;
                    size2 = i2;
                }
                if (vc1Var2 == null) {
                    this.t.clear();
                    this.u.clear();
                    return;
                }
                int c2 = vc1Var2.c();
                vc1Var.c();
                uk1 uk1Var = (uk1) yv0Var;
                xk1.A(this.q, "recyclerView");
                if (vc1Var.f != vc1Var2.f) {
                    return;
                }
                uk1Var.d.b(vc1Var.d(), vc1Var2.d());
                RecyclerView recyclerView = this.q;
                androidx.recyclerview.widget.a layoutManager2 = recyclerView.getLayoutManager();
                boolean z = layoutManager2 instanceof LinearLayoutManager;
                View view2 = vc1Var2.f642a;
                if (!z) {
                    if (layoutManager2.o()) {
                        if (androidx.recyclerview.widget.a.L(view2) <= recyclerView.getPaddingLeft()) {
                            recyclerView.i0(c2);
                        }
                        if (androidx.recyclerview.widget.a.M(view2) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                            recyclerView.i0(c2);
                        }
                    }
                    if (layoutManager2.p()) {
                        if (androidx.recyclerview.widget.a.N(view2) <= recyclerView.getPaddingTop()) {
                            recyclerView.i0(c2);
                        }
                        if (androidx.recyclerview.widget.a.J(view2) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                            recyclerView.i0(c2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager2;
                linearLayoutManager.m("Cannot drop a view during a scroll or layout calculation");
                linearLayoutManager.S0();
                linearLayoutManager.k1();
                int Q = androidx.recyclerview.widget.a.Q(view);
                int Q2 = androidx.recyclerview.widget.a.Q(view2);
                char c3 = Q < Q2 ? (char) 1 : (char) 65535;
                if (linearLayoutManager.w) {
                    if (c3 == 1) {
                        linearLayoutManager.m1(Q2, linearLayoutManager.t.h() - (linearLayoutManager.t.e(view) + linearLayoutManager.t.f(view2)));
                        return;
                    } else {
                        linearLayoutManager.m1(Q2, linearLayoutManager.t.h() - linearLayoutManager.t.d(view2));
                        return;
                    }
                }
                if (c3 == 65535) {
                    linearLayoutManager.m1(Q2, linearLayoutManager.t.f(view2));
                } else {
                    linearLayoutManager.m1(Q2, linearLayoutManager.t.d(view2) - linearLayoutManager.t.e(view));
                }
            }
        }
    }

    public final void p(View view) {
        if (view == this.v) {
            this.v = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0098, code lost:
    
        if (r1 > 0) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(vc1 vc1Var, int i) {
        boolean z;
        yv0 yv0Var;
        vc1 vc1Var2;
        int j;
        int i2;
        float signum;
        float f;
        if (vc1Var == this.c && i == this.n) {
            return;
        }
        this.B = Long.MIN_VALUE;
        int i3 = this.n;
        k(vc1Var, true);
        this.n = i;
        if (i == 2) {
            if (vc1Var == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.v = vc1Var.f642a;
        }
        int i4 = (1 << ((i * 8) + 8)) - 1;
        vc1 vc1Var3 = this.c;
        yv0 yv0Var2 = this.m;
        boolean z2 = false;
        if (vc1Var3 != null) {
            View view = vc1Var3.f642a;
            if (view.getParent() != null) {
                if (i3 == 2) {
                    i2 = 0;
                } else {
                    if (this.n != 2) {
                        yv0Var2.d(this.q, vc1Var3);
                        RecyclerView recyclerView = this.q;
                        WeakHashMap weakHashMap = qt1.f501a;
                        int b = (yv0.b(995391, zs1.d(recyclerView)) & 65280) >> 8;
                        if (b != 0) {
                            if (Math.abs(this.h) > Math.abs(this.i)) {
                                j = h(b);
                                if (j <= 0) {
                                    j = j(b);
                                } else if ((48 & j) == 0) {
                                    j = yv0.c(j, zs1.d(this.q));
                                }
                                i2 = j;
                            } else {
                                j = j(b);
                                if (j <= 0) {
                                    j = h(b);
                                    if (j > 0) {
                                        if ((48 & j) == 0) {
                                            j = yv0.c(j, zs1.d(this.q));
                                        }
                                    }
                                }
                                i2 = j;
                            }
                        }
                    }
                    j = 0;
                    i2 = j;
                }
                VelocityTracker velocityTracker = this.s;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.s = null;
                }
                if (i2 == 1 || i2 == 2) {
                    signum = Math.signum(this.i) * this.q.getHeight();
                    f = 0.0f;
                } else if (i2 == 4 || i2 == 8 || i2 == 16 || i2 == 32) {
                    signum = 0.0f;
                    f = Math.signum(this.h) * this.q.getWidth();
                } else {
                    f = 0.0f;
                    signum = 0.0f;
                }
                char c = i3 == 2 ? '\b' : i2 > 0 ? (char) 2 : (char) 4;
                float[] fArr = this.b;
                m(fArr);
                char c2 = c;
                xv0 xv0Var = new xv0(this, vc1Var3, i3, fArr[0], fArr[1], f, signum, i2, vc1Var3);
                RecyclerView recyclerView2 = this.q;
                yv0Var2.getClass();
                bc1 itemAnimator = recyclerView2.getItemAnimator();
                long j2 = itemAnimator == null ? c2 == '\b' ? 200L : 250L : c2 == '\b' ? itemAnimator.e : itemAnimator.d;
                ValueAnimator valueAnimator = xv0Var.g;
                valueAnimator.setDuration(j2);
                this.p.add(xv0Var);
                z = false;
                vc1Var3.r(false);
                valueAnimator.start();
                yv0Var = yv0Var2;
                vc1Var2 = null;
                z2 = true;
            } else {
                z = false;
                p(view);
                yv0Var = yv0Var2;
                yv0Var.a(this.q, vc1Var3);
                vc1Var2 = null;
            }
            this.c = vc1Var2;
        } else {
            z = false;
            yv0Var = yv0Var2;
        }
        if (vc1Var != null) {
            RecyclerView recyclerView3 = this.q;
            yv0Var.d(recyclerView3, vc1Var);
            WeakHashMap weakHashMap2 = qt1.f501a;
            this.o = (yv0.b(995391, zs1.d(recyclerView3)) & i4) >> (this.n * 8);
            View view2 = vc1Var.f642a;
            this.j = view2.getLeft();
            this.k = view2.getTop();
            this.c = vc1Var;
            if (i == 2) {
                view2.performHapticFeedback(z ? 1 : 0);
            }
        }
        ViewParent parent = this.q.getParent();
        if (parent != null) {
            if (this.c != null) {
                z = true;
            }
            parent.requestDisallowInterceptTouchEvent(z);
        }
        if (!z2) {
            this.q.getLayoutManager().h = true;
        }
        vc1 vc1Var4 = this.c;
        int i5 = this.n;
        ((uk1) yv0Var).getClass();
        if (i5 != 0) {
            cw0 cw0Var = (cw0) vc1Var4;
            xk1.x(cw0Var);
            cw0Var.f642a.setAlpha(0.8f);
        }
        this.q.invalidate();
    }

    public final void r(int i, int i2, MotionEvent motionEvent) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.d;
        this.h = f;
        this.i = y - this.e;
        if ((i & 4) == 0) {
            this.h = Math.max(0.0f, f);
        }
        if ((i & 8) == 0) {
            this.h = Math.min(0.0f, this.h);
        }
        if ((i & 1) == 0) {
            this.i = Math.max(0.0f, this.i);
        }
        if ((i & 2) == 0) {
            this.i = Math.min(0.0f, this.i);
        }
    }
}
