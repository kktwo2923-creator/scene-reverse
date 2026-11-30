package a;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityModuleDetail;
import com.omarea.vtools.activities.ActivityModules;
import java.net.URLDecoder;

/* loaded from: classes.dex */
public final /* synthetic */ class aj implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ wb1 e;
    public final /* synthetic */ Object f;

    public /* synthetic */ aj(hk hkVar, Button button, int i) {
        this.c = 1;
        this.e = hkVar;
        this.f = button;
        this.d = i;
    }

    public /* synthetic */ aj(wb1 wb1Var, int i, vc1 vc1Var, int i2) {
        this.c = i2;
        this.e = wb1Var;
        this.d = i;
        this.f = vc1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x011f A[Catch: Exception -> 0x017d, TRY_ENTER, TryCatch #0 {Exception -> 0x017d, blocks: (B:45:0x00b8, B:47:0x00c2, B:50:0x00c9, B:51:0x00dc, B:53:0x00e2, B:56:0x00f0, B:59:0x011f, B:60:0x014a, B:62:0x0150, B:64:0x0164, B:66:0x0138, B:67:0x00f7, B:69:0x0101, B:70:0x0106), top: B:44:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0150 A[Catch: Exception -> 0x017d, TryCatch #0 {Exception -> 0x017d, blocks: (B:45:0x00b8, B:47:0x00c2, B:50:0x00c9, B:51:0x00dc, B:53:0x00e2, B:56:0x00f0, B:59:0x011f, B:60:0x014a, B:62:0x0150, B:64:0x0164, B:66:0x0138, B:67:0x00f7, B:69:0x0101, B:70:0x0106), top: B:44:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0164 A[Catch: Exception -> 0x017d, TRY_LEAVE, TryCatch #0 {Exception -> 0x017d, blocks: (B:45:0x00b8, B:47:0x00c2, B:50:0x00c9, B:51:0x00dc, B:53:0x00e2, B:56:0x00f0, B:59:0x011f, B:60:0x014a, B:62:0x0150, B:64:0x0164, B:66:0x0138, B:67:0x00f7, B:69:0x0101, B:70:0x0106), top: B:44:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0138 A[Catch: Exception -> 0x017d, TryCatch #0 {Exception -> 0x017d, blocks: (B:45:0x00b8, B:47:0x00c2, B:50:0x00c9, B:51:0x00dc, B:53:0x00e2, B:56:0x00f0, B:59:0x011f, B:60:0x014a, B:62:0x0150, B:64:0x0164, B:66:0x0138, B:67:0x00f7, B:69:0x0101, B:70:0x0106), top: B:44:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0101 A[Catch: Exception -> 0x017d, TryCatch #0 {Exception -> 0x017d, blocks: (B:45:0x00b8, B:47:0x00c2, B:50:0x00c9, B:51:0x00dc, B:53:0x00e2, B:56:0x00f0, B:59:0x011f, B:60:0x014a, B:62:0x0150, B:64:0x0164, B:66:0x0138, B:67:0x00f7, B:69:0x0101, B:70:0x0106), top: B:44:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0106 A[Catch: Exception -> 0x017d, TRY_LEAVE, TryCatch #0 {Exception -> 0x017d, blocks: (B:45:0x00b8, B:47:0x00c2, B:50:0x00c9, B:51:0x00dc, B:53:0x00e2, B:56:0x00f0, B:59:0x011f, B:60:0x014a, B:62:0x0150, B:64:0x0164, B:66:0x0138, B:67:0x00f7, B:69:0x0101, B:70:0x0106), top: B:44:0x00b8 }] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        String str;
        boolean z;
        String str2;
        String str3;
        int i = this.c;
        int i2 = this.d;
        Object obj = this.f;
        wb1 wb1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fj fjVar = (fj) wb1Var;
                dj djVar = (dj) obj;
                xk1.A(fjVar, "this$0");
                xk1.A(djVar, "$holder");
                fjVar.q(i2, false);
                ImageButton imageButton = djVar.A;
                if (imageButton != null && imageButton.getVisibility() == 0) {
                    ImageButton imageButton2 = djVar.z;
                    if (imageButton2 != null) {
                        imageButton2.setVisibility(0);
                    }
                    ImageButton imageButton3 = djVar.A;
                    if (imageButton3 != null) {
                        imageButton3.setVisibility(8);
                        break;
                    }
                } else {
                    cj cjVar = fjVar.o;
                    if (cjVar != null) {
                        ((m60) cjVar).a(i2);
                        break;
                    }
                }
                break;
            case 1:
                hk hkVar = (hk) wb1Var;
                xk1.A(hkVar, "this$0");
                xk1.A((Button) obj, "$this_run");
                fk fkVar = hkVar.k;
                if (fkVar != null) {
                    ActivityModules activityModules = (ActivityModules) fkVar;
                    wb1 adapter = activityModules.p().getAdapter();
                    xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.AdapterModules");
                    Object obj2 = ((hk) adapter).i.get(i2);
                    xk1.z(obj2, "result[position]");
                    c41 c41Var = (c41) obj2;
                    if (xk1.g(c41Var.getSource(), "share") || (c41Var instanceof MagiskModuleUnofficial)) {
                        Intent intent = new Intent(activityModules, (Class<?>) ActivityModuleDetail.class);
                        intent.putExtra("id", c41Var.getDbId());
                        activityModules.startActivityForResult(intent, 0);
                        break;
                    } else {
                        try {
                            String id = c41Var.getId();
                            String versionName = c41Var.getVersionName();
                            if (versionName != null && versionName.length() != 0) {
                                str = "-" + c41Var.getVersionName();
                                z = c41Var instanceof MagiskModuleUnofficial;
                                if ((c41Var instanceof MagiskModuleUnofficial) && ((MagiskModuleUnofficial) c41Var).getDownloadUrl().length() != 0) {
                                    str2 = ((MagiskModuleUnofficial) c41Var).getDownloadUrl();
                                    if (z) {
                                        str3 = id + str + ".zip";
                                    } else {
                                        String substring = str2.substring(am1.n2(str2, "/", 6) + 1);
                                        xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                                        str3 = URLDecoder.decode(substring, "UTF-8");
                                    }
                                    if (!am1.e2(str2, ".zip", false)) {
                                        sn snVar = new sn(activityModules.getContext(), activityModules);
                                        xk1.z(str3, "fileName");
                                        snVar.p(str2, id, str3, !z);
                                        break;
                                    } else {
                                        Intent intent2 = new Intent();
                                        intent2.setAction("android.intent.action.VIEW");
                                        intent2.setData(Uri.parse(str2));
                                        activityModules.getContext().startActivity(intent2);
                                        break;
                                    }
                                }
                                if (c41Var.getZipUrl().length() <= 0) {
                                    str2 = c41Var.getZipUrl();
                                } else {
                                    str2 = "https://github.com/Magisk-Modules-Repo/" + c41Var.getId() + "/archive/refs/heads/master.zip";
                                }
                                if (z) {
                                }
                                if (!am1.e2(str2, ".zip", false)) {
                                }
                            }
                            str = "";
                            z = c41Var instanceof MagiskModuleUnofficial;
                            if (c41Var instanceof MagiskModuleUnofficial) {
                                str2 = ((MagiskModuleUnofficial) c41Var).getDownloadUrl();
                                if (z) {
                                }
                                if (!am1.e2(str2, ".zip", false)) {
                                }
                            }
                            if (c41Var.getZipUrl().length() <= 0) {
                            }
                            if (z) {
                            }
                            if (!am1.e2(str2, ".zip", false)) {
                            }
                        } catch (Exception unused) {
                            Toast.makeText(activityModules.getContext(), activityModules.getString(R.string.download_failed), 0).show();
                            return;
                        }
                    }
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                mk mkVar = (mk) wb1Var;
                kk kkVar = (kk) obj;
                xk1.A(mkVar, "this$0");
                xk1.A(kkVar, "$holder");
                mkVar.q(i2, false);
                ImageButton imageButton4 = kkVar.B;
                if (imageButton4 != null && imageButton4.getVisibility() == 0) {
                    ImageButton imageButton5 = kkVar.A;
                    if (imageButton5 != null) {
                        imageButton5.setVisibility(0);
                    }
                    ImageButton imageButton6 = kkVar.B;
                    if (imageButton6 != null) {
                        imageButton6.setVisibility(8);
                        break;
                    }
                } else {
                    jk jkVar = mkVar.o;
                    if (jkVar != null) {
                        ((k60) jkVar).a(i2);
                        break;
                    }
                }
                break;
            default:
                gl glVar = (gl) wb1Var;
                fl flVar = (fl) obj;
                xk1.A(glVar, "this$0");
                xk1.A(flVar, "$holder");
                glVar.p(i2, false);
                ImageButton imageButton7 = flVar.F;
                if (imageButton7 != null && imageButton7.getVisibility() == 0) {
                    ImageButton imageButton8 = flVar.D;
                    if (imageButton8 != null) {
                        imageButton8.setVisibility(0);
                    }
                    ImageButton imageButton9 = flVar.F;
                    if (imageButton9 != null) {
                        imageButton9.setVisibility(8);
                        break;
                    }
                } else {
                    el elVar = glVar.o;
                    if (elVar != null) {
                        elVar.a(i2);
                        break;
                    }
                }
                break;
        }
    }
}
