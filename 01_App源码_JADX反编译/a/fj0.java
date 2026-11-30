package a;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: classes.dex */
public final class fj0 extends t61 {
    public final /* synthetic */ List c;

    public fj0(List list) {
        this.c = list;
    }

    @Override // a.t61
    public final void a(ViewGroup viewGroup, Object obj) {
        xk1.A(viewGroup, "container");
        xk1.A(obj, "obj");
        viewGroup.removeView((View) obj);
    }

    @Override // a.t61
    public final int c() {
        return this.c.size();
    }

    @Override // a.t61
    public final Object e(ViewGroup viewGroup, int i) {
        xk1.A(viewGroup, "container");
        View view = (View) this.c.get(i);
        viewGroup.addView(view);
        xk1.z(view, "page");
        return view;
    }

    @Override // a.t61
    public final boolean f(View view, Object obj) {
        xk1.A(view, "v");
        xk1.A(obj, "o");
        return xk1.g(view, obj);
    }
}
