// sub_354e00 at 0x354e00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_354e00()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_35516c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_354ffc:
    x3 = stack_60;
label_355084:
    x26 = x3;
    (*x4)(stack_48, stack_68, stack_38, stack_40, *(void*)(x3));
    w0 = stack_34;
    if (w0 == 0) {
        x4 = stack_88;
        w5 = *(void*)(x4 + 10);
        if (((w5 >> 0) & 1) != 0) {
            sub_30bda0(x4 + 0x50);
        }
    }
    x0 = stack_98;
    if (x0 != 0) {
        stack_50 = x28;
        sub_352e40(x0, x28, 2, 6);
        x4 = stack_50;
        x27 = *(void*)(x4);
        w5 = *(uint64_t*)0x6e6aa0;
        if (w5 != 0) {
            sub_36bbc0(x0, *(void*)(x4 + 0x188));
            *(void*)(x25) = x1;
        }
        *(void*)(x4 + 0x188) = xzr;
    }
    x0 = stack_70;
    if (x0 != 0) {
        sub_30b8d0();
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_80 = x30;
    stack_8 = x29;
    w3 = *(void*)(x0 + 9);
    x4 = *(void*)(x0 + 0x48);
    if ((w3 & 6) != 0) {
label_355154:
        sub_365130("rro.product.manufacturercom.tencent.mm:appbrand/mali0/dvfs_utilizationrsa1024min=0,cgocheck=01024 ~ 49151, default: /dat...", 0x15);
        goto label_35516c;
    }
    x3 = *(void*)(x0 + 0x28)[0]; x5 = *(void*)(x0 + 0x28)[1];
    x6 = *(void*)(x0 + 0x38)[0]; x7 = *(void*)(x0 + 0x38)[1];
    x8 = *(void*)(x0 + 0x18)[0]; x9 = *(void*)(x0 + 0x18)[1];
    x10 = x1 - x8;
    if (x9 <= 0) {
        x8 = xzr;
    } else {
        __asm("sdiv x11, x10, x9");
        x11 += 1;
        x8 = x11 * x9;
        x9 = 0x7fffffffffffffff;
        __asm("csel x8, x9, x8, lt");
    }
    stack_88 = x0;
    stack_98 = x2;
    stack_70 = x4;
    stack_60 = x3;
    stack_38 = x7;
    stack_40 = x10;
    stack_68 = x6;
    stack_48 = x5;
    *(void*)(x0 + 0x18) = x8;
    w9 = *(void*)(x0 + 9);
    if (((w9 >> 0) & 1) != 0) {
        x1 = x9 | 2;
        *(void*)(x0 + 9) = w1;
        if (x8 == 0) {
            x1 = x9 | 6;
            *(void*)(x0 + 9) = w1;
            x1 = *(void*)(x0 + 0x48);
            x27 = *(void*)(x1);
            x1 += 0x24;
            w8 = *(uint64_t*)0x6e55b0;
            if (((w8 >> 0) & 1) == 0) {
                x8 = 1;
                while (true) {
                    __asm("ldaxr w9, [x1]");
                    x9 += x8;
                    __asm("stlxr w27, w9, [x1]");
                    if (x27 == 0) break;
                }
            } else {
                x8 = 1;
                __asm("ldaddal w8, w9, [x1]");
                x9 += x8;
            }
        }
        sub_353550();
        x0 = stack_88;
        x2 = stack_98;
        x3 = stack_60;
        x4 = stack_70;
        x5 = stack_48;
        x6 = stack_68;
        x7 = stack_38;
        x10 = stack_40;
    }
    x8 += 0x124;
    w8 = *(uint64_t*)0x6e6124;
    stack_34 = w8;
    if (w8 == 0) {
        w9 = *(void*)(x0 + 10);
        if (((w9 >> 0) & 1) != 0) {
            x9 = *(void*)(x0 + 0x20);
            if (x9 == 0) {
                x9 = x0 + 0x58;
                w11 = *(uint64_t*)0x6e55b0;
                if (((w11 >> 0) & 1) == 0) {
                    x11 = 1;
                    while (true) {
                        __asm("ldaxr w12, [x9]");
                        x12 += x11;
                        __asm("stlxr w27, w12, [x9]");
                        if (x27 == 0) break;
                    }
                } else {
                    x11 = 1;
                    __asm("ldaddal w11, w12, [x9]");
                    x12 += x11;
                }
                if (((w12 >> 31) & 1) != 0) {
label_355144:
                    sub_365130("40000\t43000\t45000\t48000\n/dev/cpuset/foreground/cgroup.procs/sys/block/zram0/low_compress_ratiofailed to read from perf r...", 0x21);
                    goto label_355154;
                }
            }
        }
    }
    w1 = *(void*)(x0 + 9);
    x2 = x0 + 8;
    sub_30bda0(x0, w1);
    x0 = stack_70;
    if (x0 != 0) {
        x1 = *(void*)(x0 + 16);
        x2 = x0 + 0x20;
        sub_30bda0(x0, w1);
        x0 = stack_70;
    }
    x1 = stack_98;
    if (x1 != 0) {
        x4 = *(void*)(x28 + 0x188);
        if (x4 != 0) {
label_355134:
            sub_365130("", 0x18);
            goto label_355144;
        } else {
            stack_58 = x28;
            w4 = *(uint64_t*)0x6e5aa0;
            if (w4 != 0) {
                sub_36bbd0(x0, x1, x2, x3, *(void*)(x28 + 0x188));
                *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x4;
            }
            x4 = stack_58;
            *(void*)(x4 + 0x188) = x1;
            sub_352e40(x1, x4, 6, 2);
            x0 = stack_70;
            x1 = stack_98;
        }
    }
    w2 = stack_34;
    if (w2 == 0) {
        x4 = stack_88;
        w5 = *(void*)(x4 + 10);
        if (((w5 >> 0) & 1) != 0) {
            sub_30b8d0(x4 + 0x50);
            x1 = stack_88;
            x2 = *(void*)(x1 + 0x20);
            if (x2 != 0) {
label_355068:
                x4 = *(void*)(x1 + 0x40);
                x2 = stack_38;
                x4 += 0xfb0;
                x5 = stack_60;
                __asm("csel x3, x4, x5, ne");
            } else {
                x4 = x1 + 0x58;
                w5 = *(uint64_t*)0x6e65b0;
                if (((w5 >> 0) & 1) == 0) {
                    x5 = -1;
                    while (true) {
                        __asm("ldaxr w6, [x4]");
                        x6 += x5;
                        __asm("stlxr w27, w6, [x4]");
                        if (x27 == 0) break;
                    }
                } else {
                    x5 = -1;
                    __asm("ldaddal w5, w6, [x4]");
                    x6 += x5;
                }
                if (((w6 >> 31) & 1) != 0) {
                    sub_365130("", 0x1c);
                    goto label_355134;
                } else {
                    goto label_355068;
                }
            }
        } else {
            x3 = stack_60;
        }
    } else {
        goto label_354ffc;
    }
    goto label_355084;
}

