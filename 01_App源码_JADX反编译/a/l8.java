package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFiles;

/* loaded from: classes.dex */
public final class l8 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityFiles e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l8(ActivityFiles activityFiles, int i) {
        super(1);
        this.d = i;
        this.e = activityFiles;
    }

    public final void a(String str) {
        int i = this.d;
        ActivityFiles activityFiles = this.e;
        switch (i) {
            case 1:
                xk1.A(str, "keyword");
                ex0[] ex0VarArr = ActivityFiles.C;
                al v = activityFiles.v();
                if (v != null) {
                    v.h = am1.D2(str).toString();
                    v.p();
                    v.f();
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(str, "keyword");
                ex0[] ex0VarArr2 = ActivityFiles.C;
                al v2 = activityFiles.v();
                if (v2 != null) {
                    v2.h = am1.D2(str).toString();
                    v2.p();
                    v2.f();
                    break;
                }
                break;
            case 3:
                xk1.A(str, "path");
                ex0[] ex0VarArr3 = ActivityFiles.C;
                activityFiles.u();
                al v3 = activityFiles.v();
                if (v3 != null) {
                    v3.v(nv1.s(str));
                    break;
                }
                break;
            default:
                xk1.A(str, "path");
                ex0[] ex0VarArr4 = ActivityFiles.C;
                al v4 = activityFiles.v();
                if (v4 != null) {
                    v4.v(nv1.s(str));
                    break;
                }
                break;
        }
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        ActivityFiles activityFiles = this.e;
        int i = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ff1 ff1Var = (ff1) obj;
                xk1.A(ff1Var, "file");
                ex0[] ex0VarArr = ActivityFiles.C;
                ((a80) activityFiles.z.a()).e(ff1Var);
                break;
            case 1:
                a((String) obj);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                a((String) obj);
                break;
            case 3:
                a((String) obj);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                int intValue = ((Number) obj).intValue();
                switch (i) {
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr2 = ActivityFiles.C;
                        activityFiles.H(intValue);
                        break;
                    default:
                        ActivityFiles.p(activityFiles, intValue);
                        break;
                }
            case 5:
                int intValue2 = ((Number) obj).intValue();
                switch (i) {
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr3 = ActivityFiles.C;
                        activityFiles.H(intValue2);
                        break;
                    default:
                        ActivityFiles.p(activityFiles, intValue2);
                        break;
                }
            default:
                a((String) obj);
                break;
        }
        return ur1Var;
    }
}
