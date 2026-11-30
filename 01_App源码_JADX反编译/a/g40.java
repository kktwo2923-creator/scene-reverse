package a;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g40 extends bc1 {
    public static TimeInterpolator s;
    public boolean g;
    public ArrayList h;
    public ArrayList i;
    public ArrayList j;
    public ArrayList k;
    public ArrayList l;
    public ArrayList m;
    public ArrayList n;
    public ArrayList o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((vc1) arrayList.get(size)).f642a.animate().cancel();
        }
    }

    @Override // a.bc1
    public final boolean a(vc1 vc1Var, vc1 vc1Var2, ac1 ac1Var, ac1 ac1Var2) {
        int i;
        int i2;
        int i3 = ac1Var.f20a;
        int i4 = ac1Var.b;
        if (vc1Var2.s()) {
            int i5 = ac1Var.f20a;
            i2 = ac1Var.b;
            i = i5;
        } else {
            i = ac1Var2.f20a;
            i2 = ac1Var2.b;
        }
        if (vc1Var == vc1Var2) {
            return g(vc1Var, i3, i4, i, i2);
        }
        View view = vc1Var.f642a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        l(vc1Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        l(vc1Var2);
        float f = -((int) ((i - i3) - translationX));
        View view2 = vc1Var2.f642a;
        view2.setTranslationX(f);
        view2.setTranslationY(-((int) ((i2 - i4) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.k;
        e40 e40Var = new e40();
        e40Var.f126a = vc1Var;
        e40Var.b = vc1Var2;
        e40Var.c = i3;
        e40Var.d = i4;
        e40Var.e = i;
        e40Var.f = i2;
        arrayList.add(e40Var);
        return true;
    }

    @Override // a.bc1
    public final void d(vc1 vc1Var) {
        View view = vc1Var.f642a;
        view.animate().cancel();
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((f40) arrayList.get(size)).f143a == vc1Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(vc1Var);
                arrayList.remove(size);
            }
        }
        j(vc1Var, this.k);
        if (this.h.remove(vc1Var)) {
            view.setAlpha(1.0f);
            c(vc1Var);
        }
        if (this.i.remove(vc1Var)) {
            view.setAlpha(1.0f);
            c(vc1Var);
        }
        ArrayList arrayList2 = this.n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(vc1Var, arrayList3);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((f40) arrayList5.get(size4)).f143a == vc1Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(vc1Var);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(vc1Var)) {
                view.setAlpha(1.0f);
                c(vc1Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.q.remove(vc1Var);
        this.o.remove(vc1Var);
        this.r.remove(vc1Var);
        this.p.remove(vc1Var);
        i();
    }

    @Override // a.bc1
    public final void e() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            f40 f40Var = (f40) arrayList.get(size);
            View view = f40Var.f143a.f642a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(f40Var.f143a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((vc1) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            vc1 vc1Var = (vc1) arrayList3.get(size3);
            vc1Var.f642a.setAlpha(1.0f);
            c(vc1Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            e40 e40Var = (e40) arrayList4.get(size4);
            vc1 vc1Var2 = e40Var.f126a;
            if (vc1Var2 != null) {
                k(e40Var, vc1Var2);
            }
            vc1 vc1Var3 = e40Var.b;
            if (vc1Var3 != null) {
                k(e40Var, vc1Var3);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList arrayList5 = this.m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    f40 f40Var2 = (f40) arrayList6.get(size6);
                    View view2 = f40Var2.f143a.f642a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(f40Var2.f143a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    vc1 vc1Var4 = (vc1) arrayList8.get(size8);
                    vc1Var4.f642a.setAlpha(1.0f);
                    c(vc1Var4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    e40 e40Var2 = (e40) arrayList10.get(size10);
                    vc1 vc1Var5 = e40Var2.f126a;
                    if (vc1Var5 != null) {
                        k(e40Var2, vc1Var5);
                    }
                    vc1 vc1Var6 = e40Var2.b;
                    if (vc1Var6 != null) {
                        k(e40Var2, vc1Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList arrayList11 = this.b;
            if (arrayList11.size() > 0) {
                dl1.t(arrayList11.get(0));
                throw null;
            }
            arrayList11.clear();
        }
    }

    @Override // a.bc1
    public final boolean f() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(vc1 vc1Var, int i, int i2, int i3, int i4) {
        View view = vc1Var.f642a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) vc1Var.f642a.getTranslationY());
        l(vc1Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(vc1Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.j;
        f40 f40Var = new f40();
        f40Var.f143a = vc1Var;
        f40Var.b = translationX;
        f40Var.c = translationY;
        f40Var.d = i3;
        f40Var.e = i4;
        arrayList.add(f40Var);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            dl1.t(arrayList.get(0));
            throw null;
        }
    }

    public final void j(vc1 vc1Var, ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e40 e40Var = (e40) arrayList.get(size);
            if (k(e40Var, vc1Var) && e40Var.f126a == null && e40Var.b == null) {
                arrayList.remove(e40Var);
            }
        }
    }

    public final boolean k(e40 e40Var, vc1 vc1Var) {
        if (e40Var.b == vc1Var) {
            e40Var.b = null;
        } else {
            if (e40Var.f126a != vc1Var) {
                return false;
            }
            e40Var.f126a = null;
        }
        vc1Var.f642a.setAlpha(1.0f);
        View view = vc1Var.f642a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(vc1Var);
        return true;
    }

    public final void l(vc1 vc1Var) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        vc1Var.f642a.animate().setInterpolator(s);
        d(vc1Var);
    }
}
