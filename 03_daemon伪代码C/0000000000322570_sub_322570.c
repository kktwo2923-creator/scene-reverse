// sub_322570 at 0x322570, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_322570()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3227d4:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_322648:
    x2 = x0 + 0x40;
    stack_50 = x2;
    x2 = *(void*)(x2 + (x4 << 3));
    x4 = *(void*)(x0 + (x4 << 3));
    x0 = sub_322400(x4 | x2, x3);
    __asm("mvn x2, x0");
    __asm("clz x2, x2");
    __asm("lsl x3, x0, x2");
    x4 = 0x40;
    x4 -= x2;
    x5 = stack_30;
    x4 += (x5 << 6);
    __asm("csel x3, x3, xzr, lo");
    if (x3 == 0) {
        stack_38 = x4;
        x2 += 0x40;
        x3 = 0x80;
        x2 = x3 - x2;
        x3 = x5 - 1;
        while (true) {
            if (((x3 >> 63) & 1) != 0) {
                break;
            } else {
                stack_28 = x3;
                stack_20 = x2;
                x2 = stack_50;
                x2 = *(void*)(x2 + (x3 << 3));
                x4 = stack_68;
                x3 = *(void*)(x4 + (x3 << 3));
                x0 = sub_322400(x3 | x2, stack_48);
                __asm("clz x2, x0");
                x3 = stack_20;
                x2 = x3 + x2;
                if (x0 == 0) {
                    x5 = stack_28;
                    x3 = x5 - 1;
                    x4 = stack_38;
                    continue;
                } else {
                    goto label_322704;
                }
                break;
            }
            break;
        }
    } else {
        __asm("clz x2, x3");
    }
label_322708:
    x3 = *(uint64_t*)0x6e5750;
    x5 = stack_40;
    __asm("csel x5, x5, x2, hi");
    x6 = x4 - x5;
    if (x3 <= 0x2000 /* unsigned */) {
        x3 = x6;
    } else {
        x7 = *(uint64_t*)0x6e5748;
        if (x7 >= x3 /* unsigned */) {
            x3 = x6;
        } else {
            x7 = x6 + ((uint64_t)x3 >> 13);
            x7 -= 1;
            x3 = xzr - ((uint64_t)x3 >> 13);
            x7 = x3 & x7;
            if (x4 < x7 /* unsigned */) {
                x3 = x6;
            } else {
                x2 = x4 - x2;
                x3 = x6 & x3;
                if (x3 < x2 /* unsigned */) {
                    x3 = x6;
                } else {
                    x2 = x5 + x3;
                    x2 = x4 - x2;
                    x5 += x2;
                }
            }
        }
    }
    x0 = x3;
    x1 = x5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x4 = x2 - 1;
    if ((x4 & x2) != 0) {
label_3227c0:
        sub_365130("", 0x21);
        goto label_3227d4;
    }
    if (x2 == 0) {
        goto label_3227c0;
    }
    if (x2 > 0x40 /* unsigned */) {
label_3227b0:
        sub_365130("", 13);
        goto label_3227c0;
    }
    if (x3 != 0) {
        x3 += x2;
        x3 -= 1;
        x4 = xzr - x2;
        x3 = x4 & x3;
        x4 = x3;
        x3 = x2;
        x2 = x4;
    } else {
        x3 = x2;
    }
    stack_68 = x0;
    stack_48 = x3;
    stack_40 = x2;
    __asm("lsr x4, x1, #0x6");
    while (true) {
        stack_30 = x4;
        if (((x4 >> 63) & 1) != 0) {
            break;
        } else {
            x27 = *(void*)(x0);
            if (x4 >= 8 /* unsigned */) {
                goto label_3227ac;
            } else {
                x2 = x0 + 0x40;
                x2 = *(void*)(x2 + (x4 << 3));
                x4 = *(void*)(x0 + (x4 << 3));
                x0 = sub_322400(x4 | x2, x3);
                xzr = x0 + 1;
                if (xzr == 0) {
                    x5 = stack_30;
                    x4 = x5 - 1;
                    x0 = stack_68;
                    x2 = stack_40;
                    x3 = stack_48;
                    continue;
                } else {
                    goto label_322628;
                }
                break;
            }
            break;
        }
        break;
    }
label_322638:
    if (((x4 >> 63) & 1) != 0) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x27 = *(void*)(x0);
        if (x4 >= 8 /* unsigned */) {
            sub_36bea0();
label_3227ac:
            sub_36bea0();
            goto label_3227b0;
        } else {
            goto label_322648;
        }
    }
label_322628:
    x0 = stack_68;
    x2 = stack_40;
    x3 = stack_48;
    x4 = stack_30;
    goto label_322638;
label_322704:
    x4 = stack_38;
    goto label_322708;
}

