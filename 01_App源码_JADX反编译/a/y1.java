package a;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.KrScriptActionHandler;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActionPageOnline;
import com.omarea.vtools.activities.ActivityAddinOnline;
import com.omarea.vtools.activities.ActivityImg;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class y1 implements i71, w60, hu, x80 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y1(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // a.x80
    public void a(ArrayList arrayList, boolean[] zArr) {
        String str;
        int i = this.c;
        int i2 = 1;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                String str2 = ((mj1) ww.w2(arrayList)).c;
                xk1.x(str2);
                ((wr0) obj).i(str2);
                break;
            case 1:
                if (!arrayList.isEmpty()) {
                    ((r6) obj).a(((mj1) ww.w2(arrayList)).c);
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                if (((zArr.length == 0 ? 1 : 0) ^ 1) != 0) {
                    ((q6) obj).a(zArr);
                    break;
                }
                break;
            case 3:
                if (arrayList.size() > 0) {
                    mj1 mj1Var = (mj1) ww.w2(arrayList);
                    ActivityImg activityImg = (ActivityImg) obj;
                    ex0[] ex0VarArr = ActivityImg.l;
                    activityImg.getClass();
                    String str3 = ir.f256a + "/" + ((Object) mj1Var.f378a) + ".img";
                    int i3 = w80.f674a;
                    String string = activityImg.getString(R.string.img_export_confirm);
                    xk1.z(string, "getString(R.string.img_export_confirm)");
                    String string2 = activityImg.getString(R.string.img_export_warn);
                    xk1.z(string2, "getString(R.string.img_export_warn)");
                    nv1.j(activityImg, string, dl1.m(new Object[]{mj1Var.f378a, str3}, 2, string2, "format(format, *args)"), new db(activityImg, mj1Var, str3), null);
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                mj1 mj1Var2 = (mj1) ww.y2(arrayList);
                if (mj1Var2 != null) {
                    e50 e50Var = (e50) obj;
                    String str4 = mj1Var2.c;
                    if (str4 != null) {
                        LinkedHashMap linkedHashMap = ta1.e;
                        e50Var.getClass();
                        e50Var.a();
                        Activity activity = e50Var.f579a;
                        View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_loading, (ViewGroup) null);
                        View findViewById = inflate.findViewById(R.id.dialog_text);
                        xk1.z(findViewById, "dialog.findViewById(R.id.dialog_text)");
                        ((TextView) findViewById).setText(activity.getString(R.string.execute_wait));
                        int i4 = w80.f674a;
                        e50Var.c = nv1.m(activity, inflate, false);
                        sn snVar = new sn(new tl(e50Var.c));
                        Object obj2 = snVar.e;
                        if (((Process) obj2) == null) {
                            try {
                                if (((Process) obj2) == null) {
                                    snVar.e = q30.h0(q30.m0(false));
                                }
                                new Thread(new tq(snVar, r2)).start();
                                new Thread(new tq(snVar, i2)).start();
                                Object obj3 = snVar.d;
                                ((Handler) obj3).sendMessage(((Handler) obj3).obtainMessage(0, Boolean.TRUE));
                            } catch (Exception unused) {
                                Handler handler = (Handler) snVar.d;
                                handler.sendMessage(handler.obtainMessage(0, Boolean.FALSE));
                            }
                        }
                        Process process = (Process) snVar.e;
                        if (process == null) {
                            Handler handler2 = (Handler) snVar.d;
                            handler2.handleMessage(handler2.obtainMessage(-1));
                        } else {
                            OutputStream outputStream = process.getOutputStream();
                            Charset forName = Charset.forName("UTF-8");
                            xk1.z(forName, "forName(\"UTF-8\")");
                            byte[] bytes = "\n\n".getBytes(forName);
                            xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
                            outputStream.write(bytes);
                            Charset forName2 = Charset.forName("UTF-8");
                            xk1.z(forName2, "forName(\"UTF-8\")");
                            byte[] bytes2 = str4.getBytes(forName2);
                            xk1.z(bytes2, "this as java.lang.String).getBytes(charset)");
                            outputStream.write(bytes2);
                            Charset forName3 = Charset.forName("UTF-8");
                            xk1.z(forName3, "forName(\"UTF-8\")");
                            byte[] bytes3 = "\n\n".getBytes(forName3);
                            xk1.z(bytes3, "this as java.lang.String).getBytes(charset)");
                            outputStream.write(bytes3);
                            outputStream.flush();
                        }
                        snVar.J();
                        break;
                    }
                }
                break;
            default:
                String str5 = ((mj1) ww.w2(arrayList)).c;
                xk1.x(str5);
                String str6 = u01.E;
                try {
                    FileInputStream fileInputStream = new FileInputStream(new File("/vendor/etc/thermal/".concat(str5)));
                    int available = fileInputStream.available();
                    byte[] bArr = new byte[available];
                    fileInputStream.read(bArr);
                    byte[] bArr2 = new byte[available];
                    int i5 = 0;
                    for (int i6 = 0; i6 < available; i6++) {
                        byte b = bArr[i6];
                        int i7 = b & 255;
                        if (i7 > 31 && i7 <= 122) {
                            b = (byte) ((((i7 + 59) - (i5 % 10)) % 91) + 32);
                        }
                        bArr2[i6] = b;
                        i5 = bArr[i6] == 10 ? 0 : i5 + 1;
                    }
                    str = new String(bArr2);
                } catch (Exception unused2) {
                    str = null;
                }
                if (str != null && str.length() != 0) {
                    int i8 = w80.f674a;
                    d80 d80Var = (d80) obj;
                    nv1.j(d80Var.f100a, "确定切换到该配置？", str, new zb(str5, 13, d80Var), null);
                    break;
                } else {
                    fq fqVar = Scene.e;
                    nv1.Y("温控配置解析失败", 0);
                    break;
                }
                break;
        }
    }

    public void b() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                break;
            default:
                zq0 zq0Var = (zq0) this.d;
                zq0Var.u0.p();
                xm0 d = zq0Var.d();
                if (d != null) {
                    d.finish();
                    break;
                }
                break;
        }
    }

    public boolean c(j71 j71Var) {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                KrScriptActionHandler krScriptActionHandler = ((c2) obj).Y;
                if (krScriptActionHandler != null) {
                    break;
                }
                break;
            case 1:
                ActionPageOnline actionPageOnline = (ActionPageOnline) obj;
                ex0[] ex0VarArr = ActionPageOnline.p;
                if (actionPageOnline.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                    actionPageOnline.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 2);
                    Toast.makeText(actionPageOnline, actionPageOnline.getString(R.string.kr_write_external_storage), 1).show();
                } else {
                    try {
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("*/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        actionPageOnline.startActivityForResult(intent, actionPageOnline.n);
                        actionPageOnline.m = j71Var;
                        break;
                    } catch (Exception unused) {
                    }
                }
                break;
            default:
                ActivityAddinOnline activityAddinOnline = (ActivityAddinOnline) obj;
                ex0[] ex0VarArr2 = ActivityAddinOnline.g;
                if (activityAddinOnline.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                    activityAddinOnline.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 2);
                    Toast.makeText(activityAddinOnline, activityAddinOnline.getString(R.string.kr_write_external_storage), 1).show();
                } else {
                    try {
                        Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                        intent2.setType("*/*");
                        intent2.addCategory("android.intent.category.OPENABLE");
                        activityAddinOnline.startActivityForResult(intent2, activityAddinOnline.f);
                        activityAddinOnline.e = j71Var;
                        break;
                    } catch (Exception unused2) {
                    }
                }
                break;
        }
        return true;
    }

    @Override // a.hu
    public void d() {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case 1:
                tm0 tm0Var = (tm0) obj;
                rm0 rm0Var = tm0Var.K;
                if ((rm0Var == null ? null : rm0Var.f513a) != null) {
                    View view = rm0Var == null ? null : rm0Var.f513a;
                    tm0Var.c().f513a = null;
                    view.clearAnimation();
                }
                tm0Var.c().b = null;
                break;
            default:
                ((kl1) obj).a();
                break;
        }
    }
}
