package a;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class p91 extends cc1 implements hc1 {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f456a;
    public final RectF b;
    public final float c;
    public final float d;
    public final float e;
    public boolean f;

    public p91(RecyclerView recyclerView) {
        Paint paint = new Paint(1);
        this.f456a = paint;
        this.b = new RectF();
        this.c = 8.0f * recyclerView.getResources().getDisplayMetrics().density;
        this.d = 48.0f * recyclerView.getResources().getDisplayMetrics().density;
        this.e = 2.0f * recyclerView.getResources().getDisplayMetrics().density;
        TypedArray obtainStyledAttributes = recyclerView.getContext().obtainStyledAttributes(new int[]{R.attr.textColorSecondary});
        xk1.z(obtainStyledAttributes, "recyclerView.context.obt…attr.textColorSecondary))");
        int color = obtainStyledAttributes.getColor(0, -1711276033);
        obtainStyledAttributes.recycle();
        paint.setColor((16777215 & color) | 1711276032);
        recyclerView.i(this);
        recyclerView.s.add(this);
        recyclerView.j(new o91());
    }

    @Override // a.hc1
    public final boolean a(RecyclerView recyclerView, MotionEvent motionEvent) {
        xk1.A(recyclerView, "rv");
        xk1.A(motionEvent, "e");
        if (motionEvent.getActionMasked() != 0 || !this.b.contains(motionEvent.getX(), motionEvent.getY())) {
            return this.f;
        }
        this.f = true;
        return true;
    }

    @Override // a.hc1
    public final void b(RecyclerView recyclerView, MotionEvent motionEvent) {
        xk1.A(recyclerView, "rv");
        xk1.A(motionEvent, "e");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float y = motionEvent.getY();
                int computeVerticalScrollRange = recyclerView.computeVerticalScrollRange() - recyclerView.computeVerticalScrollExtent();
                if (computeVerticalScrollRange <= 0) {
                    return;
                }
                Float valueOf = Float.valueOf(this.b.height());
                if (valueOf.floatValue() <= 0.0f) {
                    valueOf = null;
                }
                float floatValue = valueOf != null ? valueOf.floatValue() : this.d;
                float height = recyclerView.getHeight() - floatValue;
                if (height < 1.0f) {
                    height = 1.0f;
                }
                recyclerView.scrollBy(0, ((int) (computeVerticalScrollRange * xk1.E((y - (floatValue / 2.0f)) / height, 0.0f, 1.0f))) - recyclerView.computeVerticalScrollOffset());
                return;
            }
            if (actionMasked != 3) {
                return;
            }
        }
        this.f = false;
    }

    @Override // a.hc1
    public final void c(boolean z) {
        if (z) {
            this.f = false;
        }
    }

    @Override // a.cc1
    public final void f(Canvas canvas, RecyclerView recyclerView, rc1 rc1Var) {
        xk1.A(canvas, "canvas");
        xk1.A(recyclerView, "parent");
        xk1.A(rc1Var, "state");
        int computeVerticalScrollRange = recyclerView.computeVerticalScrollRange();
        int computeVerticalScrollExtent = recyclerView.computeVerticalScrollExtent();
        RectF rectF = this.b;
        if (computeVerticalScrollRange <= computeVerticalScrollExtent) {
            rectF.setEmpty();
            return;
        }
        float height = recyclerView.getHeight();
        float f = (computeVerticalScrollExtent / computeVerticalScrollRange) * height;
        float f2 = this.d;
        if (f < f2) {
            f = f2;
        }
        float f3 = height - f;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        float computeVerticalScrollOffset = computeVerticalScrollRange > computeVerticalScrollExtent ? (recyclerView.computeVerticalScrollOffset() / (computeVerticalScrollRange - computeVerticalScrollExtent)) * f3 : 0.0f;
        int layoutDirection = recyclerView.getLayoutDirection();
        float f4 = this.e;
        float f5 = this.c;
        if (layoutDirection != 1) {
            f4 = (recyclerView.getWidth() - f5) - f4;
        }
        rectF.set(f4, computeVerticalScrollOffset, f4 + f5, f + computeVerticalScrollOffset);
        float f6 = f5 / 2.0f;
        canvas.drawRoundRect(rectF, f6, f6, this.f456a);
    }
}
