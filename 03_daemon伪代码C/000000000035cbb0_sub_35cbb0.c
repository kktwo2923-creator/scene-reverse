// sub_35cbb0 at 0x35cbb0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35cbb0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
label_35cf30:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        }
    }
label_35ce18:
    x9 = 0xffe0;
    x9 -= x5;
    x7 = x5 - x7;
    x5 &= ((int64_t)x7 >> 63);
    x5 += x6;
    __asm("csel x6, x4, x9, lt");
    x7 = stack_78;
    if (x7 != x5) {
        stack_50 = x2;
        stack_48 = x1;
        stack_80 = x0;
        stack_40 = x6;
        sub_36c0b0(x5, x7, x6, x3);
        x0 = stack_80;
        x1 = stack_48;
        x2 = stack_50;
        x3 = stack_58;
        x6 = stack_40;
        x8 = stack_a8;
    }
    x5 = *(void*)(x3 + 16);
    x5 = x6 + x5;
    *(void*)(x3 + 16) = x5;
    x4 = xzr;
    while (true) {
        if (x4 >= 4) {
            break;
        } else {
            x5 = x8 + (x4 << 3);
            x5 = *(void*)(x5);
            if (x5 != 0) {
                stack_38 = x4;
                sub_35cbb0(x5, x0, x1, x2, x3);
                x4 = stack_38;
                x8 = stack_a8;
            }
            x4 += 1;
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_a0 = x30;
    stack_8 = x29;
    stack_b0 = x1;
    x5 = *(void*)(x0 + 0x30)[0]; x6 = *(void*)(x0 + 0x30)[1];
    if (x6 == 0) {
label_35cf28:
        sub_36bea0();
        goto label_35cf30;
    }
    stack_a8 = x0;
    x0 = *(void*)(x5);
    x0 = sub_35cf60(x0, x1, x2, x3, x4);
    stack_30 = x1;
    stack_78 = x0;
    sub_357cc0(stack_90, stack_60, stack_68, stack_70, x1 + 0x34);
    if (((w4 >> 0) & 1) != 0) {
        x5 = *(void*)(x3 + 16);
        x6 = 0xffe0;
        if (x5 >= x6 /* unsigned */) {
label_35cf20:
            sub_36bea0(0xffe0);
            goto label_35cf28;
        } else {
            x6 = x3 + 0x20;
            *(void*)(x6 + x5) = wzr;
            x5 = *(void*)(x3 + 16);
            x5 += 1;
            *(void*)(x3 + 16) = x5;
        }
    }
    x5 = *(void*)(x3 + 16);
    x6 = x5 + 10;
    x7 = 0xffe0;
    if (x6 > x7 /* unsigned */) {
label_35cf18:
        sub_36bea0(0xffe0);
        goto label_35cf20;
    }
    if (x5 > x6 /* unsigned */) {
label_35cf14:
        sub_36bea0();
        goto label_35cf18;
    }
    x6 = x3 + 0x20;
    x8 = stack_a8;
    x9 = *(void*)(x8 + 0x28);
    x10 = x5 + x6;
    x4 = xzr;
    while (true) {
        if (x4 >= 10) {
            break;
        } else {
            if (x9 >= 0x80 /* unsigned */) {
                x11 = x9 | -0x80;
                *(void*)(x10 + x4) = w11;
                x4 += 1;
                __asm("lsr x9, x9, #0x7");
                continue;
            } else {
                goto label_35cc98;
            }
            break;
        }
        break;
    }
label_35cca4:
    *(void*)(x3 + 16) = x5;
    x9 = x5 + 10;
    if (x9 > x7 /* unsigned */) {
label_35cf0c:
        sub_36bea0(0xffe0);
        goto label_35cf14;
    }
    if (x5 > x9 /* unsigned */) {
label_35cf08:
        sub_36bea0();
        goto label_35cf0c;
    }
    x9 = stack_88;
    x10 = x9;
    x11 = x5 + x6;
    x4 = xzr;
    while (true) {
        if (x4 >= 10) {
            break;
        } else {
            if (x9 >= 0x80 /* unsigned */) {
                x12 = x9 | -0x80;
                *(void*)(x11 + x4) = w12;
                x4 += 1;
                __asm("lsr x9, x9, #0x7");
                continue;
            } else {
                goto label_35ccf0;
            }
            break;
        }
        break;
    }
label_35ccfc:
    *(void*)(x3 + 16) = x5;
    x27 = *(void*)(x10);
    x9 = x5 + 10;
    if (x9 > x7 /* unsigned */) {
label_35cf00:
        sub_36bea0(0xffe0);
        goto label_35cf08;
    }
    if (x5 > x9 /* unsigned */) {
label_35cefc:
        sub_36bea0();
        goto label_35cf00;
    }
    x9 = *(void*)(x10);
    x11 = x5 + x6;
    x4 = xzr;
    while (true) {
        if (x4 >= 10) {
            break;
        } else {
            if (x9 >= 0x80 /* unsigned */) {
                x12 = x9 | -0x80;
                *(void*)(x11 + x4) = w12;
                x4 += 1;
                __asm("lsr x9, x9, #0x7");
                continue;
            } else {
                goto label_35cd50;
            }
            break;
        }
        break;
    }
label_35cd5c:
    *(void*)(x3 + 16) = x5;
    x9 = x5 + 10;
    if (x9 > x7 /* unsigned */) {
label_35cef4:
        sub_36bea0(0xffe0);
        goto label_35cefc;
    }
    if (x5 > x9 /* unsigned */) {
label_35cef0:
        sub_36bea0();
        goto label_35cef4;
    }
    x9 = *(void*)(x10 + 8);
    x10 = x5 + x6;
    x4 = xzr;
    while (true) {
        if (x4 >= 10) {
            break;
        } else {
            if (x9 >= 0x80 /* unsigned */) {
                x11 = x9 | -0x80;
                *(void*)(x10 + x4) = w11;
                x4 += 1;
                __asm("lsr x9, x9, #0x7");
                continue;
            } else {
                goto label_35cda4;
            }
            break;
        }
        break;
    }
label_35cdb0:
    *(void*)(x3 + 16) = x5;
    x9 = x5 + 10;
    if (x9 > x7 /* unsigned */) {
label_35cee8:
        sub_36bea0(0xffe0);
        goto label_35cef0;
    }
    if (x5 > x9 /* unsigned */) {
label_35cee4:
        sub_36bea0();
        goto label_35cee8;
    }
    x9 = x5 + x6;
    x10 = stack_30;
    x4 = x10;
    x11 = xzr;
    while (true) {
        if (x11 >= 10) {
            break;
        } else {
            if (x10 >= 0x80 /* unsigned */) {
                x12 = x10 | -0x80;
                *(void*)(x9 + x11) = w12;
                x11 += 1;
                __asm("lsr x10, x10, #0x7");
                continue;
            } else {
                goto label_35ce00;
            }
            break;
        }
        break;
    }
label_35ce0c:
    *(void*)(x3 + 16) = x5;
    if (x5 > x7 /* unsigned */) {
        sub_36bea0(0xffe0);
        goto label_35cee4;
    }
    goto label_35ce18;
label_35cc98:
    *(void*)(x10 + x4) = w9;
    x9 = x4 + x5;
    x5 = x9 + 1;
    goto label_35cca4;
label_35ccf0:
    *(void*)(x11 + x4) = w9;
    x9 = x4 + x5;
    x5 = x9 + 1;
    goto label_35ccfc;
label_35cd50:
    *(void*)(x11 + x4) = w9;
    x9 = x4 + x5;
    x5 = x9 + 1;
    goto label_35cd5c;
label_35cda4:
    *(void*)(x10 + x4) = w9;
    x9 = x4 + x5;
    x5 = x9 + 1;
    goto label_35cdb0;
label_35ce00:
    *(void*)(x9 + x11) = w10;
    x9 = x11 + x5;
    x5 = x9 + 1;
    goto label_35ce0c;
}

