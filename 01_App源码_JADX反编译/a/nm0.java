package a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import com.omarea.ui.fps.FpsDataView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class nm0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ FpsDataView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm0(FpsDataView fpsDataView, kz kzVar) {
        super(2, kzVar);
        this.h = fpsDataView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new nm0(this.h, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0b18 A[LOOP:6: B:127:0x0a88->B:140:0x0b18, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0b2d A[EDGE_INSN: B:141:0x0b2d->B:142:0x0b2d BREAK  A[LOOP:6: B:127:0x0a88->B:140:0x0b18], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03c2 A[LOOP:10: B:203:0x0362->B:205:0x03c2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03d8 A[EDGE_INSN: B:206:0x03d8->B:207:0x03d8 BREAK  A[LOOP:10: B:203:0x0362->B:205:0x03c2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x050e A[LOOP:13: B:230:0x0508->B:232:0x050e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0bab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0bb6  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x068a A[LOOP:0: B:38:0x0651->B:44:0x068a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x068f A[EDGE_INSN: B:45:0x068f->B:46:0x068f BREAK  A[LOOP:0: B:38:0x0651->B:44:0x068a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x086e A[LOOP:3: B:77:0x07f6->B:86:0x086e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x087c A[EDGE_INSN: B:87:0x087c->B:88:0x087c BREAK  A[LOOP:3: B:77:0x07f6->B:86:0x086e], SYNTHETIC] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        String str;
        ArrayList arrayList;
        int size;
        float f;
        float f2;
        int i;
        String str2;
        Iterator it;
        m00 m00Var;
        char c;
        ArrayList h;
        double width;
        ArrayList arrayList2;
        Canvas canvas;
        float f3;
        ArrayList arrayList3;
        double d;
        int i2;
        int i3;
        Paint paint;
        ArrayList arrayList4;
        DashPathEffect dashPathEffect;
        double d2;
        float f4;
        Canvas canvas2;
        String str3;
        Paint paint2;
        Canvas canvas3;
        float f5;
        Iterator it2;
        int size2;
        int i4;
        Canvas canvas4;
        Float H2;
        Paint paint3;
        float f6;
        String str4;
        int i5;
        ArrayList arrayList5;
        float f7;
        int i6;
        float f8;
        int i7;
        int i8;
        Object L1;
        m00 m00Var2;
        int i9;
        float f9;
        float f10;
        int i10;
        ArrayList arrayList6;
        float f11;
        int i11;
        int i12;
        ArrayList h2;
        Canvas canvas5;
        m00 m00Var3 = m00.c;
        int i13 = this.g;
        if (i13 == 0) {
            xk1.B1(obj);
            FpsDataView fpsDataView = this.h;
            fpsDataView.q = Bitmap.createBitmap(fpsDataView.getWidth(), fpsDataView.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = fpsDataView.q;
            xk1.x(bitmap);
            Canvas canvas6 = new Canvas(bitmap);
            h81 h81Var = fpsDataView.c;
            if (h81Var == null) {
                xk1.C1("storage");
                throw null;
            }
            ArrayList D = h81Var.D(fpsDataView.h);
            fpsDataView.k = D;
            int size3 = D.size();
            DashPathEffect dashPathEffect2 = fpsDataView.f;
            Paint paint4 = fpsDataView.e;
            if (size3 < 1) {
                m00Var = m00Var3;
                canvas3 = canvas6;
                dashPathEffect = dashPathEffect2;
                str3 = "database.rawQuery(\n     … sessionId)\n            )";
                str = "storage";
                size2 = 5;
                paint2 = paint4;
            } else {
                h81 h81Var2 = fpsDataView.c;
                if (h81Var2 == null) {
                    xk1.C1("storage");
                    throw null;
                }
                str = "storage";
                long j = fpsDataView.h;
                ArrayList arrayList7 = new ArrayList();
                try {
                    SQLiteDatabase g = h81Var2.g();
                    StringBuilder sb = new StringBuilder();
                    sb.append(j);
                    Cursor rawQuery = g.rawQuery("select discard from fps_record where session = ?", new String[]{sb.toString()});
                    xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
                    while (rawQuery.moveToNext()) {
                        arrayList7.add(Integer.valueOf(rawQuery.getInt(0)));
                    }
                    rawQuery.close();
                } catch (Exception unused) {
                }
                fpsDataView.l = arrayList7;
                if (!arrayList7.isEmpty()) {
                    Iterator it3 = arrayList7.iterator();
                    while (it3.hasNext()) {
                        if (((Number) it3.next()).intValue() > 0) {
                            arrayList = new ArrayList(sq.Y1(D, 10));
                            Iterator it4 = D.iterator();
                            int i14 = 0;
                            while (it4.hasNext()) {
                                Object next = it4.next();
                                int i15 = i14 + 1;
                                if (i14 < 0) {
                                    xk1.A1();
                                    throw null;
                                }
                                arrayList.add(Float.valueOf(((Number) next).floatValue() + (((Integer) ww.z2(arrayList7, i14)) != null ? r12.intValue() : 0)));
                                i14 = i15;
                            }
                            paint4.reset();
                            size = D.size();
                            if (size < 1800) {
                                f2 = 1.0f;
                                f = 2.0f;
                            } else if (size >= 900) {
                                f2 = 1.0f;
                                f = 4.0f;
                            } else {
                                f = 8.0f;
                                f2 = 1.0f;
                            }
                            float W = xk1.W(fpsDataView, f2);
                            float f12 = W * 18.0f;
                            float f13 = W * 4.0f;
                            i = size - 1;
                            if (i >= 1) {
                                str2 = "database.rawQuery(\n     … sessionId)\n            )";
                                i = 1;
                            } else {
                                str2 = "database.rawQuery(\n     … sessionId)\n            )";
                            }
                            double d3 = i / 60.0d;
                            it = D.iterator();
                            if (it.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            DashPathEffect dashPathEffect3 = dashPathEffect2;
                            float floatValue = ((Number) it.next()).floatValue();
                            while (it.hasNext()) {
                                floatValue = Math.max(floatValue, ((Number) it.next()).floatValue());
                                it = it;
                            }
                            float max = Math.max(floatValue, (arrayList == null || (H2 = ww.H2(arrayList)) == null) ? 0.0f : H2.floatValue());
                            m00Var = m00Var3;
                            String str5 = str2;
                            int i16 = ((int) max) + (max % ((float) 1) > 0.1f ? 1 : 0);
                            int i17 = 187;
                            if (i16 > 187) {
                                i17 = i16;
                            } else if (i16 <= 167) {
                                i17 = i16 > 146 ? 167 : i16 > 122 ? 146 : i16 > 92 ? 122 : i16 > 62 ? 92 : 62;
                            }
                            if (i16 > 167) {
                                h = xk1.h(0, 30, 60, 90, 120, 144, 165, 185);
                            } else if (i16 > 146) {
                                h = xk1.h(0, 30, 60, 90, 120, 144, 165);
                            } else if (i16 > 122) {
                                h = xk1.h(0, 30, 60, 90, 120, 144);
                            } else if (i16 > 92) {
                                h = xk1.h(0, 30, 60, 90, 120);
                                c = 4;
                                float f14 = f;
                                width = (((fpsDataView.getWidth() - f12) - f12) * 1.0d) / d3;
                                arrayList2 = arrayList;
                                canvas = canvas6;
                                float height = (float) ((((fpsDataView.getHeight() - f12) - f13) * 1.0d) / i17);
                                float height2 = fpsDataView.getHeight() - f12;
                                f3 = W * 8.5f;
                                paint4.setTextSize(f3);
                                paint4.setTextAlign(Paint.Align.CENTER);
                                arrayList3 = h;
                                d = d3 / 5;
                                paint4.setStrokeWidth(1.0f);
                                paint4.setStyle(Paint.Style.FILL);
                                i2 = 0;
                                while (true) {
                                    double d4 = i2 * d;
                                    i3 = i2;
                                    float f15 = ((int) (d4 * width)) + f12;
                                    paint4.setColor(Color.parseColor("#888888"));
                                    fpsDataView.d.getClass();
                                    Canvas canvas7 = canvas;
                                    canvas7.drawText(mz.q(d4), f15, (fpsDataView.getHeight() - f12) + f3 + (r14 * 2), paint4);
                                    paint4.setColor(Color.parseColor("#40888888"));
                                    paint = paint4;
                                    arrayList4 = arrayList3;
                                    dashPathEffect = dashPathEffect3;
                                    d2 = width;
                                    f4 = 2.0f;
                                    canvas2 = canvas7;
                                    str3 = str5;
                                    canvas7.drawLine(f15, f13, f15, fpsDataView.getHeight() - f12, paint);
                                    if (i3 != 5) {
                                        break;
                                    }
                                    i2 = i3 + 1;
                                    dashPathEffect3 = dashPathEffect;
                                    paint4 = paint;
                                    width = d2;
                                    canvas = canvas2;
                                    str5 = str3;
                                    c = 4;
                                    arrayList3 = arrayList4;
                                }
                                paint2 = paint;
                                paint2.setStrokeWidth(2.0f);
                                paint2.setPathEffect(dashPathEffect);
                                paint2.setTextAlign(Paint.Align.RIGHT);
                                if (i17 < 0) {
                                    int i18 = 0;
                                    while (true) {
                                        paint2.setColor(Color.parseColor("#888888"));
                                        if (arrayList4.contains(Integer.valueOf(i18))) {
                                            if (i18 > 0) {
                                                canvas4 = canvas2;
                                                canvas4.drawText(String.valueOf(i18), f12 - (r14 * 4), (f3 / 2.2f) + f13 + ((int) ((i17 - i18) * height)), paint2);
                                            } else {
                                                canvas4 = canvas2;
                                            }
                                            paint2.setStrokeWidth(i18 == 0 ? 4.0f : f4);
                                            if (i18 == 0) {
                                                paint2.setColor(Color.parseColor("#888888"));
                                            } else {
                                                paint2.setColor(Color.parseColor("#aa888888"));
                                            }
                                            float f16 = f13 + ((int) ((i17 - i18) * height));
                                            canvas3 = canvas4;
                                            i4 = i18;
                                            canvas4.drawLine(f12, f16, fpsDataView.getWidth() - f12, f16, paint2);
                                        } else {
                                            i4 = i18;
                                            canvas3 = canvas2;
                                        }
                                        if (i4 == i17) {
                                            break;
                                        }
                                        i18 = i4 + 1;
                                        canvas2 = canvas3;
                                        f4 = 2.0f;
                                    }
                                } else {
                                    canvas3 = canvas2;
                                }
                                if (arrayList2 == null) {
                                    paint2.reset();
                                    paint2.setAntiAlias(true);
                                    f5 = f14;
                                    paint2.setStrokeWidth(f5);
                                    paint2.setStyle(Paint.Style.FILL);
                                    paint2.setPathEffect(null);
                                    paint2.setColor(Color.parseColor("#40808080"));
                                    float floatValue2 = height2 - (((Number) ww.w2(arrayList2)).floatValue() * height);
                                    Iterator it5 = arrayList2.iterator();
                                    float f17 = floatValue2;
                                    float f18 = f12;
                                    int i19 = 0;
                                    while (it5.hasNext()) {
                                        float f19 = ((float) ((i19 / 60.0f) * d2)) + f12;
                                        float floatValue3 = height2 - (((Number) it5.next()).floatValue() * height);
                                        canvas3.drawLine(f18, f17, f19, floatValue3, paint2);
                                        i19++;
                                        f18 = f19;
                                        f17 = floatValue3;
                                    }
                                } else {
                                    f5 = f14;
                                }
                                paint2.reset();
                                paint2.setColor(fpsDataView.getColorAccent());
                                ((Number) ww.D2(D)).floatValue();
                                float floatValue4 = ((Number) ww.w2(D)).floatValue();
                                D.size();
                                paint2.setAntiAlias(true);
                                paint2.setStrokeWidth(f5);
                                paint2.setStyle(Paint.Style.FILL);
                                paint2.setPathEffect(null);
                                paint2.setColor(Color.parseColor("#80808080"));
                                it2 = D.iterator();
                                float f20 = height2 - (floatValue4 * height);
                                float f21 = f12;
                                int i20 = 0;
                                while (it2.hasNext()) {
                                    float f22 = ((float) ((i20 / 60.0f) * d2)) + f12;
                                    float floatValue5 = height2 - (((Float) it2.next()).floatValue() * height);
                                    canvas3.drawLine(f21, f20, f22, floatValue5, paint2);
                                    i20++;
                                    f21 = f22;
                                    f20 = floatValue5;
                                }
                                size2 = arrayList4.size();
                            } else if (i16 > 62) {
                                h = xk1.h(0, 30, 60, 90);
                                c = 4;
                                float f142 = f;
                                width = (((fpsDataView.getWidth() - f12) - f12) * 1.0d) / d3;
                                arrayList2 = arrayList;
                                canvas = canvas6;
                                float height3 = (float) ((((fpsDataView.getHeight() - f12) - f13) * 1.0d) / i17);
                                float height22 = fpsDataView.getHeight() - f12;
                                f3 = W * 8.5f;
                                paint4.setTextSize(f3);
                                paint4.setTextAlign(Paint.Align.CENTER);
                                arrayList3 = h;
                                d = d3 / 5;
                                paint4.setStrokeWidth(1.0f);
                                paint4.setStyle(Paint.Style.FILL);
                                i2 = 0;
                                while (true) {
                                    double d42 = i2 * d;
                                    i3 = i2;
                                    float f152 = ((int) (d42 * width)) + f12;
                                    paint4.setColor(Color.parseColor("#888888"));
                                    fpsDataView.d.getClass();
                                    Canvas canvas72 = canvas;
                                    canvas72.drawText(mz.q(d42), f152, (fpsDataView.getHeight() - f12) + f3 + (r14 * 2), paint4);
                                    paint4.setColor(Color.parseColor("#40888888"));
                                    paint = paint4;
                                    arrayList4 = arrayList3;
                                    dashPathEffect = dashPathEffect3;
                                    d2 = width;
                                    f4 = 2.0f;
                                    canvas2 = canvas72;
                                    str3 = str5;
                                    canvas72.drawLine(f152, f13, f152, fpsDataView.getHeight() - f12, paint);
                                    if (i3 != 5) {
                                    }
                                    i2 = i3 + 1;
                                    dashPathEffect3 = dashPathEffect;
                                    paint4 = paint;
                                    width = d2;
                                    canvas = canvas2;
                                    str5 = str3;
                                    c = 4;
                                    arrayList3 = arrayList4;
                                }
                                paint2 = paint;
                                paint2.setStrokeWidth(2.0f);
                                paint2.setPathEffect(dashPathEffect);
                                paint2.setTextAlign(Paint.Align.RIGHT);
                                if (i17 < 0) {
                                }
                                if (arrayList2 == null) {
                                }
                                paint2.reset();
                                paint2.setColor(fpsDataView.getColorAccent());
                                ((Number) ww.D2(D)).floatValue();
                                float floatValue42 = ((Number) ww.w2(D)).floatValue();
                                D.size();
                                paint2.setAntiAlias(true);
                                paint2.setStrokeWidth(f5);
                                paint2.setStyle(Paint.Style.FILL);
                                paint2.setPathEffect(null);
                                paint2.setColor(Color.parseColor("#80808080"));
                                it2 = D.iterator();
                                float f202 = height22 - (floatValue42 * height3);
                                float f212 = f12;
                                int i202 = 0;
                                while (it2.hasNext()) {
                                }
                                size2 = arrayList4.size();
                            } else {
                                c = 4;
                                h = xk1.h(0, 15, 30, 45, 60);
                                float f1422 = f;
                                width = (((fpsDataView.getWidth() - f12) - f12) * 1.0d) / d3;
                                arrayList2 = arrayList;
                                canvas = canvas6;
                                float height32 = (float) ((((fpsDataView.getHeight() - f12) - f13) * 1.0d) / i17);
                                float height222 = fpsDataView.getHeight() - f12;
                                f3 = W * 8.5f;
                                paint4.setTextSize(f3);
                                paint4.setTextAlign(Paint.Align.CENTER);
                                arrayList3 = h;
                                d = d3 / 5;
                                paint4.setStrokeWidth(1.0f);
                                paint4.setStyle(Paint.Style.FILL);
                                i2 = 0;
                                while (true) {
                                    double d422 = i2 * d;
                                    i3 = i2;
                                    float f1522 = ((int) (d422 * width)) + f12;
                                    paint4.setColor(Color.parseColor("#888888"));
                                    fpsDataView.d.getClass();
                                    Canvas canvas722 = canvas;
                                    canvas722.drawText(mz.q(d422), f1522, (fpsDataView.getHeight() - f12) + f3 + (r14 * 2), paint4);
                                    paint4.setColor(Color.parseColor("#40888888"));
                                    paint = paint4;
                                    arrayList4 = arrayList3;
                                    dashPathEffect = dashPathEffect3;
                                    d2 = width;
                                    f4 = 2.0f;
                                    canvas2 = canvas722;
                                    str3 = str5;
                                    canvas722.drawLine(f1522, f13, f1522, fpsDataView.getHeight() - f12, paint);
                                    if (i3 != 5) {
                                    }
                                    i2 = i3 + 1;
                                    dashPathEffect3 = dashPathEffect;
                                    paint4 = paint;
                                    width = d2;
                                    canvas = canvas2;
                                    str5 = str3;
                                    c = 4;
                                    arrayList3 = arrayList4;
                                }
                                paint2 = paint;
                                paint2.setStrokeWidth(2.0f);
                                paint2.setPathEffect(dashPathEffect);
                                paint2.setTextAlign(Paint.Align.RIGHT);
                                if (i17 < 0) {
                                }
                                if (arrayList2 == null) {
                                }
                                paint2.reset();
                                paint2.setColor(fpsDataView.getColorAccent());
                                ((Number) ww.D2(D)).floatValue();
                                float floatValue422 = ((Number) ww.w2(D)).floatValue();
                                D.size();
                                paint2.setAntiAlias(true);
                                paint2.setStrokeWidth(f5);
                                paint2.setStyle(Paint.Style.FILL);
                                paint2.setPathEffect(null);
                                paint2.setColor(Color.parseColor("#80808080"));
                                it2 = D.iterator();
                                float f2022 = height222 - (floatValue422 * height32);
                                float f2122 = f12;
                                int i2022 = 0;
                                while (it2.hasNext()) {
                                }
                                size2 = arrayList4.size();
                            }
                            c = 4;
                            float f14222 = f;
                            width = (((fpsDataView.getWidth() - f12) - f12) * 1.0d) / d3;
                            arrayList2 = arrayList;
                            canvas = canvas6;
                            float height322 = (float) ((((fpsDataView.getHeight() - f12) - f13) * 1.0d) / i17);
                            float height2222 = fpsDataView.getHeight() - f12;
                            f3 = W * 8.5f;
                            paint4.setTextSize(f3);
                            paint4.setTextAlign(Paint.Align.CENTER);
                            arrayList3 = h;
                            d = d3 / 5;
                            paint4.setStrokeWidth(1.0f);
                            paint4.setStyle(Paint.Style.FILL);
                            i2 = 0;
                            while (true) {
                                double d4222 = i2 * d;
                                i3 = i2;
                                float f15222 = ((int) (d4222 * width)) + f12;
                                paint4.setColor(Color.parseColor("#888888"));
                                fpsDataView.d.getClass();
                                Canvas canvas7222 = canvas;
                                canvas7222.drawText(mz.q(d4222), f15222, (fpsDataView.getHeight() - f12) + f3 + (r14 * 2), paint4);
                                paint4.setColor(Color.parseColor("#40888888"));
                                paint = paint4;
                                arrayList4 = arrayList3;
                                dashPathEffect = dashPathEffect3;
                                d2 = width;
                                f4 = 2.0f;
                                canvas2 = canvas7222;
                                str3 = str5;
                                canvas7222.drawLine(f15222, f13, f15222, fpsDataView.getHeight() - f12, paint);
                                if (i3 != 5) {
                                }
                                i2 = i3 + 1;
                                dashPathEffect3 = dashPathEffect;
                                paint4 = paint;
                                width = d2;
                                canvas = canvas2;
                                str5 = str3;
                                c = 4;
                                arrayList3 = arrayList4;
                            }
                            paint2 = paint;
                            paint2.setStrokeWidth(2.0f);
                            paint2.setPathEffect(dashPathEffect);
                            paint2.setTextAlign(Paint.Align.RIGHT);
                            if (i17 < 0) {
                            }
                            if (arrayList2 == null) {
                            }
                            paint2.reset();
                            paint2.setColor(fpsDataView.getColorAccent());
                            ((Number) ww.D2(D)).floatValue();
                            float floatValue4222 = ((Number) ww.w2(D)).floatValue();
                            D.size();
                            paint2.setAntiAlias(true);
                            paint2.setStrokeWidth(f5);
                            paint2.setStyle(Paint.Style.FILL);
                            paint2.setPathEffect(null);
                            paint2.setColor(Color.parseColor("#80808080"));
                            it2 = D.iterator();
                            float f20222 = height2222 - (floatValue4222 * height322);
                            float f21222 = f12;
                            int i20222 = 0;
                            while (it2.hasNext()) {
                            }
                            size2 = arrayList4.size();
                        }
                    }
                }
                arrayList = null;
                paint4.reset();
                size = D.size();
                if (size < 1800) {
                }
                float W2 = xk1.W(fpsDataView, f2);
                float f122 = W2 * 18.0f;
                float f132 = W2 * 4.0f;
                i = size - 1;
                if (i >= 1) {
                }
                double d32 = i / 60.0d;
                it = D.iterator();
                if (it.hasNext()) {
                }
            }
            int ordinal = fpsDataView.g.ordinal();
            String str6 = "#808080";
            if (ordinal != 0) {
                if (ordinal == 1) {
                    Canvas canvas8 = canvas3;
                    h81 h81Var3 = fpsDataView.c;
                    if (h81Var3 == null) {
                        xk1.C1(str);
                        throw null;
                    }
                    long j2 = fpsDataView.h;
                    ArrayList arrayList8 = new ArrayList();
                    try {
                        SQLiteDatabase g2 = h81Var3.g();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(j2);
                        Cursor rawQuery2 = g2.rawQuery("select cpu_load from fps_record where session = ?", new String[]{sb2.toString()});
                        xk1.z(rawQuery2, str3);
                        while (rawQuery2.moveToNext()) {
                            arrayList8.add(Double.valueOf(rawQuery2.getDouble(0)));
                        }
                        rawQuery2.close();
                    } catch (Exception unused2) {
                    }
                    h81 h81Var4 = fpsDataView.c;
                    if (h81Var4 == null) {
                        xk1.C1(str);
                        throw null;
                    }
                    ArrayList I = h81Var4.I(fpsDataView.h);
                    fpsDataView.o = arrayList8;
                    fpsDataView.p = I;
                    if (arrayList8.size() >= 1 && I.size() >= 1) {
                        paint2.reset();
                        paint2.setStrokeWidth(2.0f);
                        float W3 = xk1.W(fpsDataView, 1.0f);
                        float f23 = 18.0f * W3;
                        float f24 = W3 * 4.0f;
                        int size4 = arrayList8.size() - 1;
                        if (size4 < 1) {
                            size4 = 1;
                        }
                        int width2 = fpsDataView.getWidth();
                        double width3 = (((fpsDataView.getWidth() - f23) - f23) * 1.0d) / (size4 / 60.0d);
                        float height4 = (float) ((((fpsDataView.getHeight() - f23) - f24) * 1.0d) / 100);
                        float height5 = fpsDataView.getHeight() - f23;
                        float f25 = W3 * 8.5f;
                        paint2.setTextSize(f25);
                        paint2.setStrokeWidth(2.0f);
                        paint2.setPathEffect(dashPathEffect);
                        paint2.setTextAlign(Paint.Align.LEFT);
                        ArrayList h3 = xk1.h(25, 50, 75, 90, 100);
                        paint2.setColor(Color.parseColor("#4087d3ff"));
                        int i21 = 0;
                        while (true) {
                            if (h3.contains(Integer.valueOf(i21))) {
                                paint2.setColor(Color.parseColor("#808080"));
                                if (i21 > 0) {
                                    float f26 = height5;
                                    float f27 = f24 + ((int) ((100 - i21) * height4));
                                    canvas8.drawText(String.valueOf(i21), (width2 - f23) + 8, (f25 / 2.2f) + f27, paint2);
                                    i11 = 100;
                                    if (i21 != 100) {
                                        paint2.setStrokeWidth(2.0f);
                                        paint2.setColor(Color.parseColor("#4087d3ff"));
                                        i9 = i21;
                                        f9 = f25;
                                        f10 = f26;
                                        arrayList6 = h3;
                                        f11 = height4;
                                        i10 = width2;
                                        canvas8.drawLine(f23, f27, fpsDataView.getWidth() - f23, f27, paint2);
                                        i11 = 100;
                                        if (i9 == i11) {
                                            break;
                                        }
                                        i21 = i9 + 1;
                                        height5 = f10;
                                        height4 = f11;
                                        width2 = i10;
                                        h3 = arrayList6;
                                        f25 = f9;
                                    } else {
                                        i9 = i21;
                                        f9 = f25;
                                        i10 = width2;
                                        f10 = f26;
                                        arrayList6 = h3;
                                        f11 = height4;
                                        if (i9 == i11) {
                                        }
                                    }
                                }
                            }
                            i9 = i21;
                            f9 = f25;
                            f10 = height5;
                            i10 = width2;
                            arrayList6 = h3;
                            f11 = height4;
                            i11 = 100;
                            if (i9 == i11) {
                            }
                        }
                        paint2.reset();
                        paint2.setColor(fpsDataView.getColorAccent());
                        ((Number) ww.D2(arrayList8)).doubleValue();
                        double doubleValue = ((Number) ww.w2(arrayList8)).doubleValue();
                        arrayList8.size();
                        double d5 = f10;
                        double d6 = f11;
                        double d7 = d5 - (doubleValue * d6);
                        paint2.setAntiAlias(true);
                        paint2.setStrokeWidth(4.0f);
                        paint2.setStyle(Paint.Style.FILL);
                        paint2.setPathEffect(null);
                        paint2.setColor(Color.parseColor("#80fc6bc5"));
                        Iterator it6 = arrayList8.iterator();
                        float f28 = f23;
                        int i22 = 0;
                        while (it6.hasNext()) {
                            Double d8 = (Double) it6.next();
                            Iterator it7 = it6;
                            float f29 = f10;
                            float f30 = ((float) ((i22 / 60.0f) * width3)) + f23;
                            double doubleValue2 = d5 - (d8.doubleValue() * d6);
                            canvas8.drawLine(f28, (float) d7, f30, (float) doubleValue2, paint2);
                            i22++;
                            f28 = f30;
                            d7 = doubleValue2;
                            it6 = it7;
                            f10 = f29;
                            f11 = f11;
                            d6 = d6;
                            d5 = d5;
                        }
                        float f31 = f10;
                        float f32 = f11;
                        ((Number) ww.D2(I)).floatValue();
                        float floatValue6 = ((Number) ww.w2(I)).floatValue();
                        I.size();
                        paint2.setAntiAlias(true);
                        paint2.setStrokeWidth(4.0f);
                        paint2.setStyle(Paint.Style.FILL);
                        paint2.setPathEffect(null);
                        paint2.setColor(Color.parseColor("#8087d3ff"));
                        Iterator it8 = I.iterator();
                        float f33 = f31 - (floatValue6 * f32);
                        float f34 = f23;
                        int i23 = 0;
                        while (it8.hasNext()) {
                            float f35 = ((float) ((i23 / 60.0f) * width3)) + f23;
                            float floatValue7 = f31 - (((Float) it8.next()).floatValue() * f32);
                            canvas8.drawLine(f34, f33, f35, floatValue7, paint2);
                            i23++;
                            f33 = floatValue7;
                            f34 = f35;
                        }
                    }
                } else if (ordinal != 2) {
                    i8 = 1;
                    j40 j40Var = za0.f763a;
                    y01 y01Var = a11.f10a;
                    mm0 mm0Var = new mm0(fpsDataView, null);
                    this.g = i8;
                    L1 = q30.L1(y01Var, mm0Var, this);
                    m00Var2 = m00Var;
                    if (L1 == m00Var2) {
                        return m00Var2;
                    }
                } else {
                    h81 h81Var5 = fpsDataView.c;
                    if (h81Var5 == null) {
                        xk1.C1(str);
                        throw null;
                    }
                    ArrayList r = h81Var5.r(fpsDataView.h);
                    fpsDataView.n = r;
                    if (r.size() >= 1) {
                        paint2.reset();
                        paint2.setStrokeWidth(2.0f);
                        float W4 = xk1.W(fpsDataView, 1.0f);
                        float f36 = 18.0f * W4;
                        float f37 = W4 * 4.0f;
                        int size5 = r.size() - 1;
                        if (size5 < 1) {
                            size5 = 1;
                        }
                        double d9 = size5 / 60.0d;
                        int width4 = fpsDataView.getWidth();
                        double width5 = (((fpsDataView.getWidth() - f36) - f36) * 1.0d) / d9;
                        float height6 = (float) ((((fpsDataView.getHeight() - f36) - f37) * 1.0d) / 100);
                        float height7 = fpsDataView.getHeight() - f36;
                        float f38 = W4 * 8.5f;
                        paint2.setTextSize(f38);
                        paint2.setStrokeWidth(2.0f);
                        paint2.setPathEffect(dashPathEffect);
                        paint2.setTextAlign(Paint.Align.LEFT);
                        if (size2 == 4) {
                            i12 = 0;
                            h2 = xk1.h(25, 50, 75, 100);
                        } else if (size2 != 5) {
                            i12 = 0;
                            h2 = xk1.h(20, 40, 60, 80, 100);
                        } else {
                            i12 = 0;
                            h2 = xk1.h(25, 50, 75, 100);
                        }
                        paint2.setColor(Color.parseColor("#4087d3ff"));
                        int i24 = i12;
                        while (true) {
                            if (h2.contains(Integer.valueOf(i24))) {
                                paint2.setColor(Color.parseColor("#808080"));
                                if (i24 > 0) {
                                    canvas5 = canvas3;
                                    canvas5.drawText(String.valueOf(i24), (width4 - f36) + 8, (f38 / 2.2f) + f37 + ((int) ((100 - i24) * height6)), paint2);
                                    if (i24 != 100) {
                                        break;
                                    }
                                    i24++;
                                    canvas3 = canvas5;
                                }
                            }
                            canvas5 = canvas3;
                            if (i24 != 100) {
                            }
                        }
                        paint2.reset();
                        paint2.setColor(fpsDataView.getColorAccent());
                        ((Number) ww.D2(r)).floatValue();
                        float floatValue8 = ((Number) ww.w2(r)).floatValue();
                        r.size();
                        paint2.setAntiAlias(true);
                        paint2.setStrokeWidth(4.0f);
                        paint2.setStyle(Paint.Style.FILL);
                        paint2.setPathEffect(null);
                        paint2.setColor(Color.parseColor("#8087d3ff"));
                        Iterator it9 = r.iterator();
                        float f39 = height7 - (floatValue8 * height6);
                        float f40 = f36;
                        while (it9.hasNext()) {
                            float f41 = ((float) ((i12 / 60.0f) * width5)) + f36;
                            float floatValue9 = height7 - (((Float) it9.next()).floatValue() * height6);
                            canvas5.drawLine(f40, f39, f41, floatValue9, paint2);
                            i12++;
                            f39 = floatValue9;
                            f40 = f41;
                        }
                    }
                }
                i8 = 1;
                j40 j40Var2 = za0.f763a;
                y01 y01Var2 = a11.f10a;
                mm0 mm0Var2 = new mm0(fpsDataView, null);
                this.g = i8;
                L1 = q30.L1(y01Var2, mm0Var2, this);
                m00Var2 = m00Var;
                if (L1 == m00Var2) {
                }
            } else {
                Canvas canvas9 = canvas3;
                h81 h81Var6 = fpsDataView.c;
                if (h81Var6 == null) {
                    xk1.C1(str);
                    throw null;
                }
                ArrayList S = h81Var6.S(fpsDataView.h);
                fpsDataView.m = S;
                if (S.size() < 1) {
                    i8 = 1;
                    j40 j40Var22 = za0.f763a;
                    y01 y01Var22 = a11.f10a;
                    mm0 mm0Var22 = new mm0(fpsDataView, null);
                    this.g = i8;
                    L1 = q30.L1(y01Var22, mm0Var22, this);
                    m00Var2 = m00Var;
                    if (L1 == m00Var2) {
                    }
                } else {
                    paint2.reset();
                    paint2.setStrokeWidth(4.0f);
                    float W5 = xk1.W(fpsDataView, 1.0f);
                    float f42 = 18.0f * W5;
                    float f43 = W5 * 4.0f;
                    int size6 = S.size() - 1;
                    if (size6 < 1) {
                        size6 = 1;
                    }
                    double d10 = size6 / 60.0d;
                    Float H22 = ww.H2(S);
                    xk1.x(H22);
                    float floatValue10 = H22.floatValue();
                    Float J2 = ww.J2(S);
                    xk1.x(J2);
                    float floatValue11 = J2.floatValue();
                    int i25 = ((int) floatValue10) + (floatValue10 % ((float) 1) == 0.0f ? 1 : 0);
                    if (i25 <= 60) {
                        i25 = i25 > 55 ? 60 : 50;
                    }
                    int i26 = (i25 == 50 && size2 == 5) ? 10 : 0;
                    int width6 = fpsDataView.getWidth();
                    Paint paint5 = paint2;
                    double width7 = (((fpsDataView.getWidth() - f42) - f42) * 1.0d) / d10;
                    float height8 = (float) ((((fpsDataView.getHeight() - f42) - f43) * 1.0d) / (i25 - i26));
                    float height9 = fpsDataView.getHeight() - f42;
                    float f44 = W5 * 8.5f;
                    Paint paint6 = paint5;
                    paint6.setTextSize(f44);
                    paint6.setStrokeWidth(2.0f);
                    paint6.setPathEffect(dashPathEffect);
                    paint6.setTextAlign(Paint.Align.LEFT);
                    ArrayList h4 = xk1.h(30, 35, 40, 45, 50, 55, 60, 65);
                    paint6.setColor(Color.parseColor("#4087d3ff"));
                    if (i26 <= i25) {
                        int i27 = i26;
                        while (true) {
                            float f45 = f43 + ((int) ((i25 - i27) * height8));
                            f6 = height9;
                            if (h4.contains(Integer.valueOf(i27))) {
                                paint6.setColor(Color.parseColor(str6));
                                if (i27 != i25) {
                                    float f46 = i27;
                                    str4 = str6;
                                    arrayList5 = h4;
                                    float f47 = 5;
                                    if (f46 < floatValue11 - f47 || f46 > f47 + floatValue10) {
                                        i5 = i27;
                                        paint3 = paint6;
                                        f7 = f44;
                                        i6 = width6;
                                        f8 = floatValue10;
                                        if (i5 == i25) {
                                            break;
                                        }
                                        i27 = i5 + 1;
                                        floatValue10 = f8;
                                        height9 = f6;
                                        str6 = str4;
                                        h4 = arrayList5;
                                        f44 = f7;
                                        width6 = i6;
                                        paint6 = paint3;
                                    } else {
                                        if (i27 > i26) {
                                            i7 = i27;
                                            canvas9.drawText(String.valueOf(i27), (width6 - f42) + 8, (f44 / 2.2f) + f45, paint6);
                                        } else {
                                            i7 = i27;
                                        }
                                        paint6.setStrokeWidth(2.0f);
                                        paint6.setColor(Color.parseColor("#4087d3ff"));
                                        i5 = i7;
                                        paint3 = paint6;
                                        f7 = f44;
                                        i6 = width6;
                                        f8 = floatValue10;
                                        canvas9.drawLine(f42, f45, fpsDataView.getWidth() - f42, f45, paint3);
                                        if (i5 == i25) {
                                        }
                                    }
                                }
                            }
                            str4 = str6;
                            i5 = i27;
                            arrayList5 = h4;
                            paint3 = paint6;
                            f7 = f44;
                            i6 = width6;
                            f8 = floatValue10;
                            if (i5 == i25) {
                            }
                        }
                    } else {
                        paint3 = paint6;
                        f6 = height9;
                    }
                    paint3.reset();
                    Paint paint7 = paint3;
                    paint7.setColor(fpsDataView.getColorAccent());
                    float f48 = i26;
                    float floatValue12 = f6 - ((((Number) ww.w2(S)).floatValue() - f48) * height8);
                    paint7.setAntiAlias(true);
                    paint7.setStrokeWidth(4.0f);
                    paint7.setStyle(Paint.Style.FILL);
                    paint7.setPathEffect(null);
                    paint7.setColor(Color.parseColor("#80FF7E00"));
                    Iterator it10 = S.iterator();
                    float f49 = floatValue12;
                    float f50 = f42;
                    int i28 = 0;
                    while (it10.hasNext()) {
                        float f51 = ((float) ((i28 / 60.0f) * width7)) + f42;
                        float floatValue13 = f6 - ((((Float) it10.next()).floatValue() - f48) * height8);
                        canvas9.drawLine(f50, f49, f51, floatValue13, paint7);
                        i28++;
                        f50 = f51;
                        f49 = floatValue13;
                    }
                    i8 = 1;
                    j40 j40Var222 = za0.f763a;
                    y01 y01Var222 = a11.f10a;
                    mm0 mm0Var222 = new mm0(fpsDataView, null);
                    this.g = i8;
                    L1 = q30.L1(y01Var222, mm0Var222, this);
                    m00Var2 = m00Var;
                    if (L1 == m00Var2) {
                    }
                }
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((nm0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
