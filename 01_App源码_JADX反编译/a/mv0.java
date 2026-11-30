package a;

import android.view.View;
import android.view.WindowInsets;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class mv0 {

    /* renamed from: a, reason: collision with root package name */
    public WindowInsets f390a;
    public final View b;
    public int c;
    public int d;
    public final int[] e = new int[2];

    public mv0(View view) {
        this.b = view;
    }

    public final void a(lx1 lx1Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if ((((ww1) it.next()).f694a.c() & 8) != 0) {
                this.b.setTranslationY(hm.c(r3.f694a.b(), this.d, 0));
                return;
            }
        }
    }
}
