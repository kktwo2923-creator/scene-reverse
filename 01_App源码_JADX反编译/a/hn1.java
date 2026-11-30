package a;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class hn1 extends LinearLayout {
    public static final /* synthetic */ int e = 0;
    public ValueAnimator c;
    public final /* synthetic */ TabLayout d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn1(TabLayout tabLayout, Context context) {
        super(context);
        this.d = tabLayout;
        setWillNotDraw(false);
    }

    public final void a(int i) {
        TabLayout tabLayout = this.d;
        if (tabLayout.W == 0 || (tabLayout.getTabSelectedIndicator().getBounds().left == -1 && tabLayout.getTabSelectedIndicator().getBounds().right == -1)) {
            View childAt = getChildAt(i);
            nv1 nv1Var = tabLayout.K;
            Drawable drawable = tabLayout.q;
            nv1Var.getClass();
            RectF f = nv1.f(tabLayout, childAt);
            drawable.setBounds((int) f.left, drawable.getBounds().top, (int) f.right, drawable.getBounds().bottom);
            tabLayout.c = i;
        }
    }

    public final void b(int i) {
        TabLayout tabLayout = this.d;
        Rect bounds = tabLayout.q.getBounds();
        tabLayout.q.setBounds(bounds.left, 0, bounds.right, i);
        requestLayout();
    }

    public final void c(View view, View view2, float f) {
        if (view == null || view.getWidth() <= 0) {
            TabLayout tabLayout = this.d;
            Drawable drawable = tabLayout.q;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.q.getBounds().bottom);
        } else {
            TabLayout tabLayout2 = this.d;
            tabLayout2.K.Z(tabLayout2, view, view2, f, tabLayout2.q);
        }
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.k(this);
    }

    public final void d(int i, int i2, boolean z) {
        TabLayout tabLayout = this.d;
        if (tabLayout.c == i) {
            return;
        }
        View childAt = getChildAt(tabLayout.getSelectedTabPosition());
        View childAt2 = getChildAt(i);
        if (childAt2 == null) {
            a(tabLayout.getSelectedTabPosition());
            return;
        }
        tabLayout.c = i;
        gn1 gn1Var = new gn1(this, childAt, childAt2);
        if (!z) {
            this.c.removeAllUpdateListeners();
            this.c.addUpdateListener(gn1Var);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.c = valueAnimator;
        valueAnimator.setInterpolator(tabLayout.L);
        valueAnimator.setDuration(i2);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(gn1Var);
        valueAnimator.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        TabLayout tabLayout = this.d;
        int height2 = tabLayout.q.getBounds().height();
        if (height2 < 0) {
            height2 = tabLayout.q.getIntrinsicHeight();
        }
        int i = tabLayout.D;
        if (i == 0) {
            height = getHeight() - height2;
            height2 = getHeight();
        } else if (i != 1) {
            height = 0;
            if (i != 2) {
                height2 = i != 3 ? 0 : getHeight();
            }
        } else {
            height = (getHeight() - height2) / 2;
            height2 = (getHeight() + height2) / 2;
        }
        if (tabLayout.q.getBounds().width() > 0) {
            Rect bounds = tabLayout.q.getBounds();
            tabLayout.q.setBounds(bounds.left, height, bounds.right, height2);
            tabLayout.q.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ValueAnimator valueAnimator = this.c;
        TabLayout tabLayout = this.d;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            d(tabLayout.getSelectedTabPosition(), -1, false);
            return;
        }
        if (tabLayout.c == -1) {
            tabLayout.c = tabLayout.getSelectedTabPosition();
        }
        a(tabLayout.c);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            return;
        }
        TabLayout tabLayout = this.d;
        if (tabLayout.B == 1 || tabLayout.E == 2) {
            int childCount = getChildCount();
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0) {
                    i3 = Math.max(i3, childAt.getMeasuredWidth());
                }
            }
            if (i3 <= 0) {
                return;
            }
            if (i3 * childCount <= getMeasuredWidth() - (((int) q30.M(getContext(), 16)) * 2)) {
                boolean z = false;
                for (int i5 = 0; i5 < childCount; i5++) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i5).getLayoutParams();
                    if (layoutParams.width != i3 || layoutParams.weight != 0.0f) {
                        layoutParams.width = i3;
                        layoutParams.weight = 0.0f;
                        z = true;
                    }
                }
                if (!z) {
                    return;
                }
            } else {
                tabLayout.B = 0;
                tabLayout.l(false);
            }
            super.onMeasure(i, i2);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
    }
}
