package a;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.vtools.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class yv0 {
    public static final ut1 b = new ut1(1);
    public static final ut1 c = new ut1(2);

    /* renamed from: a, reason: collision with root package name */
    public int f752a;

    public static int b(int i, int i2) {
        int i3;
        int i4 = i & 3158064;
        if (i4 == 0) {
            return i;
        }
        int i5 = i & (~i4);
        if (i2 == 0) {
            i3 = i4 >> 2;
        } else {
            int i6 = i4 >> 1;
            i5 |= (-3158065) & i6;
            i3 = (i6 & 3158064) >> 2;
        }
        return i5 | i3;
    }

    public static int c(int i, int i2) {
        int i3;
        int i4 = i & 789516;
        if (i4 == 0) {
            return i;
        }
        int i5 = i & (~i4);
        if (i2 == 0) {
            i3 = i4 << 2;
        } else {
            int i6 = i4 << 1;
            i5 |= (-789517) & i6;
            i3 = (i6 & 789516) << 2;
        }
        return i5 | i3;
    }

    public static void f(RecyclerView recyclerView, vc1 vc1Var, float f, float f2, boolean z) {
        View view = vc1Var.f642a;
        if (z && view.getTag(R.id.item_touch_helper_previous_elevation) == null) {
            WeakHashMap weakHashMap = qt1.f501a;
            Float valueOf = Float.valueOf(et1.i(view));
            int childCount = recyclerView.getChildCount();
            float f3 = 0.0f;
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = qt1.f501a;
                    float i2 = et1.i(childAt);
                    if (i2 > f3) {
                        f3 = i2;
                    }
                }
            }
            et1.s(view, f3 + 1.0f);
            view.setTag(R.id.item_touch_helper_previous_elevation, valueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    public abstract void a(RecyclerView recyclerView, vc1 vc1Var);

    public abstract int d(RecyclerView recyclerView, vc1 vc1Var);

    public final int e(RecyclerView recyclerView, int i, int i2, long j) {
        if (this.f752a == -1) {
            this.f752a = recyclerView.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
        }
        int interpolation = (int) (b.getInterpolation(j <= 2000 ? j / 2000.0f : 1.0f) * ((int) (c.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)) * ((int) Math.signum(i2)) * this.f752a)));
        return interpolation == 0 ? i2 > 0 ? 1 : -1 : interpolation;
    }
}
