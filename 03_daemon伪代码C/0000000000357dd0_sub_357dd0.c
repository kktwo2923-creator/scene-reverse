// sub_357dd0 at 0x357dd0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_357dd0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35806c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_357fc0:
    x6 = x4 + 0x20;
    x6 = x5 + x6;
    x0 = xzr;
    while (true) {
        if (x0 >= 10) {
            break;
        } else {
            if (x1 >= 0x80 /* unsigned */) {
                x7 = x1 | -0x80;
                *(void*)(x6 + x0) = w7;
                x0 += 1;
                __asm("lsr x1, x1, #0x7");
                continue;
            } else {
                goto label_357ff0;
            }
            break;
        }
        break;
    }
label_357ffc:
    *(void*)(x4 + 16) = x5;
    x4 = stack_50;
    x5 = *(void*)(x4 + 16);
    x6 = x5 + 10;
    *(void*)(x4 + 16) = x6;
    x4 = stack_50;
    *(void*)(x4 + 0x18) = x5;
    x0 = stack_38[0]; x1 = stack_38[1];
    x2 = stack_48[0]; x3 = stack_48[1];
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_38[0] = x0; stack_38[1] = x1;
    stack_48[0] = x2; stack_48[1] = x3;
    x0 = &sub_358090;
    x1 = sp + 0x38;
    stack_18[0] = x0; stack_18[1] = x1;
    x0 = sp + 0x18;
    sub_3699f0(x0);
    sub_36c7b0();
    x0 = stack_50;
    x1 = *(void*)(x0 + 8);
    x2 = stack_8;
    __asm("asr x3, x2, #0x3f");
    x2 += ((uint64_t)x3 >> 58);
    __asm("asr x3, x2, #0x6");
    __asm("csinc x1, x3, x1, lo");
    *(void*)(x0 + 8) = x1;
    x0 = stack_50;
    *(void*)(x0) = xzr;
    x0 = stack_50;
    *(void*)(x0 + 16) = xzr;
    x0 = stack_38;
    if (x0 == 0) {
        x4 = -1;
    } else {
        x4 = *(void*)(x0 + 0x40);
    }
    x5 = stack_48;
    if (x5 != 0) {
        x5 = stack_50;
        x6 = *(void*)(x5 + 16);
        x7 = 0xffe0;
        if (x6 >= x7 /* unsigned */) {
label_358058:
            sub_36bea0(0xffe0);
label_358060:
            sub_36bea0(0xffe0);
            goto label_35806c;
        } else {
            x8 = x5 + 0x20;
            x9 = 0x31;
            *(void*)(x8 + x6) = w9;
            x6 = *(void*)(x5 + 16);
            x6 += 1;
            *(void*)(x5 + 16) = x6;
            x5 = stack_48[0]; x6 = stack_48[1];
            x8 = *(void*)(x6 + 16);
            if (x8 >= x7 /* unsigned */) {
label_358050:
                sub_36bea0(0xffe0);
                goto label_358058;
            } else {
                x7 = x6 + 0x20;
                *(void*)(x7 + x8) = w5;
                x5 = *(void*)(x6 + 16);
                x5 += 1;
                *(void*)(x6 + 16) = x5;
            }
        }
    } else {
        x5 = stack_50;
        x6 = *(void*)(x5 + 16);
        x7 = 0xffe0;
        if (x6 >= x7 /* unsigned */) {
            goto label_358060;
        } else {
            x7 = x5 + 0x20;
            x8 = 1;
            *(void*)(x7 + x6) = w8;
            x6 = *(void*)(x5 + 16);
            x6 += 1;
            *(void*)(x5 + 16) = x6;
        }
    }
    x5 = stack_50;
    x6 = *(void*)(x5 + 16);
    x7 = x6 + 10;
    x8 = 0xffe0;
    if (x7 > x8 /* unsigned */) {
label_358048:
        sub_36bea0(0xffe0);
        goto label_358050;
    }
    if (x6 > x7 /* unsigned */) {
label_358044:
        sub_36bea0();
        goto label_358048;
    }
    x7 = x5 + 0x20;
    x9 = stack_40;
    x7 = x6 + x7;
    x0 = xzr;
    while (true) {
        if (x0 >= 10) {
            break;
        } else {
            if (x9 >= 0x80 /* unsigned */) {
                x10 = x9 | -0x80;
                *(void*)(x7 + x0) = w10;
                x0 += 1;
                __asm("lsr x9, x9, #0x7");
                continue;
            } else {
                goto label_357f38;
            }
            break;
        }
        break;
    }
label_357f44:
    *(void*)(x5 + 16) = x6;
    x5 = stack_50;
    x6 = *(void*)(x5 + 16);
    x7 = x6 + 10;
    if (x7 > x8 /* unsigned */) {
label_35803c:
        sub_36bea0(0xffe0);
        goto label_358044;
    }
    if (x6 > x7 /* unsigned */) {
label_358038:
        sub_36bea0();
        goto label_35803c;
    }
    x7 = x5 + 0x20;
    x7 = x6 + x7;
    x0 = xzr;
    while (true) {
        if (x0 >= 10) {
            break;
        } else {
            if (x4 >= 0x80 /* unsigned */) {
                x9 = x4 | -0x80;
                *(void*)(x7 + x0) = w9;
                x0 += 1;
                __asm("lsr x4, x4, #0x7");
                continue;
            } else {
                goto label_357f94;
            }
            break;
        }
        break;
    }
label_357fa0:
    *(void*)(x5 + 16) = x6;
    x4 = stack_50;
    x5 = *(void*)(x4 + 16);
    x6 = x5 + 10;
    if (x6 > x8 /* unsigned */) {
label_358030:
        sub_36bea0(0xffe0);
        goto label_358038;
    }
    if (x5 > x6 /* unsigned */) {
        sub_36bea0();
        goto label_358030;
    }
    goto label_357fc0;
label_357f38:
    *(void*)(x7 + x0) = w9;
    x7 = x0 + x6;
    x6 = x7 + 1;
    goto label_357f44;
label_357f94:
    *(void*)(x7 + x0) = w4;
    x4 = x0 + x6;
    x6 = x4 + 1;
    goto label_357fa0;
label_357ff0:
    *(void*)(x6 + x0) = w1;
    x6 = x0 + x5;
    x5 = x6 + 1;
    goto label_357ffc;
}

