// sub_35c380 at 0x35c380, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35c380()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_35c5a4:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_36d420(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        }
    }
label_35c504:
    x4 = 0xffe0;
    x4 -= x7;
    x5 = x7 - x5;
    x5 = x7 & ((int64_t)x5 >> 63);
    x5 += x6;
    __asm("csel x2, x0, x4, lt");
    x1 = stack_70;
    if (x1 != x5) {
        sub_36c0b0(x5, x1, x2, x3);
        x2 = stack_40;
        x3 = stack_38;
    }
    x1 = *(void*)(x3 + 16);
    x1 = x2 + x1;
    x0 = stack_58;
    sub_30bda0(x0, x1, x2, x3);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_60 = x1;
    stack_68 = x2;
    stack_70 = x3;
    if (x4 > 0x400) {
        x4 = 0x400;
    }
    stack_58 = x0;
    stack_30 = x4;
    x27 = *(void*)(x0);
    x1 = x4 + 0x16;
    sub_30b8d0(x0, x1);
    x1 = stack_58;
    sub_357cc0(xzr, stack_60, xzr, *(void*)(x1 + 8), stack_40);
    if (((w4 >> 0) & 1) != 0) {
        x4 = *(void*)(x3 + 16);
        x5 = 0xffe0;
        if (x4 >= x5 /* unsigned */) {
label_35c598:
            sub_36bea0(0xffe0);
            goto label_35c5a4;
        } else {
            x5 = x3 + 0x20;
            x6 = 4;
            *(void*)(x5 + x4) = w6;
            x4 = *(void*)(x3 + 16);
            x4 += 1;
            *(void*)(x3 + 16) = x4;
        }
    }
    x4 = *(void*)(x3 + 16);
    x5 = 0xffe0;
    if (x4 >= x5 /* unsigned */) {
label_35c590:
        sub_36bea0(0xffe0);
        goto label_35c598;
    }
    x6 = x3 + 0x20;
    x7 = 5;
    *(void*)(x6 + x4) = w7;
    x4 = *(void*)(x3 + 16);
    x7 = x4 + 1;
    *(void*)(x3 + 16) = x7;
    x8 = x4 + 11;
    if (x8 > x5 /* unsigned */) {
label_35c588:
        sub_36bea0(0xffe0);
        goto label_35c590;
    }
    if (x8 < x7 /* unsigned */) {
label_35c584:
        sub_36bea0();
        goto label_35c588;
    }
    x8 = x7 + x6;
    x2 = stack_68;
    x0 = xzr;
    while (true) {
        if (x0 >= 10) {
            break;
        } else {
            if (x2 >= 0x80 /* unsigned */) {
                x9 = x2 | -0x80;
                *(void*)(x8 + x0) = w9;
                x0 += 1;
                __asm("lsr x2, x2, #0x7");
                continue;
            } else {
                goto label_35c48c;
            }
            break;
        }
        break;
    }
label_35c498:
    *(void*)(x3 + 16) = x7;
    x4 = x7 + 10;
    if (x4 > x5 /* unsigned */) {
label_35c57c:
        sub_36bea0(0xffe0);
        goto label_35c584;
    }
    if (x7 > x4 /* unsigned */) {
label_35c578:
        sub_36bea0();
        goto label_35c57c;
    }
    x8 = x7 + x6;
    x4 = stack_30;
    x0 = x4;
    x1 = xzr;
    while (true) {
        if (x1 >= 10) {
            break;
        } else {
            if (x4 >= 0x80 /* unsigned */) {
                x9 = x4 | -0x80;
                *(void*)(x8 + x1) = w9;
                x1 += 1;
                __asm("lsr x4, x4, #0x7");
                continue;
            } else {
                goto label_35c4e8;
            }
            break;
        }
        break;
    }
label_35c4f4:
    *(void*)(x3 + 16) = x7;
    if (x7 > x5 /* unsigned */) {
        sub_36bea0(0xffe0);
        goto label_35c578;
    }
    goto label_35c504;
label_35c48c:
    *(void*)(x8 + x0) = w2;
    x4 = x0 + x4;
    x7 = x4 + 2;
    goto label_35c498;
label_35c4e8:
    *(void*)(x8 + x1) = w4;
    x4 = x1 + x7;
    x7 = x4 + 1;
    goto label_35c4f4;
}

