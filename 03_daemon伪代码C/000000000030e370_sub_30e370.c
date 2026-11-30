// sub_30e370 at 0x30e370, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30e370()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_30e648:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_30e3a8:
    x1 = 8;
label_30e3ac:
    if (x0 >= 0x10000 /* unsigned */) {
        sub_312ca0(x0, x2, "1f, AVG:%.1f/down_rate_limit_usSet", 0x11);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_68 = x0;
        stack_78 = x2;
        stack_30 = x1;
        x4 = *(void*)(x28 + 0x30);
        x5 = *(void*)(x4 + 0x108);
        x5 += 1;
        *(void*)(x4 + 0x108) = w5;
        x4 = *(void*)(x28 + 0x30);
        stack_40 = x4;
        if (x4 == 0) {
label_30e3f8:
            x0 += 0xb50;
            sub_30b8d0();
            x0 = stack_68;
            x1 = stack_30;
            x2 = stack_78;
            x4 = stack_40;
            x5 += 0xb58;
        } else {
            x5 = *(void*)(x4 + 0xd0);
            if (x5 == 0) {
                goto label_30e3f8;
            } else {
                x27 = *(void*)(x5);
                x6 = 0x1218;
                x5 += x6;
            }
        }
        stack_48 = x5;
        x6 = *(void*)(x5 + 8);
        x6 = x1 + x6;
        x6 -= 1;
        x7 = xzr - x1;
        stack_38 = x7;
        x6 = x7 & x6;
        x8 = x0 + x6;
        *(void*)(x5 + 8) = x6;
        if (x8 > 0x40000 /* unsigned */) {
label_30e458:
            x1 += 0xba8;
            x0 = sub_312ca0(0x40000, x1, "1f, AVG:%.1f/down_rate_limit_usSet", 0x11);
            x4 = stack_48;
            *(void*)(x4) = x0;
            if (x0 == 0) {
                x2 += 0xb58;
                if (x4 == x2) {
label_30e5fc:
                    x0 += 0xb50;
                    sub_30bda0();
label_30e5ec:
                    sub_365130("", 0x1f);
                    goto label_30e5fc;
                } else {
                    goto label_30e5ec;
                }
            }
            while (true) {
label_30e554:
                x2 = *(uint64_t*)0x6e6770;
                x3 = *(void*)(x4);
                *(void*)(x3) = x2;
                x3 = *(void*)(x4);
                w5 = *(uint64_t*)0x6e65b0;
                if (((w5 >> 0) & 1) == 0) {
                    x5 += 0x770;
                    while (true) {
                        __asm("ldaxr x27, [x5]");
                        if (x27 != x2) {
                            break;
                        } else {
                            __asm("stlxr w27, x3, [x5]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x6, eq");
                } else {
                    x5 += 0x770;
                    x27 = x2;
                    __asm("casal x27, x3, [x5]");
                    __asm("cset x6, eq");
                }
            }
label_30e5b4:
            x3 = stack_30;
            x3 += 7;
            x6 = stack_38;
            x3 &= x6;
            *(void*)(x4 + 8) = x3;
            x0 = stack_68;
            x2 = stack_78;
            x5 = x4;
            x4 = stack_40;
        } else {
            x6 = *(void*)(x5);
            if (x6 == 0) {
                goto label_30e458;
            }
        }
        x3 = *(void*)(x5)[0]; x6 = *(void*)(x5)[1];
        x7 = x6 + x0;
        *(void*)(x5 + 8) = x7;
        x7 = *(void*)(x4 + 0x108);
        x8 = x7 - 1;
        x3 += x6;
        *(void*)(x4 + 0x108) = w8;
        if (w7 == 1) {
            w4 = *(void*)(x28 + 0xb1);
            if (((w4 >> 0) & 1) != 0) {
                x4 = -0x522;
                *(void*)(x28 + 16) = x4;
            }
        }
        stack_50 = x3;
        x4 += 0xb58;
        if (x5 == x4) {
            x0 += 0xb50;
            sub_30bda0();
            x0 = stack_68;
            x2 = stack_78;
            x3 = stack_50;
        }
        x4 += 0xba8;
        if (x2 != x4) {
            sub_330740(x2, x0);
            x2 = stack_68;
            x0 += 0xba8;
            sub_330740(x0, xzr - x2);
            x3 = stack_50;
        }
        x0 = x3;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_60 = x30;
    stack_8 = x29;
    if (x0 == 0) {
label_30e634:
        sub_365130("", 0x1a);
        goto label_30e648;
    }
    if (x1 == 0) {
        goto label_30e3a8;
    } else {
        x4 = x1 - 1;
        if ((x4 & x1) != 0) {
label_30e624:
            sub_365130("", 0x2a);
            goto label_30e634;
        } else {
            if (x1 > 0x2000 /* unsigned */) {
                sub_365130("pend/sys/class/power_supply/bms/temp_warm/sys/class/backlight/panel0-backlightservice call SurfaceFlinger 1035 i32 set f...", 0x23);
                goto label_30e624;
            }
        }
    }
    goto label_30e3ac;
    if (((w6 >> 0) & 1) == 0) {
        goto label_30e554;
    }
    goto label_30e5b4;
}

