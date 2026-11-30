// sub_358ff0 at 0x358ff0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_358ff0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_60 = x30;
    stack_8 = x29;
    if (x2 == 0) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_68 = x0;
        stack_70 = x1;
        x0 = sub_36b890(x1, xzr, x2);
        stack_48 = x0;
        x3 = stack_68;
        x27 = *(void*)(x3);
        x2 = stack_78;
        x1 = x3;
        x4 = x0;
        x5 = xzr;
        while (true) {
            stack_40 = x0;
            x6 = *(void*)(x3);
            if (x6 != 0) {
label_359120:
                x7 = *(void*)(x6 + 0x20);
                if (x4 != x7) {
label_359058:
                    __asm("lsr x7, x0, #0x3e");
                    x3 = x6 + (x7 << 3);
                    __asm("lsl x0, x0, #0x2");
                    continue;
                } else {
                    x7 = *(void*)(x6 + 0x30)[0]; x8 = *(void*)(x6 + 0x30)[1];
                    if (x2 != x8) {
                        goto label_359058;
                    } else {
                        x0 = sub_2f3790(x7, stack_70, x2, x3, x4, x5, x6);
                        if (((w0 >> 0) & 1) != 0) {
                            break;
                        } else {
                            x0 = stack_40;
                            x1 = stack_68;
                            x2 = stack_78;
                            x4 = stack_48;
                            x5 = stack_30;
                            x6 = stack_38;
                            goto label_359058;
                        }
                    }
                }
            } else {
                if (x5 == 0) {
                    stack_50 = x3;
                    x5 = x1 + 0x88;
                    w6 = *(uint64_t*)0x6e65b0;
                    if (((w6 >> 0) & 1) == 0) {
                        x6 = 1;
                        while (true) {
                            __asm("ldaxr x7, [x5]");
                            x7 += x6;
                            __asm("stlxr w27, x7, [x5]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x6 = 1;
                        __asm("ldaddal x6, x7, [x5]");
                        x7 += x6;
                    }
                    x0 = sub_3591c0(x1, stack_70, x2, x4, x7);
                    x1 = stack_68;
                    x2 = stack_78;
                    x3 = stack_50;
                    x4 = stack_48;
                    x5 = x0;
                    x0 = stack_40;
                }
                w6 = *(uint64_t*)0x6e65b0;
                if (((w6 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr x27, [x3]");
                        if (x27 != xzr) {
                            break;
                        } else {
                            __asm("stlxr w27, x5, [x3]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x6, eq");
                } else {
                    x27 = xzr;
                    __asm("casal x27, x5, [x3]");
                    __asm("cset x6, eq");
                }
                if (((w6 >> 0) & 1) != 0) {
                    goto label_359184;
                } else {
                    x6 = *(void*)(x3);
                    goto label_359120;
                }
            }
        }
        x2 = stack_38;
        x0 = *(void*)(x2 + 0x28);
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_359184:
    x0 = *(void*)(x5 + 0x28);
    x1 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

