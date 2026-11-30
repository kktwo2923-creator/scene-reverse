package a;

import android.view.View;
import java.util.List;

/* loaded from: classes.dex */
public final class ty0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f601a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int e;
        int size = this.k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((vc1) this.k.get(i2)).f642a;
            fc1 fc1Var = (fc1) view3.getLayoutParams();
            if (view3 != view && !fc1Var.c.l() && (e = (fc1Var.c.e() - this.d) * this.e) >= 0 && e < i) {
                view2 = view3;
                if (e == 0) {
                    break;
                } else {
                    i = e;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((fc1) view2.getLayoutParams()).c.e();
        }
    }

    public final View b(lc1 lc1Var) {
        List list = this.k;
        if (list == null) {
            View view = lc1Var.k(this.d, Long.MAX_VALUE).f642a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((vc1) this.k.get(i)).f642a;
            fc1 fc1Var = (fc1) view2.getLayoutParams();
            if (!fc1Var.c.l() && this.d == fc1Var.c.e()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
