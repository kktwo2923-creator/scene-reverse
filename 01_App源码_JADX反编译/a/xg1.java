package a;

import android.os.Build;
import com.omarea.Scene;
import com.omarea.model.MagiskModuleUnofficial;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class xg1 extends nu0 {
    public static MagiskModuleUnofficial q(jw0 jw0Var) {
        try {
            MagiskModuleUnofficial magiskModuleUnofficial = new MagiskModuleUnofficial();
            Iterator j = jw0Var.j();
            xk1.z(j, "item.keys()");
            while (j.hasNext()) {
                String str = (String) j.next();
                if (str != null) {
                    switch (str.hashCode()) {
                        case -1973090466:
                            if (!str.equals("detailUrl")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setDetailUrl(jw0Var.h(str));
                                continue;
                            }
                        case -1724546052:
                            if (!str.equals("description")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setDescription(jw0Var.h(str));
                                continue;
                            }
                        case -1406328437:
                            if (!str.equals("author")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setAuthor(jw0Var.h(str));
                                continue;
                            }
                        case -1211148345:
                            if (!str.equals("downloadUrl")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setDownloadUrl(jw0Var.h(str));
                                continue;
                            }
                        case -980226692:
                            if (!str.equals("praise")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setPraise(jw0Var.d(str));
                                continue;
                            }
                        case -896505829:
                            if (!str.equals("source")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setSource(jw0Var.h(str));
                                continue;
                            }
                        case -815589143:
                            if (!str.equals("targetSDK")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setTargetSDK(Integer.valueOf(jw0Var.d("targetSDK")));
                                continue;
                            }
                        case 3355:
                            if (!str.equals("id")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setId(jw0Var.h(str));
                                continue;
                            }
                        case 115792:
                            if (!str.equals("uid")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setUid(jw0Var.h(str));
                                continue;
                            }
                        case 3075641:
                            if (!str.equals("dbId")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setDbId(jw0Var.h(str));
                                continue;
                            }
                        case 3321751:
                            if (!str.equals("like")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setLike(jw0Var.d(str));
                                continue;
                            }
                        case 3373707:
                            if (!str.equals("name")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setName(jw0Var.h(str));
                                continue;
                            }
                        case 3492908:
                            if (!str.equals("rank")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setRank(jw0Var.c(str));
                                continue;
                            }
                        case 688591589:
                            if (!str.equals("versionCode")) {
                                break;
                            } else {
                                try {
                                    magiskModuleUnofficial.setVersionCode(String.valueOf(jw0Var.g(str)));
                                    break;
                                } catch (Exception unused) {
                                    magiskModuleUnofficial.setVersionCode(jw0Var.h(str));
                                    break;
                                }
                            }
                        case 688906115:
                            if (!str.equals("versionName")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setVersionName(jw0Var.h(str));
                                continue;
                            }
                        case 1312704747:
                            if (!str.equals("downloads")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setDownloads(jw0Var.d(str));
                                continue;
                            }
                        case 1671642405:
                            if (!str.equals("dislike")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setDislike(jw0Var.d(str));
                                continue;
                            }
                        case 2059003624:
                            if (!str.equals("detailContent")) {
                                break;
                            } else {
                                magiskModuleUnofficial.setDetailContent(jw0Var.h(str));
                                continue;
                            }
                        default:
                            continue;
                    }
                }
            }
            if (xk1.g(magiskModuleUnofficial.getUid(), "helloklf@outlook.com")) {
                magiskModuleUnofficial.setSource("official");
            }
            if (magiskModuleUnofficial.getTargetSDK() != null) {
                Integer targetSDK = magiskModuleUnofficial.getTargetSDK();
                int i = Build.VERSION.SDK_INT;
                if (targetSDK != null) {
                    if (targetSDK.intValue() != i) {
                    }
                }
                return null;
            }
            return magiskModuleUnofficial;
        } catch (Exception unused2) {
            return null;
        }
    }

    public void m(boolean z) {
        if (!z) {
            fq fqVar = Scene.e;
            String F = nv1.F("area", "");
            if (F != null && F.length() != 0) {
                return;
            }
        }
        q30.K0(q30.b(za0.b), null, new rh1(this, null), 3);
    }

    public boolean n(String str, String str2) {
        String concat = ga1.j().concat("/scene-magisk-delete");
        jw0 jw0Var = new jw0();
        jw0Var.o(str, "dbId");
        jw0Var.o(str2, "uid");
        jw0 h = nu0.h(this, concat, jw0Var);
        return h != null && h.b("success");
    }

    public MagiskModuleUnofficial o(String str) {
        xk1.A(str, "dbId");
        String concat = ga1.j().concat("/scene-magisk-detail");
        jw0 jw0Var = new jw0();
        jw0Var.o(str, "dbId");
        jw0 h = nu0.h(this, concat, jw0Var);
        if (h != null) {
            return q(h);
        }
        return null;
    }

    public boolean p(String str, String str2, int i) {
        xk1.A(str, "dbId");
        xk1.A(str2, "uid");
        String concat = ga1.j().concat("/scene-magisk-like");
        jw0 jw0Var = new jw0();
        jw0Var.o(str, "moduleId");
        jw0Var.o(str2, "uid");
        jw0Var.p("rank", i);
        jw0Var.o("", "message");
        jw0 h = nu0.h(this, concat, jw0Var);
        return h != null && h.b("success");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object r(String str, kz kzVar) {
        th1 th1Var;
        int i;
        if (kzVar instanceof th1) {
            th1Var = (th1) kzVar;
            int i2 = th1Var.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                th1Var.h = i2 - Integer.MIN_VALUE;
                Object obj = th1Var.f;
                m00 m00Var = m00.c;
                i = th1Var.h;
                if (i != 0) {
                    xk1.B1(obj);
                    uh1 uh1Var = new uh1(this, str, null);
                    th1Var.h = 1;
                    obj = q30.M1(3000L, uh1Var, th1Var);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                String str2 = (String) obj;
                return Boolean.valueOf(xk1.g(str2 != null ? am1.D2(str2).toString() : null, "OK"));
            }
        }
        th1Var = new th1(this, kzVar);
        Object obj2 = th1Var.f;
        m00 m00Var2 = m00.c;
        i = th1Var.h;
        if (i != 0) {
        }
        String str22 = (String) obj2;
        return Boolean.valueOf(xk1.g(str22 != null ? am1.D2(str22).toString() : null, "OK"));
    }

    public void s(Runnable runnable) {
        q30.K0(q30.b(za0.b), null, new sh1(this, runnable, null), 3);
    }
}
