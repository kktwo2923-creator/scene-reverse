package a;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class wp1 implements o2, m21 {
    public final /* synthetic */ Toolbar c;

    public /* synthetic */ wp1(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // a.m21
    public final boolean g(o21 o21Var, MenuItem menuItem) {
        m21 m21Var = this.c.Q;
        return m21Var != null && m21Var.g(o21Var, menuItem);
    }

    @Override // a.m21
    public final void r(o21 o21Var) {
        Toolbar toolbar = this.c;
        l2 l2Var = toolbar.c.v;
        if (l2Var == null || !l2Var.k()) {
            Iterator it = toolbar.I.b.iterator();
            if (it.hasNext()) {
                dl1.t(it.next());
                throw null;
            }
        }
        m21 m21Var = toolbar.Q;
        if (m21Var != null) {
            m21Var.r(o21Var);
        }
    }
}
