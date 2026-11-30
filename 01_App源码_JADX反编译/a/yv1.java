package a;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.webkit.DownloadListener;
import android.widget.Toast;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class yv1 implements DownloadListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f753a;
    public final /* synthetic */ ql b;

    public yv1(ql qlVar, Activity activity) {
        this.b = qlVar;
        this.f753a = activity;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        ql qlVar = this.b;
        if (((Context) qlVar.e).checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
            this.f753a.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 2);
            Toast.makeText((Context) qlVar.e, R.string.kr_write_external_storage, 1).show();
            return;
        }
        int i = w80.f674a;
        AlertDialog.Builder negativeButton = new AlertDialog.Builder((Context) qlVar.e).setTitle(R.string.kr_download_confirm).setMessage(str + "\n\n" + str4 + "\n" + j + "Bytes").setPositiveButton(R.string.btn_confirm, new ho(this, str, str3, str4)).setNegativeButton(R.string.btn_cancel, new xv1());
        xk1.A(negativeButton, "builder");
        AlertDialog create = negativeButton.create();
        nv1.b(create);
        xk1.z(create, "dialog");
        new u80(create).b(false);
    }
}
