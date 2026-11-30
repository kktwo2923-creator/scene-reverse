package a;

import java.io.File;

/* loaded from: classes.dex */
public final class kc0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ String h;
    public final /* synthetic */ File i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc0(String str, File file, kz kzVar) {
        super(2, kzVar);
        this.h = str;
        this.i = file;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new kc0(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            String absolutePath = this.i.getAbsolutePath();
            xk1.z(absolutePath, "tmp.absolutePath");
            this.g = 1;
            obj = mz.g(this.h, absolutePath, null, this, 12);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return obj;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((kc0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
