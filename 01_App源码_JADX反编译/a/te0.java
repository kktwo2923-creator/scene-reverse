package a;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import java.io.File;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class te0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ View h;
    public final /* synthetic */ String i;
    public final /* synthetic */ hm1 j;
    public final /* synthetic */ Drawable k;
    public final /* synthetic */ v80 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te0(View view, String str, hm1 hm1Var, Drawable drawable, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.h = view;
        this.i = str;
        this.j = hm1Var;
        this.k = drawable;
        this.l = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new te0(this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            if (q30.I(500L, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        View view = this.h;
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        xk1.z(createBitmap, "createBitmap(view.width,… Bitmap.Config.ARGB_8888)");
        view.draw(new Canvas(createBitmap));
        ContentValues contentValues = new ContentValues();
        String str = this.i;
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "image/jpg");
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        hm1 hm1Var = this.j;
        ContentResolver contentResolver = ((Context) hm1Var.d).getContentResolver();
        Uri insert = contentResolver.insert(uri, contentValues);
        xk1.x(insert);
        OutputStream openOutputStream = contentResolver.openOutputStream(insert);
        xk1.x(openOutputStream);
        createBitmap.compress(Bitmap.CompressFormat.JPEG, 65, openOutputStream);
        try {
            MediaScannerConnection.scanFile((Context) hm1Var.d, new String[]{new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), str).getAbsolutePath()}, new String[]{"image/jpg"}, null);
        } catch (Throwable th) {
            xk1.R(th);
        }
        bt.m = false;
        View view2 = this.h;
        view2.post(new w1(view2, this.k, this.l, this.j, 2));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((te0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
