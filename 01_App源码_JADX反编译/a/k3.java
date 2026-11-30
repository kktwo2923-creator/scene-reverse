package a;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.omarea.Scene;
import com.omarea.krscript.model.PageNode;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityActionPage;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k3 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityActionPage h;
    public final /* synthetic */ ActivityActionPage i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(ActivityActionPage activityActionPage, ActivityActionPage activityActionPage2, kz kzVar) {
        super(2, kzVar);
        this.h = activityActionPage;
        this.i = activityActionPage2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new k3(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ArrayList arrayList;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            this.g = 1;
            if (f30Var.J(3000, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        ActivityActionPage activityActionPage = this.h;
        PageNode pageNode = activityActionPage.h;
        if (pageNode == null) {
            xk1.C1("currentPageConfig");
            throw null;
        }
        int length = pageNode.getBeforeRead().length();
        ActivityActionPage activityActionPage2 = this.i;
        if (length > 0) {
            String string = activityActionPage.getString(R.string.kr_page_before_load);
            xk1.z(string, "getString(R.string.kr_page_before_load)");
            ActivityActionPage.p(activityActionPage, string);
            String beforeRead = pageNode.getBeforeRead();
            PageNode pageNode2 = activityActionPage.h;
            if (pageNode2 == null) {
                xk1.C1("currentPageConfig");
                throw null;
            }
            q30.N(activityActionPage2, beforeRead, pageNode2);
        }
        String string2 = activityActionPage.getString(R.string.kr_page_loading);
        xk1.z(string2, "getString(R.string.kr_page_loading)");
        ActivityActionPage.p(activityActionPage, string2);
        ed1 ed1Var = new ed1();
        if (pageNode.getPageConfigSh().length() > 0) {
            String pageConfigSh = pageNode.getPageConfigSh();
            xk1.A(pageConfigSh, "pageConfigSh");
            hm1 hm1Var = new hm1();
            hm1Var.c = activityActionPage;
            hm1Var.d = pageConfigSh;
            hm1Var.e = pageNode;
            hm1Var.f = new Handler(Looper.getMainLooper());
            String N = q30.N((Activity) hm1Var.c, (String) hm1Var.d, (PageNode) hm1Var.e);
            String obj2 = N != null ? am1.D2(N).toString() : null;
            if (obj2 != null) {
                if (am1.e2(obj2, ".xml", false)) {
                    Activity activity = (Activity) hm1Var.c;
                    PageNode pageNode3 = (PageNode) hm1Var.e;
                    arrayList = new q61(activity, obj2, pageNode3 != null ? pageNode3.getPageConfigDir() : null).h();
                    if (arrayList == null) {
                        ((Handler) hm1Var.f).post(new lx(15, hm1Var));
                    }
                } else if (am1.z2(obj2, "<?xml") && am1.e2(obj2, ">", false)) {
                    byte[] bytes = obj2.getBytes(gv.f197a);
                    xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                    Activity activity2 = (Activity) hm1Var.c;
                    xk1.A(activity2, "context");
                    q61 q61Var = new q61();
                    q61Var.b = "";
                    q61Var.d = "";
                    q61Var.f = "";
                    q61Var.f480a = activity2;
                    q61Var.e = byteArrayInputStream;
                    q61Var.c = new ge1(activity2);
                    arrayList = q61Var.h();
                } else if (obj2.length() > 0) {
                    ((Handler) hm1Var.f).post(new vp(hm1Var, 5, obj2));
                }
                ed1Var.c = arrayList;
            }
            arrayList = null;
            ed1Var.c = arrayList;
        }
        if (ed1Var.c == null && pageNode.getPageConfigPath().length() > 0) {
            ed1Var.c = new q61(activityActionPage, pageNode.getPageConfigPath(), pageNode.getPageConfigDir()).h();
        }
        if (pageNode.getAfterRead().length() > 0) {
            String string3 = activityActionPage.getString(R.string.kr_page_after_load);
            xk1.z(string3, "getString(R.string.kr_page_after_load)");
            ActivityActionPage.p(activityActionPage, string3);
            q30.N(activityActionPage2, pageNode.getAfterRead(), pageNode);
        }
        Object obj3 = ed1Var.c;
        if (obj3 == null || ((ArrayList) obj3).size() == 0) {
            if (pageNode.getLoadFail().length() > 0) {
                String string4 = activityActionPage.getString(R.string.kr_page_load_fail);
                xk1.z(string4, "getString(R.string.kr_page_load_fail)");
                ActivityActionPage.p(activityActionPage, string4);
                q30.N(activityActionPage2, pageNode.getLoadFail(), pageNode);
                activityActionPage.g.post(new lx(25, activityActionPage));
            }
            fq fqVar = Scene.e;
            String string5 = activityActionPage.getString(R.string.kr_page_load_fail);
            xk1.z(string5, "getString(R.string.kr_page_load_fail)");
            nv1.Y(string5, 0);
            activityActionPage.g.post(new lx(25, activityActionPage));
            activityActionPage.finish();
        } else {
            if (pageNode.getLoadSuccess().length() > 0) {
                String string6 = activityActionPage.getString(R.string.kr_page_load_success);
                xk1.z(string6, "getString(R.string.kr_page_load_success)");
                ActivityActionPage.p(activityActionPage, string6);
                q30.N(activityActionPage2, pageNode.getLoadSuccess(), pageNode);
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            j3 j3Var = new j3(activityActionPage, ed1Var, null);
            this.g = 2;
            if (q30.L1(y01Var, j3Var, this) == m00Var) {
                return m00Var;
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((k3) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
