package a;

import android.view.View;
import android.view.ViewConfiguration;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class yc1 {

    /* renamed from: a, reason: collision with root package name */
    public final RecyclerView f740a;
    public final int b;
    public final lr0 c;
    public final as0 d;
    public final int e;
    public final float f;
    public final float g;
    public boolean h;
    public boolean i;
    public int j;
    public final int[] k;
    public float l;
    public float m;
    public final nx n;

    public yc1(RecyclerView recyclerView, r8 r8Var, q8 q8Var) {
        xk1.A(recyclerView, "recyclerView");
        this.f740a = recyclerView;
        this.b = R.id.ItemSelected;
        this.c = r8Var;
        this.d = q8Var;
        this.e = ViewConfiguration.get(recyclerView.getContext()).getScaledTouchSlop();
        float f = recyclerView.getResources().getDisplayMetrics().density;
        this.f = 56 * f;
        this.g = 16 * f;
        this.j = -1;
        this.k = new int[2];
        this.n = new nx(13, this);
    }

    public final void a(int i) {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.a layoutManager;
        View B;
        CompoundButton compoundButton;
        if (i == -1 || i == this.j || (layoutManager = (recyclerView = this.f740a).getLayoutManager()) == null || (B = layoutManager.B(i)) == null || (compoundButton = (CompoundButton) B.findViewById(this.b)) == null || compoundButton.getVisibility() != 0) {
            return;
        }
        this.j = i;
        boolean isChecked = compoundButton.isChecked();
        boolean z = this.i;
        if (isChecked != z) {
            compoundButton.setChecked(z);
            recyclerView.performHapticFeedback(4);
        }
        this.d.g(Integer.valueOf(i), Boolean.valueOf(this.i));
    }

    public final int b() {
        vc1 N;
        RecyclerView recyclerView = this.f740a;
        int width = recyclerView.getWidth();
        int height = recyclerView.getHeight();
        if (width <= 0 || height <= 0) {
            return -1;
        }
        float f = this.m;
        int[] iArr = this.k;
        View E = recyclerView.E(xk1.E(f - iArr[0], 0.0f, width - 1), xk1.E(this.l - iArr[1], 0.0f, height - 1));
        if (E == null || (N = RecyclerView.N(E)) == null) {
            return -1;
        }
        return N.c();
    }
}
