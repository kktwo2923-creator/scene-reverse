package a;

import com.omarea.vtools.AccessibilitySceneMode;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ long h;
    public final /* synthetic */ AccessibilitySceneMode i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(long j, AccessibilitySceneMode accessibilitySceneMode, kz kzVar) {
        super(2, kzVar);
        this.h = j;
        this.i = accessibilitySceneMode;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new p0(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            xk0 xk0Var = new xk0();
            this.g = 1;
            obj = xk0Var.a(this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        ArrayList arrayList = (ArrayList) obj;
        if ((!arrayList.isEmpty()) && AccessibilitySceneMode.C == this.h && !arrayList.contains(jt0.j)) {
            this.i.c((String) ww.w2(arrayList));
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((p0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
