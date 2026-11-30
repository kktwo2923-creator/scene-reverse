package a;

import android.os.Bundle;
import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class of implements vz0, yb1, b1, l11 {
    public Object c;

    public of() {
        this.c = new l0(this);
    }

    public /* synthetic */ of(Object obj) {
        this.c = obj;
    }

    @Override // a.vz0
    public void a(int i, int i2) {
        ((wb1) this.c).c.f(i, i2);
    }

    @Override // a.vz0
    public void b(int i, int i2) {
        ((wb1) this.c).c.e(i, i2);
    }

    @Override // a.vz0
    public void c(int i, int i2) {
        ((wb1) this.c).c.c(i, i2);
    }

    @Override // a.b1
    public boolean d(View view) {
        if (!((SwipeDismissBehavior) this.c).s(view)) {
            return false;
        }
        WeakHashMap weakHashMap = qt1.f501a;
        boolean z = zs1.d(view) == 1;
        int i = ((SwipeDismissBehavior) this.c).e;
        view.offsetLeftAndRight((!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        wr wrVar = ((SwipeDismissBehavior) this.c).b;
        if (wrVar != null) {
            wrVar.a(view);
        }
        return true;
    }

    @Override // a.vz0
    public void e(int i, int i2, Object obj) {
        ((wb1) this.c).c.d(i, i2, obj);
    }

    public i0 f(int i) {
        return null;
    }

    public i0 g(int i) {
        return null;
    }

    public int h() {
        int i = i();
        Object obj = this.c;
        return Math.max(0, (i - ((SideSheetBehavior) obj).l) - ((SideSheetBehavior) obj).n);
    }

    public int i() {
        return ((SideSheetBehavior) this.c).m;
    }

    public boolean j(int i, int i2, Bundle bundle) {
        return false;
    }
}
