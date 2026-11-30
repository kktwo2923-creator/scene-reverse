package a;

import java.io.File;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class og0 extends i {
    public final ArrayDeque e;
    public final /* synthetic */ qg0 f;

    public og0(qg0 qg0Var) {
        this.f = qg0Var;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.e = arrayDeque;
        boolean isDirectory = qg0Var.f487a.isDirectory();
        File file = qg0Var.f487a;
        if (isDirectory) {
            arrayDeque.push(b(file));
        } else if (!file.isFile()) {
            this.c = 3;
        } else {
            xk1.A(file, "rootFile");
            arrayDeque.push(new mg0(file));
        }
    }

    @Override // a.i
    public final void a() {
        File file;
        File a2;
        while (true) {
            ArrayDeque arrayDeque = this.e;
            pg0 pg0Var = (pg0) arrayDeque.peek();
            if (pg0Var == null) {
                file = null;
                break;
            }
            a2 = pg0Var.a();
            if (a2 == null) {
                arrayDeque.pop();
            } else if (xk1.g(a2, pg0Var.f463a) || !a2.isDirectory() || arrayDeque.size() >= this.f.c) {
                break;
            } else {
                arrayDeque.push(b(a2));
            }
        }
        file = a2;
        if (file == null) {
            this.c = 3;
        } else {
            this.d = file;
            this.c = 1;
        }
    }

    public final kg0 b(File file) {
        int C = dl1.C(this.f.b);
        if (C == 0) {
            return new ng0(this, file);
        }
        if (C == 1) {
            return new lg0(this, file);
        }
        throw new sm0();
    }
}
