package a;

import com.omarea.Scene;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y31 extends om1 implements as0 {
    public x31 g;
    public int h;
    public final /* synthetic */ a41 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y31(a41 a41Var, kz kzVar) {
        super(2, kzVar);
        this.i = a41Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new y31(this.i, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0059 A[Catch: Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:22:0x0071, B:24:0x0082, B:7:0x0031, B:9:0x0042, B:13:0x004d, B:15:0x0059, B:17:0x005f, B:18:0x0064, B:28:0x008d, B:29:0x0092, B:25:0x0086), top: B:21:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082 A[Catch: Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:22:0x0071, B:24:0x0082, B:7:0x0031, B:9:0x0042, B:13:0x004d, B:15:0x0059, B:17:0x005f, B:18:0x0064, B:28:0x008d, B:29:0x0092, B:25:0x0086), top: B:21:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086 A[Catch: Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:22:0x0071, B:24:0x0082, B:7:0x0031, B:9:0x0042, B:13:0x004d, B:15:0x0059, B:17:0x005f, B:18:0x0064, B:28:0x008d, B:29:0x0092, B:25:0x0086), top: B:21:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d A[Catch: Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:22:0x0071, B:24:0x0082, B:7:0x0031, B:9:0x0042, B:13:0x004d, B:15:0x0059, B:17:0x005f, B:18:0x0064, B:28:0x008d, B:29:0x0092, B:25:0x0086), top: B:21:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0031 A[Catch: Exception -> 0x0029, TRY_ENTER, TryCatch #0 {Exception -> 0x0029, blocks: (B:22:0x0071, B:24:0x0082, B:7:0x0031, B:9:0x0042, B:13:0x004d, B:15:0x0059, B:17:0x005f, B:18:0x0064, B:28:0x008d, B:29:0x0092, B:25:0x0086), top: B:21:0x0071 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0082 -> B:5:0x0029). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0086 -> B:5:0x0029). Please report as a decompilation issue!!! */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        x31 x31Var;
        y31 y31Var;
        String str;
        ArrayList arrayList;
        m00 m00Var = m00.c;
        int i = this.h;
        ne0 ne0Var = ne0.s;
        if (i == 0) {
            xk1.B1(obj);
        } else if (i == 1) {
            x31Var = this.g;
            xk1.B1(obj);
            y31Var = this;
            a41 a41Var = y31Var.i;
            String str2 = x31Var.b;
            String str3 = x31Var.f700a;
            fq fqVar = Scene.e;
            str = Scene.j;
            if (str == null) {
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x31Var = this.g;
            xk1.B1(obj);
            y31Var = this;
            ge0.a(ne0Var, null);
            ArrayList arrayList2 = a41.r;
            x31 x31Var2 = (x31) ww.D2(arrayList2);
            if (xk1.g(x31Var2, x31Var)) {
                arrayList2.clear();
                arrayList2.add(x31Var2);
            } else {
                arrayList2.clear();
            }
            arrayList = a41.r;
            if (arrayList.size() > 0) {
                ge0.a(ne0Var, null);
                x31Var = (x31) ww.D2(arrayList);
                long j = x31Var.c;
                if (j > 0) {
                    y31Var.g = x31Var;
                    y31Var.h = 1;
                    if (q30.I(j, y31Var) == m00Var) {
                        return m00Var;
                    }
                }
                a41 a41Var2 = y31Var.i;
                String str22 = x31Var.b;
                String str32 = x31Var.f700a;
                fq fqVar2 = Scene.e;
                str = Scene.j;
                if (str == null) {
                    xk1.C1("self");
                    throw null;
                }
                String str4 = !xk1.g(str32, str) ? x31Var.f700a : "";
                String str5 = x31Var.d;
                y31Var.g = x31Var;
                y31Var.h = 2;
                if (a41.a(a41Var2, str22, str4, str5, y31Var) == m00Var) {
                    return m00Var;
                }
                ge0.a(ne0Var, null);
                ArrayList arrayList22 = a41.r;
                x31 x31Var22 = (x31) ww.D2(arrayList22);
                if (xk1.g(x31Var22, x31Var)) {
                }
                arrayList = a41.r;
                if (arrayList.size() > 0) {
                    return ur1.f627a;
                }
            }
        }
        y31Var = this;
        arrayList = a41.r;
        if (arrayList.size() > 0) {
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((y31) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
