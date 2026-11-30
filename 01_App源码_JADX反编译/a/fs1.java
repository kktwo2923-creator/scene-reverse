package a;

/* loaded from: classes.dex */
public abstract class fs1 extends es1 {

    /* renamed from: a, reason: collision with root package name */
    public s71[] f162a;
    public String b;
    public int c;
    public final int d;

    public fs1() {
        this.f162a = null;
        this.c = 0;
    }

    public fs1(fs1 fs1Var) {
        this.f162a = null;
        this.c = 0;
        this.b = fs1Var.b;
        this.d = fs1Var.d;
        this.f162a = q30.H(fs1Var.f162a);
    }

    public s71[] getPathData() {
        return this.f162a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(s71[] s71VarArr) {
        if (!q30.h(this.f162a, s71VarArr)) {
            this.f162a = q30.H(s71VarArr);
            return;
        }
        s71[] s71VarArr2 = this.f162a;
        for (int i = 0; i < s71VarArr.length; i++) {
            s71VarArr2[i].f540a = s71VarArr[i].f540a;
            int i2 = 0;
            while (true) {
                float[] fArr = s71VarArr[i].b;
                if (i2 < fArr.length) {
                    s71VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }
}
