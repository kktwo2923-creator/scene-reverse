package a;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class a40 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ g40 e;

    public /* synthetic */ a40(g40 g40Var, ArrayList arrayList, int i) {
        this.c = i;
        this.e = g40Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        char c;
        int i = this.c;
        g40 g40Var = this.e;
        ArrayList arrayList = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    f40 f40Var = (f40) it.next();
                    vc1 vc1Var = f40Var.f143a;
                    g40Var.getClass();
                    View view = vc1Var.f642a;
                    int i2 = f40Var.d - f40Var.b;
                    int i3 = f40Var.e - f40Var.c;
                    if (i2 != 0) {
                        view.animate().translationX(0.0f);
                    }
                    if (i3 != 0) {
                        view.animate().translationY(0.0f);
                    }
                    ViewPropertyAnimator animate = view.animate();
                    g40Var.p.add(vc1Var);
                    animate.setDuration(g40Var.e).setListener(new c40(g40Var, vc1Var, i2, view, i3, animate)).start();
                }
                arrayList.clear();
                g40Var.m.remove(arrayList);
                break;
            case 1:
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    e40 e40Var = (e40) it2.next();
                    g40Var.getClass();
                    vc1 vc1Var2 = e40Var.f126a;
                    View view2 = vc1Var2 == null ? null : vc1Var2.f642a;
                    vc1 vc1Var3 = e40Var.b;
                    View view3 = vc1Var3 != null ? vc1Var3.f642a : null;
                    ArrayList arrayList2 = g40Var.r;
                    long j2 = g40Var.f;
                    if (view2 != null) {
                        ViewPropertyAnimator duration = view2.animate().setDuration(j2);
                        arrayList2.add(e40Var.f126a);
                        duration.translationX(e40Var.e - e40Var.c);
                        duration.translationY(e40Var.f - e40Var.d);
                        j = j2;
                        duration.alpha(0.0f).setListener(new d40(g40Var, e40Var, duration, view2, 0)).start();
                    } else {
                        j = j2;
                    }
                    if (view3 != null) {
                        ViewPropertyAnimator animate2 = view3.animate();
                        arrayList2.add(e40Var.b);
                        c = 0;
                        animate2.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new d40(g40Var, e40Var, animate2, view3, 1)).start();
                    } else {
                        c = 0;
                    }
                }
                arrayList.clear();
                g40Var.n.remove(arrayList);
                break;
            default:
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    vc1 vc1Var4 = (vc1) it3.next();
                    g40Var.getClass();
                    View view4 = vc1Var4.f642a;
                    ViewPropertyAnimator animate3 = view4.animate();
                    g40Var.o.add(vc1Var4);
                    animate3.alpha(1.0f).setDuration(g40Var.c).setListener(new b40(g40Var, vc1Var4, view4, animate3, 1)).start();
                }
                arrayList.clear();
                g40Var.l.remove(arrayList);
                break;
        }
    }
}
