package a;

import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.vtools.activities.ActivityModuleUpload;

/* loaded from: classes.dex */
public final class sc extends om1 implements as0 {
    public int g;
    public final /* synthetic */ MagiskModuleUnofficial h;
    public final /* synthetic */ ActivityModuleUpload i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc(MagiskModuleUnofficial magiskModuleUnofficial, ActivityModuleUpload activityModuleUpload, kz kzVar) {
        super(2, kzVar);
        this.h = magiskModuleUnofficial;
        this.i = activityModuleUpload;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new sc(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            xg1 xg1Var = new xg1();
            MagiskModuleUnofficial magiskModuleUnofficial = this.h;
            xk1.A(magiskModuleUnofficial, "moduleInfo");
            jw0 jw0Var = new jw0();
            jw0Var.o(magiskModuleUnofficial.getId(), "id");
            jw0Var.o(magiskModuleUnofficial.getDbId(), "dbId");
            jw0Var.o(magiskModuleUnofficial.getName(), "name");
            try {
                String versionCode = magiskModuleUnofficial.getVersionCode();
                xk1.x(versionCode);
                jw0Var.p("versionCode", Integer.parseInt(versionCode));
            } catch (Exception unused) {
            }
            jw0Var.o(magiskModuleUnofficial.getVersionName(), "versionName");
            jw0Var.o(magiskModuleUnofficial.getDownloadUrl(), "downloadUrl");
            jw0Var.o(magiskModuleUnofficial.getAuthor(), "author");
            jw0Var.o(magiskModuleUnofficial.getDescription(), "description");
            jw0Var.o(magiskModuleUnofficial.getDetailContent(), "detailContent");
            jw0Var.o(magiskModuleUnofficial.getUid(), "uid");
            jw0 h = nu0.h(xg1Var, ga1.j().concat("/scene-magisk-share"), jw0Var);
            boolean z = false;
            if (h != null && h.b("success")) {
                z = true;
            }
            y01 y01Var = a11.f10a;
            rc rcVar = new rc(z, this.i, null);
            this.g = 1;
            if (q30.L1(y01Var, rcVar, this) == m00Var) {
                return m00Var;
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
        return ((sc) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
