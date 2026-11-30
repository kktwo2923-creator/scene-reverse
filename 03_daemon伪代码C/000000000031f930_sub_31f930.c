// sub_31f930 at 0x31f930, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31f930()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
label_31fc24:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_31f9bc:
    sub_30eaf0(x2, x0, x2, x3);
    x4 = stack_70;
label_31f9d0:
    stack_70 = x4;
    x5 = stack_98;
    x6 = xzr;
    while (true) {
label_31f9e4:
        if (x2 != 0) {
            __asm("rbit x7, x2");
            __asm("clz x7, x7");
            x8 = x2 - 1;
            x2 = x8 & x2;
            x7 = x1 + (x7 << 3);
        } else {
            x7 = xzr;
        }
    }
label_31fab4:
    x0 = stack_a0;
    x1 = *(void*)(x0 + 0x840);
    x2 = stack_70;
    x1 = x2 + x1;
    *(void*)(x0 + 0x840) = x1;
    x1 = *(void*)(x0 + 0x848);
    x2 = stack_58;
    x1 += x2;
    *(void*)(x0 + 0x848) = x1;
    x1 = *(uint64_t*)0x6e60cc;
    if (w1 > 1) {
        x1 = stack_38;
        w1 = *(void*)(x1 + 0x62);
        __asm("ubfx x1, x1, #0x1, #0x7");
        __asm("sxtb x2, w1");
        if (x2 >= 0x44 /* unsigned */) {
            sub_36bea0(0x44);
label_31fb30:
            x3 = *(void*)(x2 + 0x68);
            x1 = *(void*)(x2 + 0x18);
            x3 += x1;
            x3 -= x0;
            sub_30eaf0(x2, x1, x2, x3);
            x4 = stack_98;
            x5 = x4 - x1;
            x6 = stack_70;
            x7 = 0x20000;
            __asm("csel x6, x7, x6, hi");
            stack_70 = x6;
            x4 = x6 + x4;
            x6 = x4;
            sub_30edc0(x0, x1, x2, x3, x5, x6);
            x4 = stack_70;
            goto label_31f9d0;
        } else {
            x0 += 0x858;
            __asm("sbfiz x1, x1, #0x3, #0x8");
            x1 += (x1 << 2);
            x0 += x1;
            x1 = *(void*)(x0 + 0x20);
            x1 += 1;
            *(void*)(x0 + 0x20) = x1;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_90 = x30;
    stack_8 = x29;
    __asm("prfm pldl1keep, [x0]");
    x2 = *(uint64_t*)0x6d8f78;
    x27 = *(void*)(x2);
    __asm("lsr x3, x0, #0x1a");
    if (x3 >= 0x400000 /* unsigned */) {
label_31fc18:
        sub_36bea0(0x400000);
        goto label_31fc24;
    }
    x2 = *(void*)(x2 + (x3 << 3));
    x27 = *(void*)(x2);
    __asm("lsr x3, x0, #0xa");
    x3 &= 0xfff8;
    x2 = *(void*)(x2 + x3);
    x3 = *(void*)(x2 + 0x68);
    if (x3 == 0) {
label_31fc08:
        sub_365130("", 0x11);
        goto label_31fc18;
    }
    w4 = *(void*)(x2 + 0x62);
    if (((w4 >> 0) & 1) != 0) {
label_31fbf8:
        sub_365130("", 0x1d);
        goto label_31fc08;
    }
    stack_98 = x0;
    stack_a0 = x1;
    stack_38 = x2;
    if (x3 <= 0x20000 /* unsigned */) {
        goto label_31f9bc;
    } else {
        x3 = *(void*)(x2 + 0x18);
        if (x0 != x3) {
            goto label_31fb30;
        } else {
            x3 = x0 + 0x20000;
            while (true) {
                x4 = *(void*)(x2 + 0x68);
                x5 = *(void*)(x2 + 0x18);
                x4 += x5;
                if (x3 >= x4 /* unsigned */) {
                    goto label_31fb30;
                } else {
                    x4 = *(void*)(x1 + 8);
                    if (x4 == 0) {
label_31fbcc:
                        stack_60 = x3;
                        sub_325500(x1, x3);
                        x0 = stack_98;
                        x1 = stack_a0;
                        x2 = stack_38;
                        x3 = stack_60;
label_31fb84:
                        x3 += 0x20000;
                        continue;
                    } else {
                        x5 = *(void*)(x4 + 16);
                        if (x5 == 0xfd) {
                            goto label_31fbcc;
                        } else {
                            if (/* AboveEq */ flags) {
                                goto label_31fbf0;
                            } else {
                                x6 = x4 + 0x18;
                                *(void*)(x6 + (x5 << 3)) = x3;
                                x5 = *(void*)(x4 + 16);
                                x5 += 1;
                                *(void*)(x4 + 16) = x5;
                                goto label_31fb84;
                            }
                            break;
                        }
                        break;
                    }
                    break;
                }
                break;
            }
        }
    }
    goto label_31f9d0;
label_31f9e0:
    x6 += 8;
    goto label_31f9e4;
    if (x7 != 0) {
label_31fa24:
        x6 = x7;
        x6 -= x5;
        x7 = *(void*)(x7);
        if (x7 != 0) {
            x8 = x7 - x5;
            if (x4 <= x8 /* unsigned */) {
                stack_68 = x7;
                stack_50 = x1;
                stack_48 = x0;
                x0 = sub_31ded0(x7, stack_a0, x2, x3, x4, x5, x6);
                if (((w0 >> 0) & 1) == 0) {
                    x0 = sub_363970(stack_68, stack_98, stack_78);
                    if (x0 != 0) {
                        sub_31d5d0(x0, stack_98, stack_78, x1, stack_a0, x2);
                    }
                }
                x0 = stack_48;
                x1 = stack_50;
                x2 = stack_40;
                x3 = stack_80;
                x4 = stack_70;
                x5 = stack_98;
                x6 = stack_78;
            }
        }
        goto label_31f9e0;
    }
    sub_30ec60(x0, x1, x2, x3, x5 + x4, x5, x6);
    if (x4 != 0) {
        x5 = stack_98;
        x7 = x4;
        x4 = stack_70;
        goto label_31fa24;
    }
    goto label_31fab4;
label_31fbf0:
    sub_36bea0(0xfd);
    goto label_31fbf8;
}

