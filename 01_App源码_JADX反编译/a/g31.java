package a;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.omarea.vtools.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class g31 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f173a;
    public final o21 b;
    public final boolean c;
    public final int d;
    public final int e;
    public View f;
    public boolean h;
    public m31 i;
    public d31 j;
    public PopupWindow.OnDismissListener k;
    public int g = 8388611;
    public final e31 l = new e31(0, this);

    public g31(int i, int i2, Context context, View view, o21 o21Var, boolean z) {
        this.f173a = context;
        this.b = o21Var;
        this.f = view;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    public final d31 a() {
        d31 tl1Var;
        if (this.j == null) {
            Context context = this.f173a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            f31.a(defaultDisplay, point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                tl1Var = new pu(this.f173a, this.f, this.d, this.e, this.c);
            } else {
                Context context2 = this.f173a;
                o21 o21Var = this.b;
                tl1Var = new tl1(this.d, this.e, context2, this.f, o21Var, this.c);
            }
            tl1Var.l(this.b);
            tl1Var.r(this.l);
            tl1Var.n(this.f);
            tl1Var.e(this.i);
            tl1Var.o(this.h);
            tl1Var.p(this.g);
            this.j = tl1Var;
        }
        return this.j;
    }

    public final boolean b() {
        d31 d31Var = this.j;
        return d31Var != null && d31Var.b();
    }

    public void c() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        d31 a2 = a();
        a2.s(z2);
        if (z) {
            int i3 = this.g;
            View view = this.f;
            WeakHashMap weakHashMap = qt1.f501a;
            if ((Gravity.getAbsoluteGravity(i3, zs1.d(view)) & 7) == 5) {
                i -= this.f.getWidth();
            }
            a2.q(i);
            a2.t(i2);
            int i4 = (int) ((this.f173a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a2.c = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a2.f();
    }
}
