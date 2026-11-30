package a;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class wy0 {

    /* renamed from: a, reason: collision with root package name */
    public int f696a = -1;
    public RecyclerView b;
    public androidx.recyclerview.widget.a c;
    public boolean d;
    public boolean e;
    public View f;
    public final pc1 g;
    public boolean h;
    public final LinearInterpolator i;
    public final DecelerateInterpolator j;
    public PointF k;
    public final DisplayMetrics l;
    public boolean m;
    public float n;
    public int o;
    public int p;

    public wy0(Context context) {
        pc1 pc1Var = new pc1();
        pc1Var.d = -1;
        pc1Var.f = false;
        pc1Var.g = 0;
        pc1Var.f459a = 0;
        pc1Var.b = 0;
        pc1Var.c = Integer.MIN_VALUE;
        pc1Var.e = null;
        this.g = pc1Var;
        this.i = new LinearInterpolator();
        this.j = new DecelerateInterpolator();
        this.m = false;
        this.o = 0;
        this.p = 0;
        this.l = context.getResources().getDisplayMetrics();
    }

    public static int a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public int b(View view, int i) {
        androidx.recyclerview.widget.a aVar = this.c;
        if (aVar == null || !aVar.o()) {
            return 0;
        }
        fc1 fc1Var = (fc1) view.getLayoutParams();
        return a(androidx.recyclerview.widget.a.L(view) - ((ViewGroup.MarginLayoutParams) fc1Var).leftMargin, androidx.recyclerview.widget.a.M(view) + ((ViewGroup.MarginLayoutParams) fc1Var).rightMargin, aVar.getPaddingLeft(), aVar.p - aVar.getPaddingRight(), i);
    }

    public float c(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int d(int i) {
        float abs = Math.abs(i);
        if (!this.m) {
            this.n = c(this.l);
            this.m = true;
        }
        return (int) Math.ceil(abs * this.n);
    }

    public PointF e(int i) {
        Object obj = this.c;
        if (obj instanceof qc1) {
            return ((qc1) obj).f(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + qc1.class.getCanonicalName());
        return null;
    }

    public final void f(int i, int i2) {
        PointF e;
        RecyclerView recyclerView = this.b;
        if (this.f696a == -1 || recyclerView == null) {
            h();
        }
        if (this.d && this.f == null && this.c != null && (e = e(this.f696a)) != null) {
            float f = e.x;
            if (f != 0.0f || e.y != 0.0f) {
                recyclerView.h0((int) Math.signum(f), (int) Math.signum(e.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        pc1 pc1Var = this.g;
        if (view != null) {
            this.b.getClass();
            vc1 N = RecyclerView.N(view);
            if ((N != null ? N.e() : -1) == this.f696a) {
                g(this.f, recyclerView.j0, pc1Var);
                pc1Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            rc1 rc1Var = recyclerView.j0;
            if (this.b.p.G() == 0) {
                h();
            } else {
                int i3 = this.o;
                int i4 = i3 - i;
                if (i3 * i4 <= 0) {
                    i4 = 0;
                }
                this.o = i4;
                int i5 = this.p;
                int i6 = i5 - i2;
                if (i5 * i6 <= 0) {
                    i6 = 0;
                }
                this.p = i6;
                if (i4 == 0 && i6 == 0) {
                    PointF e2 = e(this.f696a);
                    if (e2 != null) {
                        if (e2.x != 0.0f || e2.y != 0.0f) {
                            float f2 = e2.y;
                            float sqrt = (float) Math.sqrt((f2 * f2) + (r10 * r10));
                            float f3 = e2.x / sqrt;
                            e2.x = f3;
                            float f4 = e2.y / sqrt;
                            e2.y = f4;
                            this.k = e2;
                            this.o = (int) (f3 * 10000.0f);
                            this.p = (int) (f4 * 10000.0f);
                            int d = d(10000);
                            LinearInterpolator linearInterpolator = this.i;
                            pc1Var.f459a = (int) (this.o * 1.2f);
                            pc1Var.b = (int) (this.p * 1.2f);
                            pc1Var.c = (int) (d * 1.2f);
                            pc1Var.e = linearInterpolator;
                            pc1Var.f = true;
                        }
                    }
                    pc1Var.d = this.f696a;
                    h();
                }
            }
            boolean z = pc1Var.d >= 0;
            pc1Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.g0.b();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(View view, rc1 rc1Var, pc1 pc1Var) {
        int i;
        PointF pointF;
        androidx.recyclerview.widget.a aVar;
        int ceil;
        PointF pointF2 = this.k;
        int i2 = -1;
        int i3 = 0;
        if (pointF2 != null) {
            float f = pointF2.x;
            if (f != 0.0f) {
                i = f > 0.0f ? 1 : -1;
                int b = b(view, i);
                pointF = this.k;
                if (pointF != null) {
                    float f2 = pointF.y;
                    if (f2 != 0.0f) {
                        if (f2 > 0.0f) {
                            i2 = 1;
                        }
                        aVar = this.c;
                        if (aVar != null && aVar.p()) {
                            fc1 fc1Var = (fc1) view.getLayoutParams();
                            i3 = a(androidx.recyclerview.widget.a.N(view) - ((ViewGroup.MarginLayoutParams) fc1Var).topMargin, androidx.recyclerview.widget.a.J(view) + ((ViewGroup.MarginLayoutParams) fc1Var).bottomMargin, aVar.getPaddingTop(), aVar.q - aVar.getPaddingBottom(), i2);
                        }
                        ceil = (int) Math.ceil(d((int) Math.sqrt((i3 * i3) + (b * b))) / 0.3356d);
                        if (ceil > 0) {
                            DecelerateInterpolator decelerateInterpolator = this.j;
                            pc1Var.f459a = -b;
                            pc1Var.b = -i3;
                            pc1Var.c = ceil;
                            pc1Var.e = decelerateInterpolator;
                            pc1Var.f = true;
                            return;
                        }
                        return;
                    }
                }
                i2 = 0;
                aVar = this.c;
                if (aVar != null) {
                    fc1 fc1Var2 = (fc1) view.getLayoutParams();
                    i3 = a(androidx.recyclerview.widget.a.N(view) - ((ViewGroup.MarginLayoutParams) fc1Var2).topMargin, androidx.recyclerview.widget.a.J(view) + ((ViewGroup.MarginLayoutParams) fc1Var2).bottomMargin, aVar.getPaddingTop(), aVar.q - aVar.getPaddingBottom(), i2);
                }
                ceil = (int) Math.ceil(d((int) Math.sqrt((i3 * i3) + (b * b))) / 0.3356d);
                if (ceil > 0) {
                }
            }
        }
        i = 0;
        int b2 = b(view, i);
        pointF = this.k;
        if (pointF != null) {
        }
        i2 = 0;
        aVar = this.c;
        if (aVar != null) {
        }
        ceil = (int) Math.ceil(d((int) Math.sqrt((i3 * i3) + (b2 * b2))) / 0.3356d);
        if (ceil > 0) {
        }
    }

    public final void h() {
        if (this.e) {
            this.e = false;
            this.p = 0;
            this.o = 0;
            this.k = null;
            this.b.j0.f507a = -1;
            this.f = null;
            this.f696a = -1;
            this.d = false;
            androidx.recyclerview.widget.a aVar = this.c;
            if (aVar.g == this) {
                aVar.g = null;
            }
            this.c = null;
            this.b = null;
        }
    }
}
