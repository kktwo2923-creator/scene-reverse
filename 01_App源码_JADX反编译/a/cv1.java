package a;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class cv1 {
    public Interpolator c;
    public dv1 d;
    public boolean e;
    public long b = -1;
    public final bv1 f = new bv1(this);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f89a = new ArrayList();

    public final void a() {
        if (this.e) {
            Iterator it = this.f89a.iterator();
            while (it.hasNext()) {
                ((av1) it.next()).b();
            }
            this.e = false;
        }
    }

    public final void b() {
        View view;
        if (this.e) {
            return;
        }
        Iterator it = this.f89a.iterator();
        while (it.hasNext()) {
            av1 av1Var = (av1) it.next();
            long j = this.b;
            if (j >= 0) {
                av1Var.c(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null && (view = (View) av1Var.f32a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.d != null) {
                av1Var.d(this.f);
            }
            View view2 = (View) av1Var.f32a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.e = true;
    }
}
