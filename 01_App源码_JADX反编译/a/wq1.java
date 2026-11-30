package a;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class wq1 extends rq1 {
    public int B;
    public ArrayList z = new ArrayList();
    public boolean A = true;
    public boolean C = false;
    public int D = 0;

    @Override // a.rq1
    public final void A(xk1 xk1Var) {
        this.u = xk1Var;
        this.D |= 8;
        int size = this.z.size();
        for (int i = 0; i < size; i++) {
            ((rq1) this.z.get(i)).A(xk1Var);
        }
    }

    @Override // a.rq1
    public final void B(TimeInterpolator timeInterpolator) {
        this.D |= 1;
        ArrayList arrayList = this.z;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((rq1) this.z.get(i)).B(timeInterpolator);
            }
        }
        this.f = timeInterpolator;
    }

    @Override // a.rq1
    public final void C(fc0 fc0Var) {
        super.C(fc0Var);
        this.D |= 4;
        if (this.z != null) {
            for (int i = 0; i < this.z.size(); i++) {
                ((rq1) this.z.get(i)).C(fc0Var);
            }
        }
    }

    @Override // a.rq1
    public final void D() {
        this.D |= 2;
        int size = this.z.size();
        for (int i = 0; i < size; i++) {
            ((rq1) this.z.get(i)).D();
        }
    }

    @Override // a.rq1
    public final void E(long j) {
        this.d = j;
    }

    @Override // a.rq1
    public final String G(String str) {
        String G = super.G(str);
        for (int i = 0; i < this.z.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(G);
            sb.append("\n");
            sb.append(((rq1) this.z.get(i)).G(str + "  "));
            G = sb.toString();
        }
        return G;
    }

    public final void H(rq1 rq1Var) {
        this.z.add(rq1Var);
        rq1Var.k = this;
        long j = this.e;
        if (j >= 0) {
            rq1Var.z(j);
        }
        if ((this.D & 1) != 0) {
            rq1Var.B(this.f);
        }
        if ((this.D & 2) != 0) {
            rq1Var.D();
        }
        if ((this.D & 4) != 0) {
            rq1Var.C(this.v);
        }
        if ((this.D & 8) != 0) {
            rq1Var.A(this.u);
        }
    }

    @Override // a.rq1
    public final void a(qq1 qq1Var) {
        super.a(qq1Var);
    }

    @Override // a.rq1
    public final void b(View view) {
        for (int i = 0; i < this.z.size(); i++) {
            ((rq1) this.z.get(i)).b(view);
        }
        this.h.add(view);
    }

    @Override // a.rq1
    public final void d(yq1 yq1Var) {
        if (s(yq1Var.b)) {
            Iterator it = this.z.iterator();
            while (it.hasNext()) {
                rq1 rq1Var = (rq1) it.next();
                if (rq1Var.s(yq1Var.b)) {
                    rq1Var.d(yq1Var);
                    yq1Var.c.add(rq1Var);
                }
            }
        }
    }

    @Override // a.rq1
    public final void f(yq1 yq1Var) {
        int size = this.z.size();
        for (int i = 0; i < size; i++) {
            ((rq1) this.z.get(i)).f(yq1Var);
        }
    }

    @Override // a.rq1
    public final void g(yq1 yq1Var) {
        if (s(yq1Var.b)) {
            Iterator it = this.z.iterator();
            while (it.hasNext()) {
                rq1 rq1Var = (rq1) it.next();
                if (rq1Var.s(yq1Var.b)) {
                    rq1Var.g(yq1Var);
                    yq1Var.c.add(rq1Var);
                }
            }
        }
    }

    @Override // a.rq1
    /* renamed from: j */
    public final rq1 clone() {
        wq1 wq1Var = (wq1) super.clone();
        wq1Var.z = new ArrayList();
        int size = this.z.size();
        for (int i = 0; i < size; i++) {
            rq1 clone = ((rq1) this.z.get(i)).clone();
            wq1Var.z.add(clone);
            clone.k = wq1Var;
        }
        return wq1Var;
    }

    @Override // a.rq1
    public final void l(ViewGroup viewGroup, hm1 hm1Var, hm1 hm1Var2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.d;
        int size = this.z.size();
        for (int i = 0; i < size; i++) {
            rq1 rq1Var = (rq1) this.z.get(i);
            if (j > 0 && (this.A || i == 0)) {
                long j2 = rq1Var.d;
                if (j2 > 0) {
                    rq1Var.E(j2 + j);
                } else {
                    rq1Var.E(j);
                }
            }
            rq1Var.l(viewGroup, hm1Var, hm1Var2, arrayList, arrayList2);
        }
    }

    @Override // a.rq1
    public final void u(View view) {
        super.u(view);
        int size = this.z.size();
        for (int i = 0; i < size; i++) {
            ((rq1) this.z.get(i)).u(view);
        }
    }

    @Override // a.rq1
    public final void v(qq1 qq1Var) {
        super.v(qq1Var);
    }

    @Override // a.rq1
    public final void w(View view) {
        for (int i = 0; i < this.z.size(); i++) {
            ((rq1) this.z.get(i)).w(view);
        }
        this.h.remove(view);
    }

    @Override // a.rq1
    public final void x(ViewGroup viewGroup) {
        super.x(viewGroup);
        int size = this.z.size();
        for (int i = 0; i < size; i++) {
            ((rq1) this.z.get(i)).x(viewGroup);
        }
    }

    @Override // a.rq1
    public final void y() {
        if (this.z.isEmpty()) {
            F();
            m();
            return;
        }
        vq1 vq1Var = new vq1();
        vq1Var.f658a = this;
        Iterator it = this.z.iterator();
        while (it.hasNext()) {
            ((rq1) it.next()).a(vq1Var);
        }
        this.B = this.z.size();
        if (this.A) {
            Iterator it2 = this.z.iterator();
            while (it2.hasNext()) {
                ((rq1) it2.next()).y();
            }
            return;
        }
        for (int i = 1; i < this.z.size(); i++) {
            ((rq1) this.z.get(i - 1)).a(new gf0(this, 2, (rq1) this.z.get(i)));
        }
        rq1 rq1Var = (rq1) this.z.get(0);
        if (rq1Var != null) {
            rq1Var.y();
        }
    }

    @Override // a.rq1
    public final void z(long j) {
        ArrayList arrayList;
        this.e = j;
        if (j < 0 || (arrayList = this.z) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((rq1) this.z.get(i)).z(j);
        }
    }
}
