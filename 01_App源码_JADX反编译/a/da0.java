package a;

import android.app.Activity;
import com.omarea.Scene;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class da0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ w31 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da0(w31 w31Var, kz kzVar) {
        super(2, kzVar);
        this.h = w31Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new da0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            w31 w31Var = this.h;
            FutureTask futureTask = new FutureTask(new bi1(new ji1((Activity) w31Var.d), 1));
            q30.K0(q30.b(za0.b), null, new ii1(futureTask, null), 3);
            String str = (String) futureTask.get(3L, TimeUnit.SECONDS);
            if (str == null || str.length() == 0) {
                fq fqVar = Scene.e;
                nv1.Y("请截图保存上方二维码，然后使用微信扫码（在扫一扫界面右下角从相册选择图片）", 1);
            } else {
                y01 y01Var = a11.f10a;
                ca0 ca0Var = new ca0(w31Var, str, null);
                this.g = 1;
                if (q30.L1(y01Var, ca0Var, this) == m00Var) {
                    return m00Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((da0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
