package a;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class ub1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ RecyclerView d;

    public /* synthetic */ ub1(RecyclerView recyclerView, int i) {
        this.c = i;
        this.d = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        int i = this.c;
        RecyclerView recyclerView3 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (recyclerView3.w && !recyclerView3.isLayoutRequested()) {
                    if (!recyclerView3.u) {
                        recyclerView3.requestLayout();
                        break;
                    } else if (!recyclerView3.z) {
                        recyclerView3.p();
                        break;
                    } else {
                        recyclerView3.y = true;
                        break;
                    }
                }
                break;
            default:
                bc1 bc1Var = recyclerView3.O;
                if (bc1Var != null) {
                    g40 g40Var = (g40) bc1Var;
                    ArrayList arrayList = g40Var.h;
                    boolean z = !arrayList.isEmpty();
                    ArrayList arrayList2 = g40Var.j;
                    boolean z2 = !arrayList2.isEmpty();
                    ArrayList arrayList3 = g40Var.k;
                    boolean z3 = !arrayList3.isEmpty();
                    ArrayList arrayList4 = g40Var.i;
                    boolean z4 = !arrayList4.isEmpty();
                    if (z || z2 || z4 || z3) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            recyclerView2 = recyclerView3;
                            long j = g40Var.d;
                            if (hasNext) {
                                vc1 vc1Var = (vc1) it.next();
                                View view = vc1Var.f642a;
                                ViewPropertyAnimator animate = view.animate();
                                g40Var.q.add(vc1Var);
                                animate.setDuration(j).alpha(0.0f).setListener(new b40(g40Var, vc1Var, animate, view)).start();
                                recyclerView3 = recyclerView2;
                            } else {
                                arrayList.clear();
                                if (z2) {
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.addAll(arrayList2);
                                    g40Var.m.add(arrayList5);
                                    arrayList2.clear();
                                    a40 a40Var = new a40(g40Var, arrayList5, 0);
                                    if (z) {
                                        View view2 = ((f40) arrayList5.get(0)).f143a.f642a;
                                        WeakHashMap weakHashMap = qt1.f501a;
                                        ys1.n(view2, a40Var, j);
                                    } else {
                                        a40Var.run();
                                    }
                                }
                                if (z3) {
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList3);
                                    g40Var.n.add(arrayList6);
                                    arrayList3.clear();
                                    a40 a40Var2 = new a40(g40Var, arrayList6, 1);
                                    if (z) {
                                        View view3 = ((e40) arrayList6.get(0)).f126a.f642a;
                                        WeakHashMap weakHashMap2 = qt1.f501a;
                                        ys1.n(view3, a40Var2, j);
                                    } else {
                                        a40Var2.run();
                                    }
                                }
                                if (z4) {
                                    ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList4);
                                    g40Var.l.add(arrayList7);
                                    arrayList4.clear();
                                    a40 a40Var3 = new a40(g40Var, arrayList7, 2);
                                    if (z || z2 || z3) {
                                        if (!z) {
                                            j = 0;
                                        }
                                        long max = Math.max(z2 ? g40Var.e : 0L, z3 ? g40Var.f : 0L) + j;
                                        View view4 = ((vc1) arrayList7.get(0)).f642a;
                                        WeakHashMap weakHashMap3 = qt1.f501a;
                                        ys1.n(view4, a40Var3, max);
                                    } else {
                                        a40Var3.run();
                                    }
                                }
                            }
                        }
                    } else {
                        recyclerView2 = recyclerView3;
                    }
                    recyclerView = recyclerView2;
                } else {
                    recyclerView = recyclerView3;
                }
                recyclerView.p0 = false;
                break;
        }
    }
}
