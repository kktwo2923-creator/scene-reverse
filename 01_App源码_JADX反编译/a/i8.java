package a;

import com.omarea.vtools.activities.ActivityFiles;

/* loaded from: classes.dex */
public final class i8 {

    /* renamed from: a, reason: collision with root package name */
    public final al f238a;
    public y61 b;
    public boolean c;

    public i8(ActivityFiles activityFiles, String str) {
        xk1.A(str, "path");
        ff1 s = nv1.s(str);
        ex0[] ex0VarArr = ActivityFiles.C;
        activityFiles.getClass();
        w51 w51Var = new w51(activityFiles, 2);
        int i = 0;
        al alVar = new al(s, new k8(w51Var, i), new ta1(activityFiles, null), null, false);
        alVar.C = activityFiles.y;
        alVar.m = new l8(activityFiles, i);
        alVar.r = new m8(activityFiles, alVar, i);
        int i2 = 1;
        alVar.s = new m8(activityFiles, alVar, i2);
        alVar.l = new c5(activityFiles, i2, w51Var);
        this.f238a = alVar;
    }
}
